package pl.put.poznan.transformer.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pl.put.poznan.transformer.app.TextTransformerApplication;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testy integracyjne warstwy REST dla kontrolera ScenarioController
 * oraz globalnej obsługi błędów.
 */
@SpringBootTest(classes = TextTransformerApplication.class)
@AutoConfigureMockMvc
class ScenarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCountAllStepsInBookExampleScenario() throws Exception {
        String bookScenarioJson = loadScenarioJson("/scenarios/dodanie-ksiazki.json");

        mockMvc.perform(post("/api/scenarios/steps-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .characterEncoding("UTF-8")
                        .content(bookScenarioJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scenarioTitle").value("Dodanie książki"))
                .andExpect(jsonPath("$.metric").value("steps-count"))
                .andExpect(jsonPath("$.count").value(13));
    }

    @Test
    void shouldReturnZeroStepsForEmptyStepsList() throws Exception {
        String emptyStepsJson = "{\"title\": \"Pusty scenariusz\", \"actors\": [], \"systemActor\": \"System\", \"steps\": []}";

        mockMvc.perform(post("/api/scenarios/steps-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .characterEncoding("UTF-8")
                        .content(emptyStepsJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scenarioTitle").value("Pusty scenariusz"))
                .andExpect(jsonPath("$.metric").value("steps-count"))
                .andExpect(jsonPath("$.count").value(0));
    }

    @Test
    void shouldReturnKeywordsEndpointResponseForValidScenario() throws Exception {
        String bookScenarioJson = loadScenarioJson("/scenarios/dodanie-ksiazki.json");

        mockMvc.perform(post("/api/scenarios/keywords-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .characterEncoding("UTF-8")
                        .content(bookScenarioJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scenarioTitle").value("Dodanie książki"))
                .andExpect(jsonPath("$.metric").value("keywords-count"))
                // TODO: zmienić na 2 po podpięciu KeywordCountVisitor (PB #3)
                .andExpect(jsonPath("$.count").value(0));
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
    void shouldReturnBadRequestWhenStepTextIsMissing() throws Exception {
        String invalidStepJson = "{\"title\": \"Błędny krok\", \"steps\": [{}]}";

        mockMvc.perform(post("/api/scenarios/steps-count")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidStepJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").exists());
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

    private String loadScenarioJson(String resourcePath) throws Exception {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IllegalStateException("Brak pliku zasobu testowego: " + resourcePath);
            }
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
