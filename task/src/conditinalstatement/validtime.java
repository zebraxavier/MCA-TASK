package conditinalstatement;
import java.util.Scanner;
public class validtime {

	public static void main(String[] args)
	{
Scanner sc=new Scanner(System.in);
int h,m;
System.out.println("enter inputs:");
h=sc.nextInt();
m=sc.nextInt();
if(h<=24 && m<=60)
{
	System.out.println("output:");
	System.out.println("time :"+h+":"+m);
	System.out.println("valid time");
}
else
{
	System.out.println("output:");
	System.out.println("time :"+h+":"+m);
	System.out.println("Invalid time");
	
}

	}

}
