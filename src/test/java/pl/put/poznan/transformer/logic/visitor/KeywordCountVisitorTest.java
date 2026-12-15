package pl.put.poznan.transformer.logic.visitor;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KeywordCountVisitorTest {

    @Test
    void returnsZeroForAnEmptyScenario() {
        assertEquals(0, countKeywords(new Scenario()));
    }

    @Test
    void countsIfElseAndForEach() {
        Step ifStep = new Step("IF: warunek", List.of(new Step("FOR EACH element:")));
        Step elseStep = new Step("ELSE");

        assertEquals(3, countKeywords(scenarioWith(ifStep, elseStep)));
    }

    @Test
    void ignoresStepsWithoutKeywordAtTheBeginning() {
        Step step = new Step("System sprawdza, IF warunek jest spełniony");

        assertEquals(0, countKeywords(scenarioWith(step, new Step("IFFY nie jest słowem kluczowym"))));
    }

    @Test
    void countsTwoKeywordsInTheBookExample() throws IOException {
        try (InputStream json = getClass().getResourceAsStream("/scenarios/dodanie-ksiazki.json")) {
            Scenario scenario = new ObjectMapper().readValue(json, Scenario.class);

            assertEquals(2, countKeywords(scenario));
        }
    }

    @Test
    void restartsCountingWhenReusedForAnotherScenario() {
        KeywordCountVisitor visitor = new KeywordCountVisitor();

        scenarioWith(new Step("IF: x")).accept(visitor);
        assertEquals(1, visitor.getResult());

        new Scenario().accept(visitor);
        assertEquals(0, visitor.getResult());
    }

    private static Scenario scenarioWith(Step... steps) {
        Scenario scenario = new Scenario();
        scenario.setSteps(List.of(steps));
        return scenario;
    }

    private static int countKeywords(Scenario scenario) {
        KeywordCountVisitor visitor = new KeywordCountVisitor();
        scenario.accept(visitor);
        return visitor.getResult();
    }
}