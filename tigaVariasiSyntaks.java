package tugas6;

public class tigaVariasiSyntaks {
    public static void main(String[] args) {
        int[] angka1 = {1, 2, 3, 4, 5};

        int[] angka2 = new int[5];
        angka2[0] = 10;
        angka2[1] = 20;
        angka2[2] = 30;
        angka2[3] = 40;
        angka2[4] = 50;

        int angka3[] = new int[]{7, 8, 9, 10};

        System.out.println("Isi Variasi 1:");
        for(int x : angka1) {
            System.out.print(x + " ");
        }

        System.out.println("\n\nIsi Variasi 2:");
        for(int x : angka2) {
            System.out.print(x + " ");
        }

        System.out.println("\n\nIsi Variasi 3:");
        for(int x : angka3) {
            System.out.print(x + " ");
        }
    }
}
