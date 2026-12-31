package dev.kamil.BookMyShow.entity;

import java.util.List;

public class Movie extends BaseModel{
    private String title;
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
