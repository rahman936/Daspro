import java.util.Scanner;

public class Tugas1 {
    static int suku(int k, boolean ganjil) {
        return ganjil ? 2 * k - 1 : 2 * k;
    }

    static int jumlahRekursif(int n, boolean ganjil) {
        if (n == 1) {
            System.out.print(suku(1, ganjil));
            return suku(1, ganjil);
        } else {
            int sebelumnya = jumlahRekursif(n - 1, ganjil);
            System.out.print(" + " + suku(n, ganjil));
            return sebelumnya + suku(n, ganjil);
        }
    }

    static int jumlahIteratif(int n, boolean ganjil) {
        int total = 0;
        for (int k = 1; k <= n; k++) {
            if (k > 1) {
                System.out.print(" + ");
            }
            System.out.print(suku(k, ganjil));
            total = total + suku(k, ganjil);
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nomor absen ganjil atau genap? (1 = ganjil, 2 = genap): ");
        boolean ganjil = sc.nextInt() == 1;
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("N harus lebih dari 0");
            return;
        }

        System.out.println();
        System.out.println("Rekursif:");
        int hasilRekursif = jumlahRekursif(n, ganjil);
        System.out.println(" = " + hasilRekursif);

        System.out.println();
        System.out.println("Iteratif:");
        int hasilIteratif = jumlahIteratif(n, ganjil);
        System.out.println(" = " + hasilIteratif);

        System.out.println();
        if (hasilRekursif == hasilIteratif) {
            System.out.println("Hasil kedua fungsi sama");
        } else {
            System.out.println("Hasil kedua fungsi berbeda");
        }
    }
}