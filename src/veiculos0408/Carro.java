package veiculos0408;

public class Carro {

    private String cor;
    private String modelo;
    private String marca;

    public String acelerar(){
        return "O carro acelerou.";
    }
    public String frear(){
        return "O carro freou.";
    }

    public Carro(String modelo, String marca, String cor) {
        this.modelo = modelo;
        this.marca = marca;
        this.cor = cor;
    }

    public Carro(String modelo, String cor) {
        this.modelo = modelo;
        this.cor = cor;
    }

    public String getMarca() {
        return marca;
    }

    @Override
    public String toString() {
        return  "--------- Carro --------- \n" +
                " | Modelo do carro: " + modelo +
                "\n | Marca do carro: " + marca +
                "\n | Cor do carro: "+ cor + "\n" ;
    }
}
