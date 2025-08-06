package ru.lanit.at.utils;

/**
 * Utility class providing error message templates used across the application.
 * The messages are defined as public static final strings for easy reuse and
 * internationalization support.  They contain placeholders that can be
 * substituted using {@link java.lang.String#format(String, Object...)}.
 *
 * @author YourName
 * @version 1.0
 * @since 1.0
 */
public class ErrorMessage {

    /**
     * Template for error message when the requested browser is not supported.
     * The placeholder {@code %s} should be replaced with the browser name.
     *
     * @since 1.0
     */
    public static final String BROWSER_NOT_SUPPORTED = "Браузер [%s] не поддерживается";

    /**
     * Template for error message when the provided tab number is greater than the total number of tabs.
     * The first placeholder {@code %d} represents the requested tab number.
     *
     * @since 1.0
     */
    public static final String BROWSER_TAB_NUMBER_MORE_THAN_TABS = "Номер [%d] переданной вкладки больше, чем количество вкладок";

    /**
     * Template for error message when the expected URL does not match the actual URL.
     * The first placeholder {@code %s} is the expected URL, the second placeholder {@code %s} is the actual URL.
     *
     * @since 1.0
     */
    public static final String URL_NOT_EQUAL_ACTUAL = "Ожидаемый url [%s] не равен текущему [%s]";

    /**
     * Template for error message when the current URL does not contain a required substring.
     * The first placeholder {@code %s} is the current URL, the second placeholder {@code %s} is the required substring.
     *
     * @since 1.0
     */
    public static final String URL_NOT_CONTAINS_TEXT = "Текущий url [%s] не содержит в себе [%s]";
}