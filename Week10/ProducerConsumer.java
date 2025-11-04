import java.util.LinkedList;
import java.util.Queue;

class Buffer {
    private final Queue<Integer> q = new LinkedList<>();
    private final int capacity;
    public Buffer(int capacity){ this.capacity = capacity; }
    public synchronized void produce(int value) throws InterruptedException {
        while (q.size() == capacity) wait();
        q.add(value);
        System.out.println("Produced " + value);
        notifyAll();
    }
    public synchronized int consume() throws InterruptedException {
        while (q.isEmpty()) wait();
        int v = q.remove();
        System.out.println("Consumed " + v);
        notifyAll();
        return v;
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        Buffer buf = new Buffer(5);
        Thread producer = new Thread(() -> {
            for (int i=1;i<=10;i++){
                try { buf.produce(i); Thread.sleep(200); } catch(Exception ignored){}
            }
        });
        Thread consumer = new Thread(() -> {
            for (int i=1;i<=10;i++){
                try { buf.consume(); Thread.sleep(500); } catch(Exception ignored){}
            }
        });
        producer.start(); consumer.start();
        try { producer.join(); consumer.join(); } catch (InterruptedException ignored) {}
    }
}
