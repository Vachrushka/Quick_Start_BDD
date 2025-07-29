package ru.lanit.at.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Утилитный класс для работы с файлами.
 * Предоставляет методы для поиска файлов и получения путей к директориям и файлам.
 */
public class FileUtil {

    /**
     * Поиск файла по заданному пути и имени файла.
     * <br/>Если нет ни одного файла, то выбрасывается ошибка. Если более одного, то тоже выбрасывается ошибка.
     *
     * @param path     путь, в котором следует искать файл
     * @param fileName наименование файла, который нужно найти
     * @return возвращает один файл, если он найден
     * @throws FileSystemNotFoundException если файл не найден
     * @throws AssertionError если найдено более одного файла с указанным именем
     */
    public static File searchFileInDirectory(String path, String fileName) {
        List<Path> paths;
        try {
            // Поиск файлов по заданному пути и имени файла
            paths = Files.find(Paths.get(path),
                    Integer.MAX_VALUE,
                    (path1, basicFileAttributes) -> path1.toFile().getName().equals(fileName))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            throw new FileSystemNotFoundException("Файл не найден");
        }

        // Проверка количества найденных файлов
        if (paths.size() > 1) {
            throw new AssertionError("В каталоге более 1 файла с именем " + fileName);
        } else if (paths.size() == 0) {
            throw new FileSystemNotFoundException("Файл не найден");
        } else {
            return paths.get(0).toFile(); // Возвращаем найденный файл
        }
    }

    /**
     * Метод для составления полного пути до директории или файла.
     *
     * @param packages массив наименований папок или файла (в конце)
     * @return полный путь до директории или файла в виде StringBuilder
     */
    public static StringBuilder getParentPath(String... packages) {
        StringBuilder pathBuilder = new StringBuilder();
        String separator = System.getProperty("file.separator");
        // Проверка, установлен ли проектный каталог
        if (!System.getProperty("project.dir", "").isEmpty()) {
            pathBuilder.append(System.getProperty("project.dir"));
        } else {
            pathBuilder.append(System.getProperty("user.dir")); // Используем текущий рабочий каталог
        }
        for (String packageName : packages) {
            // Добавление разделителя и имени пакета к пути
            if (pathBuilder.toString().endsWith(separator)) {
                pathBuilder.append(packageName);
            } else {
                pathBuilder.append(separator).append(packageName);
            }
        }

        return pathBuilder; // Возвращаем полный путь
    }

    /**
     * Считывает и возвращает содержимое текстового файла.
     *
     * @param fileName название файла, который нужно прочитать
     * @param packages директории, в которых лежит файл
     * @return содержимое файла в виде строки
     */
    private static String readBodyFromFile(String fileName, String... packages) {
        File file = searchFileInDirectory(getParentPath(packages).toString(), fileName);
        try {
            // Чтение всех байтов из файла и преобразование в строку
            return new String(Files.readAllBytes(Paths.get(file.getAbsolutePath())));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null; // Возвращаем null в случае ошибки
    }

    /**
     * Считывает json-файл из пакета по пути: "resources", "json".
     * Путь часто используется, поэтому вынесен в отдельный метод.
     *
     * @param fileName название файла, который нужно прочитать
     * @return содержание файла в виде строки
     */
    public static String readBodyFromJsonDir(String fileName) {
        return readBodyFromFile(fileName, "src", "test", "resources", "json"); // Чтение файла из заданного пути
    }
}