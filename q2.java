import java.util.Scanner;
public class q2
{
    public static void main 
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int i=0;
        
        do{
            System.out.println("*");
            i++;
        }while(i<=n){
            int j=0;
            while(j<=i){
                System.out.println();
                j++;
            }
        }
    }
}