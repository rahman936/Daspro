import java.util.Scanner;

public class Pegawai_21 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int j : jamKerja) {
            if (j > terbanyak) {
                terbanyak = j;
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];

        // Input data
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int h = 0; h < 5; h++) {
                int input;
                do {
                    System.out.print("  Jam kerja hari " + (h + 1) + ": ");
                    input = sc.nextInt();
                    if (input < 0 || input > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (input < 0 || input > 12);
                jam[i][h] = input;
            }
            sc.nextLine();
        }

        // Output setiap pegawai
        System.out.println("\n=== Rekap Per Pegawai ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int h = 0; h < 5; h++) {
                total += jam[i][h];
            }
            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(total);

            System.out.println(nama[i] + " | total: " + total
                    + " | terbanyak: " + terbanyak + " | " + status);
        }

        // Total per hari
        System.out.println("\n=== Total Jam Kerja Per Hari ===");
        int hariTertinggi = 0;
        int totalTertinggi = -1;

        for (int h = 0; h < 5; h++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += jam[i][h];
            }
            System.out.println("Hari " + (h + 1) + ": " + totalHari);

            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTertinggi = h + 1;
            }
        }

        System.out.println("Hari dengan total tertinggi: hari " + hariTertinggi
                + " (" + totalTertinggi + " jam)");
    }
}