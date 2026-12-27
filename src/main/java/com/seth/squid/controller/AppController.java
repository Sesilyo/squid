// [FILENAME]: AppController.java
package com.seth.squid.controller;

import java.util.Scanner;

import com.seth.squid.model.BreadCrumb;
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

        // execution loop
        while (true) {
            System.out.print(InputIndicator.MAIN_INP_INDICATOR);
            String rawInput = scanCL();

            if (rawInput == null || rawInput.trim().equals(ESC_SEQ)) {
                System.out.println(Messages.exiting());
                break;
            }
            promptScanner.parse(rawInput).ifPresent(dispatcher::dispatch);
        }
    }
}
