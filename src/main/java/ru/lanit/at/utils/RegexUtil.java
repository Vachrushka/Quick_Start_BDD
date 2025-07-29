package ru.lanit.at.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexUtil {

    /**
     * Получение значения из текста по регулярному выражению.
     *
     * @param sentence    текст, из которого нужно извлечь значение
     * @param regex       регулярное выражение, используемое для поиска
     * @param groupNumber номер группы в регулярном выражении, значение которой нужно вернуть
     * @return значение из текста по регулярному выражению; если не нашел, то null
     */
    public static String getMatchValueByGroupNumber(String sentence, String regex, int groupNumber) {
        if (sentence != null && regex != null) {
            sentence = sentence.trim(); // Удаление пробелов в начале и конце строки
            Pattern pattern = Pattern.compile(regex); // Компиляция регулярного выражения
            Matcher matcher = pattern.matcher(sentence); // Создание объекта Matcher для поиска
            if (matcher.find()) { // Проверка, найдено ли совпадение
                return matcher.group(groupNumber); // Возврат значения группы
            }
        }
        return null; // Возврат null, если совпадение не найдено
    }

    /**
     * Проверка наличия совпадения в тексте по регулярному выражению.
     *
     * @param sentence текст, в котором нужно проверить наличие совпадения
     * @param regex    регулярное выражение, используемое для поиска
     * @return true - если есть совпадение; false - если совпадений нет; null - если входные параметры равны null
     */
    public static Boolean getMatch(String sentence, String regex) {
        if (sentence != null && regex != null) {
            Pattern pattern = Pattern.compile(regex); // Компиляция регулярного выражения
            Matcher matcher = pattern.matcher(sentence); // Создание объекта Matcher для поиска
            return matcher.find(); // Возврат результата поиска
        }
        return null; // Возврат null, если входные параметры равны null
    }

}