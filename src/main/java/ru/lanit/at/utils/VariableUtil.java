package ru.lanit.at.utils;


import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Utility class for variable replacement and extraction.
 * Provides methods to replace context variables in strings
 * and to clean up JSON-like bracketed values.
 *
 * @author YourName
 * @version 1.0
 * @since 1.0
 */
public class VariableUtil {

    /**
     * Replaces context variables in the given text with their corresponding values from the provided map.
     *
     * @param preBody the original text containing placeholders in the form {@code ${var}}
     * @param vars    a map of variable names to their replacement objects
     * @return the text after all possible substitutions have been performed
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        // Use StringBuilder for efficient in-place modifications
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${";
        final String patternEndVar = "}";

        while (true) {
            // Find the start of the next variable placeholder
            int fi = replacedText.indexOf(patternStartVar);
            if (fi == -1) {
                // No more placeholders found; exit loop
                break;
            }
            // Find the corresponding end delimiter
            int li = replacedText.indexOf(patternEndVar, fi);
            // Extract variable name between delimiters
            String var = replacedText.substring(fi + patternStartVar.length(), li);
            if (vars.containsKey(var)) {
                // Replace placeholder with the variable's string value
                replacedText.replace(fi, li + 1, vars.get(var).toString());
            } else {
                // Variable not found in map; stop processing to avoid infinite loop
                break;
            }
        }
        return replacedText.toString();
    }

    /**
     * Removes enclosing brackets and optional surrounding quotes from a string representation of a value,
     * usually extracted from JSON structures. Handles single values, numeric strings, and nested brackets.
     *
     * @param in the input object whose string representation is to be cleaned
     * @return a cleaned string without outer brackets or quotes, or {@code "null"} if the input is {@code null}
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null";
        }
        String op = in.toString();
        String replace;
        String replace2;
        // Handle single-element arrays without commas, e.g., ["value"]
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) {
            // Remove outer brackets
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", "");
            // If the remaining string is quoted, remove quotes
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) {
                replace2 = StringUtils.replace(replace, "\"", "");
                try {
                    // Attempt to interpret as a numeric value
                    if (replace2.matches("^[0-9]+$")) {
                        new BigDecimal(replace2);
                    }
                    return replace2;
                } catch (NumberFormatException n) {
                    // Not a valid number; return unquoted string
                    return replace;
                }
            } else {
                return replace;
            }
        }
        // Handle nested or simple bracketed expressions
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) {
            // Remove the first opening bracket
            op = op.replaceFirst("\\[", "");
            int lastIndex = op.lastIndexOf("]");
            // Return substring up to the last closing bracket
            return op.substring(0, lastIndex);
        }
        // Return the original string if no processing was required
        return op;
    }
}