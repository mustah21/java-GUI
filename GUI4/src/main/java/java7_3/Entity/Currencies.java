package java7_3.Entity;

import jakarta.persistence.*;

@Entity
@Table(name ="currencies")

public class Currencies {

    @Id
    @Column(name = "abbreviation")
    private String abbreviation;

    @Column(name = "rate")
    private double rate;

    public Currencies() {
    }

    public Currencies(String abbreviation, double rate) {
        this.abbreviation = abbreviation;
        this.rate = rate;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }


}





