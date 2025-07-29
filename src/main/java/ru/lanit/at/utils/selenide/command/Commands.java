package ru.lanit.at.utils.selenide.command;

import com.codeborne.selenide.Command;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementShould;
import com.codeborne.selenide.ex.ElementShouldNot;
import org.aeonbits.owner.ConfigFactory;
import ru.lanit.at.assertion.AssertsManager;
import ru.lanit.at.utils.web.properties.Configurations;

import java.time.Duration;

/**
 * Класс, содержащий кастомные команды для элементов Selenide.
 * Предоставляет методы для выполнения различных действий с элементами.
 */
public class Commands {

    /**
     * Конфигурации, используемые в классе.
     * Создается с помощью библиотеки Owner.
     */
    public static final Configurations conf = ConfigFactory.create(Configurations.class, System.getProperties(),
            System.getenv());

    /**
     * Приватный конструктор для предотвращения создания экземпляров класса.
     * Этот класс является утилитным и не предназначен для инстанцирования.
     */
    private Commands() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Метод для выполнения мягкой проверки условия на элементе.
     * Если проверка не проходит, используется мягкая ассерция для обработки ошибки.
     *
     * @param condition - тип проверки, который будет применен к элементу.
     * @param duration  - таймаут ожидания, может быть null; в этом случае будет использоваться параметр из конфигурации webdriver.timeoutSeconds.
     * @return - прокси-элемент, на котором выполняется проверка.
     */
    public static Command<SelenideElement> checkSoft(Condition condition, Duration duration) {
        return (proxy, locator, args) -> {
            try {
                // Выполняем проверку условия на прокси-элементе с указанным таймаутом
                return proxy.should(condition, duration);
            } catch (ElementShould | ElementShouldNot ex) {
                // В случае ошибки выполняем мягкую ассерцию
                AssertsManager.getAssertsManager().softAssert().fail(ex.getMessage(), ex);
            }
            // Возвращаем прокси-элемент, даже если проверка не прошла
            return proxy;
        };
    }

}