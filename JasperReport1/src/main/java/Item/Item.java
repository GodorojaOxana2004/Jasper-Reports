package Item;


import java.util.Date;

public class Item {
    private String country;
    private String name;

    private String date;


    public Item(){
    }


    public String getDATE() {
        return date;
    }

    public String getNAME() {
        return name;
    }

    public String getCOUNTRY() {
        return this.country;
    }

    public void setCountry(String country) {
        this.country = country;
    }


    public void setDate(Date date) {
        this.date = String.valueOf(date);
    }

    public void setName(String name) {
        this.name = name;
    }
}