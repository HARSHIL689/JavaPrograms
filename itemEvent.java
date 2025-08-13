//Implementing Item event in awt
import java.awt.*;
import java.awt.event.*;

class itemEvent extends Frame implements ItemListener
{	Checkbox r,g,b;
	Canvas c;
	itemEvent()
	{
		setSize(500,500);
		setVisible(true);
		
		setLayout(new FlowLayout());
		r=new Checkbox("red");
		add(r);
		g=new Checkbox("green");
		add(g);
		b=new Checkbox("blue");
		add(b);
		r.addItemListener(this);
		g.addItemListener(this);
		b.addItemListener(this);
		c=new Canvas();
		c.setSize(50,50);
		c.setBackground(Color.BLACK);
		add(c);
		
	}
	public void itemStateChanged(ItemEvent e)
	{
		int redv;int greenv;int bluev;
		redv=r.getState()?255:0;
		greenv=g.getState()?255:0;
		bluev=b.getState()?255:0;
		
		Color color=new Color(redv,greenv,bluev);
		c.setBackground(color);
	}
	public static void main(String args[])
	{
		new itemEvent();
	}
}