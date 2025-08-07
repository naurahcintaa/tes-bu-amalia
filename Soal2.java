import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Input jumlah angka: ");
        int a = in.nextInt();
        if (a%2==0) {
            System.out.println("Tidak, angka tersebut bilangan Genap");
        } else {
            System.out.println("Ya, angka tersebut bilangan Prima");
        }
    }
}
