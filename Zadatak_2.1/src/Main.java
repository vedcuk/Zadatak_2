import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Učitavanje cijele linije (uključuje razmake i interpunkciju)
        System.out.println("Unesite niz znakova: ");
        String s = sc.nextLine();
        sc.close();

        int slova = 0;
        int brojevi = 0;
        int ostali = 0;

        // Prolazak kroz sve znakove stringa
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isLetter(ch)) {
                slova++;
            } else if (Character.isDigit(ch)) {
                brojevi++;
            } else {
                ostali++;
            }
        }

        // Ispis rezultata
        System.out.printf("Slova: %d%n", slova);
        System.out.printf("Brojevi: %d%n", brojevi);
        System.out.printf("Ostali znakovi: %d%n", ostali);
    }
}