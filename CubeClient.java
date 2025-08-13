import java.net.*;  
import java.io.*;  
class CubeClient{  
public static void main(String args[])throws Exception{  
try
{Socket s=new Socket("localhost",3333);  
DataInputStream din=new DataInputStream(s.getInputStream());  
DataOutputStream dout=new DataOutputStream(s.getOutputStream());
System.out.println("Enter a Number to find cube: ");  
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));  
  
String str="",str2="";  
while(!str.equals("stop")){  
str=br.readLine();  
dout.writeUTF(str);  
dout.flush();  
str2=din.readUTF();  
System.out.println("Cube of "+str+" is: "+str2);  
}  
  
dout.close();  
s.close();
}
catch(Exception e)
{
	System.out.println("Exited");
}  
}} 