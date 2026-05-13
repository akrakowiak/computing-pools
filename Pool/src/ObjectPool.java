import java.util.concurrent.ConcurrentLinkedQueue;

public class ObjectPool<T extends Computation> {
    private final ConcurrentLinkedQueue<T> pool;
    private final T prototype;
    private final Object lock = new Object();
    private int available;

    public ObjectPool(T prototype, int initialSize) {
        this.prototype = prototype;
        this.pool = new ConcurrentLinkedQueue<>();
        this.available = initialSize;
        for (int i = 0; i < initialSize; i++) {
            pool.add(clonePrototype());
        }
    }

    public T acquire() throws InterruptedException {
        synchronized (lock) {
            while (available == 0) {
                lock.wait();
            }
            available--;
            T obj = pool.poll();
            return (obj == null) ? clonePrototype() : obj;
        }
    }

    public void release(T obj) {
        synchronized (lock) {
            pool.offer(obj);
            available++;
            lock.notify();
        }
    }

    private T clonePrototype() {
        try {
            return (T) prototype.getClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Nie udało się sklonować prototypu", e);
        }
    }

    public int getAvailableObjectsCount() {
        synchronized (lock) {
            return available;
        }
    }
}