public class ComputationC implements Computation {
    private String configuration;

    @Override
    public void configure(String configuration) {
        this.configuration = configuration;
    }

    @Override
    public void compute() {
        System.out.println("Wykonywanie ComputationC z konfiguracją: " + configuration);
    }
}