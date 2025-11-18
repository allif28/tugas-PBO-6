package tugas6;

public class ubahNilaiArray {
        public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        int indexSuzuki = -1;
        for(int i = 0; i < mobil.length; i++) {
            if(mobil[i].equals("Suzuki")) {
                indexSuzuki = i;
                break;
            }
        }

        if(indexSuzuki != -1) {
            mobil[indexSuzuki] = "Honda"; 
        }

        System.out.println("Nilai pada index " + indexSuzuki + " setelah diubah: " + mobil[indexSuzuki]);
    }
}
