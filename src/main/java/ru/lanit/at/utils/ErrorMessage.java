package ru.lanit.at.utils;

/**
 * Класс ErrorMessage содержит статические константы с сообщениями об ошибках,
 * которые могут возникнуть во время выполнения тестов.
 */
public class ErrorMessage {

    /**
     * Сообщение об ошибке, когда указанный браузер не поддерживается.
     */
    public static final String BROWSER_NOT_SUPPORTED = "Браузер [%s] не поддерживается";

    /**
     * Сообщение об ошибке, когда номер переданной вкладки превышает количество доступных вкладок.
     */
    public static final String BROWSER_TAB_NUMBER_MORE_THAN_TABS = "Номер [%d] переданной вкладки больше, чем количество вкладок";

    /**
     * Сообщение об ошибке, когда фактический URL не соответствует ожидаемому.
     */
    public static final String URL_NOT_EQUAL_ACTUAL = "Ожидаемый url [%s] не равен текущему [%s]";

    /**
     * Сообщение об ошибке, когда текущий URL не содержит определенный текст.
     */
    public static final String URL_NOT_CONTAINS_TEXT = "Текущий url [%s] не содержит в себе [%s]";
}