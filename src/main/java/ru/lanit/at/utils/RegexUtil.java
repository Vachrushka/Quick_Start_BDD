package ru.lanit.at.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexUtil {

    /**
     * Получение значения из текста по регулярному выражению.
     *
     * Этот метод ищет совпадение в заданном тексте по указанному регулярному выражению
     * и возвращает значение, соответствующее указанной группе.
     *
     * @param sentence    текст, в котором будет производиться поиск
     * @param regex       регулярное выражение для поиска
     * @param groupNumber номер группы, значение которой нужно вернуть
     * @return значение из текста по регулярному выражению; если совпадение не найдено, то возвращает null
     */
    public static String getMatchValueByGroupNumber(String sentence, String regex, int groupNumber) {
        if (sentence != null && regex != null) {
            sentence = sentence.trim(); // Удаляем лишние пробелы в начале и конце строки
            Pattern pattern = Pattern.compile(regex); // Компилируем регулярное выражение
            Matcher matcher = pattern.matcher(sentence); // Создаем объект Matcher для поиска
            if (matcher.find()) { // Проверяем, найдено ли совпадение
                return matcher.group(groupNumber); // Возвращаем значение группы
            }
        }
        return null; // Если совпадение не найдено, возвращаем null
    }

    /**
     * Проверка наличия совпадения в тексте по регулярному выражению.
     *
     * Этот метод определяет, есть ли совпадение в заданном тексте по указанному регулярному выражению.
     *
     * @param sentence текст, в котором будет производиться поиск
     * @param regex    регулярное выражение для поиска
     * @return true, если есть совпадение; false, если совпадение не найдено; null, если входные параметры равны null
     */
    public static Boolean getMatch(String sentence, String regex) {
        if (sentence != null && regex != null) {
            Pattern pattern = Pattern.compile(regex); // Компилируем регулярное выражение
            Matcher matcher = pattern.matcher(sentence); // Создаем объект Matcher для поиска
            return matcher.find(); // Возвращаем результат поиска
        }
        return null; // Если входные параметры равны null, возвращаем null
    }

}