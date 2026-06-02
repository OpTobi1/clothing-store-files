package filesKITA;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ClothingStore {
    private String storeName;
    private Garment[] garments;


    public ClothingStore(String fileName) {
        File file = new File(fileName);

        if (!file.exists() || file.length() == 0) {
            this.storeName = "Default_Store";
            this.garments = new Garment[0];
            System.out.println("File is empty or missing. Initialized an empty store named: " + this.storeName);
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            if (scanner.hasNext()) {
                this.storeName = scanner.next();
                if (scanner.hasNextInt()) {
                    int count = scanner.nextInt();
                    this.garments = new Garment[count];

                    for (int i = 0; i < count; i++) {
                        this.garments[i] = new Garment(scanner);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading data from file: " + e.getMessage());
            this.storeName = "Default_Store";
            this.garments = new Garment[0];
        }
    }

    public void addGarment(String type, int sku, int price) throws Exception {
        for (Garment g : garments) {
            if (g.getSku() == sku) {
                throw new Exception("Exception: A garment with SKU " + sku + " already exists! Item rejected.");
            }
        }


        Garment[] newGarments = new Garment[garments.length + 1];
        for (int i = 0; i < garments.length; i++) {
            newGarments[i] = garments[i];
        }
        newGarments[newGarments.length - 1] = new Garment(type, sku, price);
        this.garments = newGarments;
    }

    public void saveInFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, false))) {
            writer.println(storeName + " " + garments.length);


            for (Garment g : garments) {
                g.addToFile(writer);
            }
            System.out.println("Data successfully saved to file: " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Store Name: ").append(storeName).append("\n");
        sb.append("Total Items: ").append(garments.length).append("\n");
        sb.append("--- Inventory List ---\n");
        if (garments.length == 0) {
            sb.append("The store is currently empty.\n");
        } else {
            for (Garment g : garments) {
                sb.append(g.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}