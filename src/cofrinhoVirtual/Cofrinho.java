package cofrinhoVirtual;

public class Cofrinho {

    private String nome;
    private double saldo;
    private double meta; // valor que a pessoa quer economizar
    private double progresso;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getProgresso( double valorMeta ){
        double faltante = valorMeta - saldo;
        progresso = (faltante / valorMeta) * 100;
        return this.progresso;
    }


    public double getMeta() {
        return meta;
    }

    public void setMeta(double meta) {
        this.meta = meta;
    }

    public double adicionarValor(double valorAdicionado){
        if (valorAdicionado < 0){
            IO.println("nao pode man");
        } else {
            this.saldo += valorAdicionado;
            IO.println("valor adicionado");
        } return saldo;
    }

    public double retirarValor(double valorRetirado){
        if (valorRetirado > saldo){
            IO.println("nao pode");
        } else {
            this.saldo -= valorRetirado;
            IO.println("pode sim");
        } return saldo;
    }
}
