package veiculos0408;

public class Main {
    public static void main(String[] args) {

         Bicicleta bicicleta1 = new Bicicleta("Slick", 21, "Hardtail");
         Caminhao caminhao1 = new Caminhao("V12", "10", 14);
         Carro carro1 = new Carro("SUV", "Volkswagen", "Azul Goiaba");
         Moto moto1 = new Moto("9BWZZ3775NP123456", "RAV8J42", 330);

         bicicleta1.pedalar();
         bicicleta1.trocarMarcha();

         caminhao1.buzinar();
         caminhao1.transportar();

         carro1.acelerar();
         carro1.frear();

         moto1.desligar();
         moto1.ligar();

        System.out.println(bicicleta1);
        System.out.println(bicicleta1.pedalar());
        System.out.println(bicicleta1.trocarMarcha());

        System.out.println(caminhao1);
        System.out.println(caminhao1.transportar());
        System.out.println(caminhao1.buzinar());


        System.out.println(carro1);
        System.out.println(carro1.acelerar());
        System.out.println(carro1.frear());


        System.out.println(moto1);
        System.out.println(moto1.desligar());
        System.out.println(moto1.ligar());
    }
}
