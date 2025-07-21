package ru.lanit.at.utils.web.pagecontext;

import com.codeborne.selenide.Selenide;
import com.google.common.collect.Maps;

import java.util.Map;

/**
 * Предназначен для хранения страниц, используемых при прогоне тестов.
 * Этот класс реализует кэш страниц, которые могут быть использованы
 * в тестах для упрощения доступа к ним.
 */
public final class PageCache {

    /**
     * Страницы, на которых будет производится тестирование < Имя, Страница >.
     * Хранит соответствие между именами страниц и их классами.
     */
    private Map<String, Class<? extends WebPage>> pages;

    /**
     * Конструктор, инициализирующий кэш страниц.
     * Создает новый экземпляр хэш-карты для хранения страниц.
     */
    public PageCache() {
        pages = Maps.newHashMap();
    }

    /**
     * Получение страницы из "pages" по имени.
     *
     * @param pageName имя страницы, которую необходимо получить.
     * @return экземпляр страницы, соответствующий переданному имени.
     */
    public WebPage get(String pageName) {
        return Selenide.page(getPageFromPagesByName(pageName)).initialize();
    }

    /**
     * Получение страницы по классу.
     *
     * @param clazz класс страницы, которую необходимо получить.
     * @param name  имя страницы, которую необходимо получить.
     * @param <T>   тип страницы, который должен быть возвращен.
     * @return экземпляр страницы, соответствующий переданному имени и классу.
     * @throws IllegalStateException если страница не является экземпляром указанного класса.
     */
    @SuppressWarnings("unchecked")
    public <T extends WebPage> T get(Class<T> clazz, String name) {
        WebPage webPage = Selenide.page(getPageFromPagesByName(name)).initialize();
        if (!clazz.isInstance(webPage)) {
            throw new IllegalStateException(name + " page is not a instance of " + clazz + ". Named page is a " + webPage);
        }
        return (T) webPage;
    }

    /**
     * Получение внутреннего экземпляра карты страниц.
     *
     * @return карта страниц, используемая в кэше.
     */
    private Map<String, Class<? extends WebPage>> getPageMapInstanceInternal() {
        return pages;
    }

    /**
     * Получение страницы по имени из карты страниц.
     *
     * @param pageName имя страницы, которую необходимо получить.
     * @return класс страницы, соответствующий переданному имени.
     * @throws IllegalArgumentException если страница с указанным именем не найдена.
     */
    private Class<? extends WebPage> getPageFromPagesByName(String pageName) throws IllegalArgumentException {
        Class<? extends WebPage> page = getPageMapInstanceInternal().get(pageName);
        if (page == null) {
            throw new IllegalArgumentException("Страница с именем '" + pageName + "' не задекларирована");
        }
        return page;
    }

    /**
     * Добавление страницы в кэш.
     *
     * @param pageName имя страницы, которую необходимо добавить.
     * @param page     класс страницы, которую необходимо добавить.
     * @throws IllegalArgumentException если переданная страница равна null.
     */
    public void put(String pageName, Class<? extends WebPage> page) {
        if (page == null) {
            throw new IllegalArgumentException("Была передана пустая страница");
        }
        pages.put(pageName, page);
    }
}