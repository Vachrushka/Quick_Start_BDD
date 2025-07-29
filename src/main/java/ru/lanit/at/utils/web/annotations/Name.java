package ru.lanit.at.utils.web.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для элементов страницы, служащая для их индентификации в cucumber-сценариях.
 * 
 * Эта аннотация может применяться как к полям, так и к классам, и позволяет задавать
 * имя элемента, которое будет использоваться в сценариях Cucumber.
 */
@Target({ElementType.FIELD, ElementType.TYPE}) // Указывает, что аннотация может применяться к полям и классам
@Retention(RetentionPolicy.RUNTIME) // Указывает, что аннотация будет доступна в рантайме
public @interface Name {
    /**
     * Возвращает имя элемента, которое будет использоваться в сценариях Cucumber.
     * 
     * @return имя элемента
     */
    String value(); // Имя элемента, заданное пользователем
}