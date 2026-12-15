package pl.put.poznan.transformer.rest.dto;

import java.util.List;

/**
 * Odpowiedź JSON z listą kroków, które nie rozpoczynają się od aktora.
 */
public class ActorCheckResponse {

    private final String scenarioTitle;
    private final List<String> steps;

    /**
     * Tworzy odpowiedź.
     *
     * @param scenarioTitle tytuł analizowanego scenariusza
     * @param steps         teksty kroków bez aktora
     */
    public ActorCheckResponse(String scenarioTitle, List<String> steps) {
        this.scenarioTitle = scenarioTitle;
        this.steps = steps;
    }

    /**
     * Zwraca tytuł scenariusza.
     *
     * @return tytuł scenariusza
     */
    public String getScenarioTitle() {
        return scenarioTitle;
    }

    /**
     * Zwraca kroki bez aktora.
     *
     * @return lista tekstów kroków
     */
    public List<String> getSteps() {
        return steps;
    }
}
