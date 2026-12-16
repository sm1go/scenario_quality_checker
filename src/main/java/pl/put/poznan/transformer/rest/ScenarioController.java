package pl.put.poznan.transformer.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.transformer.logic.ScenarioService;
import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.model.Step;
import pl.put.poznan.transformer.rest.dto.CountResponse;
import pl.put.poznan.transformer.rest.dto.ActorCheckResponse;

import java.util.List;

/**
 * Kontroler REST udostępniający endpointy do analizy jakości scenariuszy.
 */
@RestController
@RequestMapping("/api/scenarios")
public class ScenarioController {

    private static final Logger logger = LoggerFactory.getLogger(ScenarioController.class);

    private final ScenarioService service;

    /**
     * Tworzy kontroler z wstrzykniętym serwisem analizy scenariuszy.
     *
     * @param service serwis obsługujący metryki scenariuszy
     */
    public ScenarioController(ScenarioService service) {
        this.service = service;
    }

    /**
     * Zlicza łączną liczbę kroków w przekazanym scenariuszu (łącznie z pod-scenariuszami).
     *
     * @param scenario scenariusz zdeserializowany z JSON
     * @return odpowiedź JSON z liczbą kroków
     */
    @PostMapping(
            value = "/steps-count",
            consumes = "application/json",
            produces = "application/json;charset=UTF-8"
    )
    public ResponseEntity<CountResponse> countSteps(@RequestBody Scenario scenario) {
        logger.info("Otrzymano żądanie POST /api/scenarios/steps-count");
        validateScenario(scenario);

        int stepsCount = service.countSteps(scenario);
        CountResponse response = new CountResponse(scenario.getTitle(), "steps-count", stepsCount);
        return ResponseEntity.ok(response);
    }

    /**
     * Zlicza liczbę kroków rozpoczynających się od słów kluczowych (IF, ELSE, FOR EACH).
     *
     * @param scenario scenariusz zdeserializowany z JSON
     * @return odpowiedź JSON z liczbą kroków ze słowami kluczowymi
     */
    @PostMapping(
            value = "/keywords-count",
            consumes = "application/json",
            produces = "application/json;charset=UTF-8"
    )
    public ResponseEntity<CountResponse> countKeywords(@RequestBody Scenario scenario) {
        logger.info("Otrzymano żądanie POST /api/scenarios/keywords-count");
        validateScenario(scenario);

        int keywordsCount = service.countKeywordSteps(scenario);
        CountResponse response = new CountResponse(scenario.getTitle(), "keywords-count", keywordsCount);
        return ResponseEntity.ok(response);
    }

    /**
     * Sprawdza, czy scenariusz ma tytuł i czy wszystkie jego kroki mają tekst.
     *
     * @param scenario sprawdzany scenariusz
     * @throws IllegalArgumentException gdy scenariusz jest pusty (null), nie ma tytułu
     *                                  lub któryś krok nie ma tekstu
     */
    private void validateScenario(Scenario scenario) {
        if (scenario == null) {
            throw new IllegalArgumentException("Ciało żądania JSON nie może być puste.");
        }
        if (scenario.getTitle() == null || scenario.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Brak wymaganego pola 'title' w scenariuszu.");
        }
        validateSteps(scenario.getSteps());
    }

    /**
     * Rekurencyjnie sprawdza, czy kroki i pod-kroki mają niepusty tekst.
     *
     * @param steps sprawdzane kroki; {@code null} jest pomijany
     * @throws IllegalArgumentException gdy krok jest pusty (null) lub nie ma tekstu
     */
    private void validateSteps(List<Step> steps) {
        if (steps == null) {
            return;
        }
        for (Step step : steps) {
            if (step == null || step.getText() == null || step.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Każdy krok scenariusza musi zawierać niepuste pole 'text'.");
            }
            validateSteps(step.getSubSteps());
        }
    }

    /**
     * Wyszukuje kroki, które nie rozpoczynają się od nazwy aktora.
     *
     * @param scenario scenariusz zdeserializowany z JSON
     * @return odpowiedź JSON z tytułem scenariusza i listą kroków bez aktora
     */
    @PostMapping(
            value = "/steps-without-actor",
            consumes = "application/json",
            produces = "application/json;charset=UTF-8"
    )
    public ResponseEntity<ActorCheckResponse> findStepsWithoutActor(@RequestBody Scenario scenario) {
        logger.info("Otrzymano żądanie POST /api/scenarios/steps-without-actor");
        validateScenario(scenario);

        return ResponseEntity.ok(new ActorCheckResponse(
                scenario.getTitle(), service.findStepsWithoutActor(scenario)));
    }
}
