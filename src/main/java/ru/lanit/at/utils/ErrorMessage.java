package ru.lanit.at.utils;

/**
 * Класс ErrorMessage содержит статические константы для сообщений об ошибках.
 * Эти сообщения могут использоваться в различных частях приложения для
 * информирования пользователей о проблемах, связанных с браузером и URL.
 */
public class ErrorMessage {

    /**
     * Сообщение об ошибке, когда браузер не поддерживается.
     * @param browser Название браузера, который не поддерживается.
     */
    public static final String BROWSER_NOT_SUPPORTED = "Браузер [%s] не поддерживается";

    /**
     * Сообщение об ошибке, когда номер переданной вкладки превышает количество доступных вкладок.
     * @param tabNumber Номер вкладки, который был передан.
     */
    public static final String BROWSER_TAB_NUMBER_MORE_THAN_TABS = "Номер [%d] переданной вкладки больше, чем количество вкладок";

    /**
     * Сообщение об ошибке, когда ожидаемый URL не совпадает с текущим URL.
     * @param expectedUrl Ожидаемый URL.
     * @param actualUrl Текущий URL.
     */
    public static final String URL_NOT_EQUAL_ACTUAL = "Ожидаемый url [%s] не равен текущему [%s]";

    /**
     * Сообщение об ошибке, когда текущий URL не содержит ожидаемый текст.
     * @param currentUrl Текущий URL.
     * @param expectedText Ожидаемый текст, который должен содержаться в URL.
     */
    public static final String URL_NOT_CONTAINS_TEXT = "Текущий url [%s] не содержит в себе [%s]";
}