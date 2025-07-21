package ru.lanit.at.utils.reflections;

import org.reflections.Reflections;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Set;

public final class ReflectionUtil {

    /**
     * Получение списка классов, аннотированных указанной аннотацией, из заданного пакета.
     *
     * @param packageName имя пакета, в котором производится поиск классов
     * @param annotation класс аннотации, по которой производится фильтрация классов
     * @return множество классов, аннотированных указанной аннотацией
     */
    public static Set<Class<?>> getPagesAnnotatedWith(String packageName, Class<? extends Annotation> annotation) {
        return new Reflections(packageName).getTypesAnnotatedWith(annotation);
    }

    /**
     * Извлечение значения поля из объекта с использованием механизма рефлексии.
     *
     * @param field поле, значение которого необходимо извлечь
     * @param owner объект, из которого будет извлечено значение поля
     * @return значение указанного поля объекта
     * @throws RuntimeException если доступ к полю невозможен
     */
    public static Object extractFieldValue(Field field, Object owner) {
        field.setAccessible(true); // Делаем поле доступным для извлечения значения
        try {
            return field.get(owner); // Извлекаем значение поля у объекта
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e); // Обработка исключения при недоступности поля
        } finally {
            field.setAccessible(false); // Возвращаем доступ к полю в исходное состояние
        }
    }
}