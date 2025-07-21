package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.gherkin.DocStringArgument;

/**
 * Класс, представляющий аргумент DocString для Gherkin сообщений.
 * Реализует интерфейс DocStringArgument и предоставляет доступ к содержимому,
 * типу содержимого, медиатипу и номеру строки.
 */
public class CustomGherkinMessagesDocStringArgument implements DocStringArgument {

    private String content;      // Содержимое DocString
    private String contentType;  // Тип содержимого
    private String mediaType;    // Медиатип содержимого
    private int line;            // Номер строки, на которой находится DocString

    /**
     * Конструктор для создания экземпляра CustomGherkinMessagesDocStringArgument.
     *
     * @param content     Содержимое DocString.
     * @param contentType Тип содержимого.
     * @param mediaType   Медиатип содержимого.
     * @param line       Номер строки, на которой находится DocString.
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
     * @return Тип содержимого.
     */
    @Override
    public String getContentType() {
        return contentType;
    }

    /**
     * Получает медиатип содержимого DocString.
     *
     * @return Медиатип содержимого.
     */
    @Override
    public String getMediaType() {
        return mediaType;
    }

    /**
     * Получает номер строки, на которой находится DocString.
     *
     * @return Номер строки.
     */
    @Override
    public int getLine() {
        return line;
    }
}