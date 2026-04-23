package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        LotreBoard game = new LotreBoard();

        game.generateBoard();

        System.out.println("Welcome to E-Lottery Gosok");

        while (!game.isGameOver()) {

            game.displayBoard();

            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int row = input.nextInt();
            int col = input.nextInt();

            // Validasi
            if (row < 0 || row > 3 || col < 0 || col > 4) {
                System.out.println("Input tidak valid!");
                continue;
            }

            boolean aman = game.guess(row, col);

            if (!aman) {
                break;
            }
        }

        // Akhir game
        System.out.println();

        if (game.kenaBom()) {
            game.displayFull();
        } else {
            System.out.println("Selamat anda menang");
            game.displayFull();
        }

        input.close();
    }
}