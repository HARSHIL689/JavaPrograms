//checking for email id 
import java.util.Scanner;
class Email
{
	public static void main(String args[])
	{
		int a=0;
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='@' && s.endsWith(".com"))
			{	a=i;
				System.out.println("valid");	
			}
		}
		System.out.println("Email id: ");
		
		for(int i=0;i<a;i++)
		{
			System.out.print(s.charAt(i));
		}
		System.out.println("Email server address:");
		for(int i=a+1;i<s.length();i++)
		{
			System.out.print(s.charAt(i));
		}
		
	}
}