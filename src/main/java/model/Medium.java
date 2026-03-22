package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import java.util.List;

@Entity
public class Medium {
    @Id
    private long id;
    private String type;

    public long getId(){
        return id;
    }
    public String getType(){
        return type;
    }
    public void setId(long id){
        this.id=id;
    }
    public void setType(String type){
        this.type=type;
    }

    @Transient
    // n-m
    private List<Artist> mediumArtist;

}
