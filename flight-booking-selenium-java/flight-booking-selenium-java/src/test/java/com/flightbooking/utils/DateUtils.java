package com.flightbooking.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class DateUtils {

    private static final DateTimeFormatter HTML_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private DateUtils() {
    }

    public static String futureDate(int daysFromToday) {
        return LocalDate.now().plusDays(daysFromToday).format(HTML_DATE_FORMAT);
    }
}
