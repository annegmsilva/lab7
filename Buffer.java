import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.*;

class Buffer {
    final Lock lock = new ReentrantLock();
    final Condition notFull = lock.newCondition();
    final Condition notEmpty = lock.newCondition();

    int count = 0;

    private final List<Integer> data = new ArrayList<>();
    
    public void put(int value) throws InterruptedException {
        lock.lock();
        try {
            while (count == data.size()) {
                notFull.await();
            }
            data.add(value);
            count ++;
            System.out.println("Inserted: " + value + " | Buffer size: " + data.size());
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
        
    }
    
    public int remove() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) {
                notEmpty.await();
            }
            if (!data.isEmpty()) {
                int value = data.remove(0);
                System.out.println("Removed: " + value + " | Buffer size: " + data.size());
                count --;
                notFull.signal();
                return value;
            }
            return -1;
        } finally {
            lock.unlock();
        }
    }
}
