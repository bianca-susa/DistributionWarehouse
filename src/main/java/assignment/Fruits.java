package assignment;

import java.util.Objects;

public class Fruits extends Category{
    private String nutritionalQuality;

    public Fruits(String nutritionalQuality) {
        this.nutritionalQuality = nutritionalQuality;
    }

    public String getNutritionalQuality() {
        return nutritionalQuality;
    }

    public void setNutritionalQuality(String nutritionalQuality) {
        this.nutritionalQuality = nutritionalQuality;
    }

    @Override
    public String toString() {
        return "Fruits," + nutritionalQuality;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Fruits fruits = (Fruits) o;
        return Objects.equals(nutritionalQuality, fruits.nutritionalQuality);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nutritionalQuality);
    }
}
