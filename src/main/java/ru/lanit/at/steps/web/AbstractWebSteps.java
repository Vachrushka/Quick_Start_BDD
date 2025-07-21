package ru.lanit.at.steps.web;

import org.aeonbits.owner.ConfigFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.lanit.at.utils.ContextHolder;
import ru.lanit.at.utils.web.pagecontext.Environment;
import ru.lanit.at.utils.web.pagecontext.PageManager;
import ru.lanit.at.utils.web.pagecontext.WebPage;
import ru.lanit.at.utils.web.properties.Configurations;

import java.util.Map;

/**
 * Абстрактный класс, представляющий шаги веб-тестирования.
 * Содержит общие методы и свойства, используемые в веб-тестах.
 */
public abstract class AbstractWebSteps {
    protected final Configurations configurations; // Конфигурации для тестирования
    protected Logger LOGGER = LogManager.getLogger(this.getClass()); // Логгер для записи логов
    protected PageManager pageManager; // Менеджер страниц для управления текущей страницей

    /**
     * Конструктор класса AbstractWebSteps.
     *
     * @param pageManager Менеджер страниц, используемый для управления текущей страницей.
     */
    public AbstractWebSteps(PageManager pageManager) {
        this.pageManager = pageManager;
        configurations = ConfigFactory.create(Configurations.class, System.getProperties(),
                System.getenv()); // Создание конфигураций из системных свойств и переменных окружения
    }

    /**
     * Получает хранилище значений в виде карты.
     *
     * @return Карта, представляющая текущее хранилище значений.
     */
    protected Map<String, Object> getStorage() {
        return ContextHolder.asMap(); // Возвращает текущее хранилище значений из ContextHolder
    }

    /**
     * Сохраняет значение в хранилище по указанному ключу.
     *
     * @param key   Ключ, по которому будет сохранено значение.
     * @param value Значение, которое нужно сохранить.
     */
    protected void saveValueInStorage(String key, Object value) {
        getStorage().put(key, value); // Сохраняет значение в хранилище
    }

    /**
     * Получает страницу по её имени и устанавливает её как текущую.
     *
     * @param name Имя страницы, которую нужно получить.
     * @return Полученная страница.
     */
    protected WebPage getPage(String name) {
        WebPage page = Environment.getPage(name); // Получает страницу из окружения по имени
        pageManager.setCurrentPage(page); // Устанавливает текущую страницу в менеджере страниц
        return page; // Возвращает полученную страницу
    }

    /**
     * Получает страницу по её классу и устанавливает её как текущую.
     *
     * @param c Класс страницы, которую нужно получить.
     * @param <T> Тип страницы, который наследует WebPage.
     * @return Полученная страница указанного типа.
     */
    protected <T extends WebPage> T getPage(Class<T> c) {
        WebPage page = Environment.getPage(c); // Получает страницу из окружения по классу
        pageManager.setCurrentPage(page); // Устанавливает текущую страницу в менеджере страниц
        return (T) page; // Возвращает полученную страницу, приведённую к указанному типу
    }
}