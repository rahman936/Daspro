import java.util.Scanner;

public class Percobaan3 {
    static double hitungLaba(double saldo, int tahun, double persen) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah saldo awal : ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        int tahun = sc.nextInt();
        System.out.print("Persentase laba (%) : ");
        double persen = sc.nextDouble();

        System.out.println("Jumlah saldo setelah " + tahun + " tahun : "
                + hitungLaba(saldoAwal, tahun, persen));
    }
}