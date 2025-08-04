package assignment;

import java.util.Objects;

public class Vegetables extends Category{
    private String nutritionalQuality;

    private String producer;

    public Vegetables(String nutritionalQuality, String producer) {
        this.nutritionalQuality = nutritionalQuality;
        this.producer = producer;
    }

    public String getNutritionalQuality() {
        return nutritionalQuality;
    }

    public void setNutritionalQuality(String nutritionalQuality) {
        this.nutritionalQuality = nutritionalQuality;
    }

    public String getProducer() {
        return producer;
    }

    public void setProducer(String producer) {
        this.producer = producer;
    }

    @Override
    public String toString() {
        return "Vegetables," + nutritionalQuality + "," + producer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vegetables that = (Vegetables) o;
        return Objects.equals(nutritionalQuality, that.nutritionalQuality) && Objects.equals(producer, that.producer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nutritionalQuality, producer);
    }
}
