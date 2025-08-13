import java.awt.*;
import java.awt.event.*;
class ThreadB extends Frame implements Runnable,ActionListener
{
	TextField t1,t2,t3;
	Choice c;
	Button b;
	int s=0;
	int x=250;
	int y=250;
	boolean flag=false;
	Thread th;
	ThreadB()
	{
		setSize(500,500);
		setVisible(true);
		setLayout(new FlowLayout());
		t1=new TextField("");
		t2=new TextField("enter color");
		t3=new TextField("enter size");
		c=new Choice();
		c.add("Left");
		c.add("Right");
		b=new Button("start");
		b.addActionListener(this);
		add(t1);add(t2);add(t3);add(c);add(b);
	}
	public void actionPerformed(ActionEvent e)
	{
		if(flag==false)
		{
		flag=true;
		th=new Thread(this);
		th.start();
		}
	}
	public void run()
	{
		for(int i=0;i<5000;i++)
		{
			repaint();
			try{
				Thread.sleep(50);
			}
			catch(Exception e){}
		}
	}
	public void paint(Graphics g)
	{
		if(c.getSelectedItem().equals("Left"))
		{
			x-=10;
			if(x<=0)
				x=500;
		}
		if(c.getSelectedItem().equals("Right"))
		{
			x+=10;
			if(x>500)
				x=0;
		}
		switch(t2.getText())
		{
		case "Red":
			g.setColor(Color.RED);
			break;
		case "Green":
			g.setColor(Color.GREEN);
			break;
		case "Blue":
			g.setColor(Color.BLUE);
			break;
		case "Yellow":
			g.setColor(Color.YELLOW);
			break;
		}
		
		int size=Integer.parseInt(t3.getText());
        g.setFont(new Font("Arial",Font.BOLD,size));
		g.drawString(t1.getText(),x,y);
	}
	public static void main(String args[])
	{
		ThreadB t=new ThreadB();
		
	}
}