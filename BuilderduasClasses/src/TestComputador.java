public class TestComputador {
    static void main(String[] args) {
        Computador computador = ComputadorBuilder.builder()
                .marca("Samsung")
                .placaVideo("GNA")
                .memoriaRAM(16)
                .build();

        System.out.println(computador);
    }
}
