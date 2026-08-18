package cofrinhoVirtual;
import java.lang.IO.*;
import java.util.Scanner;
import static java.lang.IO.*;

public class Main {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        println("=== Cofrinho virtual ===");

        String titular = readln("Digite seu nome: ");

        println("Olá, " + titular);

        System.out.println("Quanto você quer economizar?");
        int valorMeta = scanner.nextInt();

        Cofrinho cofrinho = new Cofrinho();

        boolean executando = true;

        while (executando){

            println("");
            println("=== Menu de operações ===");
            println("| 1 - Adicionar um valor");
            println("| 2 - Retirar um valor ");
            println("| 3 - Acompanhar a meta ");
            println("| 4 - Sair do sistema ");

            String opcao = readln("Escolha uma opção: ");

            switch (opcao){
                case "1" -> {
                    double valorAdicionado = Double.parseDouble(readln("Digite o valor que deseja adicionar   : \n"));
                    cofrinho.adicionarValor(valorAdicionado);
                }
                case "2" -> {
                    double valorRetirado = Double.parseDouble(readln("Digite o valor que deseja sacar: \n"));
                    cofrinho.retirarValor(valorRetirado);
                }
                case "3" -> {
                    println("\nSeu saldo é de: " + cofrinho.getSaldo());
                    println("Sua meta é de: " + valorMeta);
                    print("Valor " + cofrinho.getProgresso(valorMeta) + "%" + " concluído" + "\n");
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