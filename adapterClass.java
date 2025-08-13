//to close the output window using adapter class
import java.awt.*;    
import java.awt.event.*;    
  
public class adapterClass extends Frame
{  
    adapterClass() 
	{ 
		setSize (400, 400);    
        setVisible (true);
        addWindowListener( new WindowAdapter()
	    {
		   public void windowClosing(WindowEvent e)
		   {
			 System.exit(0);  
		   }
	    }
	    );
    }    
  
	public static void main(String[] args) 
	{    
		new adapterClass();   
		/*Frame f = new Frame();

        f.addWindowListener( new WindowAdapter()
	    {
		   public void windowClosing(WindowEvent e)
		   {
			 System.exit(0);  
		   }
	    }
	    );		
        f.setSize (400, 400);    
        f.setVisible (true);*/		
	}    
}    