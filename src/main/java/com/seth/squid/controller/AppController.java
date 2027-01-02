// [FILENAME]: AppController.java
package com.seth.squid.controller;

import java.util.Scanner;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.seth.squid.dao.LogDAO;
import com.seth.squid.model.BreadCrumb;
import com.seth.squid.model.Mode;
import com.seth.squid.model.OwnerRef;
import com.seth.squid.model.ParsedInput;
import com.seth.squid.model.Command;
import com.seth.squid.model.Draft;
import com.seth.squid.util.TimeUtils;
import com.seth.squid.view.Messages;
import com.seth.squid.view.InputIndicator;
import com.seth.squid.view.PrintBreadCrumb;
import com.seth.squid.view.PrintLog;

public class AppController {
    private static final String ESC_SEQ   = ":q";
    private static final String START_SEQ = ":s";

    // the single scanner instance for the app life-cycle
    private final Scanner       scanner = new Scanner(System.in);
    private final PromptScanner promptScanner = new PromptScanner();
    private final BreadCrumb    breadCrumb    = new BreadCrumb();
    private final Dispatcher    dispatcher    = new Dispatcher(breadCrumb);
    private final Draft         draft         = new Draft();
    private final LogDAO        logDAO;

    public AppController(LogDAO logDAO) {
        this.logDAO = logDAO;
    }

    /*
     * Safely reads a line from standard input
     *
     * @return the raw line, or null at end of input or on a read error
     */
    private String scanCL() {
        try {
            if (scanner.hasNextLine()) {
                return scanner.nextLine();
            }
        } catch (Exception e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
        return null;
    }

    /*
     * Entry point of the AppController class.
     * Akin to Main.java's main() function.
     *
     */
    public void run() {
        Mode mode = Mode.COMMAND;

        // execution loop
        while (true) {
            System.out.print(promptFor(mode));
            String line = scanCL();

            // global exit
            if (line == null || line.trim().equals(ESC_SEQ)) {
                System.out.println(Messages.exiting());
                break;
            }

            Mode previous = mode;
            mode = switch (mode) {
                case COMMAND         -> handleCommand(line, promptScanner, dispatcher, draft);
                case WRITING         -> handleWriting(line, draft);
                case REVIEW          -> handleReview(line, draft);
                case CONFIRM_DISCARD -> handleConfirmDiscard(line, draft);
            };

            if (mode != previous) {
                breadCrumb.syncTo(mode);
                PrintBreadCrumb.showIfInFlow(breadCrumb);
                showEntry(mode, draft);
            }
        }
    }

    private Mode handleCommand(String line, PromptScanner promptScanner, Dispatcher dispatcher, Draft draft) {
        String trimmed = line.trim();

        if (trimmed.equals(":b")) return Mode.COMMAND;
        if (trimmed.equals(":e") || trimmed.equals(":f")) {
            System.out.println(Messages.controlOutsideFlow(trimmed));
            return Mode.COMMAND;
        }

        Optional<ParsedInput> parsed = promptScanner.parse(line);
        if (parsed.isEmpty()) return Mode.COMMAND;                      // blank line

        ParsedInput input = parsed.get();

        if (input.flag().equals(START_SEQ)) {
            System.out.println(Messages.startOnlyWithInit());
            return Mode.COMMAND;
        }

        // drop a trailing ':s' from the arguments
        List<String> args = input.args();
        boolean startsWriting = !args.isEmpty() && args.get(args.size() - 1).equals(START_SEQ);
        if (startsWriting) {
            input = new ParsedInput(input.flag(), List.copyOf(args.subList(0, args.size() - 1)));
        }

        boolean isInit = input.flag().equals(Command.INIT.getFlag());

        if (startsWriting && !isInit) {
            System.out.println(Messages.startOnlyWithInit());
            return Mode.COMMAND;
        }

        boolean ok = dispatcher.dispatch(input);

        if (ok && isInit) {
            String token = input.args().get(0);

            if (startsWriting) {
                Optional<OwnerRef> owner = OwnerRef.parse(token);
                if (owner.isEmpty()) {
                    System.out.println(Messages.needsPrefix(token));
                    return Mode.COMMAND;
                }
                draft.start(owner.get());
                return Mode.WRITING;
            }
            System.out.println(Messages.initNeedsStart(token));
        }

        return Mode.COMMAND;
    }

    private Mode handleWriting(String line, Draft draft) {
        String input = line.trim();

        if (input.equals(":e")) {
            if (!draft.hasContent()) {
                System.out.println(Messages.nothingWritten());
                return Mode.WRITING;
            }
            return Mode.REVIEW;
        }

        if (input.equals(":b")) {
            if (draft.hasContent()) return Mode.CONFIRM_DISCARD;
            draft.clear();
            return Mode.COMMAND;
        }

        draft.addLine(line);                                      // store the line as typed
        return Mode.WRITING;
    }

    private Mode handleReview(String line, Draft draft) {
        String input = line.trim();

        if (input.equals(":f")) {
            LocalDateTime stamp = TimeUtils.now();  // taken once, at :f
            String date  = TimeUtils.date(stamp);
            String time  = TimeUtils.time(stamp);

            try {
                logDAO.insertLog(draft.getOwner(), draft.text(), date, time);
            } catch (SQLException e) {
                System.out.println(Messages.saveFailed(e.getMessage()));
                return Mode.REVIEW;
            }
            System.out.println(Messages.saved(draft.getOwner().display(), date, time));             // anything else: show the valid inputs
            draft.clear();
            return Mode.COMMAND;
        }

        if (input.equals(":b")) return Mode.WRITING;

        System.out.println(Messages.reviewHint());
        return Mode.REVIEW;
    }

    private Mode handleConfirmDiscard(String line, Draft draft) {
        String answer = line.trim().toLowerCase(Locale.ROOT);

        if (answer.equals("y") || answer.equals("yes")) {
            draft.clear();
            return Mode.COMMAND;
        }
        if (answer.isEmpty() || answer.equals("n") || answer.equals("no")) {
            return Mode.WRITING;
        }
        System.out.println(Messages.discardHint());
        return Mode.CONFIRM_DISCARD;
    }

    private static String promptFor(Mode mode) {
        return switch (mode) {
            case COMMAND, REVIEW         -> InputIndicator.MAIN_INP_INDICATOR;
            case WRITING                 -> InputIndicator.CONT_INP_INDICATOR;
            case CONFIRM_DISCARD         -> InputIndicator.CFRM_INP_INDICATOR;
        };
    }

    private void showEntry(Mode mode, Draft draft) {
        if (mode == Mode.REVIEW) {
            System.out.println(PrintLog.formatDraft(draft.getOwner().display(), draft.text()));
            System.out.println(Messages.reviewHint());
        }
    }
}
