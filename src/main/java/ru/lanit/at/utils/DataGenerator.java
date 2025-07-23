package ru.lanit.at.utils;

import java.util.concurrent.ThreadLocalRandom;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;

/**
 * Утилитный класс для генерации данных.
 */
public class DataGenerator {

    /**
     * Генерирует набор русских, английских букв и цифр по маске
     * <p>
     * <br/> R - русская буква
     * <br/> D - цифра
     * <br/> E - английская буква
     *
     * @param mask строка-маска для генерации данных
     * @return рандомная строка, соответствующая маске
     */
    public static String generateValueByMask(String mask) {
        StringBuilder result = new StringBuilder();
        char[] chars = mask.toCharArray();
        for (char aChar : chars) {
            switch (String.valueOf(aChar)) {
                case "R":
                    result.append(getRussianLetter());
                    break;
                case "D":
                    result.append(randomNumeric(1));
                    break;
                case "E":
                    result.append(randomAlphabetic(1).toLowerCase());
                    break;
                default:
                    result.append(aChar);
                    break;
            }
        }
        result.trimToSize();
        return result.toString();
    }

    /**
     * Возвращает рандомную русскую букву.
     *
     * @return строка, содержащая одну рандомную русскую букву
     */
    private static String getRussianLetter() {
        int leftLimit = 1040; // код первой русской буквы в Unicode
        int rightLimit = leftLimit + 32; // код последней русской буквы в Unicode (включительно)
        int a = ThreadLocalRandom.current().nextInt(leftLimit, rightLimit + 1);
        char symbol = (char) a;
        return String.valueOf(symbol); // преобразуем символ к строке и возвращаем
    }
}