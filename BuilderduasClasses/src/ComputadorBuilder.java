public class ComputadorBuilder {

    private Computador computador; //uma variavel que guarda o objeto que estamos construindo

    private ComputadorBuilder(){
        computador = new Computador(); // aqui estamos criando o objeto
    }

    //criando o builder
    public static ComputadorBuilder builder(){
        return new ComputadorBuilder();
    }
    //criando metodos para cada atributo
    public ComputadorBuilder marca(String marca){
        this.computador.setMarca(marca); //Pegue o computador que estou construindo e coloque o valor de marca nele.
        return this;
    }

    public ComputadorBuilder placaVideo(String placaVideo){
        this.computador.setPlacaVideo(placaVideo); //Pegue o computador que estou construindo e coloque o valor de placa de video nele.
        return this;
    }

    public ComputadorBuilder memoriaRAM(int memoriaRAM){
        this.computador.setMemoriaRAM(memoriaRAM); //Pegue o computador que estou construindo e coloque o valor de RAM nele.
        return this; //Retorne o Builder para eu poder continuar.
    }
     //criando build
    public Computador build(){
        return this.computador;
    } //Aqui finalmente entregamos o objeto que estava sendo construído.



}
