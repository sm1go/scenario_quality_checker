package pl.put.poznan.transformer.logic.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testy deserializacji scenariusza z JSON do modelu obiektowego
 * ({@link Scenario} i {@link Step}) zwykłym {@link ObjectMapper} Jacksona.
 * Dane wejściowe to przykład "Dodanie książki" z pliku
 * {@code scenarios/dodanie-ksiazki.json}.
 */
class ScenarioDeserializationTest {

    private ObjectMapper mapper;
    private Scenario scenario;

    @BeforeEach
    void setUp() throws Exception {
        mapper = new ObjectMapper();
        try (InputStream json = getClass().getResourceAsStream("/scenarios/dodanie-ksiazki.json")) {
            scenario = mapper.readValue(json, Scenario.class);
        }
    }

    @Test
    void readsScenarioHeader() {
        assertEquals("Dodanie książki", scenario.getTitle());
        assertEquals(List.of("Bibliotekarz"), scenario.getActors());
        assertEquals("System", scenario.getSystemActor());
    }

    @Test
    void readsSixTopLevelSteps() {
        assertEquals(6, scenario.getSteps().size());
    }

    @Test
    void readsIfStepWithThreeSubSteps() {
        Step ifStep = scenario.getSteps().get(3);

        assertEquals("IF: Bibliotekarz pragnie dodać egzemplarze książki", ifStep.getText());
        assertEquals(3, ifStep.getSubSteps().size());
    }

    @Test
    void readsForEachStepWithFourSubSteps() {
        Step forEachStep = scenario.getSteps().get(3).getSubSteps().get(2);

        assertEquals("FOR EACH egzemplarz:", forEachStep.getText());
        assertEquals(4, forEachStep.getSubSteps().size());
    }

    @Test
    void stepWithoutSubStepsHasEmptyList() {
        Step firstStep = scenario.getSteps().get(0);

        assertNotNull(firstStep.getSubSteps());
        assertTrue(firstStep.getSubSteps().isEmpty());
    }

    @Test
    void scenarioWithoutStepsHasEmptyList() throws Exception {
        String json = "{\"title\": \"Pusty\", \"actors\": [], \"systemActor\": \"System\", \"steps\": []}";

        Scenario emptyScenario = mapper.readValue(json, Scenario.class);

        assertNotNull(emptyScenario.getSteps());
        assertTrue(emptyScenario.getSteps().isEmpty());
    }
}
