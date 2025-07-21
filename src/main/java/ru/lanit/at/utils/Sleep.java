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
     * Приостанавливает выполнение на заданное количество секунд.
     *
     * @param sec количество секунд для паузы
     */
    public static void pauseSec(int sec) {
        LOGGER.info("Ожидание {} секунд", sec);
        sleep(sec * 1000); // Конвертация секунд в миллисекунды и вызов метода sleep
    }

    /**
     * Приостанавливает выполнение на заданное количество миллисекунд.
     *
     * @param ms количество миллисекунд для паузы
     */
    public static void sleep(long ms) {
        try {
            LOGGER.info("Ожидание {} миллисекунд", ms);
            TimeUnit.MILLISECONDS.sleep(ms); // Использование TimeUnit для паузы
        } catch (InterruptedException e) {
            LOGGER.warn("Interrupted!", e); // Логирование предупреждения при прерывании
            Thread.currentThread().interrupt(); // Восстановление статуса прерывания потока
        }
    }
}