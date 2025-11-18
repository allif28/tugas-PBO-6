package tugas6;

import java.util.Scanner;

public class mencariNilaiRataRata {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah data : ");
            int n = input.nextInt();

            int[] data = new int[n];
            int total = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Masukkan bilangan ke-" + (i + 1) + " : ");

                data[i] = input.nextInt();

                total += data[i];
            }

            double rataRata = (double) total / n;

            System.out.println("\nTotal   : " + total);
            System.out.println("Rata-rata : " + rataRata);

        } catch (Exception e) {
            System.out.println("Error! Input harus berupa bilangan!");
        }

    }
}
