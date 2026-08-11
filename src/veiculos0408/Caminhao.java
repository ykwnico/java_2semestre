package veiculos0408;

public class Caminhao {

    public String motor;
    public String quantPneus;
    public int quantmarchas;

    public String transportar() {
        return "O caminhão está transportando.";
    }

    public String buzinar() {
        return "O caminhão buzinou.";
    }

    public Caminhao(String motor, String quantPneus, int quantMarchas) {
        this.motor = motor;
        this.quantPneus = quantPneus;
        this.quantmarchas = quantMarchas;
    }

    public Caminhao(String motor, String quantPneus) {
        this.motor = motor;
        this.quantPneus = quantPneus;
    }

    @Override
    public String toString() {
        return "--------- Caminhão --------- \n" +
                " | Motor do caminhão: " + motor +
                "\n | Quantidade de pneus: " + quantPneus +
                "\n | Quantidade de marchas: " + quantmarchas + "\n";
    }
}
