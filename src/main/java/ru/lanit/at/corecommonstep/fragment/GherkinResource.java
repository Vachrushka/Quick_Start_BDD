package ru.lanit.at.corecommonstep.fragment;

import io.cucumber.core.resource.Resource;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.Charset;

/**
 * Класс GherkinResource реализует интерфейс Resource и представляет 
 * ресурс в формате Gherkin, который можно использовать в тестах.
 */
public class GherkinResource implements Resource {

    private final URI path; // Путь к ресурсу
    private InputStream source; // Входной поток для чтения содержимого ресурса

    /**
     * Конструктор класса GherkinResource.
     *
     * @param source строка, представляющая содержимое ресурса
     * @param path   URI, указывающий на местоположение ресурса
     */
    public GherkinResource(String source, URI path) {
        // Инициализация входного потока из строки с использованием кодировки по умолчанию
        this.source = new ByteArrayInputStream(source.getBytes(Charset.defaultCharset()));
        this.path = path; // Установка пути к ресурсу
    }

    /**
     * Получает URI ресурса.
     *
     * @return URI ресурса
     */
    @Override
    public URI getUri() {
        return path; // Возвращает путь к ресурсу
    }

    /**
     * Получает входной поток для чтения содержимого ресурса.
     *
     * @return InputStream для чтения содержимого
     * @throws IOException если возникла ошибка ввода-вывода
     */
    @Override
    public InputStream getInputStream() throws IOException {
        return source; // Возвращает входной поток
    }
}