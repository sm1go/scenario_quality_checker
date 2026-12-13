package pl.put.poznan.transformer.rest.dto;


public class CountResponse {

    private String scenarioTitle;
    private String metric;
    private int count;


    public CountResponse() {
    }

  
    public CountResponse(String scenarioTitle, String metric, int count) {
        this.scenarioTitle = scenarioTitle;
        this.metric = metric;
        this.count = count;
    }

    public String getScenarioTitle() {
        return scenarioTitle;
    }

    public void setScenarioTitle(String scenarioTitle) {
        this.scenarioTitle = scenarioTitle;
    }

    public String getMetric() {
        return metric;
    }

    public void setMetric(String metric) {
        this.metric = metric;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
