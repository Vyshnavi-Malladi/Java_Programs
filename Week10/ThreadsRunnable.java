class GreetingTask implements Runnable {
    private final String message;
    private final int intervalMs;
    public GreetingTask(String message, int intervalMs) { this.message=message; this.intervalMs=intervalMs; }
    public void run() {
        for (int i=0; i<5; i++) {
            System.out.println(message);
            try { Thread.sleep(intervalMs); } catch (InterruptedException ignored) {}
        }
    }
}
public class ThreadsRunnable {
    public static void main(String[] args) {
        new Thread(new GreetingTask("Good Morning",1000)).start();
        new Thread(new GreetingTask("Hello",2000)).start();
        new Thread(new GreetingTask("Welcome",3000)).start();
        try { Thread.sleep(6000); } catch (InterruptedException ignored) {}
    }
}
