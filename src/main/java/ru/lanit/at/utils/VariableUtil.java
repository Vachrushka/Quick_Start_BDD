package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Утилитный класс для работы с переменными и текстом.
 */
public class VariableUtil {

    /**
     * Замена контекстных переменных на значения в заданном тексте.
     *
     * @param preBody Исходный текст, содержащий контекстные переменные в формате ${variable}.
     * @param vars    Карта с контекстными переменными, где ключ - имя переменной, значение - значение переменной.
     * @return Текст после замены всех найденных контекстных переменных на их значения.
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${"; // Шаблон начала контекстной переменной
        final String patternEndVar = "}";   // Шаблон конца контекстной переменной

        while (true) {
            int fi = replacedText.indexOf(patternStartVar);
            if (fi == -1) {
                break;
            }
            int li = replacedText.indexOf(patternEndVar, fi);
            String var = replacedText.substring(fi + patternStartVar.length(), li);
            if (vars.containsKey(var)) {
                replacedText.replace(fi, li + 1, vars.get(var).toString());
            } else {
                break;
            }
        }
        return replacedText.toString();
    }

    /**
     * Удаление лишних символов из строки, обычно для преобразования JSON-подобных строк.
     *
     * @param in Входные данные, которые могут быть преобразованы в строку.
     * @return Обработанная строка без лишних символов.
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null";
        }
        String op = in.toString();
        String replace;
        String replace2;
        // Проверка, начинается ли строка с "[", заканчивается на "]" и не содержит ","
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) {
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", "");
            // Удаление кавычек в начале и конце строки, если они есть
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) {
                replace2 = StringUtils.replace(replace, "\"", "");
                try {
                    // Проверка, является ли строка числом
                    if (replace2.matches("^[0-9]+$")) {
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
        // Проверка, начинается ли строка с "[[" и заканчивается на "]]" или с "[" и заканчивается на "]"
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) {
            op = op.replaceFirst("\\[", "");
            int lastIndex = op.lastIndexOf("]");
            return op.substring(0, lastIndex);
        }
        return op;
    }
}