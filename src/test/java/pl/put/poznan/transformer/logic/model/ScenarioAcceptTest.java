package pl.put.poznan.transformer.logic.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testy przechodzenia wizytatora po strukturze scenariusza przez metody
 * {@code accept} klas {@link Scenario} i {@link Step}. Używa prostego
 * wizytatora testowego, który zapamiętuje wywołania metod {@code visit}.
 */
class ScenarioAcceptTest {

    /**
     * Wizytator testowy: liczy odwiedziny scenariusza i zapisuje teksty
     * odwiedzonych kroków w kolejności odwiedzin.
     */
    private static class RecordingVisitor implements ScenarioVisitor {

        /** Liczba wywołań {@code visit(Scenario)}. */
        private int scenarioVisits = 0;

        /** Teksty kroków w kolejności wywołań {@code visit(Step)}. */
        private final List<String> visitedSteps = new ArrayList<>();

        @Override
        public void visit(Scenario scenario) {
            scenarioVisits++;
        }

        @Override
        public void visit(Step step) {
            visitedSteps.add(step.getText());
        }
    }

    private Scenario scenario;
    private RecordingVisitor visitor;

    @BeforeEach
    void setUp() throws Exception {
        try (InputStream json = getClass().getResourceAsStream("/scenarios/dodanie-ksiazki.json")) {
            scenario = new ObjectMapper().readValue(json, Scenario.class);
        }
        visitor = new RecordingVisitor();
    }

    @Test
    void visitsScenarioOnce() {
        scenario.accept(visitor);

        assertEquals(1, visitor.scenarioVisits);
    }

    @Test
    void visitsAllThirteenSteps() {
        scenario.accept(visitor);

        assertEquals(13, visitor.visitedSteps.size());
    }

    @Test
    void visitsParentStepBeforeItsSubSteps() {
        List<String> expected = List.of(
                "Bibliotekarz wybiera opcje dodania nowej pozycji książkowej",
                "Wyświetla się formularz.",
                "Bibliotekarz podaje dane książki.",
                "IF: Bibliotekarz pragnie dodać egzemplarze książki",
                "Bibliotekarz wybiera opcję definiowania egzemplarzy",
                "System prezentuje zdefiniowane egzemplarze",
                "FOR EACH egzemplarz:",
                "Bibliotekarz wybiera opcję dodania egzemplarza",
                "System prosi o podanie danych egzemplarza",
                "Bibliotekarz podaje dane egzemplarza i zatwierdza.",
                "System informuje o poprawnym dodaniu egzemplarza i prezentuje zaktualizowaną listę egzemplarzy.",
                "Bibliotekarz zatwierdza dodanie książki.",
                "System informuje o poprawnym dodaniu książki.");

        scenario.accept(visitor);

        assertEquals(expected, visitor.visitedSteps);
    }

    @Test
    void emptyScenarioVisitsNoSteps() {
        Scenario emptyScenario = new Scenario("Pusty", List.of(), "System", List.of());

        emptyScenario.accept(visitor);

        assertEquals(1, visitor.scenarioVisits);
        assertEquals(0, visitor.visitedSteps.size());
    }
}
