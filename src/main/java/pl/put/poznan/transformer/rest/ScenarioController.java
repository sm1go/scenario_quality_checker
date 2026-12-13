package pl.put.poznan.transformer.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.put.poznan.transformer.rest.dto.CountResponse;

import java.util.Map;

/**
 * Kontroler REST udostepniajacy endpointy do analizy jakosci scenariuszy.
 */
@RestController
@RequestMapping("/api/scenarios")
public class ScenarioController {

    private static final Logger logger = LoggerFactory.getLogger(ScenarioController.class);

    /**
     * Zlicza laczna liczbe krokow w przekazanym scenariuszu (lacznie z pod-scenariuszami).
     *
     * @param scenarioPayload dane scenariusza w formacie JSON
     * @return odpowiedz JSON z liczba krokow
     */
    @PostMapping(value = "/steps-count", consumes = "application/json", produces = "application/json")
    public ResponseEntity<CountResponse> countSteps(@RequestBody Map<String, Object> scenarioPayload) {
        logger.info("Otrzymano zadanie POST /api/scenarios/steps-count");
        validatePayload(scenarioPayload);

        String title = String.valueOf(scenarioPayload.get("title"));
        logger.debug("Analiza liczby krokow dla scenariusza: {}", title);

        // TODO: podpiac model Scenario oraz logike zliczania krokow (PB #2)
        int stepsCount = 0;

        CountResponse response = new CountResponse(title, "steps-count", stepsCount);
        return ResponseEntity.ok(response);
    }

    /**
     * Zlicza liczbe krokow rozpoczynajacych sie od slow kluczowych (IF, ELSE, FOR EACH).
     *
     * @param scenarioPayload dane scenariusza w formacie JSON
     * @return odpowiedz JSON z liczba krokow ze slowami kluczowymi
     */
    @PostMapping(value = "/keywords-count", consumes = "application/json", produces = "application/json")
    public ResponseEntity<CountResponse> countKeywords(@RequestBody Map<String, Object> scenarioPayload) {
        logger.info("Otrzymano zadanie POST /api/scenarios/keywords-count");
        validatePayload(scenarioPayload);

        String title = String.valueOf(scenarioPayload.get("title"));
        logger.debug("Analiza slow kluczowych dla scenariusza: {}", title);

        // TODO: podpiac model Scenario oraz logike zliczania slow kluczowych (PB #3)
        int keywordsCount = 0;

        CountResponse response = new CountResponse(title, "keywords-count", keywordsCount);
        return ResponseEntity.ok(response);
    }

    private void validatePayload(Map<String, Object> payload) {
        if (payload == null || payload.isEmpty()) {
            throw new IllegalArgumentException("Cialo zadania JSON nie moze byc puste.");
        }
        if (!payload.containsKey("title") || payload.get("title") == null
                || payload.get("title").toString().trim().isEmpty()) {
            throw new IllegalArgumentException("Brak wymaganego pola 'title' w scenariuszu.");
        }
        if (!payload.containsKey("steps") || payload.get("steps") == null) {
            throw new IllegalArgumentException("Brak wymaganego pola 'steps' w scenariuszu.");
        }
    }
}
