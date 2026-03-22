package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import java.util.List;

@Entity
public class Descriptors {
    @Id
    private long id;
    private String tags;

    public long getId(){
        return id;
    }
    public String getTags(){
        return tags;
    }
    public void setId(long id){
        this.id=id;
    }
    public void setTags(String tags){
        this.tags=tags;
    }

    @Transient
    // n-m
    private List<Artworks> descriptorArtworks;
}
