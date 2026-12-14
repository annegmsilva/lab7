import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        if (args.length != 5) {
            System.out.println("Use: java Main <num_producers> <max_items_per_producer> <producing_time> <num_consumers> <consuming_time>");
            return;
        }
        
        int numProducers = Integer.parseInt(args[0]);
        int maxItemsPerProducer = Integer.parseInt(args[1]);
        int producingTime = Integer.parseInt(args[2]);
        int numConsumers = Integer.parseInt(args[3]);
        int consumingTime = Integer.parseInt(args[4]);
        
        Buffer buffer = new Buffer();
        List<Thread> cons = new ArrayList<>();
        List<Thread> prods = new ArrayList<>();

        for (int i = 0; i <= 2; i++) {
            Producer producer = new Producer(i, buffer, maxItemsPerProducer, producingTime);
            prods.add(new Thread(producer, "Producer " + (i+1)));
        }


        for (int i = 0; i <= 2; i++) {
            Consumer consumer = new Consumer(i, buffer, consumingTime);
            cons.add(new Thread(consumer, "Consumer " + (i+1)));
        }

        prods.forEach(Thread :: start);

        try {
            for (Thread prod : prods) {
                prod.join();
            }
            cons.forEach(Thread :: start);
            for (Thread con : cons) {
                con.join();
            }
        } catch (InterruptedException e) {
            prods.forEach(Thread :: interrupt);
            cons.forEach(Thread :: interrupt);
            Thread.currentThread().interrupt();
        }
    }
}
