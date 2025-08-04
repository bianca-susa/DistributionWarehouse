package assignment;

public class Other extends Category{
    @Override
    public String toString() {
        return "Other";
    }

    @Override
    public boolean equals(Object obj) {
        return obj != null && obj instanceof Other;
    }

    @Override
    public int hashCode() {
        return 1;
    }
}
