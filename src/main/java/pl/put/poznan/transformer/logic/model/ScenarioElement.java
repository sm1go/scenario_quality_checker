package pl.put.poznan.transformer.logic.model;

import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

/**
 * Element struktury scenariusza, który może zostać odwiedzony przez wizytatora
 * (rola Element we wzorcu Wizytator).
 * <p>
 * Implementują go {@link Scenario} i {@link Step}.
 */
public interface ScenarioElement {

    /**
     * Przyjmuje wizytatora: wywołuje na nim metodę {@code visit} z sobą jako
     * parametrem, a następnie przekazuje wizytatora dalej do elementów podrzędnych.
     *
     * @param visitor wizytator wykonujący operację na strukturze scenariusza
     */
    void accept(ScenarioVisitor visitor);
}
