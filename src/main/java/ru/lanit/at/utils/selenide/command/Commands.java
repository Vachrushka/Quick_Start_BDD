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
 * Класс, содержащий кастомные команды для работы с элементами Selenide.
 * Этот класс предоставляет методы для выполнения различных операций с элементами,
 * включая мягкие проверки условий.
 */
public class Commands {

    public static final Configurations conf = ConfigFactory.create(Configurations.class, System.getProperties(),
            System.getenv());

    // Приватный конструктор, чтобы предотвратить создание экземпляров этого класса.
    private Commands() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Выполняет мягкую проверку условия для элемента.
     * Если проверка не проходит, то ошибка будет обработана с использованием
     * механизма мягких ассертов.
     *
     * @param condition - тип условия для проверки элемента.
     * @param duration  - таймаут ожидания для проверки (может быть null,
     *                   в этом случае будет использоваться значение из конфигурации webdriver.timeoutSeconds).
     * @return - прокси-элемент, который был проверен.
     */
    public static Command<SelenideElement> checkSoft(Condition condition, Duration duration) {
        return (proxy, locator, args) -> {
            try {
                // Пытаемся выполнить проверку условия для прокси-элемента.
                return proxy.should(condition, duration);
            } catch (ElementShould | ElementShouldNot ex) {
                // Если проверка не прошла, регистрируем ошибку с помощью мягкого ассерта.
                AssertsManager.getAssertsManager().softAssert().fail(ex.getMessage(), ex);
            }
            // Возвращаем прокси-элемент, даже если проверка не прошла.
            return proxy;
        };
    }

}