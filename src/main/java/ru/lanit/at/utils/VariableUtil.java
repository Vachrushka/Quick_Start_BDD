package ru.lanit.at.utils;


import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

public class VariableUtil {

    /**
     * Замена контекстных переменных на значения
     * 
     * @param preBody Текст с переменными в формате ${...}
     * @param vars Контекстные переменные (Map<String, Object>)
     * @return Текст с заменёнными значениями
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        // Используем StringBuilder для эффективной работы со строками
        final int initialCapacity = 16; // Оптимальный размер буфера (JDK内马部โปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแโปรแ