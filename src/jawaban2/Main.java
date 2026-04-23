package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int totalKendaraan = 0;
        double totalSemua = 0;
        char lanjut;

        System.out.println("======== Welcome to ParkingChan ========");

        do {
            System.out.print("\nEnter vehicle type (Motor/Mobil/Truk) : ");
            String jenis = input.nextLine();

            Kendaraan k = new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String metode = input.nextLine();

            if (metode.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int durasi = input.nextInt();
                k.hitungBiaya(durasi);
            } else {
                System.out.print("Enter entry time : ");
                int masuk = input.nextInt();

                System.out.print("Enter exit time  : ");
                int keluar = input.nextInt();

                k.hitungBiaya(masuk, keluar);
            }

            input.nextLine(); // clear buffer

            k.tampilkan();

            totalKendaraan++;
            totalSemua += k.getTotalBiaya();

            System.out.print("\nAdd another vehicle? (y/n): ");
            lanjut = input.nextLine().charAt(0);

        } while (lanjut == 'y' || lanjut == 'Y');

        // Final report
        System.out.println("\n======== FINAL REPORT ========");
        System.out.println("Total Vehicle Final     : " + totalKendaraan);
        System.out.println("Total Parking Fees Final: " + totalSemua);
        System.out.println("Thank You.....");

        input.close();
    }
}