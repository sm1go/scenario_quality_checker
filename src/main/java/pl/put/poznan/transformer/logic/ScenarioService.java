package pl.put.poznan.transformer.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pl.put.poznan.transformer.logic.model.Scenario;
import pl.put.poznan.transformer.logic.visitor.StepCountVisitor;
import pl.put.poznan.transformer.logic.visitor.KeywordCountVisitor;
import pl.put.poznan.transformer.logic.visitor.ActorCheckVisitor;
import pl.put.poznan.transformer.rest.dto.ActorCheckResponse;
import java.util.List;

/**
 * Serwis aplikacyjny uruchamiający analizę jakości scenariuszy
 * z wykorzystaniem wzorca Wizytator.
 */
@Service
public class ScenarioService {

    private static final Logger logger = LoggerFactory.getLogger(ScenarioService.class);

    /**
     * Zlicza łączną liczbę kroków w scenariuszu (wraz ze wszystkimi pod-scenariuszami).
     *
     * @param scenario analizowany scenariusz
     * @return łączna liczba kroków
     */
    public int countSteps(Scenario scenario) {
        logger.debug("Uruchamianie StepCountVisitor dla scenariusza '{}'", scenario.getTitle());
        StepCountVisitor visitor = new StepCountVisitor();
        scenario.accept(visitor);
        int result = visitor.getResult();
        logger.info("Zliczono {} kroków w scenariuszu '{}'", result, scenario.getTitle());
        return result;
    }

    /**
     * Zlicza liczbę kroków rozpoczynających się od słów kluczowych (IF, ELSE, FOR EACH).
     *
     * @param scenario analizowany scenariusz
     * @return liczba kroków ze słowami kluczowymi
     */
    public int countKeywordSteps(Scenario scenario) {
        logger.debug("Uruchamianie KeywordCountVisitor dla scenariusza '{}'", scenario.getTitle());
        KeywordCountVisitor visitor = new KeywordCountVisitor();
        scenario.accept(visitor);
        int result = visitor.getResult();
        logger.info("Zliczono {} kroków ze słowami kluczowymi w scenariuszu '{}'", result, scenario.getTitle());
        return result;
    }
    /**
     * Wyszukuje kroki, które nie rozpoczynają się od nazwy aktora.
     *
     * @param scenario analizowany scenariusz
     * @return teksty niepoprawnych kroków
     */
    public List<String> findStepsWithoutActor(Scenario scenario) {
        logger.debug("Uruchamianie ActorCheckVisitor dla scenariusza '{}'", scenario.getTitle());
        ActorCheckVisitor visitor = new ActorCheckVisitor();
        scenario.accept(visitor);
        List<String> result = visitor.getResult();
        logger.info("Znaleziono {} kroków bez aktora w scenariuszu '{}'", result.size(), scenario.getTitle());
        return result;
    }
}
