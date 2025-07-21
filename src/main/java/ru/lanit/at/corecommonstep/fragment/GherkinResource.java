package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.resource.Resource;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.Charset;

/**
 * Класс GherkinResource реализует интерфейс Resource и представляет 
 * ресурс в формате Gherkin, который может быть использован в тестах.
 */
public class GherkinResource implements Resource {

    private final URI path; // Путь к ресурсу
    private InputStream source; // Исходный поток данных ресурса

    /**
     * Конструктор класса GherkinResource.
     *
     * @param source строка, представляющая содержимое ресурса
     * @param path URI, указывающий путь к ресурсу
     */
    public GherkinResource(String source, URI path) {
        // Преобразуем строку в поток байтов с использованием кодировки по умолчанию
        this.source = new ByteArrayInputStream(source.getBytes(Charset.defaultCharset()));
        this.path = path; // Инициализируем путь к ресурсу
    }

    /**
     * Получает URI ресурса.
     *
     * @return URI ресурса
     */
    @Override
    public URI getUri() {
        return path; // Возвращаем путь к ресурсу
    }

    /**
     * Получает входной поток данных ресурса.
     *
     * @return InputStream, представляющий содержимое ресурса
     * @throws IOException если происходит ошибка ввода-вывода
     */
    @Override
    public InputStream getInputStream() throws IOException {
        return source; // Возвращаем поток данных ресурса
    }
}