package assignment;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static LocalDate generateEntryDate() {
        LocalDate today = LocalDate.now();
        LocalDate earliestDate = today.minusMonths(6);

        long daysBetween = ChronoUnit.DAYS.between(earliestDate, today);
        long randomDays = ThreadLocalRandom.current().nextLong(daysBetween + 1);

        return earliestDate.plusDays(randomDays);
    }

    public static LocalDate generateExpirationDate(LocalDate entryDate) {
        LocalDate earliestExpiration = entryDate.plusDays(1);
        LocalDate latestExpiration = entryDate.plusMonths(6);

        long daysBetween = ChronoUnit.DAYS.between(earliestExpiration, latestExpiration);
        long randomDays = ThreadLocalRandom.current().nextLong(daysBetween + 1);

        return earliestExpiration.plusDays(randomDays);
    }

    public static void generateWarehouse() throws IOException {
        Warehouse warehouse = new Warehouse("warehouse.txt");

        Product apples = new Product("Apples", new Fruits("applesNutritionalQuality"), new Unit("Kg", 1), 6);
        Product potatoes = new Product("Potatoes", new Vegetables("potatoesNutritionalQuality", "potatoesProducer"), new Unit("Bag", 10), 15);
        Product onions = new Product("Onions", new Vegetables("onionsNutritionalQuality", "onionsProducer"), new Unit("Bag", 4), 2.5f);
        Product peaches = new Product("Peaches", new Fruits("peachesNutritionalQuality"), new Unit("Box", 6), 30);
        Product oranges = new Product("Oranges", new Fruits("orangesNutritionalQuality"), new Unit("Bag", 2.5f), 13);
        Product crackers = new Product("Crackers", new Other(), new Unit("Pack", 0), 2);

        List<Product> productList = new ArrayList<>();
        productList.add(apples);
        productList.add(potatoes);
        productList.add(onions);
        productList.add(peaches);
        productList.add(oranges);
        productList.add(crackers);

        Random r = new Random();
        int min = 0, max = 5;
        for (int i = 0; i < 200; i++) {
            int p = r.nextInt((max - min + 1) + min);
            Product product = productList.get(p);

            int numberOfUnits = 0;
            int minUnits = 0, maxUnits = 0;
            if (product.getUnit().getName() == "Kg") {
                minUnits = 50;
                maxUnits = 250;
            }
            if (product.getUnit().getName() == "Bag") {
                minUnits = 15;
                maxUnits = 25;
            }
            if (product.getUnit().getName() == "Box") {
                minUnits = 30;
                maxUnits = 60;
            }
            if (product.getUnit().getName() == "Pack") {
                minUnits = 100;
                maxUnits = 500;
            }

            Random rUnits = new Random();
            numberOfUnits = rUnits.nextInt((maxUnits - minUnits + 1) + minUnits);

            LocalDate entryDate = generateEntryDate();
            LocalDate expirationDate = generateExpirationDate(entryDate);

            Package pack = new Package(product, numberOfUnits, entryDate, expirationDate);
            warehouse.addPackage(pack);
        }
    }

    public static void main(String[] args) throws IOException {
            //generateWarehouse();

        Warehouse warehouse = new Warehouse("warehouse.txt");

        System.out.println("\nDetailed overview of packages: ");
        warehouse.managePackages();

        System.out.println("\nDetailed overview of products and product categories: ");
        warehouse.printReportDictionary();
        }
    }

