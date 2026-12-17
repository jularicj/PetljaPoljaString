import java.util.Scanner;
public class MaxMinBroj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite duljinu niza: ");
        int n = sc.nextInt();

        int[] niz = new int[n];

        System.out.println("Unesite " + n + " cijelih brojeva: ");
        for (int i = 0; i < n; i++) {
            niz[i] = sc.nextInt();
        }

        int najmanji = niz[0];
        int najveci = niz[0];

        for (int i = 1; i < n; i++) {
            if (niz[i] < najmanji) najmanji = niz[i];
            if (niz[i] > najveci) najveci = niz[i];
        }

        System.out.println("Najmanji broj: " + najmanji);
        System.out.println("Najveći broj: " + najveci);

        sc.close();
    }
}