import java.io.*;  
import java.net.*;  
import java.net.*;  
import java.io.*;  
class CubeServer{  
public static void main(String args[])throws Exception{ 
try{ 
ServerSocket ss=new ServerSocket(3333);  
Socket s=ss.accept();  
DataInputStream din=new DataInputStream(s.getInputStream());  
DataOutputStream dout=new DataOutputStream(s.getOutputStream());
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));  
  
double n1,cube_of_n1; 
String str="",str2=""; 
 
while(!str.equals("stop")){  
	str=din.readUTF(); 
	try{
	n1 = Double.parseDouble(str); 
	cube_of_n1=n1*n1*n1;
	System.out.println("client Entered Number: "+str);  
	str2=Double.toString(cube_of_n1); 
	dout.writeUTF(str2);
	}catch(Exception e)
	{
		System.out.println("Exited");
	}  
	dout.flush();  
}  

din.close();  
s.close();  
ss.close();  
}
catch(Exception e)
{
	System.out.println("Exited");
}
}} 