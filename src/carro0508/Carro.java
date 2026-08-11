package carro0508;

public class Carro {
    public String marca;
    public String modelo;
    public int numPortas;

    public Carro(String marca, String modelo, int numPortas) {
        this.marca = marca;
        this.modelo = modelo;
        this.numPortas = numPortas;
    }

    @Override
    public String toString() {
        return " | Marca do carro: " + marca +
                "\n | Modelo do carro: " + modelo +
                "\n | Número de portas: " + numPortas;
    }
}
