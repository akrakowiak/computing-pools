import java.util.List;

public class Main {
    public static void main(String[] args) {

        ObjectPool<ComputationA> poolA = new ObjectPool<>(new ComputationA(), 5);
        ObjectPool<ComputationB> poolB = new ObjectPool<>(new ComputationB(), 5);
        ObjectPool<ComputationC> poolC = new ObjectPool<>(new ComputationC(), 5);

        List<String> configsA = List.of("ConfigA1", "ConfigA2");
        List<String> configsB = List.of("ConfigB1", "ConfigB2");
        List<String> configsC = List.of("ConfigC1", "ConfigC2");

        Job<ComputationA> jobA = new Job<>(poolA);
        Job<ComputationB> jobB = new Job<>(poolB);
        Job<ComputationC> jobC = new Job<>(poolC);

        jobA.execute(configsA);
        jobB.execute(configsB);
        jobC.execute(configsC);
    }
}
