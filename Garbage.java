//calling garbage collector
public class Garbage 
{
    public static void main(String[] args)
	{
        // Requesting JVM to run Garbage Collector
        System.gc();

        // Creating objects
        for (int i = 0; i < 2; i++) 
		{
            new Garbage();
        }
        System.out.println("Garbage Collection requested");
    }
	protected void finalize() 
	{
        System.out.println("Garbage collected: " + this);
	}
   
   
}