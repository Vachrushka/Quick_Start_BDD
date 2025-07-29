package ru.lanit.at.corecommonstep;

import io.cucumber.java.ru.И;
import ru.lanit.at.corecommonstep.fragment.FragmentReplacer;

/**
 * Класс, содержащий общие шаги для тестов, использующих Cucumber.
 * Предоставляет методы для работы с фрагментами в тестах.
 */
public class CommonSteps {

    /**
     * Метод, который вызывается, когда пользователь вставляет фрагмент.
     * Генерирует исключение, если фрагмент не был подставлен.
     *
     * @param fragmentName - название фрагмента, который должен быть вставлен
     * @throws IllegalStateException если фрагмент не подставился
     */
    @И(FragmentReplacer.REGEX_FRAGMENT)
    public void userInsertsFragment(String fragmentName) {
        throw new IllegalStateException("фрагмент не подставился");
    }

    /**
     * Шаг-заглушка для отчета аллюра и группировки шагов фрагмента под спойлер.
     * Если будет использоваться в тесте - будет assert "надо использовать другой шаг".
     *
     * @param fragmentName - название фрагмента (сценария)
     */
    @И(FragmentReplacer.REGEX_FRAGMENT_SPOILER)
    public void fragment(String fragmentName) {
        // Метод не выполняет никаких действий, используется только для отчетности
    }

}