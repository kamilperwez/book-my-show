package dev.kamil.BookMyShow.entity;

import dev.kamil.BookMyShow.entity.constants.Features;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.List;
@Entity
public class Movie extends BaseModel{
    private String title;
    @Enumerated(EnumType.ORDINAL)
    @ElementCollection
    private List<Features> featuresList;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Features> getFeaturesList() {
        return featuresList;
    }

    public void setFeaturesList(List<Features> featuresList) {
        this.featuresList = featuresList;
    }
}
