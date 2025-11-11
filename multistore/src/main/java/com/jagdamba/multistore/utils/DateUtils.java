package com.jagdamba.multistore.utils;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class DateUtils {
    public static String nowIso() {
        return DateTimeFormatter.ISO_INSTANT.withZone(ZoneId.systemDefault()).format(Instant.now());
    }
}
