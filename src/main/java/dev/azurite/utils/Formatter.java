package dev.azurite.utils;

import org.apache.commons.lang.time.DurationFormatUtils;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
public class Formatter {

    private static final long SECOND = 1000L;
    private static final long MINUTE = 60 * SECOND;
    private static final long HOUR = 60 * MINUTE;
    private static final long DAY = 24 * HOUR;

    public static String formatDuration(long duration) {
        if (duration >= DAY) {
            return DurationFormatUtils.formatDuration(duration, "dd:HH:mm");

        } else if (duration >= HOUR) {
            return DurationFormatUtils.formatDuration(duration, "hh:mm");

        } else if (duration >= MINUTE) {
            return DurationFormatUtils.formatDuration(duration, "mm:ss");

        } else {
            if (duration < 0L) {
                return "0s";
            }
            return DurationFormatUtils.formatDuration(duration, "ss's'");
        }
    }
}
