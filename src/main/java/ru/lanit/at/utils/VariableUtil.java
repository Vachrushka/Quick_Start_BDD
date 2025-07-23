package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Класс для работы с переменными и текстовыми данными.
 */
public class VariableUtil {

    /**
     * Заменяет контекстные переменные на их значения в заданном тексте.
     *
     * @param preBody Текст, содержащий контекстные переменные в формате ${varName}.
     * @param vars    Карта с ключами-переменными и соответствующими им значениями.
     * @return Обработанный текст с заменёнными значениями переменных.
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${";
        final String patternEndVar = "}";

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
     * Удаляет лишние символы из текста, обычно для обработки JSON строк.
     *
     * @param in Объект, который будет преобразован в строку и обработан.
     * @return Очищенная строка без лишних символов.
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null";
        }
        String op = in.toString();
        String replace;
        String replace2;
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) {
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", "");
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) {
                replace2 = StringUtils.replace(replace, "\"", "");
                try {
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
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) {
            op = op.replaceFirst("\\[", "");
            int lastIndex = op.lastIndexOf("]");
            return op.substring(0, lastIndex);
        }
        return op;
    }
}