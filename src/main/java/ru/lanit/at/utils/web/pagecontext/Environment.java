package ru.lanit.at.utils.web.pagecontext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;

/**
 * Класс Environment используется для хранения кеша страниц и драйвера.
 */
public class Environment {

    private static final Logger LOGGER = LoggerFactory.getLogger(Environment.class);

    /**
     * Список веб-страниц, заданных пользователем, доступных для использования в сценарии.
     */
    private static PageCache pages;

    /**
     * Метод инициализирует кеш страниц, ищет классы, аннотированные "ru.lanit.ru.lanit.at.utils.web.annotations.Name",
     * добавляя ссылки на эти классы в поле "pages".
     *
     * @param packageName наименование пакета, где лежат файлы с описанием страниц.
     */
    @SuppressWarnings("unchecked")
    public static void initPages(String packageName) {
        pages = new PageCache(); // Инициализация кеша страниц
        ru.lanit.at.utils.reflections.ReflectionUtil
                .getPagesAnnotatedWith(packageName, ru.lanit.at.utils.web.annotations.Name.class)
                .stream()
                .map(it -> {
                    if (WebPage.class.isAssignableFrom(it)) {
                        return (Class<? extends WebPage>) it; // Приведение типа, если класс наследуется от WebPage
                    } else {
                        throw new IllegalStateException("Класс " + it.getName() + " должен наследоваться от WebPage"); // Исключение, если класс не наследуется от WebPage
                    }
                })
                .forEach(clazz -> pages.put(getClassAnnotationValue(clazz), clazz)); // Добавление класса в кеш страниц
    }

    /**
     * Вспомогательный метод, получает значение аннотации "ru.absolut.annotations.Name" для класса.
     *
     * @param c класс, для которого необходимо получить значение аннотации.
     * @return значение аннотации Name для указанного класса.
     * @throws AssertionError если не найдены аннотации Page.Name в классе.
     */
    private static String getClassAnnotationValue(Class<?> c) {
        return Arrays
                .stream(c.getAnnotationsByType(ru.lanit.at.utils.web.annotations.Name.class))
                .findFirst()
                .map(ru.lanit.at.utils.web.annotations.Name::value)
                .orElseThrow(() -> new AssertionError("Не найдены аннотации Page.Name в классe " + c.getName())); // Исключение, если аннотации не найдены
    }

    /**
     * Получает страницу по имени.
     *
     * @param name имя страницы.
     * @return объект WebPage, соответствующий указанному имени.
     */
    public static WebPage getPage(String name) {
        return pages.get(name); // Получение страницы из кеша по имени
    }

    /**
     * Получает страницу по классу.
     *
     * @param c класс страницы.
     * @return объект WebPage, соответствующий указанному классу.
     */
    public static WebPage getPage(Class<?> c) {
        return getPage(getClassAnnotationValue(c)); // Получение страницы по значению аннотации класса
    }
}