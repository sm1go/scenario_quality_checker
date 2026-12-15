package pl.put.poznan.transformer.logic.visitor;

import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Wyszukuje kroki, które nie rozpoczynają się od nazwy aktora (zewnętrznego
 * lub systemowego). Początkowe słowo kluczowe jest pomijane.
 */
public final class ActorCheckVisitor implements ScenarioVisitor {

    /** Słowo kluczowe na początku kroku wraz z opcjonalnym dwukropkiem. */
    private static final Pattern KEYWORD_PREFIX =
            Pattern.compile("^(IF|ELSE|FOR EACH)(?![\\p{L}\\p{N}_])\\s*:?\\s*");

    private final List<String> actors = new ArrayList<>();
    private final List<String> invalidSteps = new ArrayList<>();

    /**
     * Rozpoczyna analizę i zapamiętuje aktorów scenariusza.
     *
     * @param scenario analizowany scenariusz
     */
    @Override
    public void visit(Scenario scenario) {
        actors.clear();
        invalidSteps.clear();
        for (String actor : scenario.getActors()) {
            addActor(actor);
        }
        addActor(scenario.getSystemActor());
    }

    /**
     * Dodaje krok do wyniku, jeśli nie zaczyna się od aktora. Krok złożony
     * z samego słowa kluczowego (np. "ELSE") nie opisuje czynności, więc jest pomijany.
     *
     * @param step odwiedzany krok
     */
    @Override
    public void visit(Step step) {
        String text = step.getText();
        if (text == null) {
            return;
        }
        String action = KEYWORD_PREFIX.matcher(text.trim()).replaceFirst("");
        if (!action.isEmpty() && actors.stream().noneMatch(actor -> startsWithActor(action, actor))) {
            invalidSteps.add(text);
        }
    }

    /**
     * Zwraca kroki bez aktora w kolejności występowania.
     *
     * @return niemodyfikowalna kopia listy; pusta, gdy wszystkie kroki są poprawne
     */
    public List<String> getResult() {
        return Collections.unmodifiableList(new ArrayList<>(invalidSteps));
    }

    private void addActor(String actor) {
        if (actor != null && !actor.trim().isEmpty()) {
            actors.add(actor.trim());
        }
    }

    private static boolean startsWithActor(String action, String actor) {
        return action.startsWith(actor)
                && (action.length() == actor.length()
                || !Character.isLetterOrDigit(action.charAt(actor.length())));
    }
}
