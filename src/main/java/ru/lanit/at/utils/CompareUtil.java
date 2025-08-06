package ru.lanit.at.utils;

import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;

/**
 * Utility class for comparing two values represented as strings.
 *
 * <p>Supports comparison of numeric values using {@link BigDecimal} as well
 * as comparison of plain string values. The {@code operator} argument
 * determines the type of comparison. Supported operators are:</p>
 *
 * <ul>
 *   <li>{@code "равно"} or {@code "=="} – equality</li>
 *   <li>{@code "не равно"} or {@code "!="} – inequality</li>
 *   <li>{@code "содержит"} – {@link String#contains(CharSequence)}</li>
 *   <li>{@code "не содержит"} – negation of contains</li>
 *   <li>{@code "больше"} or {@code ">"} – numeric greater than</li>
 *   <li>{@code "меньше"} or {@code "<"} – numeric less than</li>
 * </ul>
 *
 * @author Sorokin Boris
 * @version 1.0
 * @since 2022-01-21
 */
public class CompareUtil {

    /**
     * Compares two values represented as strings.
     *
     * <p>If both values are numeric (according to {@link NumberUtils#isParsable(String)}),
     * numeric comparison is performed; otherwise string comparison is performed.</p>
     *
     * @param firstValue  the first value to compare
     * @param secondValue the second value to compare
     * @param operator    comparison operator; accepted values are described in {@link #compareStrings(String, String, String)}
     * @return {@code true} if the comparison satisfies the specified operator, {@code false} otherwise
     * @throws IllegalArgumentException if an unsupported operator is supplied
     */
    public static boolean compare(String firstValue, String secondValue, String operator) {
        if (isNumeric(firstValue) && isNumeric(secondValue)) {
            return compareNumbers(firstValue, secondValue, operator);
        } else {
            return compareStrings(firstValue, secondValue, operator);
        }
    }

    /**
     * Performs a string-based comparison according to the specified operator.
     *
     * <p>Supported operators are:</p>
     * {@code "равно"} / {@code "=="}, {@code "не равно"} / {@code "!="},
     * {@code "содержит"}, {@code "не содержит"}.
     *
     * @param firstValue  the first string
     * @param secondValue the second string
     * @param operator    comparison operator
     * @return {@code true} if the condition is satisfied
     * @throws IllegalArgumentException if {@code operator} is not one of the supported values
     */
    private static boolean compareStrings(String firstValue, String secondValue, String operator) {
        switch (operator.toLowerCase()) {
            case "равно":
            case "==":
                return firstValue.equals(secondValue);
            case "не равно":
            case "!=":
                return !firstValue.equals(secondValue);
            case "содержит":
                return firstValue.contains(secondValue);
            case "не содержит":
                return !firstValue.contains(secondValue);
            default:
                throw new IllegalArgumentException(String
                        .format("Параметр '%s' является неверным для метода '%s'.", operator, "compareStrings"));
        }
    }

    /**
     * Performs a numeric comparison of two string representations of numbers.
     *
     * <p>Supported operators are:</p>
     * {@code "равно"} / {@code "=="}, {@code "не равно"} / {@code "!="},
     * {@code "больше"} / {@code ">"}, {@code "меньше"} / {@code "<"}.
     *
     * @param firstValue  string representation of the first number
     * @param secondValue string representation of the second number
     * @param operator    comparison operator
     * @return {@code true} if the numeric comparison satisfies the operator
     * @throws IllegalArgumentException if {@code operator} is not supported
     */
    private static boolean compareNumbers(String firstValue, String secondValue, String operator) {
        BigDecimal number1 = new BigDecimal(firstValue);
        BigDecimal number2 = new BigDecimal(secondValue);
        switch (operator.toLowerCase()) {
            case "равно":
            case "==":
                return number1.equals(number2);
            case "не равно":
            case "!=":
                return !number1.equals(number2);
            case "больше":
            case ">":
                return number1.compareTo(number2) > 0;
            case "меньше":
            case "<":
                return number1.compareTo(number2) < 0;
            default:
                throw new IllegalArgumentException(String
                        .format("Параметр '%s' является неверным для метода '%s'.", operator, "compareNumbers"));
        }
    }

    /**
     * Checks whether the given string can be parsed as a number.
     *
     * @param strNum the string to check
     * @return {@code true} if {@code strNum} is parsable as a number, {@code false} otherwise
     */
    private static boolean isNumeric(String strNum) {
        return NumberUtils.isParsable(strNum);
    }
}