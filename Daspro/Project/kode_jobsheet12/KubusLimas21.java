import java.util.Scanner;

public class KubusLimas21 {
    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3.0; // 3.0 supaya hasil tidak terpotong
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("\n===== MENU HITUNG BANGUN RUANG =====");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {
                System.out.print("Masukkan sisi: ");
                int s = sc.nextInt();
                int t = 0;
                if (pilihan == 4) {
                    System.out.print("Masukkan tinggi: ");
                    t = sc.nextInt();
                }
                switch (pilihan) {
                    case 1:
                        System.out.println("Luas persegi = " + luasPersegi(s));
                        break;
                    case 2:
                        System.out.println("Volume kubus = " + volumeKubus(s));
                        break;
                    case 3:
                        System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s));
                        break;
                    case 4:
                        System.out.printf("Volume limas persegi = %.2f%n", volumeLimasPersegi(s, t));
                        break;
                }
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak valid");
            }
        } while (pilihan != 0);
        System.out.println("Program selesai.");
        sc.close();
    }
}