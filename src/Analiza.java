import java.util.Scanner;

public class Analiza {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite tekst: ");
        String[] rijeci = sc.nextLine().trim().split("\\s+");

        String palindromi = "";
        String noviTekst = "";

        for (String rijec : rijeci) {
            String mala = rijec.toLowerCase();

            // Okretanje riječi bez StringBuilder-a
            String obrnuto = "";
            for (int i = mala.length() - 1; i >= 0; i--) {
                obrnuto += mala.charAt(i);
            }

            if (mala.equals(obrnuto)) {
                palindromi += rijec + " ";
            }

            if ("aeiou".indexOf(mala.charAt(0)) != -1) {
                noviTekst += "Java ";
            } else {
                noviTekst += rijec + " ";
            }
        }

        System.out.println("Ukupan broj rijeci: " + rijeci.length);
        System.out.println("Palindromske rijeci: " + palindromi.trim());
        System.out.println("Tekst s zamijenjenim rijecima: " + noviTekst.trim());

        sc.close();
    }
}