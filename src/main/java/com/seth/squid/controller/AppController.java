// [FILENAME]: AppController.java
package com.seth.squid.controller;

import java.util.Scanner;

import com.seth.squid.model.BreadCrumb;
import com.seth.squid.model.Mode;
import com.seth.squid.view.Messages;
import com.seth.squid.view.InputIndicator;

public class AppController {
    private static final String ESC_SEQ = ":q";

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

            mode = switch (mode) {
                case COMMAND -> handleCommand(line, promptScanner, dispatcher);
                case WRITING -> handleWriting(line);
                case REVIEW  -> handleReview(line);
            };
        }
    }

    private static Mode handleCommand(String line, PromptScanner scanner, Dispatcher dispatcher) {
        if (line.trim().startsWith("--init")) return Mode.WRITING;  // TEMP stub; replaced by the `:s` box
        scanner.parse(line).ifPresent(dispatcher::dispatch);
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
