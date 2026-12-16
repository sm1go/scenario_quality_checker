package pl.put.poznan.transformer.rest.dto;

/**
 * Odpowiedz JSON zawierajaca wynik metryki zliczajacej dla scenariusza.
 */
public class CountResponse {

    private String scenarioTitle;
    private String metric;
    private int count;

    /**
     * Konstruktor bezargumentowy wymagany przez Jacksona.
     */
    public CountResponse() {
    }

    /**
     * Tworzy obiekt odpowiedzi z wynikiem obliczen.
     *
     * @param scenarioTitle tytul analizowanego scenariusza
     * @param metric        nazwa metryki (np. "steps-count")
     * @param count         obliczona wartosc liczbowa
     */
    public CountResponse(String scenarioTitle, String metric, int count) {
        this.scenarioTitle = scenarioTitle;
        this.metric = metric;
        this.count = count;
    }

    /**
     * Zwraca tytul scenariusza.
     *
     * @return tytul analizowanego scenariusza
     */
    public String getScenarioTitle() {
        return scenarioTitle;
    }

    /**
     * Ustawia tytul scenariusza.
     *
     * @param scenarioTitle tytul analizowanego scenariusza
     */
    public void setScenarioTitle(String scenarioTitle) {
        this.scenarioTitle = scenarioTitle;
    }

    /**
     * Zwraca nazwe metryki.
     *
     * @return nazwa metryki
     */
    public String getMetric() {
        return metric;
    }

    /**
     * Ustawia nazwe metryki.
     *
     * @param metric nazwa metryki
     */
    public void setMetric(String metric) {
        this.metric = metric;
    }

    /**
     * Zwraca wynik zliczania.
     *
     * @return obliczona wartosc
     */
    public int getCount() {
        return count;
    }

    /**
     * Ustawia wynik zliczania.
     *
     * @param count obliczona wartosc
     */
    public void setCount(int count) {
        this.count = count;
    }
}
