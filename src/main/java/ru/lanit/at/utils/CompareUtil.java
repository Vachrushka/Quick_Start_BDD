package ru.lanit.at.utils;

import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;

/**
 * Утильный класс для сравнения двух значений строкового типа по заданному оператору.
 * Поддерживает сравнение числовых и строковых значений с использованием операторов:
 * "равно", "==", "не равно", "!=" , "содержит", "не содержит", "больше", ">", "меньше", "<".
 * Реализует проверку на числовую интерпретируемость строки с помощью Apache Commons Lang.
 *
 * @author Sorokin Boris
 * @version 1.0
 * @since 1.0
 */
public class CompareUtil {

    /**
     * Сравнивает два значения (в виде строк) по заданному оператору.
     * Если оба значения являются числами — выполняется сравнение чисел.
     * Если хотя бы одно значение — строка — выполняется сравнение строк.
     *
     * @param firstValue первое значение для сравнения
     * @param secondValue второе значение для сравнения
     * @param operator оператор сравнения: "равно", "==", "не равно", "!=" , "содержит", "не содержит", "больше", ">", "меньше", "<"
     * @return true, если условие выполнено, false — иначе
     * @throws IllegalArgumentException если оператор не поддерживается
     * @see #compareStrings(String, String, String)
     * @see #compareNumbers(String, String, String)
     */
    public static boolean compare(String firstValue, String secondValue, String operator) {
        if (isNumeric(firstValue) && isNumeric(secondValue)) {
            return compareNumbers(firstValue, secondValue, operator);
        } else {
            return compareStrings(firstValue, secondValue, operator);
        }
    }

    /**
     * Сравнивает две строки по заданному оператору.
     * Операторы: "равно", "==", "не равно", "!=" , "содержит", "не содержит".
     * Всё преобразуется в нижний регистр для обеспечения согласованности.
     *
     * @param firstValue первая строка для сравнения
     * @param secondValue вторая строка для сравнения
     * @param operator оператор сравнения (например, "равно", "==", "не равно", "!=")
     * @return true, если условие выполнено, false — иначе
     * @throws IllegalArgumentException если оператор не поддерживается
     * @see #compareNumbers(String, String, String)
     * @since 1.0
     */
    private static boolean compareStrings(String firstValue, String secondValue, String operator) {
        String lowerOperator = operator.toLowerCase();
        switch (lowerOperator) {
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
     * Сравнивает два числовых значения (в виде строк) по заданному оператору.
     * Преобразует строки в объекты BigDecimal для точного сравнения.
     * Поддерживает операторы: "равно", "==", "не равно", "!=" , "больше", ">", "меньше", "<".
     *
     * @param firstValue первое числовое значение
     * @param secondValue второе числовое значение
     * @param operator оператор сравнения (например, "равно", "==", "больше", ">")
     * @return true, если условие выполнено, false — иначе
     * @throws IllegalArgumentException если оператор не поддерживается
     * @see #compareStrings(String, String, String)
     * @since 1.0
     */
    private static boolean compareNumbers(String firstValue, String secondValue, String operator) {
        BigDecimal number1 = new BigDecimal(firstValue);
        BigDecimal number2 = new BigDecimal(secondValue);
        String lowerOperator = operator.toLowerCase();
        switch (lowerOperator) {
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
     * Проверяет, является ли строка числовым значением (может быть парсировано в число).
     * Использует метод из Apache Commons Lang для проверки числового формата.
     *
     * @param strNum строковое значение для проверки
     * @return true, если строка может быть интерпретирована как число, false — иначе
     * @since 1.0
     */
    private static boolean isNumeric(String strNum) {
        return NumberUtils.isParsable(strNum);
    }
}