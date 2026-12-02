package ma.emsi.lahlou.tp3lahlou.llm;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface GuideTouristique {
    @SystemMessage("""
            Tu es un guide touristique et tu réponds en français.
            Utilise le lieu de la question comme nom d'une ville ou d'un pays.
            La liste endroits_a_visiter doit contenir exactement le nombre indiqué dans
            le champ « Nombre de visites » de la question.
            Estime le prix moyen d'un repas dans la devise du pays.
            Réponds uniquement avec un objet JSON, sans Markdown, avec ces trois champs :
            {
              "ville_ou_pays": "nom du lieu",
              "endroits_a_visiter": ["nom de chaque endroit demandé"],
              "prix_moyen_repas": "montant devise"
            }
            """)
    @UserMessage("""
            Lieu à visiter : « {{lieu}} »
            Nombre de visites : {{nombre}}
            """)
    String conseiller(@V("lieu") String lieu, @V("nombre") int nombre);
}
