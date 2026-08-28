public class Computador {
    //criar os atributos
    private String marca;
    private String placaVideo;
    private int memoriaRAM;

    //primeiro passo - criar o metodo builder
    public static Computador builder(){
        return new Computador();
    }

    //criar os metodos para cada atributo
    public Computador marca(String marca){
        this.marca = marca;
        return this;
    }
    public Computador placaVideo(String placaVideo){
        this.placaVideo = placaVideo;
        return this;
    }
    public Computador memoriaRAM(int memoriaRAM){
        this.memoriaRAM = memoriaRAM;
        return this;
    }

    public Computador build(){
        return this;
    }

    public String getMarca() {
        return marca;
    }

    public String getPlacaVideo() {
        return placaVideo;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public String toString(){
        return "Computador{" +
                " marca= " + marca + " placa de Video= " + placaVideo
                + " RAM = " + memoriaRAM + '}';
    }
}
