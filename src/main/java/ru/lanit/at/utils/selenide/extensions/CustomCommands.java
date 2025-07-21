package ru.lanit.at.utils.selenide.extensions;

import com.codeborne.selenide.commands.Commands;
import com.codeborne.selenide.impl.WebElementSource;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.io.IOException;

/** 
 * Класс для переопределения и добавления методов Selenide элемента.
 * Этот класс расширяет функциональность базового класса Commands,
 * позволяя добавлять пользовательские команды для работы с элементами Selenide.
 */
@ParametersAreNonnullByDefault
public class CustomCommands
        extends Commands {
    
    /** 
     * Выполняет команду на заданном элементе.
     * 
     * @param proxy прокси-объект, представляющий элемент.
     * @param webElementSource источник веб-элемента, с которым будет работать команда.
     * @param methodName имя метода, который будет выполнен.
     * @param args аргументы, передаваемые методу.
     * @return результат выполнения команды, может быть null.
     * @throws IOException если произошла ошибка ввода-вывода при выполнении команды.
     */
    @Nullable
    @Override
    public <T> T execute(Object proxy, WebElementSource webElementSource, String methodName, @Nullable Object[] args) throws IOException {
        // Вызов метода execute родительского класса для выполнения команды.
        return super.execute(proxy, webElementSource, methodName, args);
    }
}