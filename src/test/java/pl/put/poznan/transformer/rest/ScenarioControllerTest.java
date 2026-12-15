package pl.put.poznan.transformer.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pl.put.poznan.transformer.app.TextTransformerApplication;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testy integracyjne warstwy REST dla kontrolera ScenarioController
 * oraz globalnej obslugi bledow.
 */
@SpringBootTest(classes = TextTransformerApplication.class)
@AutoConfigureMockMvc
class ScenarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnStepsCountForValidScenario() throws Exception {
        String validJson = "{\"title\": \"Dodanie ksiazki\", \"steps\":[{\"text\": \"Bibliotekarz wybiera opcje\"}]}";

        mockMvc.perform(post("/api/scenarios/steps-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scenarioTitle").value("Dodanie ksiazki"))
                .andExpect(jsonPath("$.metric").value("steps-count"))
                .andExpect(jsonPath("$.count").value(1));
    }

    @Test
    void shouldReturnKeywordsCountForValidScenario() throws Exception {
        String validJson = "{\"title\": \"Dodanie ksiazki\", \"steps\": ["
                + "{\"text\": \"Bibliotekarz wybiera opcje\"},"
                + "{\"text\": \"IF: warunek\", \"subSteps\": [{\"text\": \"FOR EACH element:\"}]}]}";

        mockMvc.perform(post("/api/scenarios/keywords-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scenarioTitle").value("Dodanie ksiazki"))
                .andExpect(jsonPath("$.metric").value("keywords-count"))
                .andExpect(jsonPath("$.count").value(2));
    }

    @Test
    void shouldReturnBadRequestWhenTitleIsMissing() throws Exception {
        String missingTitleJson = "{\"steps\": []}";

        mockMvc.perform(post("/api/scenarios/steps-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(missingTitleJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void shouldReturnBadRequestWhenStepsAreMissing() throws Exception {
        String missingStepsJson = "{\"title\": \"Dodanie ksiazki\"}";

        mockMvc.perform(post("/api/scenarios/keywords-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(missingStepsJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void shouldReturnBadRequestForMalformedJson() throws Exception {
        String malformedJson = "{niepoprawny json";

        mockMvc.perform(post("/api/scenarios/steps-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(malformedJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
