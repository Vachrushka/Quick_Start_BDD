package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.resource.Resource;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.Charset;

/**
 * Класс GherkinResource реализует интерфейс Resource и представляет ресурс в формате Gherkin.
 */
public class GherkinResource implements Resource {

    /** Путь к ресурсу в виде URI. */
    private final URI path;
    
    /** Исходный поток ввода для ресурса. */
    private InputStream source;

    /**
     * Конструктор класса GherkinResource.
     *
     * @param source строка, представляющая содержимое ресурса.
     * @param path URI, указывающий путь к ресурсу.
     */
    public GherkinResource(String source, URI path) {
        // Инициализация исходного потока ввода с использованием кодировки по умолчанию
        this.source = new ByteArrayInputStream(source.getBytes(Charset.defaultCharset()));
        this.path = path; // Установка пути к ресурсу
    }

    /**
     * Получает URI ресурса.
     *
     * @return URI ресурса.
     */
    @Override
    public URI getUri() {
        return path; // Возвращает путь к ресурсу
    }

    /**
     * Получает поток ввода для чтения содержимого ресурса.
     *
     * @return InputStream для чтения содержимого ресурса.
     * @throws IOException если произошла ошибка ввода-вывода.
     */
    @Override
    public InputStream getInputStream() throws IOException {
        return source; // Возвращает поток ввода для ресурса
    }
}