package ru.lanit.at.utils;

import java.util.concurrent.ThreadLocalRandom;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;

/**
 * Класс для генерации тестовых данных на основе заданных масок.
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
     * @return сгенерированная случайная строка, соответствующая маске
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
     * Генерирует случайную русскую букву.
     *
     * @return строка, содержащая одну случайную русскую букву
     */
    private static String getRussianLetter() {
        int leftLimit = 1040; // Начальный код первой кириллической буквы в Unicode
        int rightLimit = leftLimit + 33; // Конечный код последней кириллической буквы в Unicode
        String res = "";
        int a = ThreadLocalRandom.current().nextInt(leftLimit, rightLimit + 1); // Генерация случайного числа в пределах кодов кириллицы
        char symbol = (char) a; // Преобразование числа в символ
        res += symbol;
        return res;
    }
}