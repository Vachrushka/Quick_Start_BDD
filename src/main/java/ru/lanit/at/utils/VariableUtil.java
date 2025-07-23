package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Утилитный класс для работы с переменными и строками.
 */
public class VariableUtil {

    /**
     * Замена контекстных переменных на их значения в заданной строке.
     *
     * @param preBody исходная строка, содержащая переменные в формате ${variable}.
     * @param vars    карта с ключами-названиями переменных и их значениями.
     * @return строка после замены всех найденных переменных на соответствующие им значения из карты vars.
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${"; // шаблон начала переменной
        final String patternEndVar = "}";   // шаблон окончания переменной

        while (true) {
            int fi = replacedText.indexOf(patternStartVar);
            if (fi == -1) {
                break;
            }
            int li = replacedText.indexOf(patternEndVar, fi);
            String var = replacedText.substring(fi + patternStartVar.length(), li); // извлекаем имя переменной
            if (vars.containsKey(var)) {
                replacedText.replace(fi, li + 1, vars.get(var).toString()); // заменяем переменную на её значение
            } else {
                break;
            }
        }
        return replacedText.toString();
    }

    /**
     * Убирает лишние символы из строки, обычно для корректировки JSON.
     *
     * @param in входная строка или объект, который будет преобразован в строку.
     * @return отредактированную строку без лишних символов.
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null";
        }
        String op = in.toString();
        String replace;
        String replace2;
        // Проверка, начинается ли строка на "[" и заканчивается на "]" с одним элементом внутри
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) {
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", "");
            // Если элемент в кавычках, удаляем их
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) {
                replace2 = StringUtils.replace(replace, "\"", "");
                try {
                    // Проверяем, является ли строка числом и преобразуем её, если это возможно
                    if (replace2.matches("^[0-9]+$")) {
                        new BigDecimal(replace2);
                    }
                    return replace2;
                } catch (NumberFormatException n) {
                    return replace; // возвращаем исходную строку без кавычек, если она не число
                }
            } else {
                return replace; // возвращаем строку без скобок
            }
        }
        // Удаляем внешние квадратные скобки из строки
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) {
            op = op.replaceFirst("\\[", ""); // удаляем первую открывающую скобку
            int lastIndex = op.lastIndexOf("]");
            return op.substring(0, lastIndex); // возвращаем строку без последней закрывающей скобки
        }
        return op; // если ни одно из условий не выполнено, возвращаем исходную строку
    }
}