package ru.lanit.at.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Класс Sleep предоставляет методы для приостановки выполнения программы на заданное количество секунд или миллисекунд.
 */
public class Sleep {

    private final static Logger LOGGER = LoggerFactory.getLogger(Sleep.class); // Логгер для записи информации о процессе ожидания

    /**
     * Приостанавливает выполнение программы на указанное количество секунд.
     *
     * @param sec количество секунд для ожидания
     */
    public static void pauseSec(int sec) {
        LOGGER.info("Ожидание {} секунд", sec); // Логирует информацию о времени ожидания в секундах
        sleep(sec * 1000); // Преобразует секунды в миллисекунды и вызывает метод sleep
    }

    /**
     * Приостанавливает выполнение программы на указанное количество миллисекунд.
     *
     * @param ms количество миллисекунд для ожидания
     * @throws InterruptedException если поток был прерван во время ожидания
     */
    public static void sleep(long ms) {
        try {
            LOGGER.info("Ожидание {} миллисекунд", ms); // Логирует информацию о времени ожидания в миллисекундах
            TimeUnit.MILLISECONDS.sleep(ms); // Приостанавливает выполнение текущего потока на заданное время
        } catch (InterruptedException e) {
            LOGGER.warn("Interrupted!", e); // Логирует предупреждение, если поток был прерван
            Thread.currentThread().interrupt(); // Восстанавливает статус прерывания потока
        }
    }
}