package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.gherkin.DocStringArgument;

/**
 * Класс, представляющий аргумент DocString для пользовательских сообщений Gherkin.
 * Реализует интерфейс DocStringArgument.
 */
public class CustomGherkinMessagesDocStringArgument implements DocStringArgument {

    /** Содержимое DocString. */
    private String content;

    /** Тип содержимого DocString. */
    private String contentType;

    /** Медиа-тип содержимого DocString. */
    private String mediaType;

    /** Номер строки, на которой начинается DocString. */
    private int line;

    /**
     * Конструктор для создания экземпляра CustomGherkinMessagesDocStringArgument.
     *
     * @param content Содержимое DocString.
     * @param contentType Тип содержимого DocString.
     * @param mediaType Медиа-тип содержимого DocString.
     * @param line Номер строки, на которой начинается DocString.
     */
    public CustomGherkinMessagesDocStringArgument(String content, String contentType, String mediaType, int line) {
        this.content = content;
        this.contentType = contentType;
        this.mediaType = mediaType;
        this.line = line;
    }

    /**
     * Получает содержимое DocString.
     *
     * @return Содержимое DocString.
     */
    @Override
    public String getContent() {
        return content;
    }

    /**
     * Получает тип содержимого DocString.
     *
     * @return Тип содержимого DocString.
     */
    @Override
    public String getContentType() {
        return contentType;
    }

    /**
     * Получает медиа-тип содержимого DocString.
     *
     * @return Медиа-тип содержимого DocString.
     */
    @Override
    public String getMediaType() {
        return mediaType;
    }

    /**
     * Получает номер строки, на которой начинается DocString.
     *
     * @return Номер строки, на которой начинается DocString.
     */
    @Override
    public int getLine() {
        return line;
    }
}