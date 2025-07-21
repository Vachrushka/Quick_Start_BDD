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
 * Содержит методы для управления страницами и хранения данных.
 */
public abstract class AbstractWebSteps {
    protected final Configurations configurations; // Конфигурации приложения
    protected Logger LOGGER = LogManager.getLogger(this.getClass()); // Логгер для записи логов
    protected PageManager pageManager; // Менеджер страниц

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
     * Получает хранилище данных в виде карты.
     *
     * @return Хранилище данных в виде Map.
     */
    protected Map<String, Object> getStorage() {
        return ContextHolder.asMap(); // Возвращает текущее хранилище данных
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
        WebPage page = Environment.getPage(name); // Получение страницы по имени
        pageManager.setCurrentPage(page); // Установка текущей страницы
        return page; // Возвращение полученной страницы
    }

    /**
     * Получает страницу по её классу и устанавливает её как текущую.
     *
     * @param c Класс страницы, которую нужно получить.
     * @param <T> Тип страницы, наследуемый от WebPage.
     * @return Полученная страница указанного типа.
     */
    protected <T extends WebPage> T getPage(Class<T> c) {
        WebPage page = Environment.getPage(c); // Получение страницы по классу
        pageManager.setCurrentPage(page); // Установка текущей страницы
        return (T) page; // Возвращение полученной страницы с приведением типа
    }
}