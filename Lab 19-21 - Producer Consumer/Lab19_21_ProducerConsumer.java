public class Lab19_21_ProducerConsumer {
    static class BoundedBuffer {
        private final int[] items = new int[3];
        private int count;

        synchronized void produce(int item) throws InterruptedException {
            while (count == items.length) {
                System.out.println("Buffer full; producer waiting.");
                wait();
            }
            items[count++] = item;
            System.out.println("Produced " + item + ", buffer size " + count);
            notifyAll();
        }

        synchronized int consume() throws InterruptedException {
            while (count == 0) {
                System.out.println("Buffer empty; consumer waiting.");
                wait();
            }
            int item = items[--count];
            System.out.println("Consumed " + item + ", buffer size " + count);
            notifyAll();
            return item;
        }
    }

    public static void main(String[] args) {
        BoundedBuffer buffer = new BoundedBuffer();
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 8; i++) {
                    buffer.produce(i);
                    Thread.sleep(50);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 8; i++) {
                    buffer.consume();
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer");

        producer.start();
        consumer.start();
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Producer and consumer completed.");
    }
}
