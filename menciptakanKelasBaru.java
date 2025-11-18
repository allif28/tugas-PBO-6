package tugas6;

    class Langkah extends Thread {
    String nama;
    int jumlah;

    Langkah(String nama, int jumlah) {
        this.nama = nama;
        this.jumlah = jumlah;
    }

    @Override
    public void run() {
        for (int i = 1; i <= jumlah; i++) {
            System.out.println(nama + " - Langkah ke-" + i);
            try {
                Thread.sleep(1000); 
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan pada thread");
            }
        }
        System.out.println(nama + " Selesai!");
    }
}

public class menciptakanKelasBaru {
    public static void main(String[] args) {

        Langkah p1 = new Langkah("Wowo", 5);
        Langkah p2 = new Langkah("Wawa", 3);

        p1.start(); 
        p2.start();   
    }
}
