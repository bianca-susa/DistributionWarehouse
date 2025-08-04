package assignment;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Package {
    private Product product;
    private int numberOfUnits;
    private LocalDate entryDate;
    private LocalDate expirationDate;
    private int discount;

    public Package(Product product, int numberOfUnits, LocalDate entryDate, LocalDate expirationDate) {
        this.product = product;
        this.numberOfUnits = numberOfUnits;
        this.entryDate = entryDate;
        this.expirationDate = expirationDate;
        this.discount = 0;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getNumberOfUnits() {
        return numberOfUnits;
    }

    public void setNumberOfUnits(int numberOfUnits) {
        this.numberOfUnits = numberOfUnits;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    @Override
    public String toString() {
        return product.toString() + "," + numberOfUnits + "," + entryDate + "," + expirationDate;
    }

    public float getTotalPricePerPackage()
    {
        float pricePerPackage = product.getPricePerUnit() * numberOfUnits;

        if(expirationDate.isAfter(LocalDate.now()))
        {
            long numWeeks = ChronoUnit.WEEKS.between(LocalDate.now(), expirationDate);
            if(product.getCategory() instanceof Fruits)
            {
                if(numWeeks <= 5)
                {
                    for(int i=0; i< 5 - numWeeks + 1; i++)
                    {
                        pricePerPackage = 90/100 * pricePerPackage;
                        this.setDiscount(discount + 10);
                    }

                }
            }
            if(product.getCategory() instanceof Vegetables)
            {
                if (numWeeks <= 4) {
                    for (int i = 0; i < 4 - numWeeks + 1; i++) {
                        pricePerPackage = 95 / 100 * pricePerPackage;
                        this.setDiscount(discount + 5);
                    }
                }
            }
        }
        return pricePerPackage;
    }

    public float getQuantityPerPackage()
    {
        return numberOfUnits * product.getUnit().getQuanitityInKg();
    }

}
