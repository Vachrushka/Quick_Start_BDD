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
     * @param features  список фич
     * @param assertion объект для проверки утверждений
     * @return обновленный список фич
     * @throws IOException при ошибках ввода-вывода
     * @throws IllegalAccessException при попытке доступа к недоступным членам
     */
    public static List<Feature> replaceSteps(List<Feature> features, Assertion assertion) throws IOException, IllegalAccessException {
        // Фильтруем фичи, оставляя только те, у которых есть источник
        features = features.stream()
                .filter(cucumberFeature -> cucumberFeature.getSource() != null)
                .collect(Collectors.toList());

        // Создаем экземпляр FragmentReplacer для замены фрагментов
        FragmentReplacer fragmentReplacer = new FragmentReplacer(features, assertion);
        fragmentReplacer.replace(); // Выполняем замену фрагментов

        // Сериализуем обновленные фичи
        features = new GherkinSerializer().reserializeFeatures(features, assertion);
        return features; // Возвращаем обновленный список фич
    }

    /**
     * Определяет точку среза для получения фич из Cucumber.
     */
    @Pointcut("execution(* io.cucumber.core.runtime.FeaturePathFeatureSupplier.get(..))")
    public void cucumberFeatures() {
    }

    /**
     * Оборачивает выполнение метода, заменяя шаги в фичах с использованием строгого утверждения.
     *
     * @param joinPoint точка соединения, представляющая выполнение метода
     * @return результат выполнения метода после замены шагов
     * @throws Throwable при возникновении ошибок во время выполнения метода
     */
    @Around("cucumberFeatures()")
    public Object replaceSteps(ProceedingJoinPoint joinPoint) throws Throwable {
        // Вызываем метод replaceSteps с результатом выполнения joinPoint и новым объектом Assertion
        return replaceSteps((List<Feature>) joinPoint.proceed(), new Assertion());
    }
}