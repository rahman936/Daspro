import java.util.Scanner;

public class Tugas2 {
    static double hitungHarga(double harga, int tahapan, int tahapKe) {
        if (tahapKe > tahapan) {
            return harga;
        } else {
            double hargaBaru = harga * 0.9;
            System.out.println("Harga setelah diskon tahap " + tahapKe + ": Rp"
                    + String.format("%.2f", hargaBaru).replace('.', ','));
            return hitungHarga(hargaBaru, tahapan, tahapKe + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahapan = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungHarga(hargaAwal, tahapan, 1);

        System.out.println();
        System.out.println("Harga akhir: Rp" + String.format("%.2f", hargaAkhir).replace('.', ','));
    }
}