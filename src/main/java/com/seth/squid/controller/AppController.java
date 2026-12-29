// [FILENAME]: AppController.java
package com.seth.squid.controller;

import java.util.Scanner;
import java.util.List;
import java.util.Optional;

import com.seth.squid.model.BreadCrumb;
import com.seth.squid.model.Mode;
import com.seth.squid.model.ParsedInput;
import com.seth.squid.model.Command;
import com.seth.squid.view.Messages;
import com.seth.squid.view.InputIndicator;
import com.seth.squid.view.PrintBreadCrumb;

public class AppController {
    private static final String ESC_SEQ   = ":q";
    private static final String START_SEQ = ":s";

    // the single scanner instance for the app life-cycle
    private static final Scanner scanner = new Scanner(System.in);

    /*
     * Safely reads a line from standard input
     *
     * @return the raw line, or null at end of input or on a read error
     */
    private static String scanCL() {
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
    public static void run() {
        System.out.println("AppController running");

        // instantiate token parser component
        PromptScanner promptScanner = new PromptScanner();
        BreadCrumb    breadCrumb    = new BreadCrumb();
        Dispatcher    dispatcher    = new Dispatcher(breadCrumb);
        Mode          mode          = Mode.COMMAND;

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
                case COMMAND -> handleCommand(line, promptScanner, dispatcher);
                case WRITING -> handleWriting(line);
                case REVIEW  -> handleReview(line);
            };

            if (mode != previous) {
                breadCrumb.syncTo(mode);
                PrintBreadCrumb.showIfInFlow(breadCrumb);
            }
        }
    }

    private static Mode handleCommand(String line, PromptScanner scanner, Dispatcher dispatcher) {
        Optional<ParsedInput> parsed = scanner.parse(line);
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
            if (startsWriting) return Mode.WRITING;
            System.out.println(Messages.initNeedsStart(input.args().get(0)));
        }

        return Mode.COMMAND;
    }

    private static Mode handleWriting(String line) {
        String input = line.trim();
        if (input.equals(":e")) return Mode.REVIEW;     // TEMP: `:e` adds the draft print
        if (input.equals(":b")) return Mode.COMMAND;    // TEMP: `:b` adds the confirmation
        return Mode.WRITING;                                      // TEMP: text lines aren't stored yet
    }

    private static Mode handleReview(String line) {
        String input = line.trim();
        if (input.equals(":f")) return Mode.COMMAND;    // TEMP: `:b` adds saving
        if (input.equals(":b")) return Mode.WRITING;
        return Mode.REVIEW;                                       // TEMP: the hints box prints the hint
    }

    private static String promptFor(Mode mode) {
        return switch (mode) {
            case COMMAND, REVIEW -> InputIndicator.MAIN_INP_INDICATOR;
            case WRITING         -> InputIndicator.CONT_INP_INDICATOR;
        };
    }
}
