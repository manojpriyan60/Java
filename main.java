/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random r= new Random();
       int secret = r.nextInt(5);
        
        Scanner s = new Scanner(System.in);
        int guess = 0;

        while (guess != secret) {
            System.out.print("Enter a number: ");
            guess = s.nextInt();

            if (guess > secret) 
            {
                System.out.println("Lesser number");
            } else if (guess < secret) 
            {
                System.out.println("Greater number");
            } else {
                System.out.println("Equal number");
                
            }
        }
    }
}

