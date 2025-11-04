import java.util.Scanner;

public class RekapNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jumlah siswa: ");
        int n = input.nextInt();
        double[] nilai = new double [n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("Masukkan nilai siswa ke-" + (i + 1 ) + ":");
            nilai[i] = input.nextDouble();
            total += nilai[i];
        }

        double rata = total / n;

        System.out.println("\n=== REKAP NLAI ===");
        for (int i = 0; i < n; i++) {
            System.out.println("Nilai siswa ke-" + (i + 1) + ": " + nilai[i]);
        }

        System.out.println("Rata-rata nilai: " + rata);

    }

}
