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
 * Этот класс содержит методы для работы с элементами страницы, 
 * включая их инициализацию и получение по имени.
 */
public abstract class WebPage {

    /**
     * Конфигурации для текущего веб-контекста.
     */
    protected final Configurations configurations = ConfigFactory.create(Configurations.class, System.getProperties(),
            System.getenv());

    /**
     * Список всех элементов страницы, сопоставленных с их именами.
     */
    private Map<String, Object> namedElements;

    /**
     * Возвращает объект SelenideElement по его имени (аннотированного "Annotations.Name").
     *
     * @param name имя элемента, аннотированного "Annotations.Name"
     * @return объект SelenideElement, соответствующий имени
     * @throws ClassCastException если элемент не является SelenideElement
     * @throws IllegalArgumentException если элемент отсутствует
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
     * @param name имя элемента, аннотированного "Annotations.Name"
     * @return объект ElementsCollection, соответствующий имени
     * @throws ClassCastException если элемент не является ElementsCollection
     * @throws IllegalArgumentException если элемент отсутствует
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
     * Инициализирует веб-страницу, читая именованные элементы.
     *
     * @return текущий экземпляр WebPage
     */
    public WebPage initialize() {
        namedElements = readNamedElements();
        return this;
    }

    /**
     * Поиск и инициализация элементов страницы на основе аннотаций.
     *
     * @return карта именованных элементов
     */
    private Map<String, Object> readNamedElements() {
        checkNamedAnnotations(); // Проверка на наличие аннотаций
        return Arrays.stream(getClass().getDeclaredFields())
                .filter(f -> f.getDeclaredAnnotation(Name.class) != null)
                .peek(this::checkFieldType) // Проверка типа поля
                .collect(toMap(f -> f.getDeclaredAnnotation(Name.class).value(), this::extractFieldValueViaReflection));
    }

    /**
     * Проверяет тип поля на соответствие допустимым типам.
     *
     * @param f поле для проверки
     * @throws IllegalStateException если тип поля недопустим
     */
    private void checkFieldType(Field f) {
        if (!SelenideElement.class.isAssignableFrom(f.getType())
                && !WebPage.class.isAssignableFrom(f.getType())
        ) {
            this.checkCollectionFieldType(f); // Проверка типа коллекции
        }
    }

    /**
     * Проверяет, является ли поле коллекцией допустимого типа.
     *
     * @param f поле для проверки
     * @throws IllegalStateException если тип поля коллекции недопустим
     */
    private void checkCollectionFieldType(Field f) {
        if (ElementsCollection.class.isAssignableFrom(f.getType())) {
            return; // Поле является допустимым типом
        } else if (List.class.isAssignableFrom(f.getType())) {
            ParameterizedType listType = (ParameterizedType) f.getGenericType();
            Class<?> listClass = (Class<?>) listType.getActualTypeArguments()[0];
            if (SelenideElement.class.isAssignableFrom(listClass) || WebPage.class.isAssignableFrom(listClass)) {
                return; // Поле является допустимым типом
            }
        }
        throw new IllegalStateException(
                format("Поле с аннотацией '@Name' должно иметь тип SelenideElement, List<SelenideElement> или ElementsCollection.\n" +
                        "Найдено поле с типом %s", f.getType()));
    }

    /**
     * Проверяет наличие уникальных аннотаций "Annotations.Name" в классе.
     *
     * @throws IllegalStateException если найдены дубликаты аннотаций
     */
    private void checkNamedAnnotations() {
        List<String> list = Arrays.stream(getClass().getDeclaredFields())
                .filter(f -> f.getDeclaredAnnotation(Name.class) != null)
                .map(f -> f.getDeclaredAnnotation(Name.class).value())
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
        return ReflectionUtil.extractFieldValue(field, this);
    }
}