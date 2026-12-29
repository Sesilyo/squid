// [FILENAME]: PrintLog.java
package com.seth.squid.view;

public final class PrintLog {
    private PrintLog() {}

    public static String formatDraft(String owner, String text) {
        return owner + "\n"
                + "(date and time are set on :f)\n"
                + "\n"
                + text + "\n"
                + "\n"
                + "END OF LOG";
    }
}
