package jawaban3;

import java.util.Random;

public class LotreBoard {

    char[][] board = new char[4][5];
    boolean[][] revealed = new boolean[4][5];
    int[][] data = new int[4][5];

    boolean kenaBom = false;

    public void generateBoard() {
        Random rand = new Random();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                data[i][j] = 0;
                revealed[i][j] = false;
                board[i][j] = '*';
            }
        }

        int bom = 0;
        while (bom < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);

            if (data[r][c] == 0) {
                data[r][c] = 1;
                bom++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (!revealed[i][j]) {
                    System.out.print("* ");
                } else {
                    if (data[i][j] == 1) {
                        System.out.print("X ");
                    } else {
                        System.out.print("O ");
                    }
                }
            }
            System.out.println();
        }
    }

    // Display full (akhir game)
    public void displayFull() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (data[i][j] == 1) {
                    System.out.print("X ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {

        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            kenaBom = true;
            System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
            return false;
        }

        System.out.println("Kotak Aman");
        return true;
    }

    public boolean isGameOver() {
        if (kenaBom)
            return true;

        int aman = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (revealed[i][j] && data[i][j] == 0) {
                    aman++;
                }
            }
        }

        return aman == 18;
    }

    public boolean kenaBom() {
        return kenaBom;
    }
}