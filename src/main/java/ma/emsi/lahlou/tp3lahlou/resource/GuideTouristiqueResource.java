package ma.emsi.lahlou.tp3lahlou.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/guide")
public class GuideTouristiqueResource {
    /**
     * Renvoie le lieu reçu dans l’URL pour vérifier le paramètre de chemin.
     *
     * @param lieu ville ou pays
     * @return nom du lieu
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.TEXT_PLAIN)
    public String endroitsDeVisite(@PathParam("ville_ou_pays") String lieu) {
        return lieu;
    }
}
