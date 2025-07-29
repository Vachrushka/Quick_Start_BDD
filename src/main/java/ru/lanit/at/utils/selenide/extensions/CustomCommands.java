package ru.lanit.at.utils.selenide.extensions;

import com.codeborne.selenide.commands.Commands;
import com.codeborne.selenide.impl.WebElementSource;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.io.IOException;

/** 
 * Класс для переопределения и добавления методов Selenide элемента.
 * Этот класс расширяет функциональность базового класса Commands,
 * позволяя добавлять собственные команды для работы с элементами Selenide.
 */
@ParametersAreNonnullByDefault
public class CustomCommands
        extends Commands {
    
    /** 
     * Выполняет команду для заданного элемента.
     * 
     * @param proxy объект прокси, представляющий элемент, для которого выполняется команда
     * @param webElementSource источник веб-элемента, с которым будет работать команда
     * @param methodName имя метода, который будет выполнен
     * @param args аргументы, передаваемые в метод
     * @return результат выполнения команды, может быть null
     * @throws IOException если произошла ошибка ввода-вывода во время выполнения команды
     */
    @Nullable
    @Override
    public <T> T execute(Object proxy, WebElementSource webElementSource, String methodName, @Nullable Object[] args) throws IOException {
        // Вызываем метод execute родительского класса для выполнения команды
        return super.execute(proxy, webElementSource, methodName, args);
    }
}