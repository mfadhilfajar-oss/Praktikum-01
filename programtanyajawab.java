import java.util.Random;
import java.util.Scanner;

public class programtanyajawab {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = input.nextLine();

        Random pertanyaan = new Random();
        int start = pertanyaan.nextInt(kalimat.length() - 1); // biar startnya ga nanya yang indeks terakhir
        int stop = pertanyaan.nextInt(kalimat.length() - start) + start + 1; // biar stopnya lebih besar dari start

        String jawabanyangbenar = kalimat.substring(start, stop + 1);

        System.out.print("Apa substring dari indeks " + start + " hingga " + stop + "? ");
        String jawaban = input.nextLine();

        if (jawaban.equals(jawabanyangbenar)) {
            System.out.println("\u2713 benar! Keren, kamu jago string!");
        }
        else {
            System.out.println("\u2717 Kurang tepat. Jawaban yang benar : " + jawabanyangbenar);
        }
    }
}
