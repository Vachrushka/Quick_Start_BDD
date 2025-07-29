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
 * Содержит общие методы и поля, используемые в конкретных реализациях шагов.
 */
public abstract class AbstractWebSteps {
    /** Конфигурации для веб-тестирования. */
    protected final Configurations configurations;

    /** Логгер для логирования информации и ошибок. */
    protected Logger LOGGER = LogManager.getLogger(this.getClass());

    /** Менеджер страниц для управления текущей страницей. */
    protected PageManager pageManager;

    /**
     * Конструктор класса AbstractWebSteps.
     *
     * @param pageManager Менеджер страниц, используемый для управления текущей страницей.
     */
    public AbstractWebSteps(PageManager pageManager) {
        this.pageManager = pageManager;
        // Создание конфигураций на основе системных свойств и переменных окружения
        configurations = ConfigFactory.create(Configurations.class, System.getProperties(),
                System.getenv());
    }

    /**
     * Получает хранилище значений в виде карты.
     *
     * @return Хранилище значений в виде карты.
     */
    protected Map<String, Object> getStorage() {
        return ContextHolder.asMap();
    }

    /**
     * Сохраняет значение в хранилище по заданному ключу.
     *
     * @param key Ключ, по которому будет сохранено значение.
     * @param value Значение, которое будет сохранено в хранилище.
     */
    protected void saveValueInStorage(String key, Object value) {
        getStorage().put(key, value);
    }

    /**
     * Получает страницу по имени и устанавливает её как текущую.
     *
     * @param name Имя страницы, которую нужно получить.
     * @return Полученная страница.
     */
    protected WebPage getPage(String name) {
        WebPage page = Environment.getPage(name);
        pageManager.setCurrentPage(page);
        return page;
    }

    /**
     * Получает страницу по классу и устанавливает её как текущую.
     *
     * @param c Класс страницы, которую нужно получить.
     * @param <T> Тип страницы, который наследует WebPage.
     * @return Полученная страница.
     */
    protected <T extends WebPage> T getPage(Class<T> c) {
        WebPage page = Environment.getPage(c);
        pageManager.setCurrentPage(page);
        return (T) page; // Приведение типа к T
    }
}