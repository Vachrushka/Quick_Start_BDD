package ru.lanit.at.utils.web.pagecontext;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.aeonbits.owner.ConfigFactory;
import ru.lanit.at.utils.reflections.ReflectionUtil;
import ru.lanit.at.utils.web.annotations.Name;
import ru.lanit.at.utils.web.properties.Configurations;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.lang.String.format;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;

/**
 * Абстрактный класс, представляющий веб-страницу.
 * Содержит методы для работы с элементами страницы, аннотированными с помощью @Name.
 */
public abstract class WebPage {

    protected final Configurations configurations = ConfigFactory.create(Configurations.class, System.getProperties(),
            System.getenv());

    /**
     * Список всех элементов страницы, где ключ - имя элемента, а значение - объект элемента.
     */
    private Map<String, Object> namedElements;

    /**
     * Возвращает объект SelenideElement по его имени (аннотированного "Annotations.Name").
     *
     * @param name имя элемента, аннотированного @Name
     * @return объект SelenideElement
     * @throws ClassCastException если элемент не является SelenideElement
     * @throws IllegalArgumentException если элемент отсутствует в классе
     */
    public SelenideElement getElement(String name) {
        Object instance = namedElements.get(name);
        if (instance != null && !(instance instanceof SelenideElement)) {
            throw new ClassCastException(String.format("Элемент [%s] должен иметь тип 'SelenideElement'", name));
        }
        return (SelenideElement) Optional.ofNullable(namedElements.get(name))
                .orElseThrow(() -> new IllegalArgumentException(String.format("Элемент [%s] отсутствует в классе [%s]", name, this.getClass().getName())));
    }

    /**
     * Возвращает объект ElementsCollection по его имени (аннотированного "Annotations.Name").
     *
     * @param name имя элемента, аннотированного @Name
     * @return объект ElementsCollection
     * @throws ClassCastException если элемент не является ElementsCollection
     * @throws IllegalArgumentException если элемент отсутствует в классе
     */
    public ElementsCollection getElementsCollection(String name) {
        Object instance = namedElements.get(name);
        if (instance != null && !(instance instanceof ElementsCollection)) {
            throw new ClassCastException(String.format("Элемент [%s] должен иметь тип 'ElementsCollection'", name));
        }
        return (ElementsCollection) Optional.ofNullable(namedElements.get(name))
                .orElseThrow(() -> new IllegalArgumentException(String.format("Элемент [%s] отсутствует в классе [%s]", name, this.getClass().getName())));
    }

    /**
     * Возвращает значение аннотации @Name(...) текущей страницы.
     *
     * @return значение аннотации @Name
     */
    public String name() {
        return this
                .getClass()
                .getAnnotation(Name.class)
                .value();
    }

    /**
     * Инициализирует текущую страницу, читая именованные элементы.
     *
     * @return текущий экземпляр WebPage
     */
    public WebPage initialize() {
        namedElements = readNamedElements();
        return this;
    }

    /**
     * Поиск и инициализация элементов страницы, аннотированных @Name.
     *
     * @return карта именованных элементов, где ключ - имя элемента, а значение - объект элемента
     */
    private Map<String, Object> readNamedElements() {
        checkNamedAnnotations(); // Проверка на уникальность аннотаций @Name
        return Arrays.stream(getClass().getDeclaredFields())
                .filter(f -> f.getDeclaredAnnotation(Name.class) != null) // Фильтрация полей с аннотацией @Name
                .peek(this::checkFieldType) // Проверка типа поля
                .collect(toMap(f -> f.getDeclaredAnnotation(Name.class).value(), this::extractFieldValueViaReflection)); // Сборка карты именованных элементов
    }

    /**
     * Проверяет, что тип поля соответствует ожидаемым типам (SelenideElement, WebPage или коллекция).
     *
     * @param f поле для проверки
     * @throws IllegalStateException если тип поля не соответствует ожиданиям
     */
    private void checkFieldType(Field f) {
        if (!SelenideElement.class.isAssignableFrom(f.getType())
                && !WebPage.class.isAssignableFrom(f.getType())
        ) {
            this.checkCollectionFieldType(f); // Проверка на коллекцию
        }
    }

    /**
     * Проверяет, что поле является коллекцией с допустимым типом.
     *
     * @param f поле для проверки
     * @throws IllegalStateException если тип поля не соответствует ожиданиям
     */
    private void checkCollectionFieldType(Field f) {
        if (ElementsCollection.class.isAssignableFrom(f.getType())) {
            return; // Поле является ElementsCollection, проверка пройдена
        } else if (List.class.isAssignableFrom(f.getType())) {
            ParameterizedType listType = (ParameterizedType) f.getGenericType();
            Class<?> listClass = (Class<?>) listType.getActualTypeArguments()[0];
            if (SelenideElement.class.isAssignableFrom(listClass) || WebPage.class.isAssignableFrom(listClass)) {
                return; // Поле является списком с допустимым типом, проверка пройдена
            }
        }
        throw new IllegalStateException(
                format("Поле с аннотацией '@Name' должно иметь тип SelenideElement, List<SelenideElement> или ElementsCollection.\n" +
                        "Найдено поле с типом %s", f.getType()));
    }

    /**
     * Проверяет наличие аннотаций "Annotations.Name" на полях и их уникальность.
     *
     * @throws IllegalStateException если найдены дубликаты аннотаций @Name
     */
    private void checkNamedAnnotations() {
        List<String> list = Arrays.stream(getClass().getDeclaredFields())
                .filter(f -> f.getDeclaredAnnotation(Name.class) != null) // Фильтрация полей с аннотацией @Name
                .map(f -> f.getDeclaredAnnotation(Name.class).value()) // Получение значений аннотаций @Name
                .collect(toList());
        if (list.size() != new HashSet<>(list).size()) {
            throw new IllegalStateException("Найдено несколько аннотаций '@Name' с одинаковым значением в классе " + this.getClass().getName());
        }
    }

    /**
     * Извлекает значение поля с помощью рефлексии.
     *
     * @param field поле, значение которого нужно извлечь
     * @return значение поля
     */
    private Object extractFieldValueViaReflection(Field field) {
        return ReflectionUtil.extractFieldValue(field, this); // Использование утилиты для извлечения значения поля
    }
}