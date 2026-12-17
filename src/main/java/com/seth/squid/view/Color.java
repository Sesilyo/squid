// [FILENAME]: Color.java

package com.seth.squid.view;

public final class Color {
    private Color() {}

    // primary colors
    public static final String RESET   = "\u001B[0m";
    public static final String RED     = "\u001B[31m";
    public static final String BLUE    = "\u001B[34m";
    public static final String YELLOW  = "\u001B[33m";

    // secondary colors
    public static final String GREEN   = "\u001B[32m";
    public static final String PURPLE  = "\u001B[35m";
    public static final String ORANGE  = "\u001B[38;5;208m";
    public static final String WHITE   = "\u001B[97m";
    public static final String PINK    = "\u001B[38;5;205m";

}

// note to self (how to use):
// `System.out.println(Color.PINK + "30>" + Color.RESET);`
