package pl.put.poznan.transformer.logic.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Krok scenariusza.
 * <p>
 * Krok zawiera tekst i opcjonalnie pod-scenariusz, czyli listę kolejnych kroków.
 * Pod-kroki mogą mieć własne pod-kroki na dowolnym poziomie zagłębienia.
 * Klasa jest mapowana z JSON przez Jacksona, np.
 * {@code {"text": "IF: ...", "subSteps": [ ... ]}}. Pole {@code subSteps}
 * jest w JSON opcjonalne; gdy go brak, krok ma pustą listę pod-kroków.
 */
public class Step implements ScenarioElement {

    /** Logger klasy. */
    private static final Logger logger = LoggerFactory.getLogger(Step.class);

    /** Tekst kroku, np. "Bibliotekarz podaje dane książki." albo "IF: ...". */
    private String text;

    /** Pod-kroki tego kroku w kolejności wykonania; pusta lista, gdy krok nie ma pod-scenariusza. */
    private List<Step> subSteps = new ArrayList<>();

    /**
     * Tworzy pusty krok. Konstruktor potrzebny Jacksonowi do deserializacji.
     */
    public Step() {
    }

    /**
     * Tworzy krok bez pod-kroków.
     *
     * @param text tekst kroku
     */
    public Step(String text) {
        this.text = text;
    }

    /**
     * Tworzy krok z pod-scenariuszem.
     *
     * @param text     tekst kroku
     * @param subSteps pod-kroki; {@code null} jest zamieniany na pustą listę
     */
    public Step(String text, List<Step> subSteps) {
        this.text = text;
        setSubSteps(subSteps);
    }

    /**
     * Przyjmuje wizytatora: odwiedza ten krok, a potem przekazuje wizytatora
     * kolejno do wszystkich pod-kroków.
     *
     * @param visitor wizytator wykonujący operację na scenariuszu
     */
    @Override
    public void accept(ScenarioVisitor visitor) {
        logger.debug("Odwiedzanie kroku '{}' (pod-kroków: {})", text, subSteps.size());
        visitor.visit(this);
        for (Step subStep : subSteps) {
            subStep.accept(visitor);
        }
    }

    /**
     * Zwraca tekst kroku.
     *
     * @return tekst kroku
     */
    public String getText() {
        return text;
    }

    /**
     * Ustawia tekst kroku.
     *
     * @param text tekst kroku
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Zwraca pod-kroki.
     *
     * @return lista pod-kroków; pusta, gdy krok nie ma pod-scenariusza
     */
    public List<Step> getSubSteps() {
        return subSteps;
    }

    /**
     * Ustawia pod-kroki.
     *
     * @param subSteps lista pod-kroków; {@code null} jest zamieniany na pustą listę
     */
    public void setSubSteps(List<Step> subSteps) {
        this.subSteps = subSteps != null ? subSteps : new ArrayList<>();
    }
}
