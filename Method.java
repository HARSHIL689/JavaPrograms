class Method
{
	int n=0;
	Method()
	{
		System.out.println(++n);
	}
	public static void main(String args[])
	{
		Method m=new Method();
		Add a=new Add()	;
		a.add();
	}
}
class Add
{

		public void add()
		{
			System.out.println(50);
		}

}