package ru.lanit.at.corecommonstep;

import io.cucumber.java.ru.И;
import ru.lanit.at.corecommonstep.fragment.FragmentReplacer;

/**
 * Класс, содержащий шаги для тестирования с использованием Cucumber.
 * Этот класс определяет шаги, которые могут быть использованы в сценариях тестирования.
 */
public class CommonSteps {

    /**
     * Метод, который обрабатывает вставку фрагмента в тест.
     * Если фрагмент не подставляется, выбрасывается исключение.
     *
     * @param fragmentName название фрагмента, который необходимо вставить
     * @throws IllegalStateException если фрагмент не подставился
     */
    @И(FragmentReplacer.REGEX_FRAGMENT)
    public void userInsertsFragment(String fragmentName) {
        throw new IllegalStateException("фрагмент не подставился");
    }

    /**
     * Шаг-заглушка для отчета аллюра и группировки шагов фрагмента под спойлер.
     * Этот метод используется для создания структуры отчета, но не выполняет никаких действий.
     * Если будет использоваться в тесте, будет выброшено исключение с сообщением о необходимости
     * использования другого шага.
     *
     * @param fragmentName название фрагмента (сценария)
     */
    @И(FragmentReplacer.REGEX_FRAGMENT_SPOILER)
    public void fragment(String fragmentName) {
        // Данный метод не выполняет никаких действий и служит только для группировки шагов.
    }

}