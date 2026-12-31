package dev.kamil.BookMyShow.entity;

import java.util.List;

public class Theatre extends BaseModel{
    private String theatreName;
    private String address;
    private List<Auditorium> auditoriumList;

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Auditorium> getAuditoriumList() {
        return auditoriumList;
    }

    public void setAuditoriumList(List<Auditorium> auditoriumList) {
        this.auditoriumList = auditoriumList;
    }
}
