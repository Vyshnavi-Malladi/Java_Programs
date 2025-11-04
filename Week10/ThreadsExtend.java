class GreetingThread extends Thread {
    private final String message;
    private final int intervalMs;
    public GreetingThread(String message, int intervalMs) {
        this.message = message; this.intervalMs = intervalMs;
        setDaemon(true);
    }
    public void run() {
        for (int i=0; i<5; i++) {
            System.out.println(message);
            try { Thread.sleep(intervalMs); } catch (InterruptedException ignored) {}
        }
    }
}
public class ThreadsExtend {
    public static void main(String[] args) {
        new GreetingThread("Good Morning", 1000).start();
        new GreetingThread("Hello", 2000).start();
        new GreetingThread("Welcome", 3000).start();
        try { Thread.sleep(6000); } catch (InterruptedException ignored) {}
    }
}
