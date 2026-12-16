package pl.put.poznan.transformer.logic.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.logic.visitor.ScenarioVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Scenariusz opisujący wymaganie funkcjonalne.
 * <p>
 * Scenariusz ma nagłówek (tytuł, aktorzy zewnętrzni, aktor systemowy) oraz
 * listę kroków najwyższego poziomu. Jest korzeniem struktury odwiedzanej przez
 * wizytatory (rola ObjectStructure we wzorcu Wizytator). Klasa jest mapowana
 * z JSON przez Jacksona, np.
 * {@code {"title": "...", "actors": [...], "systemActor": "...", "steps": [...]}}.
 */
public class Scenario implements ScenarioElement {

    /** Logger klasy. */
    private static final Logger logger = LoggerFactory.getLogger(Scenario.class);

    /** Tytuł scenariusza, np. "Dodanie książki". */
    private String title;

    /** Aktorzy zewnętrzni biorący udział w scenariuszu. */
    private List<String> actors = new ArrayList<>();

    /** Aktor systemowy, np. "System". */
    private String systemActor;

    /** Kroki najwyższego poziomu w kolejności wykonania; pusta lista dla pustego scenariusza. */
    private List<Step> steps = new ArrayList<>();

    /**
     * Tworzy pusty scenariusz. Konstruktor potrzebny Jacksonowi do deserializacji.
     */
    public Scenario() {
    }

    /**
     * Tworzy scenariusz z podanym nagłówkiem i krokami.
     *
     * @param title       tytuł scenariusza
     * @param actors      aktorzy zewnętrzni; {@code null} jest zamieniany na pustą listę
     * @param systemActor aktor systemowy
     * @param steps       kroki najwyższego poziomu; {@code null} jest zamieniany na pustą listę
     */
    public Scenario(String title, List<String> actors, String systemActor, List<Step> steps) {
        this.title = title;
        setActors(actors);
        this.systemActor = systemActor;
        setSteps(steps);
    }

    /**
     * Przyjmuje wizytatora: odwiedza scenariusz, a potem przekazuje wizytatora
     * kolejno do wszystkich kroków najwyższego poziomu (kroki przekazują go dalej
     * do swoich pod-kroków).
     *
     * @param visitor wizytator wykonujący operację na scenariuszu
     */
    @Override
    public void accept(ScenarioVisitor visitor) {
        logger.debug("Odwiedzanie scenariusza '{}' (kroków najwyższego poziomu: {})", title, steps.size());
        visitor.visit(this);
        for (Step step : steps) {
            step.accept(visitor);
        }
    }

    /**
     * Zwraca tytuł scenariusza.
     *
     * @return tytuł scenariusza
     */
    public String getTitle() {
        return title;
    }

    /**
     * Ustawia tytuł scenariusza.
     *
     * @param title tytuł scenariusza
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Zwraca aktorów zewnętrznych.
     *
     * @return lista aktorów; pusta, gdy nie ma żadnego
     */
    public List<String> getActors() {
        return actors;
    }

    /**
     * Ustawia aktorów zewnętrznych.
     *
     * @param actors lista aktorów; {@code null} jest zamieniany na pustą listę
     */
    public void setActors(List<String> actors) {
        this.actors = actors != null ? actors : new ArrayList<>();
    }

    /**
     * Zwraca aktora systemowego.
     *
     * @return nazwa aktora systemowego
     */
    public String getSystemActor() {
        return systemActor;
    }

    /**
     * Ustawia aktora systemowego.
     *
     * @param systemActor nazwa aktora systemowego
     */
    public void setSystemActor(String systemActor) {
        this.systemActor = systemActor;
    }

    /**
     * Zwraca kroki najwyższego poziomu.
     *
     * @return lista kroków; pusta dla pustego scenariusza
     */
    public List<Step> getSteps() {
        return steps;
    }

    /**
     * Ustawia kroki najwyższego poziomu.
     *
     * @param steps lista kroków; {@code null} jest zamieniany na pustą listę
     */
    public void setSteps(List<Step> steps) {
        this.steps = steps != null ? steps : new ArrayList<>();
    }
}
