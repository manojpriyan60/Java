import java.util.Scanner;
public class data
{
    public static void main(String[]args)
    {
        Scanner s = new Scanner(System.in);
        
        System.out.println("enter the number:");
        int  num = s.nextInt();
        
        System.out.println("emte the decimal  value:");
        float f = s.nextFloat();
        
        System.out.println("enter the character: ");
        char c = s.next().charAt(0);
        
        System.out.println("Enter a word:");
        String word = s.next();
        
        System.out.println("integer: " +num);
        System.out.println("float: " + f);
        System.out.println("character: " +c);
        System.out.println("Word: " + word);
        

    }
}
