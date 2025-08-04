package assignment;

import java.util.Objects;

public class Product {
    private String name;

    private Category category;

    private Unit unit;

    private float pricePerUnit;

    public Product(String name, Category category, Unit unit, float pricePerUnit) {
        this.name = name;
        this.category = category;
        this.unit = unit;
        this.pricePerUnit = pricePerUnit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public float getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(float pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    @Override
    public String toString() {
        return name + "," + category.toString() + "," + unit.toString() + "," + pricePerUnit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Float.compare(pricePerUnit, product.pricePerUnit) == 0 && Objects.equals(name, product.name) && Objects.equals(category, product.category) && Objects.equals(unit, product.unit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, category, unit, pricePerUnit);
    }
}
