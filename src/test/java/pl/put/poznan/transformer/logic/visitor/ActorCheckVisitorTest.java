package pl.put.poznan.transformer.logic.visitor;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ActorCheckVisitorTest {

    @Test
    void returnsEmptyListWhenAllStepsStartWithActor() {
        Step ifStep = new Step("IF: Bibliotekarz chce", List.of(new Step("System zapisuje")));

        assertEquals(List.of(), check(ifStep, new Step("ELSE")));
    }

    @Test
    void returnsInvalidStepsFromEveryLevel() {
        Step nested = new Step("Wyświetla się formularz.");
        Step forEach = new Step("FOR EACH egzemplarz:", List.of(nested));

        assertEquals(List.of("FOR EACH egzemplarz:", "Wyświetla się formularz."), check(forEach));
    }

    @Test
    void requiresWholeActorName() {
        assertEquals(List.of("Systemowy komunikat znika"), check(new Step("Systemowy komunikat znika")));
    }

    private static List<String> check(Step... steps) {
        ActorCheckVisitor visitor = new ActorCheckVisitor();
        new Scenario("Test", List.of("Bibliotekarz"), "System", List.of(steps)).accept(visitor);
        return visitor.getResult();
    }
}
