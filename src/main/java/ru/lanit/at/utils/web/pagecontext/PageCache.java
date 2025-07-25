package ru.lanit.at.utils.web.pagecontext;

import com.codeborne.selenide.Selenide;
import com.google.common.collect.Maps;

import java.util.Map;

/**
 * Предназначен для хранения страниц, используемых при прогоне тестов.
 * Класс является финальным и не может быть унаследован.
 */
public final class PageCache {

    /**
     * Страницы, на которых будет производиться тестирование.
     * Хранит пары "Имя - Страница".
     */
    private Map<String, Class<? extends WebPage>> pages;

    /**
     * Конструктор класса PageCache.
     * Инициализирует хранилище страниц как новый хэш-карт.
     */
    public PageCache() {
        pages = Maps.newHashMap();
    }

    /**
     * Получение страницы из хранилища по имени.
     *
     * @param pageName имя страницы, которую необходимо получить.
     * @return экземпляр страницы, соответствующий переданному имени.
     */
    public WebPage get(String pageName) {
        return Selenide.page(getPageFromPagesByName(pageName)).initialize();
    }

    /**
     * Получение страницы по классу и имени.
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
     * @return карта страниц, используемая в классе.
     */
    private Map<String, Class<? extends WebPage>> getPageMapInstanceInternal() {
        return pages;
    }

    /**
     * Получение страницы из хранилища по имени.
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
     * Добавление страницы в хранилище.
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