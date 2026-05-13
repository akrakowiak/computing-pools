import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ObjectPoolTest {

    @Test
    public void testObjectPoolAcquisitionForA() throws InterruptedException {
        ObjectPool<ComputationA> pool = new ObjectPool<>(new ComputationA(), 3);
        ComputationA obj = pool.acquire();
        assertNotNull(obj, "Obiekt z puli A nie powinien mieć wartości null");
        pool.release(obj);
    }

    @Test
    public void testObjectPoolAcquisitionForB() throws InterruptedException {
        ObjectPool<ComputationB> pool = new ObjectPool<>(new ComputationB(), 3);
        ComputationB obj = pool.acquire();
        assertNotNull(obj, "Obiekt z puli B nie powinien mieć wartości null");
        pool.release(obj);
    }

    @Test
    public void testObjectPoolAcquisitionForC() throws InterruptedException {
        ObjectPool<ComputationC> pool = new ObjectPool<>(new ComputationC(), 3);
        ComputationC obj = pool.acquire();
        assertNotNull(obj, "Obiekt z puli C nie powinien mieć wartości null");
        pool.release(obj);
    }
}