package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Утилитарный класс для обработки переменных и очистки текста, например, из JSON-строк.
 * Содержит методы для замены контекстных переменных в тексте и удаления лишних скобок.
 *
 * @author Ланит, группа автоматизации тестирования
 * @version 1.0
 * @since 2024-04-05
 */
public class VariableUtil {

    /**
     * Заменяет контекстные переменные в заданном тексте на их значения из контекста.
     * Использует шаблон ${имя} для обозначения переменной. При нахождении переменной,
     * если она существует в контексте, заменяется на её строковое представление.
     * Если переменная отсутствует, процесс останавливается и возвращается исходный текст.
     * Поддерживает последовательную замену переменных до конца или нахождения несуществующей переменной.
     *
     * @param preBody текст, в котором нужно заменить переменные
     * @param vars    контекстные переменные в виде карты (ключ — имя переменной, значение — её значение)
     * @return текст с заменёнными переменными, или исходный текст, если переменная не найдена
     * @throws IllegalArgumentException если входной параметр preBody или vars является null
     * @see #extractBrackets(Object)
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        if (preBody == null || vars == null) {
            throw new IllegalArgumentException("Параметры preBody и vars не могут быть null");
        }
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${";
        final String patternEndVar = "}";

        while (true) {
            int fi = replacedText.indexOf(patternStartVar);
            if (fi == -1) {
                break;
            }
            int li = replacedText.indexOf(patternEndVar, fi);
            if (li == -1) {
                break;
            }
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
     * Удаляет лишние скобки из строки, особенно полезно при обработке JSON-данных.
     * Осуществляет очистку строк, начинающихся и заканчивающихся квадратными скобками,
     * удаляя лишние вложенные скобки и возвращая чистое значение (число или строку).
     * При обнаружении строки вида "[\"123\"]" проверяет, является ли оно числом.
     * Если строка содержит только цифры — возвращает число, иначе — возвращает очищенную строку.
     *
     * @param in объект, который нужно преобразовать в строку для обработки
     * @return очищенный текст, либо исходный текст, если не проходит условия обработки
     * @throws NullPointerException если вводной объект null, но метод обрабатывает null как "null"
     * @see #replaceVars(String, Map)
     * @since 2024-04-05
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