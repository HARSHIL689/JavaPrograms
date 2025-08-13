//Sum of digits
import java.util.Scanner;
class SumOfD
{
public static void main(String args[])
{
	System.out.println("Enter a number & digits of number");
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int d=sc.nextInt();
	int sum=0;
	for(int i=0;i<d;i++)
	{
		int a=n%10;
		sum=sum+a;
		n=n/10;
	}
	System.out.println(sum);
}
}