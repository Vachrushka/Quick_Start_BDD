package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Утилитный класс для работы с переменными и строками.
 */
public class VariableUtil {

    /**
     * Замена контекстных переменных на значения в заданном тексте.
     *
     * @param preBody текст, содержащий контекстные переменные
     * @param vars    карта с контекстными переменными и их значениями
     * @return текст после замены всех контекстных переменных на соответствующие значения
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${"; // Обозначение начала контекстной переменной
        final String patternEndVar = "}";   // Обозначение конца контекстной переменной

        while (true) {
            int fi = replacedText.indexOf(patternStartVar);
            if (fi == -1) {
                break;
            }
            int li = replacedText.indexOf(patternEndVar, fi);
            String var = replacedText.substring(fi + patternStartVar.length(), li); // Извлечение имени переменной
            if (vars.containsKey(var)) {
                replacedText.replace(fi, li + 1, vars.get(var).toString()); // Замена переменной на её значение
            } else {
                break;
            }
        }
        return replacedText.toString();
    }

    /**
     * Убирает лишние символы из строки (обычно для JSON).
     *
     * @param in объект, который будет преобразован в строку и обработан
     * @return очищенная строка без лишних символов
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null";
        }
        String op = in.toString();
        String replace;
        String replace2;
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) { // Проверка, является ли строка одиночным элементом массива
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", "");
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) {
                replace2 = StringUtils.replace(replace, "\"", ""); // Удаление кавычек из строки
                try {
                    if (replace2.matches("^[0-9]+$")) { // Проверка, является ли строка числом
                        new BigDecimal(replace2);
                    }
                    return replace2;
                } catch (NumberFormatException n) {
                    return replace;
                }
            } else {
                return replace;
            }
        }
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) { // Проверка, является ли строка массивом
            op = op.replaceFirst("\\[", "");
            int lastIndex = op.lastIndexOf("]");
            return op.substring(0, lastIndex); // Удаление внешних квадратных скобок
        }
        return op;
    }
}