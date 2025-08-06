package ru.lanit.at.utils;

import java.util.concurrent.ThreadLocalRandom;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;

/**
 * Utility class for generating random data based on a mask.
 * <p>
 * Supports the following mask symbols:
 * <ul>
 *   <li>{@code R} – a random Russian (Cyrillic) letter</li>
 *   <li>{@code D} – a random digit (0–9)</li>
 *   <li>{@code E} – a random English letter (a–z)</li>
 * </ul>
 * <p>
 * Any other character in the mask is added to the result unchanged.
 *
 * @author Your Name
 * @version 1.0
 * @since 1.0
 */
public class DataGenerator {

    /**
     * Generates a random string according to the supplied mask.
     *
     * @param mask the mask describing the desired pattern. Each character
     *             is either a placeholder ({@code R}, {@code D}, {@code E}) or
     *             a literal character that will be copied to the result.
     * @return a randomly generated string that satisfies the mask.
     * @throws IllegalArgumentException if {@code mask} is {@code null}.
     * @see #getRussianLetter()
     * @since 1.0
     */
    public static String generateValueByMask(String mask) {
        if (mask == null) {
            throw new IllegalArgumentException("mask cannot be null");
        }
        StringBuilder result = new StringBuilder();
        char[] chars = mask.toCharArray();
        // Iterate through each character of the mask
        for (char aChar : chars) {
            switch (String.valueOf(aChar)) {
                case "R":
                    // Append a random Russian letter
                    result.append(getRussianLetter());
                    break;
                case "D":
                    // Append a random digit (0-9)
                    result.append(randomNumeric(1));
                    break;
                case "E":
                    // Append a random English letter, lower case
                    result.append(randomAlphabetic(1).toLowerCase());
                    break;
                default:
                    // Copy literal character
                    result.append(aChar);
                    break;
            }
        }
        // Reduce capacity to actual length to save memory
        result.trimToSize();
        return result.toString();
    }

    /**
     * Generates a single random Russian Cyrillic letter.
     *
     * @return a {@link String} containing one Russian letter.
     * @see #generateValueByMask(String)
     * @since 1.0
     */
    private static String getRussianLetter() {
        // Unicode code point for Cyrillic capital letter А is 1040
        int leftLimit = 1040;
        // Range includes 33 letters (А–Я plus Ё)
        int rightLimit = leftLimit + 33;
        // Generate a random code point within the Cyrillic block
        int a = ThreadLocalRandom.current().nextInt(leftLimit, rightLimit + 1);
        char symbol = (char) a;
        return String.valueOf(symbol);
    }
}