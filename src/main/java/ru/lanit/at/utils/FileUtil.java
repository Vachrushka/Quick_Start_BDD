package ru.lanit.at.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class FileUtil {

    /**
     * Поиск файла по заданному пути и имени файла.
     * <br/>Если не найдено ни одного файла, выбрасывается ошибка. 
     * Если найдено более одного файла, также выбрасывается ошибка.
     *
     * @param path     путь к директории, в которой осуществляется поиск
     * @param fileName наименование файла, который необходимо найти
     * @return возвращает найденный файл
     * @throws FileSystemNotFoundException если файл не найден
     * @throws AssertionError если найдено более одного файла с указанным именем
     */
    public static File searchFileInDirectory(String path, String fileName) {
        List<Path> paths;
        try {
            // Ищем файлы в указанной директории с заданным именем
            paths = Files.find(Paths.get(path),
                    Integer.MAX_VALUE,
                    (path1, basicFileAttributes) -> path1.toFile().getName().equals(fileName))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            throw new FileSystemNotFoundException("Файл не найден");
        }

        // Проверяем количество найденных файлов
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
     * @return полный путь до директории или файла
     */
    public static StringBuilder getParentPath(String... packages) {
        StringBuilder pathBuilder = new StringBuilder();
        String separator = System.getProperty("file.separator");
        
        // Проверяем, задан ли проектный каталог
        if (!System.getProperty("project.dir", "").isEmpty()) {
            pathBuilder.append(System.getProperty("project.dir"));
        } else {
            pathBuilder.append(System.getProperty("user.dir")); // Используем текущую директорию пользователя
        }
        
        // Добавляем каждую папку из массива к пути
        for (String packageName : packages) {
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
     * @param fileName название файла, который необходимо прочитать
     * @param packages директории, в которых находится файл
     * @return содержимое текстового файла
     */
    private static String readBodyFromFile(String fileName, String... packages) {
        File file = searchFileInDirectory(getParentPath(packages).toString(), fileName);
        try {
            // Читаем все байты из файла и преобразуем их в строку
            return new String(Files.readAllBytes(Paths.get(file.getAbsolutePath())));
        } catch (IOException e) {
            e.printStackTrace(); // Выводим стек ошибки в случае исключения
        }
        return null; // Возвращаем null, если произошла ошибка
    }

    /**
     * Считывает JSON-файл из пакета по пути: "resources", "json".
     * Путь часто используется, поэтому вынесен в отдельный метод.
     *
     * @param fileName название файла, который необходимо прочитать
     * @return содержание файла
     */
    public static String readBodyFromJsonDir(String fileName) {
        return readBodyFromFile(fileName, "src", "test", "resources", "json"); // Читаем содержимое JSON-файла
    }
}