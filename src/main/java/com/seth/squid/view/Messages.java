// [FILENAME]: Messages.java

package com.seth.squid.view;

public final class Messages {

    private static final String VERSION = "alpha";

    private Messages() {
    } // empty constructor

    public static String version() {
        return "Squid version: " + VERSION;
    }

    public static String unknownCommand(String flag) {
        return "Unknown command: " + flag;
    }

    public static String wrongArgCount(String flag, int minArgs, int maxArgs, int got) {
        return "'" + flag + "' expects " + describeArity(minArgs, maxArgs) + ", got " + got + ".";
    }

    public static String todoRun(String flag) {
        return "TODO: run " + flag;
    }

    public static String exiting() {
        return "Exiting Squid.";
    }

    private static String describeArity(int minArgs, int maxArgs) {
        if (minArgs == maxArgs)
            return countOf(minArgs);
        // else
        return minArgs + " to " + maxArgs + " arguments";
    }

    private static String countOf(int n) {
        if (n == 0)
            return "no arguments";
        // else
        return n == 1 ? "1 argument"
                : n + " arguments";
    }
}
