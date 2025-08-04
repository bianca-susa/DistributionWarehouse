package assignment;

import java.util.Objects;

public class Unit {
    private String name;

    private float quanitityInKg;

    public Unit(String name, float quanitityInKg) {
        this.name = name;
        this.quanitityInKg = quanitityInKg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getQuanitityInKg() {
        return quanitityInKg;
    }

    public void setQuanitityInKg(float quanitityInKg) {
        this.quanitityInKg = quanitityInKg;
    }

    @Override
    public String toString() {
        return name + "," + quanitityInKg;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Unit unit = (Unit) o;
        return Float.compare(quanitityInKg, unit.quanitityInKg) == 0 && Objects.equals(name, unit.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, quanitityInKg);
    }
}
