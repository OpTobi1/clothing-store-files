package filesKITA;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fileName = "store_data.txt";
        Scanner input = new Scanner(System.in);

        System.out.println("--- Loading Store Data ---");
        ClothingStore store = new ClothingStore(fileName);

        System.out.println("\n--- Current Store Inventory ---");
        System.out.println(store);


        System.out.println("Please enter details for 4 new garments:");
        for (int i = 1; i <= 4; i++) {
            System.out.println("\nGarment " + i + " of 4:");
            System.out.print("Enter item type (shirt/pants): ");
            String type = input.next();
            System.out.print("Enter SKU (integer): ");
            int sku = input.nextInt();
            System.out.print("Enter price (integer): ");
            int price = input.nextInt();

            try {
                store.addGarment(type, sku, price);
                System.out.println("Garment added successfully!");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                i--;
            }
        }

        System.out.println("\n--- Saving Changes ---");
        store.saveInFile(fileName);

        System.out.println("\n--- Updated Store Inventory ---");
        System.out.println(store);

        input.close();
    }
}