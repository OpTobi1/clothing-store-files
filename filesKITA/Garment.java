package filesKITA;

import java.io.PrintWriter;
import  java.util.Scanner;

public class Garment {
    private String type;
    private int sku;
    private int price;

    public Garment(String type,int sku,int price){
        this.type = type;
        this.sku = sku;
        this.price = price;
    }

    public Garment(Scanner scanner) throws Exception{
        if(!scanner.hasNext()){
            throw new Exception(("Error: incomplete file data"));
        }

        this.type = scanner.next();

        if(!scanner.hasNextInt()){
            throw new Exception("Error: Invalid SKU");
        }

        this.sku = scanner.nextInt();

        if(!scanner.hasNextInt()){
            throw new Exception("Error: invalid proce");
        }

        this.price = scanner.nextInt();

    }

    public int getSku(){
        return this.sku;
    }

    @Override
    public String toString(){
        return "Type: " + type + " | SKU: " + sku + " | Price: " + " USD";
    }

    public void addToFile(PrintWriter writer){
        writer.println((type + " " + sku + " " + price));
    }
}
