// [FILENAME]: Messages.java

package com.seth.squid.view;

import com.seth.squid.model.Command;

public final class Messages {

    private static final String VERSION = "alpha";

    private Messages() {
    } // empty constructor

    public static String version() {
        return "Squid version: " + VERSION;
    }

    public static String commands() {
        int width = 0;
        for (Command c : Command.values()) width = Math.max(width, usageOf(c).length());
        width += 2;

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-" + width + "s%s%n", "COMMAND", "PURPOSE"));
        for (Command c : Command.values()) {
            sb.append(String.format("%-" + width + "s%s%n", usageOf(c), c.getPurpose()));
        }
        return sb.toString();
    }

    private static String usageOf(Command c) {
        return (c.getFlag() + " " + c.getUsage()).trim();
    }


    public static String unknownCommand(String flag) {
        return "Unknown command: " + flag + ". Type --commands to list commands.";
    }

    public static String wrongArgCount(String flag, String usage, int minArgs, int maxArgs, int got) {
        String syntax = (flag + " " + usage).trim();
        return "'" + flag + "' expects " + describeArity(minArgs, maxArgs) + ", got " + got + ".\n"
             + "Usage: " + syntax;
    }

    public static String todoRun(String flag) {
        return "TODO: run " + flag;
    }

    public static String writingHint(String control) {
        return "Unknown control `" + control + "'. While writing: :e end, :b back, q: quit.";
    }

    public static String nothingWritten() {
        return "Nothing written yet. Type some text, then ':e'";
    }

    public static String reviewHint() {
        return "Type \":f\" to finish, \":b\" to keep writing.";
    }

    public static String discardHint() {
        return "Type y to discard the draft, or n to keep writing.";
    }

    public static String todoSave(String owner, String date, String time) {
        return "TODO: save under " + owner + " at " + date + " " + time;
    }

    public static String startOnlyWithInit() {
        return "':s' can only follow '--init', e.g. '--init coding :s'";
    }

    public static String initNeedsStart(String name) {
        return "Add ':s' to start writing: '--init " + name + " :s'";
    }

    public static String controlOutsideFlow(String control) {
        return "'" + control + "' only works inside a flow. Start one with '--init <name>' :s";
    }

    public static String saved(String owner, String date, String time) {
        return "Saved under " + owner + " at " + date + " " + time + ".";
    }

    public static String saveFailed(String reason) {
        return "Could not save the log: " + reason + "\n"
             + "Your draft is kept. Type ':f' to retry, or ':b' to keep writing.";
    }

    public static String needsPrefix(String name) {
        return "'" + name + "' needs a prefix: t_" + name + " (tag) or p_" + name + " (project).";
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
