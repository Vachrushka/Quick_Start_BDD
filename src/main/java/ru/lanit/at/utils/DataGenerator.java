package ru.lanit.at.utils;

import java.util.concurrent.ThreadLocalRandom;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;

/**
 * Класс предоставляет статические методы для генерации случайных строк по заданной маске.
 * Поддерживает генерацию символов: русской буквы (R), цифры (D), английской буквы (E).
 * Маска состоит из символов R, D, E и других, которые просто копируются в результат.
 * <p>
 * Пример использования: <br/>
 * generateValueByMask("RDEE") → "а2eе" (или подобное в зависимости от случайности)
 * <p>
 * <b>Автор:</b> Ланит, отдел автоматизации тестов <br/>
 * <b>Версия:</b> 1.0 <br/>
 * <b>Состояние:</b> Стабильная <br/>
 * <b>Последнее обновление:</b> 2024-04-05
 *
 * @author Ланит, отдел автоматизации тестов
 * @version 1.0
 * @since 1.0
 */
public class DataGenerator {

    /**
     * Генерирует набор русских, английских букв и цифр по маске.
     * <p>
     * Маска может содержать следующие символы:
     * <br/> R - рандомная русская буква
     * <br/> D - рандомная цифра (1 символ)
     * <br/> E - рандомная английская буква в нижнем регистре (1 символ)
     * <br/> Остальные символы копируются без изменений.
     *
     * @param mask маска, по которой генерируется строка. Пример: "RDEE"
     * @return сгенерированная случайная строка в соответствии с маской
     * @throws IllegalArgumentException если маска null или пустая
     * @see #getRussianLetter()
     * @see #randomAlphabetic(int)
     * @see #randomNumeric(int)
     * @since 1.0
     */
    public static String generateValueByMask(String mask) {
        if (mask == null || mask.isEmpty()) {
            throw new IllegalArgumentException("Маска не может быть null или пустой");
        }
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
     * Генерирует случайную русскую букву из диапазона Unicode (1040-1071).
     * Русские буквы в Unicode начинаются с кода 1040 (а) и заканчиваются на 1071 (я).
     * Возвращает одну случайную букву в диапазоне.
     *
     * @return рандомная русская буква (например, 'а', 'я', 'б')
     * @since 1.0
     * @author Ланит, отдел автоматизации тестов
     * @version 1.0
     */
    private static String getRussianLetter() {
        int leftLimit = 1040;
        int rightLimit = leftLimit + 33; // 1040 + 33 = 1073, что включает все русские буквы
        String res = "";
        int a = ThreadLocalRandom.current().nextInt(leftLimit, rightLimit + 1);
        char symbol = (char) a;
        res += symbol;
        return res;
    }
}