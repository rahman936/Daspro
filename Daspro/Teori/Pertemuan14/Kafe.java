import java.util.Scanner;

public class Kafe {
    static Scanner sc = new Scanner(System.in);

    static void inputPenjualan(int[][] jual) {
        for (int i = 0; i < jual.length; i++) {
            for (int j = 0; j < jual[i].length; j++) {
                System.out.print("Penjualan menu ke-" + (i + 1) + " hari ke-" + (j + 1) + ": ");
                jual[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilPenjualan(String[] menu, int[][] jual) {
        for (int i = 0; i < jual.length; i++) {
            System.out.print(menu[i] + "\t");
            for (int j = 0; j < jual[i].length; j++) {
                System.out.print(jual[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // return: total penjualan tiap menu
    static int[] hitungTotal(int[][] jual) {
        int[] total = new int[jual.length];
        for (int i = 0; i < jual.length; i++) {
            total[i] = 0;
            for (int j = 0; j < jual[i].length; j++) {
                total[i] = total[i] + jual[i][j];
            }
        }
        return total;
    }

    static int cariTerlaris(int[] total) {
        int idxMax = 0;
        for (int i = 1; i < total.length; i++) {
            if (total[i] > total[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    static double[] hitungRataRata(int[] total) {
        double[] rata = new double[total.length];
        for (int i = 0; i < total.length; i++) {
            rata[i] = total[i] / 7.0;
        }
        return rata;
    }

    public static void main(String[] args) {
        String[] menu = { "Kopi", "Teh", "Es Kelapa Muda", "Roti Bakar", "Gorengan" };
        int[][] jual = new int[5][7];

        inputPenjualan(jual);

        System.out.println("\n=== Data Penjualan ===");
        tampilPenjualan(menu, jual);

        int[] total = hitungTotal(jual);
        int idx = cariTerlaris(total);
        double[] rata = hitungRataRata(total);

        System.out.println("\n=== Hasil ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println(menu[i] + " | Total: " + total[i] + " | Rata-rata: " + rata[i]);
        }
        System.out.println("Menu terlaris: " + menu[idx] + " (" + total[idx] + ")");
    }
}