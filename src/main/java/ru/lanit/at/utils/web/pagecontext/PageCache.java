package ru.lanit.at.utils.web.pagecontext;

import com.codeborne.selenide.Selenide;
import com.google.common.collect.Maps;

import java.util.Map;

/**
 * Класс PageCache предназначен для хранения страниц, используемых при прогоне тестов.
 * Он предоставляет методы для получения и добавления страниц в кэш.
 */
public final class PageCache {

    /**
     * Страницы, на которых будет производится тестирование < Имя, Страница >.
     */
    private Map<String, Class<? extends WebPage>> pages;

    /**
     * Конструктор класса PageCache, инициализирующий пустую карту страниц.
     */
    public PageCache() {
        pages = Maps.newHashMap(); // Инициализация карты страниц
    }

    /**
     * Получение страницы из "pages" по имени.
     *
     * @param pageName имя страницы, которую необходимо получить
     * @return экземпляр WebPage, соответствующий указанному имени страницы
     */
    public WebPage get(String pageName) {
        return Selenide.page(getPageFromPagesByName(pageName)).initialize(); // Получение и инициализация страницы
    }

    /**
     * Получение страницы по классу.
     *
     * @param clazz класс страницы, которую необходимо получить
     * @param name  имя страницы, которую необходимо получить
     * @param <T>   тип страницы, который должен наследовать WebPage
     * @return экземпляр страницы типа T, соответствующий указанному имени
     * @throws IllegalStateException если полученная страница не является экземпляром указанного класса
     */
    @SuppressWarnings("unchecked")
    public <T extends WebPage> T get(Class<T> clazz, String name) {
        WebPage webPage = Selenide.page(getPageFromPagesByName(name)).initialize(); // Получение и инициализация страницы
        if (!clazz.isInstance(webPage)) { // Проверка, является ли страница экземпляром указанного класса
            throw new IllegalStateException(name + " page is not a instance of " + clazz + ". Named page is a " + webPage);
        }
        return (T) webPage; // Приведение типа и возврат страницы
    }

    /**
     * Получение внутренней карты страниц.
     *
     * @return карта страниц, используемая в классе
     */
    private Map<String, Class<? extends WebPage>> getPageMapInstanceInternal() {
        return pages; // Возврат внутренней карты страниц
    }

    /**
     * Получение страницы по имени.
     *
     * @param pageName имя страницы, которую необходимо получить
     * @return класс страницы, соответствующий указанному имени
     * @throws IllegalArgumentException если страница с указанным именем не найдена
     */
    private Class<? extends WebPage> getPageFromPagesByName(String pageName) throws IllegalArgumentException {
        Class<? extends WebPage> page = getPageMapInstanceInternal().get(pageName); // Получение класса страницы по имени
        if (page == null) { // Проверка на наличие страницы
            throw new IllegalArgumentException("Страница с именем '" + pageName + "' не задекларирована");
        }
        return page; // Возврат класса страницы
    }

    /**
     * Добавление страницы в кэш.
     *
     * @param pageName имя страницы, которую необходимо добавить
     * @param page     класс страницы, которую необходимо добавить
     * @throws IllegalArgumentException если передан null в качестве страницы
     */
    public void put(String pageName, Class<? extends WebPage> page) {
        if (page == null) { // Проверка на null
            throw new IllegalArgumentException("Была передана пустая страница");
        }
        pages.put(pageName, page); // Добавление страницы в карту
    }
}