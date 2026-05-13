import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FunctionalTests {

    @Test
    public void testObjectPoolAcquisitionAndReleaseForA() throws InterruptedException {
        ObjectPool<ComputationA> pool = new ObjectPool<>(new ComputationA(), 3);
        ComputationA computation = pool.acquire();
        assertNotNull(computation, "Obiekt powinien zostać pobrany z puli");
        pool.release(computation);
        assertEquals(3, pool.getAvailableObjectsCount(), "Obiekt powinien zostać zwrócony do puli");
    }

    @Test
    public void testObjectPoolAcquisitionAndReleaseForB() throws InterruptedException {
        ObjectPool<ComputationB> pool = new ObjectPool<>(new ComputationB(), 3);
        ComputationB computation = pool.acquire();
        assertNotNull(computation, "Obiekt powinien zostać pobrany z puli");
        pool.release(computation);
        assertEquals(3, pool.getAvailableObjectsCount(), "Obiekt powinien zostać zwrócony do puli");
    }

    @Test
    public void testObjectPoolAcquisitionAndReleaseForC() throws InterruptedException {
        ObjectPool<ComputationC> pool = new ObjectPool<>(new ComputationC(), 3);
        ComputationC computation = pool.acquire();
        assertNotNull(computation, "Obiekt powinien zostać pobrany z puli");
        pool.release(computation);
        assertEquals(3, pool.getAvailableObjectsCount(), "Obiekt powinien zostać zwrócony do puli");
    }

    @Test
    public void testMultiThreadedObjectPoolUsageForA() throws InterruptedException {
        ObjectPool<ComputationA> pool = new ObjectPool<>(new ComputationA(), 5);

        Runnable task = () -> {
            try {
                ComputationA computation = pool.acquire();
                computation.configure("ConfigA");
                computation.compute();
                pool.release(computation);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);
        Thread thread3 = new Thread(task);

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        assertEquals(5, pool.getAvailableObjectsCount(), "Wszystkie obiekty powinny zostać zwrócone do puli");
    }

    @Test
    public void testMultiThreadedObjectPoolUsageForB() throws InterruptedException {
        ObjectPool<ComputationB> pool = new ObjectPool<>(new ComputationB(), 5);

        Runnable task = () -> {
            try {
                ComputationB computation = pool.acquire();
                computation.configure("ConfigB");
                computation.compute();
                pool.release(computation);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);
        Thread thread3 = new Thread(task);

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        assertEquals(5, pool.getAvailableObjectsCount(), "Wszystkie obiekty powinny zostać zwrócone do puli");
    }

    @Test
    public void testMultiThreadedObjectPoolUsageForC() throws InterruptedException {
        ObjectPool<ComputationC> pool = new ObjectPool<>(new ComputationC(), 5);

        Runnable task = () -> {
            try {
                ComputationC computation = pool.acquire();
                computation.configure("ConfigC");
                computation.compute();
                pool.release(computation);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);
        Thread thread3 = new Thread(task);

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        assertEquals(5, pool.getAvailableObjectsCount(), "Wszystkie obiekty powinny zostać zwrócone do puli");
    }
}