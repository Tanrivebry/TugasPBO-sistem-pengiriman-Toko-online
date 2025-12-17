package Sistempengirimantokoonline;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan jarak pengiriman (km): ");
        double jarak = input.nextDouble();

        System.out.println("Pilih layanan pengiriman:");
        System.out.println("1. Reguler");
        System.out.println("2. Express");
        System.out.println("3. Same Day");
        System.out.print("Pilihan: ");
        int pilihan = input.nextInt();

        Pengiriman pengiriman; // polymorphism

        switch (pilihan) {
            case 1:
                pengiriman = new Reguler(berat, jarak);
                break;
            case 2:
                pengiriman = new Express(berat, jarak);
                break;
            case 3:
                pengiriman = new SameDay(berat, jarak);
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                return;
        }

        System.out.println("\n=== RINGKASAN PENGIRIMAN ===");
        pengiriman.tampilkanRincian();
    }
}

