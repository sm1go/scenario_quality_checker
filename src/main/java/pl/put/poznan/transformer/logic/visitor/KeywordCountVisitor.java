package pl.put.poznan.transformer.logic.visitor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;

import java.util.regex.Pattern;

/**
 * Zlicza kroki scenariusza (na dowolnym poziomie zagnieżdżenia), których tekst
 * rozpoczyna się od słowa kluczowego: {@code IF}, {@code ELSE} lub {@code FOR EACH}.
 * Wywołaj {@link Scenario#accept(ScenarioVisitor)}, a następnie odczytaj
 * wynik przez {@link #getResult()}.
 */
public final class KeywordCountVisitor implements ScenarioVisitor {

    private static final Logger logger = LoggerFactory.getLogger(KeywordCountVisitor.class);

    /** Słowo kluczowe na początku kroku, niebędące początkiem dłuższego wyrazu (np. "IFFY"). */
    private static final Pattern KEYWORD =
            Pattern.compile("^(IF|ELSE|FOR EACH)(?![\\p{L}\\p{N}_]).*", Pattern.DOTALL);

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
     * Zwiększa licznik, jeśli tekst kroku zaczyna się od słowa kluczowego.
     *
     * @param step odwiedzany krok
     */
    @Override
    public void visit(Step step) {
        String text = step.getText();
        if (text != null && KEYWORD.matcher(text.trim()).matches()) {
            count++;
            logger.debug("Krok ze słowem kluczowym: '{}'", text);
        }
    }

    /**
     * Zwraca liczbę kroków ze słowami kluczowymi odwiedzonych od rozpoczęcia
     * aktualnego scenariusza.
     *
     * @return liczba kroków ze słowami kluczowymi, zero dla pustego scenariusza
     */
    public int getResult() {
        return count;
    }
}