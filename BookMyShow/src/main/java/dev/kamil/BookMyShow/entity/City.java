package dev.kamil.BookMyShow.entity;

import java.util.List;

public class City extends BaseModel{
    private String cityName;
    private List<Theatre> theatreList;

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public List<Theatre> getTheatreList() {
        return theatreList;
    }

    public void setTheatreList(List<Theatre> theatreList) {
        this.theatreList = theatreList;
    }
}
