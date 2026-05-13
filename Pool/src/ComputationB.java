public class ComputationB implements Computation {
    private String configuration;

    @Override
    public void configure(String configuration) {
        this.configuration = configuration;
    }

    @Override
    public void compute() {
        System.out.println("Wykonywanie ComputationB z konfiguracją: " + configuration);
    }
}