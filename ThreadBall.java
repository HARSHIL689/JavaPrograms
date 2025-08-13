import java.awt.*;
import java.awt.event.*;
class ThreadBall extends Frame implements Runnable
{
	int x=0;
	int y=250;
	boolean flagx=true;
	boolean flagy=true;
	int x1=475;
	int y1=250;
	boolean flagx1=true;
	boolean flagy1=true;
	ThreadBall()
	{
		setSize(500,500);
		setVisible(true);
		addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });
	}
	public void paint(Graphics g)
	{
		if(x==25)
			flagx=true;
		if(x==475)
			flagx=false;
		if(flagx==true)
			x=x+1;
		if(flagx==false)
			x=x-1;
		if(y==25)
			flagy=true;
		if(y==470)
			flagy=false;
		if(flagy==true)
			y=y+1;
		if(flagy==false)
			y=y-1;
		g.setColor(Color.GREEN);
		g.fillOval(x,y,25,25);
		if(x1==25)
			flagx1=true;
		if(x1==475)
			flagx1=false;
		if(flagx1==true)
			x1=x1+1;
		if(flagx1==false)
			x1=x1-1;
		if(y1==25)
			flagy1=true;
		if(y1==470)
			flagy1=false;
		if(flagy1==true)
			y1=y1+1;
		if(flagy1==false)
			y1=y1-1;
		g.setColor(Color.RED);
		g.fillOval(x1,y1,25,25);
	}
	public void run()
	{
		while(true)
		{
		try{
			repaint();
			Thread.sleep(5);
		}
		catch(Exception e){}
		}
	}
	public static void main(String args[])
	{
		ThreadBall b=new ThreadBall();
		Thread t=new Thread(b);
		t.start();
	}
}