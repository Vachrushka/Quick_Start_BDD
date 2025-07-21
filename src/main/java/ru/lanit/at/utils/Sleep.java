package ru.lanit.at.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * Утилитный класс для управления паузами в выполнении программы.
 * Предоставляет методы для приостановки выполнения на заданное количество секунд или миллисекунд.
 */
public class Sleep {

    private final static Logger LOGGER = LoggerFactory.getLogger(Sleep.class);

    /**
     * Приостанавливает выполнение программы на заданное количество секунд.
     *
     * @param sec количество секунд, на которое необходимо приостановить выполнение
     */
    public static void pauseSec(int sec) {
        LOGGER.info("Ожидание {} секунд", sec);
        sleep(sec * 1000); // Преобразуем секунды в миллисекунды и вызываем метод sleep
    }

    /**
     * Приостанавливает выполнение программы на заданное количество миллисекунд.
     *
     * @param ms количество миллисекунд, на которое необходимо приостановить выполнение
     */
    public static void sleep(long ms) {
        try {
            LOGGER.info("Ожидание {} миллисекунд", ms);
            TimeUnit.MILLISECONDS.sleep(ms); // Используем TimeUnit для приостановки выполнения
        } catch (InterruptedException e) {
            LOGGER.warn("Interrupted!", e); // Логируем предупреждение, если поток был прерван
            Thread.currentThread().interrupt(); // Восстанавливаем статус прерывания потока
        }
    }
}