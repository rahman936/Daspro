import java.util.Scanner;

public class RekapLaundry1_21 {
    static String[] layanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
    static int[] harga = { 6000, 8000, 5000, 12000 };
    static String[] hari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };

    static void inputData(int[][] data, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-8s", h);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) {
                idx = i;
            }
        }
        System.out.println("Layanan dengan cucian tertinggi: " + layanan[idx]
                + " (" + totalPerLayanan(data, idx) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (j == 0 || total > totalMax) {
                totalMax = total;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void pendapatan(int[][] data) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int p = totalPerLayanan(data, i) * harga[i];
            totalSemua += p;
            System.out.println("Pendapatan " + layanan[i] + " : Rp" + p);
        }
        System.out.println("Total pendapatan : Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, sc);
        System.out.println();
        tampilTabel(data);
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        layananTertinggi(data);
        int h = hariTersibuk(data);
        System.out.println("Hari tersibuk : " + hari[h]);
        System.out.println();
        pendapatan(data);
        sc.close();
    }
}