package ru.lanit.at.utils.reflections;

import org.reflections.Reflections;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Set;

/**
 * Утилитный класс для работы с рефлексией в Java.
 * Предоставляет методы для получения классов по аннотациям и извлечения значений полей.
 */
public final class ReflectionUtil {

    /**
     * Получение списка классов по аннотации.
     *
     * @param packageName имя пакета, в котором следует искать классы
     * @param annotation аннотация, по которой производится поиск классов
     * @return множество классов, аннотированных указанной аннотацией
     */
    public static Set<Class<?>> getPagesAnnotatedWith(String packageName, Class<? extends Annotation> annotation) {
        // Использует библиотеку Reflections для поиска классов с указанной аннотацией
        return new Reflections(packageName).getTypesAnnotatedWith(annotation);
    }

    /**
     * Получение значения поля класса с помощью механизма рефлексии.
     *
     * @param field поле, значение которого необходимо извлечь
     * @param owner объект, из которого будет извлечено значение поля
     * @return значение указанного поля объекта
     * @throws RuntimeException если доступ к полю невозможен
     */
    public static Object extractFieldValue(Field field, Object owner) {
        field.setAccessible(true); // Делаем поле доступным для извлечения значения
        try {
            return field.get(owner); // Извлекаем значение поля
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e); // Обработка исключения доступа
        } finally {
            field.setAccessible(false); // Восстанавливаем доступность поля
        }
    }
}