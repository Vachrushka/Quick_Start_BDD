package ru.lanit.at.aspects;

import io.cucumber.core.gherkin.Feature;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.testng.asserts.Assertion;
import ru.lanit.at.corecommonstep.fragment.FragmentReplacer;
import ru.lanit.at.corecommonstep.fragment.GherkinSerializer;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Aspect
public class FragmentsAspect {

    /**
     * Заменяет фрагменты и данные в списке фич.
     *
     * @param features  список фич, которые необходимо обработать
     * @param assertion объект для выполнения проверок
     * @return список обработанных фич
     * @throws IOException если возникает ошибка ввода-вывода
     * @throws IllegalAccessException если происходит попытка доступа к недоступному элементу
     */
    public static List<Feature> replaceSteps(List<Feature> features, Assertion assertion) throws IOException, IllegalAccessException {
        // Фильтруем фичи, чтобы оставить только те, у которых есть источник
        features = features.stream()
                .filter(cucumberFeature -> cucumberFeature.getSource() != null)
                .collect(Collectors.toList());

        // Создаем экземпляр FragmentReplacer для замены фрагментов
        FragmentReplacer fragmentReplacer = new FragmentReplacer(features, assertion);
        fragmentReplacer.replace(); // Выполняем замену фрагментов

        // Сериализуем фичи обратно после замены
        features = new GherkinSerializer().reserializeFeatures(features, assertion);
        return features; // Возвращаем обработанный список фич
    }

    /**
     * Определяет точку среза для получения фич из Cucumber.
     */
    @Pointcut("execution(* io.cucumber.core.runtime.FeaturePathFeatureSupplier.get(..))")
    public void cucumberFeatures() {
    }

    /**
     * Обрабатывает вызовы методов, помеченных как cucumberFeatures, с использованием строгого assert.
     *
     * @param joinPoint точка присоединения, представляющая вызов метода
     * @return результат выполнения метода
     * @throws Throwable если возникает ошибка при выполнении метода
     */
    @Around("cucumberFeatures()")
    public Object replaceSteps(ProceedingJoinPoint joinPoint) throws Throwable {
        // Вызываем метод replaceSteps с результатом выполнения joinPoint
        return replaceSteps((List<Feature>) joinPoint.proceed(), new Assertion());
    }
}