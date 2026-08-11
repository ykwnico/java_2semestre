package veiculos0408;

public class Moto {

    public String chassi;
    public String placa;
    public int cilindrada;

    public String ligar() { return "A moto ligou."; }

    public String desligar() { return "A moto desligou."; }

    public Moto(String chassi, String placa, int cilindrada) {
        this.chassi = chassi;
        this.placa = placa;
        this.cilindrada = cilindrada;
    }

    public Moto(String chassi, String placa) {
        this.chassi = chassi;
        this.placa = placa;
    }

    @Override
    public String toString() {
        return "--------- Moto --------- \n" +
                " | Chassi da moto: " + chassi +
                "\n | Placa da moto: " + placa +
                "\n | Quantas cilindradas tem a moto: " + cilindrada + "\n";
    }
}
