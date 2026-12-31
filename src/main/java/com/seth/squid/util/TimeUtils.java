// [FILENAME]: TimeUtils.java
package com.seth.squid.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TimeUtils {
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");


    TimeUtils() {}

    public static LocalDateTime now()          { return LocalDateTime.now(); }
    public static String date(LocalDateTime t) { return t.format(DATE); }
    public static String time(LocalDateTime t) { return t.format(TIME); }
}
