//to draw rectangle by clicking a button
import java.awt.*;
import java.awt.event.*;

class actionEvent extends Frame implements ActionListener
{	Button b1;
	boolean b=false;
	actionEvent()
	{
		
		setSize(500,500);
		setVisible(true);
		
		setLayout(new FlowLayout());
		b1=new Button("");
		add(b1);
		b1.addActionListener(this);
		
	}
	public void actionPerformed(ActionEvent e)
	{
		b=true;
		repaint();
	}
	public static void main(String args[])
	{
		new actionEvent();
	}
	public void paint(Graphics g)
	{
		if(b)
		g.drawRect(10,10,30,50);
	}
}