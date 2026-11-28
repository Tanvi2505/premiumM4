package Annotations;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

public class JavaUtility {

    /**
     * Formats current date and time according to the given pattern.
     */
    public static String todayDate(String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDateTime.now().format(formatter);
    }

    /**
     * Adds specified number of days to current date and formats it.
     */
    public static String plusDate(String pattern, int days) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDateTime.now().plusDays(days).format(formatter);
    }

    /**
     * Generates a dynamic email address with a random number up to 'bound'.
     */
    public static String dynamicEmail(long bound, String name) {
        if (bound <= 0) {
            bound = 100000L; // default safe fallback
        }
        // ThreadLocalRandom is thread-safe and performs better than new Random()
        long num = ThreadLocalRandom.current().nextLong(bound);
        return name + num + "@gmail.com";
    }

    /**
     * Appends a safe, sanitized timestamp string to a given prefix.
     */
    public static String dynamicDateAndTime(String name) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        return name + "_" + LocalDateTime.now().format(formatter);
    }
}