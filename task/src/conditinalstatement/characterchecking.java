package conditinalstatement;

import java.util.Scanner;
public class characterchecking {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the input:");
		char al=sc.next().charAt(0);
		if(al>='a' && al<='z' || al>='A' && al<='Z')
		{
			System.out.println("output: alphabet");
		}
		else if(al>='0' && al<='9')
		{
			System.out.println("output: number");
		}
		else
		{
			System.out.println("output:special character");
		}
sc.close();

		
	}

}
