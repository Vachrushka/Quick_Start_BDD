package ru.lanit.at.utils;

import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;

/**
 * Created by Sorokin Boris on 21.01.2022.
 */
public class CompareUtil {
    /**
     * Сравнивает два значения на основе заданного оператора.
     *
     * @param firstValue  первое значение для сравнения
     * @param secondValue второе значение для сравнения
     * @param operator    строковое представление оператора сравнения (например, "==", ">", "<")
     * @return результат сравнения двух значений на основе оператора
     */
    public static boolean compare(String firstValue, String secondValue, String operator) {
        if (isNumeric(firstValue) && isNumeric(secondValue)) {
            return compareNumbers(firstValue, secondValue, operator);
        } else {
            return compareStrings(firstValue, secondValue, operator);
        }
    }

    /**
     * Сравнивает два строковых значения на основе заданного оператора.
     *
     * @param firstValue  первое строковое значение для сравнения
     * @param secondValue второе строковое значение для сравнения
     * @param operator    строковое представление оператора сравнения (например, "==", "!=", "содержит", "не содержит")
     * @return результат сравнения двух строковых значений на основе оператора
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
     * Сравнивает два числовых значения на основе заданного оператора.
     *
     * @param firstValue  первое числовое значение для сравнения
     * @param secondValue второе числовое значение для сравнения
     * @param operator    строковое представление оператора сравнения (например, "==", "!=", ">", "<")
     * @return результат сравнения двух числовых значений на основе оператора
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
     * Проверяет, может ли строковое значение быть числом.
     *
     * @param strNum строковое значение для проверки
     * @return true, если строковое значение может быть преобразовано в число; false в противном случае
     */
    private static boolean isNumeric(String strNum) {
        return NumberUtils.isParsable(strNum);
    }
}