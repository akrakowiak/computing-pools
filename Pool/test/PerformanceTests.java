public class PerformanceTests {
    public static void main(String[] args) throws InterruptedException {
        ObjectPool<ComputationA> poolA = new ObjectPool<>(new ComputationA(), 10);
        long startTimeA = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(() -> {
                try {
                    ComputationA computation = poolA.acquire();
                    computation.configure("ConfigA" + Thread.currentThread().getId());
                    computation.compute();
                    Thread.sleep(10); // Symulacja obciążenia
                    poolA.release(computation);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            thread.start();
        }
        Thread.sleep(2000);
        long endTimeA = System.nanoTime();
        System.out.println("Łączny czas wykonywania operacji dla puli A: " + (endTimeA - startTimeA) / 1_000_000 + " ms");


        ObjectPool<ComputationB> poolB = new ObjectPool<>(new ComputationB(), 10);
        long startTimeB = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(() -> {
                try {
                    ComputationB computation = poolB.acquire();
                    computation.configure("ConfigB" + Thread.currentThread().getId());
                    computation.compute();
                    Thread.sleep(10); // Symulacja obciążenia
                    poolB.release(computation);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            thread.start();
        }
        Thread.sleep(2000); // Czas na zakończenie wszystkich wątków
        long endTimeB = System.nanoTime();
        System.out.println("Łączny czas wykonywania operacji dla puli B: " + (endTimeB - startTimeB) / 1_000_000 + " ms");

        ObjectPool<ComputationC> poolC = new ObjectPool<>(new ComputationC(), 10);
        long startTimeC = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(() -> {
                try {
                    ComputationC computation = poolC.acquire();
                    computation.configure("ConfigC" + Thread.currentThread().getId());
                    computation.compute();
                    Thread.sleep(10); // Symulacja obciążenia
                    poolC.release(computation);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            thread.start();
        }
        Thread.sleep(2000); // Czas na zakończenie wszystkich wątków
        long endTimeC = System.nanoTime();
        System.out.println("Łączny czas wykonywania operacji dla puli C: " + (endTimeC - startTimeC) / 1_000_000 + " ms");
    }
}
