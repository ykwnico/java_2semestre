package contaBancaria;

public class Conta {
    private String titular;
    private double saldo = 0;
    private double limite;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo(){
        return this.saldo;
    }

    public double getLimite() {
        return this.limite;
    }

    public double depositar(double depositar) {
        if (depositar < 0) {
            IO.println("Impossível depositar esse valor. (Valor menor que zero)");
        } else {
            this.saldo += depositar;
            IO.println("Depósito feito com sucesso");
        }
        return saldo;
    }

    public double sacar(double sacar){
        if (sacar > saldo + limite){
            IO.println("Impossível sacar esse valor. (Falta de saldo)");

        } else if (sacar <= saldo){
            IO.println("Dinheiro sacado.");
            IO.println("Saldo atual: " + saldo);
            IO.println("Limite atual: " + limite);

        } else if (sacar > saldo && sacar <= saldo + limite){
            this.limite = this.limite - (sacar - this.saldo);
            this.saldo = 0;

            IO.println("Saque realizado.");
            IO.println("Saldo atual: " + this.saldo);
            IO.println("Limite atual: " + this.limite);
        }
        return this.getSaldo();
    }

    public Conta(String titular, double limite) {
        this.titular = titular;
        this.limite = limite;
    }
}