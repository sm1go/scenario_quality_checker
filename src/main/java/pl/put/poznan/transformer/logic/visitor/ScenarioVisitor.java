package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;

/**
 * Wizytator struktury scenariusza (rola Visitor we wzorcu Wizytator).
 * <p>
 * Deklaruje metodę {@code visit} dla każdego typu elementu scenariusza.
 * Konkretne wizytatory (np. zliczające kroki albo słowa kluczowe) implementują
 * ten interfejs i kumulują w sobie wynik analizy. Po strukturze scenariusza
 * przechodzą same elementy w metodzie {@code accept}, więc wizytator nie musi
 * samodzielnie schodzić do pod-kroków.
 */
public interface ScenarioVisitor {

    /**
     * Odwiedza scenariusz, czyli korzeń struktury.
     *
     * @param scenario odwiedzany scenariusz
     */
    void visit(Scenario scenario);

    /**
     * Odwiedza pojedynczy krok scenariusza na dowolnym poziomie zagłębienia.
     *
     * @param step odwiedzany krok
     */
    void visit(Step step);
}
