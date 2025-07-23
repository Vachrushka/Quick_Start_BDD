package ru.lanit.at.utils;

import java.util.concurrent.ThreadLocalRandom;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;

/**
 * Класс для генерации данных на основе различных масок и критериев.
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
        int leftLimit = 1040; // код первой русской буквы в Unicode
        int rightLimit = leftLimit + 33; // код последней русской буквы в Unicode (включительно)
        String res = "";
        int a = ThreadLocalRandom.current().nextInt(leftLimit, rightLimit + 1); // генерация случайного числа в диапазоне кодов русских букв
        char symbol = (char) a; // преобразование числового значения к символу
        res += symbol;
        return res;
    }
}