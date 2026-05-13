import java.util.List;

public class Job<T extends Computation> {
    private final ObjectPool<T> pool;

    public Job(ObjectPool<T> pool) {
        this.pool = pool;
    }

    public void execute(List<String> configurations) {
        for (String config : configurations) {
            ComputationThread<T> task = new ComputationThread<>(pool, config);
            Thread thread = new Thread(task);
            thread.start();
        }
    }
}
