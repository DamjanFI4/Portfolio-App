package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import java.util.List;

@Entity
public class Portfolio {
    @Id
    private Long id;
    private int noOfArtworks;

    public long getId(){
        return id;
    }
    public int getNoOfArtworks(){
        return noOfArtworks;
    }
    public void setNoOfArtworks(int noOfArtworks){
        this.noOfArtworks=noOfArtworks;
    }
    public void setId(long id){
        this.id=id;
    }


    @Transient
    // 1-1
    private Artist portfolioArtist;

    @Transient
    // 1-m
    private List<Artworks> portfolioArtworks;
}
