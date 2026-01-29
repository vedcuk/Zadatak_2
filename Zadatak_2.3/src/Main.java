import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        int[] novcanice = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        Scanner scanner=new Scanner(System.in);
        System.out.println("Unesite iznos za vratiti: ");
        double zaVratiti=scanner.nextDouble();
        int iznos = (int) Math.round(zaVratiti * 100);

        for (int novcanica : novcanice) {
            int komada = iznos / novcanica;
            if (komada > 0) {

                if (novcanica >= 100) {
                    System.out.println(komada + " * " + (novcanica / 100));
                } else {
                    System.out.printf("%d * %.2f%n", komada, novcanica / 100.0);
                }

                iznos %= novcanica;
            }
        }

    }
}