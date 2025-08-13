/*import java.awt.*;
public class draw 
{
	public static void main(String args[])
	{
		Frame f1=new Frame();
		f1.setSize(1000,1000);
		f1.setTitle("my first frame program");
		f1.setVisible(true);
		
	}

		public void paint(Graphics g)
		{
			g.setColor(Color.red);
			g.drawRect(100, 250, 100, 150);
			g.drawRect(200, 250, 100, 150);
			g.drawRect(300, 100, 100, 300);
			g.drawRect(400, 250, 100, 150);
			g.drawRect(500, 350, 100, 100);
			g.drawRect(100, 400, 400, 250);
		}
	
}*/
//Implementing paont method
import java.awt.*;
class MyFrame extends Frame {

	MyFrame() 
	{
        setSize(1000, 1000);
        setTitle("My First Frame Program");
        setVisible(true);
	}
    public void paint(Graphics g) 
	{
		g.setColor(Color.red);
		g.fillArc(300,300,100,200,0,270);
		
		g.drawString("hello",200,200);
		g.fillRect(500, 350, 100, 100);
		g.drawRect(100, 400, 400, 250);
		
    }
}
class draw
{
    public static void main(String[] args)
	{
        MyFrame frame = new MyFrame();
    }
}