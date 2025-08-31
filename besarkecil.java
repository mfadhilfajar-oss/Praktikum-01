import java.util.Scanner;

public class besarkecil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int b = input.nextInt();

        System.out.print("Masukkan bilangan ketiga: ");
        int c = input.nextInt();

        System.out.print("Masukkan bilangan keempat: ");
        int d = input.nextInt();

        int min = a;
        int max = a;

        if (b < min) min = b; 
        if (b > max) max = b;

        if (c < min) min = c;
        if (c > max) max = c;

        if (d < min) min = d;
        if (d > max) max = d;

        System.out.println("Bilangan terkecilnya: " + min);
        System.out.println("Bilangan terbesarnya: " + max);
        
    }
}
