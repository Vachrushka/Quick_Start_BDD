package ru.lanit.at.utils;

import java.util.concurrent.ThreadLocalRandom;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;

public class DataGenerator {

    /**
     * Генерирует набор русских, английских букв и цифр по заданной маске.
     * <p>
     * <br/> R - русская буква
     * <br/> D - цифра
     * <br/> E - английская буква
     *
     * @param mask строка-маска, определяющая формат генерируемого значения
     * @return рандомная строка, сгенерированная по заданной маске
     */
    public static String generateValueByMask(String mask) {
        StringBuilder result = new StringBuilder(); // Строка для хранения результата
        char[] chars = mask.toCharArray(); // Преобразуем маску в массив символов
        for (char aChar : chars) { // Проходим по каждому символу маски
            switch (String.valueOf(aChar)) {
                case "R": // Если символ - русская буква
                    result.append(getRussianLetter()); // Добавляем случайную русскую букву
                    break;
                case "D": // Если символ - цифра
                    result.append(randomNumeric(1)); // Добавляем случайную цифру
                    break;
                case "E": // Если символ - английская буква
                    result.append(randomAlphabetic(1).toLowerCase()); // Добавляем случайную английскую букву в нижнем регистре
                    break;
                default: // Если символ не соответствует ни одному из типов
                    result.append(aChar); // Добавляем символ как есть
                    break;
            }
        }
        result.trimToSize(); // Уменьшаем размер строки до фактического количества символов
        return result.toString(); // Возвращаем сгенерированную строку
    }

    /**
     * Генерирует случайную русскую букву.
     *
     * @return рандомная русская буква в виде строки
     */
    private static String getRussianLetter() {
        int leftLimit = 1040; // Код первой русской буквы (А)
        int rightLimit = leftLimit + 33; // Код последней русской буквы (Я)
        String res = ""; // Переменная для хранения результата
        int a = ThreadLocalRandom.current().nextInt(leftLimit, rightLimit + 1); // Генерируем случайное число в диапазоне кодов русских букв
        char symbol = (char) a; // Преобразуем код в символ
        res += symbol; // Добавляем символ к результату
        return res; // Возвращаем случайную русскую букву
    }
}