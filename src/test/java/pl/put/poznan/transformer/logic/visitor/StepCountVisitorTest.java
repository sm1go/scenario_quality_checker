package pl.put.poznan.transformer.logic.visitor;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StepCountVisitorTest {

    @Test
    void returnsZeroForAnEmptyScenario() {
        assertEquals(0, countSteps(new Scenario()));
    }

    @Test
    void countsEveryOccurrenceOfARepeatedStep() {
        Step repeated = new Step("Bibliotekarz potwierdza dane");

        assertEquals(3, countSteps(scenarioWith(repeated, new Step("System zapisuje dane"), repeated)));
    }

    @Test
    void countsNestedKeywordStepsAndTheirChildren() {
        Step forEach = new Step("FOR EACH egzemplarz", List.of(new Step("System zapisuje egzemplarz")));
        Step ifStep = new Step("IF książka ma egzemplarze", List.of(forEach, new Step("System pokazuje status")));
        Step elseStep = new Step("ELSE", List.of(new Step("System prosi o dodanie egzemplarza")));

        assertEquals(6, countSteps(scenarioWith(ifStep, elseStep)));
    }

    @Test
    void countsThirteenStepsInTheBookExample() throws IOException {
        try (InputStream json = getClass().getResourceAsStream("/scenarios/dodanie-ksiazki.json")) {
            Scenario scenario = new ObjectMapper().readValue(json, Scenario.class);

            assertEquals(13, countSteps(scenario));
        }
    }

    @Test
    void restartsCountingWhenReusedForAnotherScenario() {
        StepCountVisitor visitor = new StepCountVisitor();

        scenarioWith(new Step("System zapisuje dane")).accept(visitor);
        assertEquals(1, visitor.getResult());

        new Scenario().accept(visitor);
        assertEquals(0, visitor.getResult());
    }

    private static Scenario scenarioWith(Step... steps) {
        Scenario scenario = new Scenario();
        scenario.setSteps(List.of(steps));
        return scenario;
    }

    private static int countSteps(Scenario scenario) {
        StepCountVisitor visitor = new StepCountVisitor();
        scenario.accept(visitor);
        return visitor.getResult();
    }
}
