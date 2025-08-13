import java.io.*;
class RandomAccess
{
  public static void main(String[] args) throws IOException
   {
	   RandomAccessFile raf = new RandomAccessFile("D:\\JavaPrograms\\FilePrograms\\RAF.txt","rw");
	   raf.seek(5);
	   raf.writeChar('W');
	   raf.skipBytes(5);
	   raf.writeChar('H');
   }
}   