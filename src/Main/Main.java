package Main;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static ArrayList<ManufacturedItem> productBatch = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {
        String input = "";
        
        while (!input.equals("0")) {
            System.out.println("\n=== System Menu ===");
            System.out.println("1. Instantiate 10 random products");
            System.out.println("2. Check all items");
            System.out.println("3. Remove all products");
            System.out.println("0. Exit");
            System.out.print("Input: ");
            
            input = scan.nextLine();

            if (input.equals("1")) {
                isiDataBatch();
                pressEnter();
            } 
            else if (input.equals("2")) {
                cekKualitas();
                pressEnter();
            } 
            else if (input.equals("3")) {
                productBatch.clear();
                System.out.println("List sudah dikosongkan.");
                pressEnter();
            }
        }
        System.out.println("Program selesai...");
    }

    public static void isiDataBatch() {
        System.out.println("Menambahkan 10 produk...");
        
        productBatch.add(new Electronics(randomWeight(2, 15)));
        productBatch.add(new Electronics(randomWeight(2, 15)));
        productBatch.add(new HeavyComponent(randomWeight(50, 1250)));
        productBatch.add(new HeavyComponent(randomWeight(50, 1250)));

        for (int i = 0; i < 6; i++) {
            if (rand.nextBoolean()) {
                productBatch.add(new Electronics(randomWeight(2, 15)));
            } else {
                productBatch.add(new HeavyComponent(randomWeight(50, 1250)));
            }
        }
        System.out.println("Berhasil generate 10 item.");
    }

    public static void cekKualitas() {
        if (productBatch.isEmpty()) {
            System.out.println("List masih kosong, pilih menu 1 dulu.");
            return;
        }

        System.out.println("ID      | Status");
        System.out.println("--------|-------");
        
        for (ManufacturedItem item : productBatch) {
            boolean isPass = item.runQualityCheck();
            String status = "FAIL";
            
            if (isPass) {
                status = "PASS";
            }
            
            System.out.println(item.getItemID() + "  | " + status);
        }
    }

    public static double randomWeight(double min, double max) {
        return min + (max - min) * rand.nextDouble();
    }
    
    public static void pressEnter() {
        System.out.println("\nTekan Enter untuk lanjut...");
        scan.nextLine(); 
    }
}
