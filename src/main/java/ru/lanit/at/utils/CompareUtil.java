package ru.lanit.at.utils;

import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;

/**
 * Утилитарный класс для сравнения значений.
 * Содержит методы для сравнения строк и чисел с использованием различных операторов.
 * 
 * Created by Sorokin Boris on 21.01.2022.
 */
public class CompareUtil {
    /**
     * Сравнивает два значения (строки или числа) с использованием указанного оператора.
     *
     * @param firstValue  Первое значение для сравнения.
     * @param secondValue Второе значение для сравнения.
     * @param operator    Оператор сравнения (например, "равно", "не равно", "больше" и т.д.).
     * @return true, если значения соответствуют условию сравнения, иначе false.
     */
    public static boolean compare(String firstValue, String secondValue, String operator) {
        // Проверяем, являются ли оба значения числовыми
        if (isNumeric(firstValue) && isNumeric(secondValue)) {
            return compareNumbers(firstValue, secondValue, operator);
        } else {
            return compareStrings(firstValue, secondValue, operator);
        }
    }

    /**
     * Сравнивает два строковых значения с использованием указанного оператора.
     *
     * @param firstValue  Первое строковое значение для сравнения.
     * @param secondValue Второе строковое значение для сравнения.
     * @param operator    Оператор сравнения (например, "равно", "не равно", "содержит" и т.д.).
     * @return true, если строки соответствуют условию сравнения, иначе false.
     * @throws IllegalArgumentException Если оператор не поддерживается.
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
                // Генерируем исключение, если оператор не поддерживается
                throw new IllegalArgumentException(String
                        .format("Параметр '%s' является неверным для метода '%s'.", operator, "compareStrings"));
        }
    }

    /**
     * Сравнивает два числовых значения с использованием указанного оператора.
     *
     * @param firstValue  Первое числовое значение для сравнения.
     * @param secondValue Второе числовое значение для сравнения.
     * @param operator    Оператор сравнения (например, "равно", "не равно", "больше", "меньше" и т.д.).
     * @return true, если числа соответствуют условию сравнения, иначе false.
     * @throws IllegalArgumentException Если оператор не поддерживается.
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
                // Генерируем исключение, если оператор не поддерживается
                throw new IllegalArgumentException(String
                        .format("Параметр '%s' является неверным для метода '%s'.", operator, "compareNumbers"));
        }
    }

    /**
     * Проверяет, является ли строка числом.
     *
     * @param strNum Строка для проверки.
     * @return true, если строка может быть преобразована в число, иначе false.
     */
    private static boolean isNumeric(String strNum) {
        return NumberUtils.isParsable(strNum);
    }
}