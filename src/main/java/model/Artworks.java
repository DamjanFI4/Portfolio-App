package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

import java.util.List;

@Entity
public class Artworks {
    @Id
    private long id;
    private String title;

    public long getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public void setId(long id){
        this.id=id;
    }
    public void setTitle(String title){
        this.title=title;
    }

    @Transient
    // m-1
    private Portfolio artworkPortfolio;

    @Transient
    // 1-m
    private List<Descriptors> artworkDescriptors;
}
