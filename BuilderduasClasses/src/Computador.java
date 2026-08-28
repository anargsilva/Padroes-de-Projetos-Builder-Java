public class Computador {
    private String marca;
    private String placaVideo;
    private int memoriaRAM;

    //empity constructor
    public Computador(){
    }
    //getts e settes


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPlacaVideo() {
        return placaVideo;
    }

    public void setPlacaVideo(String placaVideo) {
        this.placaVideo = placaVideo;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    @Override
    public String toString(){
        return "Computador{ " + " marca= " + marca
                + " placa= " + placaVideo +
                " RAM= " + memoriaRAM + '}';
    }
}
