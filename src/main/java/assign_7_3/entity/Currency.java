package assign_7_3.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Currency")
public class Currency {

    @Id
    private String abbreviation;

    private String name;
    private double rate;

    public Currency(String abbreviation, String name, double rate) {
        this.abbreviation = abbreviation;
        this.name = name;
        this.rate = rate;
    }

    public Currency() {
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public String toString() {
        return abbreviation;
    }
}
