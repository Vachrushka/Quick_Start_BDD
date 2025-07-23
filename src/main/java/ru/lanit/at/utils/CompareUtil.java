package ru.lanit.at.utils;

import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;

/**
 * Created by Sorokin Boris on 21.01.2022.
 */
public class CompareUtil {
    /**
     * Сравнивает два значения в зависимости от типа данных и оператора.
     *
     * @param firstValue  первое значение для сравнения
     * @param secondValue второе значение для сравнения
     * @param operator    оператор сравнения (например, "равно", "==", "больше", ">")
     * @return результат сравнения в виде булева значения
     */
    public static boolean compare(String firstValue, String secondValue, String operator) {
        if (isNumeric(firstValue) && isNumeric(secondValue)) {
            return compareNumbers(firstValue, secondValue, operator);
        } else {
            return compareStrings(firstValue, secondValue, operator);
        }
    }

    /**
     * Сравнивает два строковых значения с использованием заданного оператора.
     *
     * @param firstValue  первое строковое значение для сравнения
     * @param secondValue второе строковое значение для сравнения
     * @param operator    оператор сравнения (например, "равно", "==", "содержит")
     * @return результат сравнения в виде булева значения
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
     * Сравнивает два числовых значения с использованием заданного оператора.
     *
     * @param firstValue  первое строковое представление числа для сравнения
     * @param secondValue второе строковое представление числа для сравнения
     * @param operator    оператор сравнения (например, "равно", "==", "больше", ">")
     * @return результат сравнения в виде булева значения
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
     * Проверяет, можно ли преобразовать строковое значение в число.
     *
     * @param strNum проверяемое строковое значение
     * @return true, если значение можно преобразовать в число; false - иначе
     */
    private static boolean isNumeric(String strNum) {
        return NumberUtils.isParsable(strNum);
    }
}