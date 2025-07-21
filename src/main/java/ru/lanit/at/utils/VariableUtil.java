package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

public class VariableUtil {

    /**
     * Заменяет контекстные переменные в строке на соответствующие им значения из карты переменных.
     *
     * @param preBody текст, содержащий контекстные переменные в формате ${variableName}
     * @param vars    карта, содержащая соответствия между именами переменных и их значениями
     * @return строка с заменёнными значениями переменных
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
            if (vars.containsKey(var)) {
                // Если переменная найдена в карте, заменяем её на значение
                replacedText.replace(fi, li + 1, vars.get(var).toString());
            } else {
                break; // Если переменная не найдена, выходим из цикла
            }
        }
        return replacedText.toString(); // Возвращаем строку с заменёнными переменными
    }

    /**
     * Убирает лишние символы из строки, обычно используется для обработки JSON.
     *
     * @param in входной объект, который будет преобразован в строку
     * @return очищенная строка без лишних символов
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null"; // Если входной объект равен null, возвращаем строку "null"
        }
        String op = in.toString(); // Преобразуем объект в строку
        String replace;
        String replace2;

        // Проверяем, является ли строка массивом с одним элементом
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) {
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", ""); // Убираем скобки
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) {
                replace2 = StringUtils.replace(replace, "\"", ""); // Убираем кавычки
                try {
                    // Проверяем, является ли строка числом
                    if (replace2.matches("^[0-9]+$")) {
                        new BigDecimal(replace2); // Пробуем создать BigDecimal из строки
                    }
                    return replace2; // Возвращаем очищенное значение
                } catch (NumberFormatException n) {
                    return replace; // Если не удалось преобразовать в число, возвращаем исходное значение
                }
            } else {
                return replace; // Если строка не в кавычках, возвращаем очищенное значение
            }
        }

        // Проверяем, является ли строка вложенным массивом или массивом
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) {
            op = op.replaceFirst("\\[", ""); // Убираем первую открывающую скобку
            int lastIndex = op.lastIndexOf("]"); // Находим индекс последней закрывающей скобки
            return op.substring(0, lastIndex); // Возвращаем строку до последней закрывающей скобки
        }
        return op; // Если ни одно из условий не выполнено, возвращаем исходную строку
    }
}