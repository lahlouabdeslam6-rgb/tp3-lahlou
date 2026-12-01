package ma.emsi.lahlou.tp3lahlou.llm;

import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.json.Json;

import java.time.Duration;

@ApplicationScoped
public class LlmClient {
    private GuideTouristique guide;

    @PostConstruct
    void initialiser() {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            return;
        }

        var modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.2)
                .responseFormat(ResponseFormat.JSON)
                .timeout(Duration.ofSeconds(45))
                .maxRetries(0)
                .build();
        guide = AiServices.builder(GuideTouristique.class).chatModel(modele).build();
    }

    public boolean estDisponible() {
        return guide != null;
    }

    public String demander(String lieu, int nombre) {
        String demande = Json.createObjectBuilder()
                .add("ville_ou_pays", lieu)
                .add("nombre_de_visites", nombre)
                .build()
                .toString();
        return guide.conseiller(demande);
    }
}
