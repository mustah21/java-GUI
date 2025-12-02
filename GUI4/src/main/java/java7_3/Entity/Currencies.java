package java7_2.Entity;


public class Currencies {

    private String abbreviation;
    private double rate;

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





