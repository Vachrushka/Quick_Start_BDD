package ru.lanit.at.utils.web.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для элементов страницы, служащая для их идентификации в cucumber-сценариях.
 * 
 * Эта аннотация может быть применена как к полям, так и к классам. 
 * Она позволяет задавать значение, которое будет использоваться для 
 * идентификации элементов в тестах, написанных с использованием 
 * фреймворка Cucumber.
 */
@Target({ElementType.FIELD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Name {
    /**
     * Возвращает значение аннотации, которое используется для 
     * идентификации элемента.
     * 
     * @return строка, представляющая имя элемента или класса.
     */
    String value();
}