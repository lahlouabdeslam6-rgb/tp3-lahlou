package ma.emsi.lahlou.tp3lahlou.llm;

import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;

import java.io.StringReader;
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
        String texte = guide.conseiller(lieu, nombre);
        try (var lecteur = Json.createReader(new StringReader(texte))) {
            verifierResultat(lecteur.readObject(), nombre);
        }
        return texte;
    }

    private void verifierResultat(JsonObject resultat, int nombre) {
        JsonArray endroits = resultat.getJsonArray("endroits_a_visiter");
        if (resultat.size() != 3 || endroits == null || endroits.size() != nombre
                || resultat.getString("ville_ou_pays", "").isBlank()
                || resultat.getString("prix_moyen_repas", "").isBlank()) {
            throw new IllegalArgumentException("Structure du guide incorrecte.");
        }
        for (int i = 0; i < endroits.size(); i++) {
            if (endroits.getString(i).isBlank()) {
                throw new IllegalArgumentException("Nom de visite vide.");
            }
        }
    }
}
