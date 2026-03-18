import java.util.Locale;
import java.util.Scanner;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        double sum = 0.0;
        double media;

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.println("Array length: ");
        double n = sc.nextDouble();
        // declaring and initializing an array
        double[] vect = new double[(int) n];

        System.out.println("Type the numbers of the array: ");
        // we will ask for an int for each item of the array
        for (int i = 0; i < n; i++) {
            vect[i] = sc.nextDouble();
        }

        System.out.print("VALORES = ");

        for (int i = 0; i < vect.length; i++) {
            System.out.printf("%.1f, ", vect[i]);
        }

        for (int i = 0; i < vect.length; i++) {
            sum += vect[i];
        }

        System.out.println("\nSOMA = " + sum);

        media = sum / n;

        System.out.printf("MÉDIA = %.1f%n", media);

        sc.close();
    }
}