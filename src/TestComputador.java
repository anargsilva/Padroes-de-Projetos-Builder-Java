public class TestComputador {
    static void main(String[] args) {
        Computador computador = Computador.builder()
                .marca("Lenovo")
                .placaVideo("GNA Video")
                .memoriaRAM(500)
                .build();

        System.out.println(computador);
    }
}
