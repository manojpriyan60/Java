import java.util.Scanner;
public class Main
{
	public static void main(String[] args) 
	{
		 Scanner s=new Scanner(System.in);
		 System.out.print("Enter the percentage: ");
		 int percentage= s.nextInt();
		 System.out.println("Percentage: " + percentage);
		 if (percentage >= 90 && percentage < 100)
		{
		    System.out.println("Grade:A");
		}
		 else if(percentage>=80 && percentage <90)
		{
		    System.out.println("Grade: B");
		}
		else if(percentage>=70 && percentage <80)
		{
		    System.out.println("Grade:C");
		}
		else if(percentage>=60 && percentage <70)
		{
		    System.out.println("Grade:D");
		}
		else if(percentage>=50 && percentage<60)
		{
		   System.out.println("Grade:E"); 
		}
		else if(percentage>=1 && percentage <50)
		{
		    System.out.println("Fail");
		}
		else
		{
		    
		  System.out.println("invalid percentage");
		}
	}

	
}









