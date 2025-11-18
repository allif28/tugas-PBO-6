package tugas6;

import java.util.Scanner;

public class membangkitkanVariabelArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] data = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            data[i] = input.nextInt();
        }

        int max = data[0];
        int min = data[0];
        int indexMax = 0;
        int indexMin = 0;

        for (int i = 0; i < n; i++) {
            if (data[i] > max) {
                max = data[i];
                indexMax = i;
            }
            if (data[i] < min) {
                min = data[i];
                indexMin = i;
            }
        }

        double jumlah = 0;
        for (int i = 0; i < n; i++) {
            jumlah += data[i];
        }
        double rata2 = jumlah / n;

        int jumlahIndeksGanjil = 0;
        for (int i = 1; i < n; i += 2) {
            jumlahIndeksGanjil += data[i];
        }

        int jumlahIndeksGenap = 0;
        for (int i = 0; i < n; i += 2) {
            jumlahIndeksGenap += data[i];
        }

        boolean semuaGenap = true;
        for (int i = 0; i < n; i++) {
            if (data[i] % 2 != 0) {
                semuaGenap = false;
                break;
            }
        }

        System.out.println("\n===== HASIL =====");
        System.out.println("Nilai terbesar: " + max + " (index " + indexMax + ")");
        System.out.println("Nilai terkecil: " + min + " (index " + indexMin + ")");
        System.out.println("Rata-rata: " + rata2);
        System.out.println("Jumlah elemen berindeks ganjil: " + jumlahIndeksGanjil);
        System.out.println("Jumlah elemen berindeks genap: " + jumlahIndeksGenap);
        System.out.println("Apakah semua elemen genap? " + semuaGenap);
    }
}
