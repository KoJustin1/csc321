// Justin Barnes

import java.util.Scanner;
public class Menu
{
	public static void main(String[]args)
	{
		Scanner input = new Scanner(System.in);
	
		System.out.println("1 - Water");
		 System.out.println("2 - Smoothie");
		  System.out.println("3 - Coffee");
		   System.out.println("4 - MilkShake");

		    System.out.println("Choose a menu item 1-4");
		    int choice = input.nextInt();

		   if (choice ==1)
		   {
                System.out.println("Water");
		}
		else if (choice ==2)
		{
                 System.out.println("Smoothie");
		}
		else if (choice ==3)
                {
                 System.out.println("Coffee");
                }
		else if (choice ==4)
		{
                 System.out.println("MilkShake");
		}
		else 
		{
			System.out.println("INVALID CHOCE!!");
		}
		input.close();
	}





}
