class adminThread extends Thread {
   adminThread() {
      setDaemon(true);
   }
   public void run() {
      boolean d = isDaemon();
      System.out.println("daemon = " + d);
   }
}

public class DaemonThreadDemo {
   public static void main(String[] args) throws Exception {
      adminThread thread = new adminThread();
      System.out.println("thread = " + thread.currentThread());
	  thread.setDaemon(true);
      thread.start();
   }
}