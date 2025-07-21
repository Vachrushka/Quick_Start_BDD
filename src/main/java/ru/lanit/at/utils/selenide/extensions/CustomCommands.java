package ru.lanit.at.utils.selenide.extensions;

import com.codeborne.selenide.commands.Commands;
import com.codeborne.selenide.impl.WebElementSource;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.io.IOException;

/** 
 * Класс для переопределения и добавления методов Selenide элемента.
 * 
 * Этот класс расширяет функциональность базового класса Commands,
 * позволяя добавлять пользовательские команды для работы с элементами
 * в Selenide.
 */
@ParametersAreNonnullByDefault
public class CustomCommands
        extends Commands {
    
    /** 
     * Выполняет указанное действие над элементом.
     * 
     * Переопределяет метод execute из класса Commands, чтобы
     * предоставить возможность выполнения пользовательских команд.
     * 
     * @param proxy объект прокси, представляющий элемент
     * @param webElementSource источник веб-элемента, с которым будет работать команда
     * @param methodName имя метода, который нужно выполнить
     * @param args аргументы, передаваемые в метод
     * @return результат выполнения метода, может быть null
     * @throws IOException если произошла ошибка ввода-вывода
     */
    @Nullable
    @Override
    public <T> T execute(Object proxy, WebElementSource webElementSource, String methodName, @Nullable Object[] args) throws IOException {
        // Вызов метода execute из родительского класса для выполнения команды
        return super.execute(proxy, webElementSource, methodName, args);
    }
}