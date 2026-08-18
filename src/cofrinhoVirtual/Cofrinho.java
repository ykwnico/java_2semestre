package cofrinhoVirtual;

public class Cofrinho {

    private String nome;
    private double saldo = 0;
    private double meta; // valor que a pessoa quer economizar

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    private double setSaldo(){
        return this.saldo;
    }

    public double getMeta() {
        return meta;
    }

    public void setMeta(double meta) {
        this.meta = meta;
    }

    public double adicionarValor(){
        if (adicionarValor() < 0){
            IO.println("nao pode man");
        } else {
            IO.println("valor adicionado");
        } return this.setSaldo();
    }

    public double retirarValor(){
        if (retirarValor() > saldo){
            IO.println("nao pode");
        } else {
            IO.println("pode sim");
        } return this.saldo;
    }
}
