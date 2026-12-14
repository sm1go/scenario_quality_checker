package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;

/**
 * Zlicza wszystkie kroki scenariusza wraz z krokami w podscenariuszach.
 * Wywołaj {@link Scenario#accept(ScenarioVisitor)}, a następnie odczytaj
 * wynik przez {@link #getResult()}.
 */
public final class StepCountVisitor implements ScenarioVisitor {

    private int count;

    /**
     * Rozpoczyna zliczanie dla nowego scenariusza.
     *
     * @param scenario korzeń drzewa kroków
     */
    @Override
    public void visit(Scenario scenario) {
        count = 0;
    }

    /**
     * Zlicza jedno wystąpienie kroku na dowolnym poziomie zagnieżdżenia.
     *
     * @param step odwiedzany krok
     */
    @Override
    public void visit(Step step) {
        count++;
    }

    /**
     * Zwraca liczbę kroków odwiedzonych od rozpoczęcia aktualnego scenariusza.
     *
     * @return łączna liczba kroków, zero dla pustego scenariusza
     */
    public int getResult() {
        return count;
    }
}
