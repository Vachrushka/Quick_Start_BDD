
                Пожалуйста, оставьте только код и при необходимости добавьте однострочные комментарии на русском языке.

---

        package ru.lanit.at.utils;

public class ErrorMessage {
    /**
     * Browser not supported
     */
    public static final String BROWSER_NOT_SUPPORTED = "Браузер [%s] не поддерживается";
    /**
     * Tab number more than tabs in browser
     */
    public static final String BROWSER_TAB_NUMBER_MORE_THAN_TABS = "Номер [%d] переданной вкладки больше, чем количество вкладок";
    /**
     * Url not equals to actual
     */
    public static final String URL_NOT_EQUAL_ACTUAL = "Ожидаемый url [%s] не равен текущему [%s]";
    /**
     * Actual url does not contain text
     */
    public static final String URL_NOT_CONTAINS_TEXT = "Текущий url [%s] не содержит в себе [%s]";
}