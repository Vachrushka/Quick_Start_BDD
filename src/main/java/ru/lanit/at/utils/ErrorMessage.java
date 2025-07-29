package ru.lanit.at.utils;

/**
 * Класс ErrorMessage содержит статические сообщения об ошибках,
 * связанных с браузером и URL.
 */
public class ErrorMessage {

    /** Сообщение об ошибке, когда браузер не поддерживается. */
    public static final String BROWSER_NOT_SUPPORTED = "Браузер [%s] не поддерживается";
    
    /** Сообщение об ошибке, когда номер вкладки превышает количество доступных вкладок. */
    public static final String BROWSER_TAB_NUMBER_MORE_THAN_TABS = "Номер [%d] переданной вкладки больше, чем количество вкладок";
    
    /** Сообщение об ошибке, когда ожидаемый URL не совпадает с текущим. */
    public static final String URL_NOT_EQUAL_ACTUAL = "Ожидаемый url [%s] не равен текущему [%s]";
    
    /** Сообщение об ошибке, когда текущий URL не содержит ожидаемый текст. */
    public static final String URL_NOT_CONTAINS_TEXT = "Текущий url [%s] не содержит в себе [%s]";

}