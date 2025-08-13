//Implementing fourier series
import java.util.Scanner;
class FSeries
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=0;
		int b=1;
		System.out.println(a);
		System.out.println(b);
		for(int i=0;i<n-2;i++)
		{
			int x=a+b;
			System.out.println(x);
			a=b;
			b=x;
		}
	}
	
}