package pl.put.poznan.transformer.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pl.put.poznan.transformer.app.TextTransformerApplication;

import java.io.InputStream;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = TextTransformerApplication.class)
@AutoConfigureMockMvc
class ScenarioActorCheckControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsStepsWithoutActorForBookExample() throws Exception {
        try (InputStream json = getClass().getResourceAsStream("/scenarios/dodanie-ksiazki.json")) {
            mockMvc.perform(post("/api/scenarios/steps-without-actor")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json.readAllBytes()))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.steps.length()").value(2))
                    .andExpect(jsonPath("$.steps[0]").value("Wyświetla się formularz."))
                    .andExpect(jsonPath("$.steps[1]").value("FOR EACH egzemplarz:"));
        }
    }
}