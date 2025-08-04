package assignment;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Warehouse {
    private String filename;
    private List<Package> packages;

    public Warehouse(String filename) throws IOException {
        this.filename = filename;
        this.packages = new ArrayList<>();

        File file = new File(filename);
        if (file.createNewFile()) {
            System.out.println("File created: " + file.getName());
        } else {
            System.out.println("File already exists.");
        }

        loadFromFile();
    }

    public void addPackage(Package pack) throws IOException {
        this.packages.add(0, pack);
        saveToFile(pack);
    }

    public List<Package> getPackages() {
        return packages;
    }

    public void setPackages(List<Package> packages) {
        this.packages = packages;
    }

    public void printReportDictionary()
    {
        Dictionary<Product, List<Float>> productDictionary = new Hashtable<>();
        for(Package p: this.packages)
        {
            Product productType = p.getProduct();
            float quantity = p.getQuantityPerPackage(), price = p.getTotalPricePerPackage();
            float pkgs = 0, discount = p.getDiscount();
            if(productDictionary.get(productType) != null)
            {
                quantity += productDictionary.get(productType).get(0);
                price += productDictionary.get(productType).get(1);
                pkgs = productDictionary.get(productType).get(2);
                discount += productDictionary.get(productType).get(3);
            }
            List<Float> list = new ArrayList<>(); list.add(0, quantity); list.add(1, price); list.add(2, pkgs+1); list.add(3, discount);
            productDictionary.put(productType, list);
        }

        Dictionary<String, List<Float>> categoryDictionary = new Hashtable<>();
        Enumeration<Product> keys = productDictionary.keys();
        while (keys.hasMoreElements()) {
            Product key = keys.nextElement();

            float quantity = productDictionary.get(key).get(0);
            float price = productDictionary.get(key).get(1);

            if(categoryDictionary.get(key.getCategory().getClass().toString()) != null)
            {
                quantity += categoryDictionary.get(key.getCategory().getClass().toString()).get(0);
                price += categoryDictionary.get(key.getCategory().getClass().toString()).get(1);
            }

            List<Float> list = new ArrayList<>(); list.add(0, quantity); list.add(1, price);

            categoryDictionary.put(key.getCategory().getClass().toString(), list);
        }

        Enumeration<String> categoryKeys = categoryDictionary.keys();
        while(categoryKeys.hasMoreElements())
        {
            String key = categoryKeys.nextElement();
            System.out.println(key + " - Total (kg) " + categoryDictionary.get(key).get(0) + ", Total Price : " + categoryDictionary.get(key).get(1));
        }

        Enumeration<Product> productKeys = productDictionary.keys();
        while(productKeys.hasMoreElements())
        {
            Product key = productKeys.nextElement();

            System.out.println(key.getName() + " Packages: " + productDictionary.get(key).get(2) + " - Total (kg) " + productDictionary.get(key).get(0) + ", Unit Price: " + key.getPricePerUnit() + ", Total Price : " + productDictionary.get(key).get(1) + ", Discount :" + productDictionary.get(key).get(3)/productDictionary.get(key).get(2));
        }
    }

    public void managePackages()
    {
        List<Package> packagesToRemove = new ArrayList<>();
        for(Package p : this.packages)
        {
            System.out.println("Package: " + p.getProduct().getName() + " - " + p.getProduct().getCategory().toString() + " - Quantity (kg): " + p.getQuantityPerPackage() + " - Price : " + p.getTotalPricePerPackage() + " - Expiration Date: " + p.getExpirationDate() + " - Discount: " + p.getDiscount());
            if(p.getProduct().getCategory() instanceof Fruits)
            {
                if(p.getDiscount() >= 50)
                {
                    System.out.println("Products are expired. Package will be thrown out.");
                    packagesToRemove.add(p);
                }
            }
            if(p.getProduct().getCategory() instanceof Vegetables)
            {
                if(p.getDiscount() >= 20)
                {
                    System.out.println("Products are expired. Package will be thrown out.");
                    packagesToRemove.add(p);
                }
            }
        }

        System.out.println(packagesToRemove.size() + " packages will be thrown out.");
        for(Package p: packagesToRemove)
            this.packages.remove(p);
    }

    private void saveToFile(Package pack) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {

            writer.write(pack.toString());
            writer.newLine();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromFile()
    {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

            String newLine = reader.readLine();
            while (newLine != null) {
                List<String> data = Arrays.asList(newLine.split(","));

                int i=0;
                String productName = data.get(i++);
                String productCategory = data.get(i++);
                Category category;

                if(productCategory.equals("Fruits"))
                {
                    String fruitsNutritionalQuality = data.get(i++);
                    category = new Fruits(fruitsNutritionalQuality);
                }
                else if(productCategory.equals("Vegetables"))
                {
                    String vegetablesNutritionalQuality = data.get(i++);
                    String vegetablesProducer = data.get(i++);
                    category = new Vegetables(vegetablesNutritionalQuality, vegetablesProducer);
                }
                else category = new Other();

                String unitName = data.get(i++);
                float unitQuantity = Float.parseFloat(data.get(i++));

                Unit unit = new Unit(unitName, unitQuantity);

                Float pricePerUnit = Float.parseFloat(data.get(i++));

                Product product = new Product(productName, category, unit, pricePerUnit);

                int numberOfUnits = Integer.parseInt(data.get(i++));

                LocalDate entryDate = LocalDate.parse(data.get(i++));
                LocalDate expirationDate = LocalDate.parse(data.get(i));

                Package pack = new Package(product, numberOfUnits, entryDate, expirationDate);
                packages.add(0, pack);

                newLine = reader.readLine();
            }
            reader.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
