package carro0508;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Carro> listaCarros = new ArrayList<>();

        System.out.println("Quantos carros deseja registrar?");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < quantidade; i++){
            System.out.print("Digite a marca do carro " + (i + 1) + ": " );
            String marca = scanner.nextLine();

            System.out.print("Digite o modelo do carro "  + (i + 1) + ": ");
            String modelo = scanner.nextLine();

            System.out.print("Digite o número de portas " + (i + 1) + ": " );
            int portas = scanner.nextInt();
            scanner.nextLine();

            Carro novoCarro = new Carro(marca, modelo, portas);
            listaCarros.add(novoCarro);
        }


        System.out.println("Lista de carros: ");

        for (int i = 0; i < listaCarros.size(); i++){
            System.out.println(listaCarros.get(i));
        }
        scanner.close();
    }
}
