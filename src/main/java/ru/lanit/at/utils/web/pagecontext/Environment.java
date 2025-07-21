package ru.lanit.at.utils.web.pagecontext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;

/**
 * Класс Environment используется для хранения кеша страниц и драйвера.
 * Он управляет инициализацией страниц, аннотированных специальной аннотацией,
 * и предоставляет доступ к ним.
 */
public class Environment {

    private static final Logger LOGGER = LoggerFactory.getLogger(Environment.class);

    /**
     * Список веб-страниц, заданных пользователем, доступных для использования в сценарии.
     */
    private static PageCache pages;

    /**
     * Метод инициализирует кеш страниц, ищет классы, аннотированные
     * "ru.lanit.at.utils.web.annotations.Name", и добавляет ссылки на эти классы в поле "pages".
     *
     * @param packageName наименование пакета, где лежат файлы с описанием страниц.
     */
    @SuppressWarnings("unchecked")
    public static void initPages(String packageName) {
        pages = new PageCache();
        ru.lanit.at.utils.reflections.ReflectionUtil
                .getPagesAnnotatedWith(packageName, ru.lanit.at.utils.web.annotations.Name.class)
                .stream()
                .map(it -> {
                    // Проверяем, что класс наследуется от WebPage
                    if (WebPage.class.isAssignableFrom(it)) {
                        return (Class<? extends WebPage>) it;
                    } else {
                        throw new IllegalStateException("Класс " + it.getName() + " должен наследоваться от WebPage");
                    }
                })
                .forEach(clazz -> pages.put(getClassAnnotationValue(clazz), clazz));
    }

    /**
     * Вспомогательный метод, который получает значение аннотации
     * "ru.lanit.at.utils.web.annotations.Name" для указанного класса.
     *
     * @param c класс, для которого нужно получить значение аннотации.
     * @return значение аннотации Name, если она найдена.
     * @throws AssertionError если аннотация не найдена в классе.
     */
    private static String getClassAnnotationValue(Class<?> c) {
        return Arrays
                .stream(c.getAnnotationsByType(ru.lanit.at.utils.web.annotations.Name.class))
                .findFirst()
                .map(ru.lanit.at.utils.web.annotations.Name::value)
                .orElseThrow(() -> new AssertionError("Не найдены аннотации Page.Name в классe " + c.getName()));
    }

    /**
     * Метод возвращает веб-страницу по её имени из кеша.
     *
     * @param name имя страницы, которую нужно получить.
     * @return объект веб-страницы, соответствующий указанному имени.
     */
    public static WebPage getPage(String name) {
        return pages.get(name);
    }

    /**
     * Метод возвращает веб-страницу по классу, используя значение аннотации
     * "ru.lanit.at.utils.web.annotations.Name".
     *
     * @param c класс, для которого нужно получить веб-страницу.
     * @return объект веб-страницы, соответствующий указанному классу.
     */
    public static WebPage getPage(Class<?> c) {
        return getPage(getClassAnnotationValue(c));
    }
}