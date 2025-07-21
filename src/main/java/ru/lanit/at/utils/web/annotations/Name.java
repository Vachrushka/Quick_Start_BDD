package ru.lanit.at.utils.web.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для элементов страницы, служащая для их идентификации в cucumber-сценариях.
 * 
 * Эта аннотация может быть применена как к полям, так и к классам. 
 * Она позволяет задавать имя элемента, которое будет использоваться в сценариях тестирования.
 */
@Target({ElementType.FIELD, ElementType.TYPE}) // Указывает, что аннотация может применяться к полям и классам.
@Retention(RetentionPolicy.RUNTIME) // Указывает, что аннотация будет доступна в процессе выполнения программы.
public @interface Name {
    /**
     * Возвращает значение имени элемента.
     * 
     * @return имя элемента, используемое в cucumber-сценариях.
     */
    String value();
}