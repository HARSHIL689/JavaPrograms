//reversing digit
import java.util.Scanner;
class Rev
{
public static void main(String args[])
{
	System.out.println("Enter a number & digits of number");
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int d=sc.nextInt();
	for(int i=0;i<d;i++)
	{
		int a=n%10;
		System.out.print(a);
		n=n/10;
	}
	
}
}