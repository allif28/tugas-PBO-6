package tugas6;

import java.util.Scanner;

public class nilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = input.nextInt();
        input.nextLine(); 

        String[] nama = new String[n];
        int[] nilai = new int[n];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nData mahasiswa ke-" + (i + 1));
            System.out.print("Masukkan nama: ");
            nama[i] = input.nextLine();
            System.out.print("Masukkan nilai: ");
            nilai[i] = input.nextInt();
            input.nextLine();

            if (nilai[i] >= 50) {
                status[i] = "Lulus";
            } else{
                if (nilai[i] <= 50 ) {
                    status[i] = "Tidak Lulus";
                }
            }
        }

        System.out.println("\n===== DAFTAR NILAI MAHASISWA =====");
        System.out.println("No\tNama\t\tNilai\tStatus");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + status[i]);
        }
    }
}

