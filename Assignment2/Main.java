class SharedResource {
    private final int[] buffer;
    private int size;
    private final int capacity;

    public SharedResource(int capacity) {
        this.capacity = capacity;
        this.buffer = new int[capacity];
        this.size = 0;
    }

    synchronized public void produce(int item) throws InterruptedException {
        while (size == capacity) {
            wait();
        }

        buffer[size++] = item;
        System.out.println("Produced: " + item);
        notify();
    }

    synchronized public void consume() throws InterruptedException {
        while (size == 0) {
            wait();
        }

        int item = buffer[--size];
        System.out.println("Consumed: " + item);
        notify();
    }
}

class Producer extends Thread {
    private final SharedResource sharedResource;

    public Producer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                sharedResource.produce(i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Consumer extends Thread {
    private final SharedResource sharedResource;

    public Consumer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                sharedResource.consume();
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource(2);

        Producer producer = new Producer(sharedResource);
        Consumer consumer = new Consumer(sharedResource);

        producer.start();
        consumer.start();
    }
}
