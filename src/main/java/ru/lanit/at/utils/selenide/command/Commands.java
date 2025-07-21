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
 * Предоставляет методы для выполнения различных операций с элементами.
 */
public class Commands {

    // Конфигурации, загружаемые из системных свойств и переменных окружения.
    public static final Configurations conf = ConfigFactory.create(Configurations.class, System.getProperties(),
            System.getenv());

    // Приватный конструктор для предотвращения создания экземпляров данного класса.
    private Commands() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Выполняет мягкую проверку условия для элемента.
     * Если проверка не проходит, то добавляет информацию о неудаче в менеджер утверждений.
     *
     * @param condition - тип проверки, который необходимо применить к элементу.
     * @param duration  - таймаут ожидания для проверки (может быть null, в таком случае будет использоваться параметр из конфига webdriver.timeoutSeconds).
     * @return - прокси-элемент, который был проверен.
     */
    public static Command<SelenideElement> checkSoft(Condition condition, Duration duration) {
        return (proxy, locator, args) -> {
            try {
                // Выполняем проверку условия для прокси-элемента.
                return proxy.should(condition, duration);
            } catch (ElementShould | ElementShouldNot ex) {
                // В случае неудачи добавляем информацию о неудаче в менеджер утверждений.
                AssertsManager.getAssertsManager().softAssert().fail(ex.getMessage(), ex);
            }
            // Возвращаем прокси-элемент, даже если проверка не прошла.
            return proxy;
        };
    }

}