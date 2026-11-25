import java.util.Scanner;

public class NilaiMahasiswa {
    static Scanner sc = new Scanner(System.in);

    static void bacaNilai(String[] nama, int[][] nilai) {
        for (int i = 0; i < nama.length; i++) {
            System.out.print("Nama mahasiswa ke-" + (i + 1) + ": ");
            nama[i] = sc.next();
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("  Nilai komponen ke-" + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
            }
        }
    }

    static double[] hitungNilaiAkhir(int[][] nilai) {
        double[] akhir = new double[nilai.length];
        for (int i = 0; i < nilai.length; i++) {
            akhir[i] = nilai[i][0] * 0.3 + nilai[i][1] * 0.3 + nilai[i][2] * 0.4;
        }
        return akhir;
    }

    static String[] tentukanStatus(double[] akhir) {
        String[] status = new String[akhir.length];
        for (int i = 0; i < akhir.length; i++) {
            if (akhir[i] >= 70) {
                status[i] = "LULUS";
            } else {
                status[i] = "TIDAK LULUS";
            }
        }
        return status;
    }

    static int cariTertinggi(double[] akhir) {
        int idxMax = 0;
        for (int i = 1; i < akhir.length; i++) {
            if (akhir[i] > akhir[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    static void tampilHasil(String[] nama, double[] akhir, String[] status) {
        for (int i = 0; i < nama.length; i++) {
            System.out.println(nama[i] + "\t" + akhir[i] + "\t" + status[i]);
        }
    }

    public static void main(String[] args) {
        String[] nama = new String[5];
        int[][] nilai = new int[5][3];

        bacaNilai(nama, nilai);
        double[] akhir = hitungNilaiAkhir(nilai);
        String[] status = tentukanStatus(akhir);
        int idxMax = cariTertinggi(akhir);

        System.out.println("\n=== Hasil Penilaian ===");
        tampilHasil(nama, akhir, status);
        System.out.println("\nNilai tertinggi: " + nama[idxMax] + " (" + akhir[idxMax] + ")");
    }
}