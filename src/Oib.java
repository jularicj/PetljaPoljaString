import java.util.Scanner;

public class Oib {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite OIB: ");
        String oib = sc.nextLine();

        if (oib.length() != 11) {
            System.out.println("OIB nije valjan.");
            return;
        }

        int a = 10;
        for (int i = 0; i < 10; i++) {
            a = a + (oib.charAt(i) - '0');
            a = a % 10;
            if (a == 0) a = 10;
            a = (a * 2) % 11;
        }

        int kontrolna = 11 - a;
        if (kontrolna == 10) kontrolna = 0;

        if (kontrolna == (oib.charAt(10) - '0')) {
            System.out.println("OIB je valjan.");
        } else {
            System.out.println("OIB nije valjan.");
        }
    }
}