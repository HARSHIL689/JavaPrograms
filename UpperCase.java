//converting to upper case
class UpperCase
{
	public static void main(String args[])
	{
		//String s="hello world";
		StringBuffer s=new StringBuffer("hEllO World");
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z')
			{
				//result.append((char)ch-32);
				System.out.print((char)(ch-32));
			}
			else
			{
				//s.append(ch);
				System.out.print(ch);
			}
		}
			//System.out.println(s.toString());
		
	}
}