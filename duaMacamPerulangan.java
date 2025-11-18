package tugas6;

public class duaMacamPerulangan {
    public static void main(String[] args) {

        int[] age = {12, 4, 5, 2, 6};

        System.out.println("Perulangan FOR:");
        for (int i = 0; i < age.length; i++) {
            System.out.println(age[i]);
        }

        System.out.println("\nPerulangan FOREACH:");
        for (int a : age) {
            System.out.println(a);
        }
    }
}
