
class thread extends Thread implements Runnable
{
	Thread t;
	thread()
	{
		t=new Thread(this);
		t.start();
	}
	synchronized public void run()
	{
		System.out.println(currentThread());
		for(int i=0;i<5;i++)
		{
			System.out.println(i);
			try{
				Thread.sleep(1000);
			}
			catch(Exception e){}
		}
	}
	public static void main(String args[])
	{
		System.out.println(currentThread());
		thread t=new thread();//1 constructor call, implements
		t.start();//2 extends
		Thread t1=new Thread(t);
		t1.start();//3 implements
		Thread t2=new Thread(t);
		t2.start();//4 implements
	}
}