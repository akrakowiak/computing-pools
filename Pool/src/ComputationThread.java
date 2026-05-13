public class ComputationThread<T extends Computation> implements Runnable {
    private final ObjectPool<T> pool;
    private final String configuration;

    public ComputationThread(ObjectPool<T> pool, String configuration) {
        this.pool = pool;
        this.configuration = configuration;
    }

    @Override
    public void run() {
        try {
            T computation = pool.acquire();
            computation.configure(configuration);
            computation.compute();
            pool.release(computation);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Thread interrupted: " + e.getMessage());
        }
    }
}