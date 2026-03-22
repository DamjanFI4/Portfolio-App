package model;

import jakarta.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
@NamedQuery(name=Artist.GET_ALL_ARTISTS, query = "SELECT a from Artist a")
public class Artist {

    public static final String GET_ALL_ARTISTS = "GetAllArtists";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "artist_seq")
    @SequenceGenerator(name = "artist_seq", sequenceName = "artist_seq", allocationSize = 1)

    private Long id;
    private String name;
    private String lastName;

    public Artist() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Transient
    // 1-1
    private Portfolio artistPortfolio;

    @Transient
    // n-m
    private List<Medium> artistMediums;

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;
        Artist artist = (Artist) obj;
        return Objects.equals(id, artist.id);
    }

    @Override
    public int hashCode(){
        return Objects.hashCode(id);
    }
}
