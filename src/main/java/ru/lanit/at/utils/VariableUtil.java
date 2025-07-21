package ru.lanit.at.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Map;

public class VariableUtil {

    /**
     * Заменяет контекстные переменные в строке на их значения.
     *
     * @param preBody текст, содержащий контекстные переменные
     * @param vars    карта, содержащая контекстные переменные и их значения
     * @return строка с замененными значениями переменных
     */
    public static String replaceVars(String preBody, Map<String, Object> vars) {
        StringBuilder replacedText = new StringBuilder(preBody);

        final String patternStartVar = "${"; // Начало шаблона переменной
        final String patternEndVar = "}"; // Конец шаблона переменной

        // Цикл для поиска и замены всех переменных в тексте
        while (true) {
            int fi = replacedText.indexOf(patternStartVar); // Индекс начала переменной
            if (fi == -1) {
                break; // Выход из цикла, если переменные больше не найдены
            }
            int li = replacedText.indexOf(patternEndVar, fi); // Индекс конца переменной
            String var = replacedText.substring(fi + patternStartVar.length(), li); // Извлечение имени переменной
            if (vars.containsKey(var)) { // Проверка, есть ли значение для переменной
                replacedText.replace(fi, li + 1, vars.get(var).toString()); // Замена переменной на ее значение
            } else {
                break; // Выход из цикла, если значение переменной не найдено
            }
        }
        return replacedText.toString(); // Возвращение итогового текста с замененными переменными
    }

    /**
     * Убирает лишние символы из строки (обычно для JSON).
     *
     * @param in входной объект, который будет преобразован в строку
     * @return очищенная строка
     */
    public static String extractBrackets(Object in) {
        if (in == null) {
            return "null"; // Возвращает строку "null", если входной объект равен null
        }
        String op = in.toString(); // Преобразование входного объекта в строку
        String replace;
        String replace2;

        // Проверка на наличие строки в формате [value]
        if (op.startsWith("[") && op.endsWith("]") && !op.contains(",")) {
            replace = StringUtils.replace(StringUtils.replace(op, "[", ""), "]", ""); // Удаление квадратных скобок
            if (StringUtils.startsWith(replace, "\"") && StringUtils.endsWith(replace, "\"")) {
                replace2 = StringUtils.replace(replace, "\"", ""); // Удаление кавычек
                try {
                    if (replace2.matches("^[0-9]+$")) { // Проверка, является ли строка числом
                        new BigDecimal(replace2); // Преобразование строки в BigDecimal
                    }
                    return replace2; // Возвращение очищенной строки
                } catch (NumberFormatException n) {
                    return replace; // Возвращение строки без изменений в случае ошибки
                }
            } else {
                return replace; // Возвращение строки без кавычек
            }
        }

        // Проверка на наличие строки в формате [[value]] или [value]
        if (op.startsWith("[[") && op.endsWith("]]") || op.startsWith("[") && op.endsWith("]")) {
            op = op.replaceFirst("\\[", ""); // Удаление первой открывающей скобки
            int lastIndex = op.lastIndexOf("]"); // Поиск последней закрывающей скобки
            return op.substring(0, lastIndex); // Возвращение строки до последней закрывающей скобки
        }
        return op; // Возвращение исходной строки, если ни одно из условий не выполнено
    }
}