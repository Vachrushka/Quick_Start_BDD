package ru.lanit.at.utils;

import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;

/**
 * Утилитный класс для сравнения значений.
 * Предоставляет методы для сравнения строковых и числовых значений по заданному оператору.
 * 
 * @author Sorokin Boris
 * @version 1.0
 * @since 21.01.2022
 */
public class CompareUtil {
    
    /**
     * Сравнивает два значения (строковых или числовых) по заданному оператору.
     *
     * @param firstValue Первое значение для сравнения.
     * @param secondValue Второе значение для сравнения.
     * @param operator Оператор сравнения (например, "равно", "не равно", "больше" и т.д.).
     * @return true, если значения удовлетворяют условию сравнения, иначе false.
     */
    public static boolean compare(String firstValue, String secondValue, String operator) {
        if (isNumeric(firstValue) && isNumeric(secondValue)) {
            return compareNumbers(firstValue, secondValue, operator);
        } else {
            return compareStrings(firstValue, secondValue, operator);
        }
    }

    /**
     * Сравнивает два строковых значения по заданному оператору.
     *
     * @param firstValue Первое строковое значение для сравнения.
     * @param secondValue Второе строковое значение для сравнения.
     * @param operator Оператор сравнения (например, "равно", "не равно", "содержит" и т.д.).
     * @return true, если строковые значения удовлетворяют условию сравнения, иначе false.
     * @throws IllegalArgumentException Если оператор не распознан.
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
     * Сравнивает два числовых значения по заданному оператору.
     *
     * @param firstValue Первое числовое значение для сравнения.
     * @param secondValue Второе числовое значение для сравнения.
     * @param operator Оператор сравнения (например, "равно", "не равно", "больше", "меньше" и т.д.).
     * @return true, если числовые значения удовлетворяют условию сравнения, иначе false.
     * @throws IllegalArgumentException Если оператор не распознан.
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
     * Проверяет, является ли строка числом.
     *
     * @param strNum Строка для проверки.
     * @return true, если строка является числом, иначе false.
     */
    private static boolean isNumeric(String strNum) {
        return NumberUtils.isParsable(strNum);
    }
}