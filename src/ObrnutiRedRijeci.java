import java.util.Scanner;
public class ObrnutiRedRijeci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi niz znakova: ");
        String unos = sc.nextLine().trim();

        if (unos.isEmpty()) {
            System.out.println("Nisi unjeo nijedan znak.");
            sc.close();
        }
        String[] rijeci = unos.split("\\s+");
        String rezultat = "";

        for (int i = rijeci.length - 1; i >= 0; i--) {
            rezultat += rijeci[i];
            if (i > 0) {
                rezultat += " ";
            }
        }
        System.out.println("Obrnuti niz rijeci: " + rezultat);
    }
}