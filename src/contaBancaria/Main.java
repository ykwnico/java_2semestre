package contaBancaria;
import java.lang.IO.*;
import java.util.Scanner;

import static java.lang.IO.*;

public class Main {
    static void main() {

        println("=== Abertura de conta bancária ===");

        String titular = readln("Digite seu nome: ");
        double limite = Double.parseDouble(IO.readln("Digite o valor do limite aprovado: "));

        Conta conta = new Conta(titular, limite);

        boolean executando = true;

        println("");
        println("=== Menu de operações ===");

        while (executando){
            println("1 - Depositar ");
            println("2 - Sacar ");
            println("3 - Consultar saldo e limite ");
            println("4 - Sair do sistema ");

            String opcao = readln("Escolha uma opção: ");

            switch (opcao){
                case "1" -> {
                    double valorDeposito = Double.parseDouble(readln("Digite o valor que deseja depositar: \n"));
                    conta.depositar(valorDeposito);
                }
                case "2" -> {
                    double valorSaque = Double.parseDouble(readln("Digite o valor que deseja sacar: \n"));
                    conta.sacar(valorSaque);
                }
                case "3" -> {
                    println("\nSeu saldo é de: " + conta.getSaldo());
                    println("Seu limite é de: " + conta.getLimite() + "\n");
                }

                case "4" -> {
                    println("Saindo do sistema.");
                    executando = false;
                }
                default -> {
                    println("Deu red padrin");
                }

            }
        }
    }
}