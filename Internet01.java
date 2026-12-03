import java.util.Scanner;

public class Internet01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        double rataRata = hitungRataRata(hasilUji, jumlahGagal);

        System.out.println("Uji gagal: " + jumlahGagal);
        System.out.println("Rata-rata uji berhasil: " + rataRata);
        tentukanStatus(new double[]{rataRata});

        sc.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }

        return total / jumlahBerhasil;
    }

    public static void tentukanStatus(double[] rataRata) {
        if (rataRata[0] >= 20) {
            System.out.println("Status: LAYAK");
        } else {
            System.out.println("Status: TIDAK LAYAK");
        }
    }
}