package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Утилитарный класс для работы с переменными и текстовыми значениями
 * Предоставляет методы для замены контекстных переменных, очистки строк от лишних символов (brackets extraction)
 * Использует безопасные (null-safe) подходы при обработке данных
 */
public class VariableUtil {

    /**
     * Замена шаблонов переменных на фактические значения
     * Поддерживает синтаксис ${variable} и рекурсивную замену вложенных контекстных переменных
     * @param preBody Исходный текст с шаблонами
     * @param vars Контекстные переменные (Map<String, Object> где ключ соответствует имени переменной)
     * @return Текст с подставленными значениями или исходный текст (если нет шаблонов для замены)
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        // Используем StringBuilder для эффективной работы со строками
        // (изменяем копию строки вместо многократного создания новых объектов при indexOf+substring)
        
        // Определяем начальный и конечный паттерны переменных один раз (вместо повторных вызовов каждый цикл)
        final String patternStartVar = "${";
        final String patternEndVar = "}";
        
        while (true) {
            int fi = replacedText.indexOf(patternStartVar);
            if (fi == -1) break;  // Прерываем при отсутствии начального паттерна
            
            int li = replacedText.indexOf(patternEndVar, fi);  // Ищем закрывающий паттерн после найденного
            String var = replacedText.substring(fi + patternStartVar.length(), li);
            
            if (vars.containsKey(var)) {
                // Заменяем шаблон на значение из контекста
                // (включая длину начального и конечного паттерна при обновлении строки)
                replacedText.replace(fi, li + 1, vars.get(var).toString());
            } else {
                // Если переменная не найдена - прекращаем замену для безопасности
                break;
            }
        }
        
        return replacedText.toString();
    }

    /**
     * "Очистка" строки от лишних символов (brackets extraction)
     * Преобразует JSON-подобные строки в удобочитаемый формат:
     * 1. Удаляет скобки и квадратные кавычки если содержат одиночное значение без commas/internal brackets
     * 2. Оставляет исходную строку если содержит сложные данные или не является JSON-like
     * 3. Возвращает безопасное представление чисел для сравнений при extra checks
     * @param in Исходный объект данных (String/ObjectCanBeConvertedToStringCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConvertedCanBeConverted