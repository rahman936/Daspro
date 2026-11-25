import java.util.Scanner;

public class HitungBalok21 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();
        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);
        input.close();

        int[][] balok = { { 4, 3, 5 }, { 2, 2, 2 }, { 10, 5, 3 } };
        for (int[] b : balok) {
            System.out.println("Balok " + b[0] + "x" + b[1] + "x" + b[2]
                    + " -> luas permukaan = " + hitungLuasPermukaanBalok(b[0], b[1], b[2])
                    + ", volume = " + hitungVolume(b[2], b[0], b[1]));
        }
    }
}