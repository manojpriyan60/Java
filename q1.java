
import java.util.Random;
import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Random r = new Random();
        int secret = r.nextInt(5); 
        System.out.println(secret);
        Scanner s = new Scanner(System.in);
        int guess = 0;
        int Attempts = 3;

        while (guess != secret) {
            if (Attempts == 0) {
                System.out.println("Out of attempts! Game over.");
                break;
            }

            System.out.print("Enter a number: ");
            guess = s.nextInt();
            Attempts--;

            if (guess > secret) {
                System.out.println("Lesser number");
            } else if (guess < secret) {
                System.out.println("Greater number");
            } else {
                System.out.println("Equal number");
                System.out.println("Success");
                break;
            }
        }
    }
}


