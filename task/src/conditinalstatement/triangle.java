package conditinalstatement;
import java.util.Scanner;
public class triangle {

	public static void main(String[] args) 
	{
Scanner sc=new Scanner(System.in);
System.out.println("enter inputs: ");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
if(a+b>c)
{
	 System.out.println("output : Triangle is possible");
}
else
{
	 System.out.println("output:Triangle is not possible");
}
sc.close();

	}

}
