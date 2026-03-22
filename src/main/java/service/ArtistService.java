package service;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import model.Artist;
import java.util.List;

@Dependent
public class ArtistService {

    @Inject
    EntityManager em;

    @Transactional
    public Artist createArtist(Artist artist){
        return em.merge(artist);
    }

    public List<Artist> getAllArtists(){
        return em.createNamedQuery(Artist.GET_ALL_ARTISTS, Artist.class).getResultList();
    }
}
