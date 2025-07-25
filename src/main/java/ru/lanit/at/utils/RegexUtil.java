package ru.lanit.at.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexUtil {

    /**
     * Получение значения из текста по регулярному выражению.
     *
     * Данная функция ищет совпадение в переданном тексте (sentence) с использованием
     * указанного регулярного выражения (regex) и возвращает значение, соответствующее
     * указанной группе (groupNumber). Если совпадение не найдено, возвращает null.
     *
     * @param sentence    текст, в котором производится поиск
     * @param regex       регулярное выражение для поиска
     * @param groupNumber номер группы, значение которой нужно вернуть
     * @return значение из текста по регулярному выражению; если не нашел, то null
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
     * Эта функция проверяет, есть ли совпадение в переданном тексте (sentence) с использованием
     * указанного регулярного выражения (regex). Возвращает true, если совпадение найдено,
     * и false в противном случае. Если входные параметры равны null, возвращает null.
     *
     * @param sentence текст, в котором производится поиск
     * @param regex    регулярное выражение для проверки
     * @return true - есть совпадение; false - нет совпадения; null - если входные параметры равны null
     */
    public static Boolean getMatch(String sentence, String regex) {
        if (sentence != null && regex != null) {
            Pattern pattern = Pattern.compile(regex); // Компилируем регулярное выражение
            Matcher matcher = pattern.matcher(sentence); // Создаем объект Matcher для поиска
            return matcher.find(); // Возвращаем результат проверки на наличие совпадения
        }
        return null; // Если входные параметры равны null, возвращаем null
    }

}