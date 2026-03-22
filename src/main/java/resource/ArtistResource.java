package resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.Artist;
import service.ArtistService;

import java.util.List;

@Path("/artist")
public class ArtistResource {

    @Inject
    ArtistService artistService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/addArtist")
    public Response addArtist(Artist artist){
        artistService.createArtist(artist);
        return Response.ok().build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/getAllArtists")
    public Response getAllArtists(){
        List<Artist> artists = artistService.getAllArtists();
        return Response.ok(artists).build();
    }
}
