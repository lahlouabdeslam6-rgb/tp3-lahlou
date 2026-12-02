package ma.emsi.lahlou.tp3lahlou.resource;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.lahlou.tp3lahlou.llm.LlmClient;

@Path("/guide")
@RequestScoped
public class GuideTouristiqueResource {
    @Inject
    private LlmClient client;

    /**
     * Renvoie en JSON les endroits à visiter et une estimation du prix d’un repas.
     *
     * @param lieu ville ou pays à visiter
     * @param nb nombre de visites demandé, deux par défaut
     * @return les renseignements touristiques ou une erreur HTTP au format JSON
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response endroitsDeVisite(@PathParam("ville_ou_pays") String lieu,
                                     @DefaultValue("2") @QueryParam("nb") String nb) {
        if (lieu.isBlank()) {
            return erreur(Response.Status.BAD_REQUEST, "Indiquez une ville ou un pays.");
        }

        int nombre;
        try {
            nombre = Integer.parseInt(nb);
        } catch (NumberFormatException e) {
            return erreur(Response.Status.BAD_REQUEST, "nb doit être un entier positif.");
        }
        if (nombre < 1) {
            return erreur(Response.Status.BAD_REQUEST, "nb doit être un entier positif.");
        }
        if (!client.estDisponible()) {
            return erreur(Response.Status.SERVICE_UNAVAILABLE, "La variable GEMINI_KEY est absente.");
        }

        try {
            String texte = client.demander(lieu.strip(), nombre);
            return Response.ok(texte, MediaType.APPLICATION_JSON_TYPE).build();
        } catch (RuntimeException e) {
            return erreur(Response.Status.BAD_GATEWAY, "Gemini n’a pas fourni une réponse utilisable.");
        }
    }

    private Response erreur(Response.Status statut, String message) {
        JsonObject erreur = Json.createObjectBuilder().add("erreur", message).build();
        return Response.status(statut).entity(erreur).build();
    }
}
