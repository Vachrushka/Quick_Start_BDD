package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Утилитарный класс для работы с переменными.
 * Предоставляет методы для замены контекстных переменных на их значения
 * и для обработки строк, содержащих лишние символы.
 */
public class VariableUtil {

    /**
     * Заменяет контекстные переменные на соответствующие значения из карты переменных.
     *
     * @param preBody текст, содержащий контекстные переменные
     * @param vars    карта, содержащая контекстные переменные и их значения
     * @return текст с заменёнными переменными
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${"; // Начало шаблона переменной
        final String patternEndVar = "}"; // Конец шаблона переменной

        while (true) {
            int fi = replacedText.indexOf(patternStartVar); // Находим индекс начала переменной
            if (fi == -1) {
                break; // Если переменная не найдена, выходим из цикла
            }
            int li = replacedText.indexOf(patternEndVar, fi); // Находим индекс конца переменной
            String var = replacedText.substring(fi + patternStartVar.length(), li); // Извлекаем имя переменной
            if (vars.containsKey(var)) { // Проверяем, есть ли переменная в карте
                replacedText.replace(fi, li + 1, vars.get(var).toString()); // Заменяем переменную на её значение
            } else {
                break; // Если переменной нет в карте, выходим из цикла
            }
        }
        return replacedText.toString(); // Возвращаем текст с заменёнными переменными
    }

    /**
     * Убирает лишние символы из строки, обычно используется для обработки JSON.
     *
     * @param in входной объект, который будет преобразован в строку
     * @return очищенная строка без лишних символов
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null"; // Если входной объект null, возвращаем строку "null"
        }
        String op = in.toString(); // Преобразуем объект в строку
        String replace;
        String replace2;
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) { // Проверяем, является ли строка массивом без запятых
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", ""); // Убираем квадратные скобки
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) { // Проверяем, обрамлена ли строка кавычками
                replace2 = StringUtils.replace(replace, "\"", ""); // Убираем кавычки
                try {
                    if (replace2.matches("^[0-9]+$")) { // Проверяем, является ли строка числом
                        new BigDecimal(replace2); // Пробуем создать BigDecimal из строки
                    }
                    return replace2; // Возвращаем очищенную строку
                } catch (NumberFormatException n) {
                    return replace; // Если не удалось преобразовать в число, возвращаем строку без изменений
                }
            } else {
                return replace; // Возвращаем строку без изменений, если она не обрамлена кавычками
            }
        }
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) { // Проверяем, является ли строка вложенным массивом
            op = op.replaceFirst("\\[", ""); // Убираем первую открывающую скобку
            int lastIndex = op.lastIndexOf("]"); // Находим индекс последней закрывающей скобки
            return op.substring(0, lastIndex); // Возвращаем строку до последней закрывающей скобки
        }
        return op; // Возвращаем исходную строку, если она не соответствует условиям
    }
}