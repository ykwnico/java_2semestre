package tamagotchi;

public class Main {
    static void main() {
        Tamagotchi tamagotchi1 = new Tamagotchi();

        tamagotchi1.setFome(10);
        tamagotchi1.setEnergia(80);
        tamagotchi1.setHumor();

        IO.println("Seu tamagocthi está com " + tamagotchi1.getFome() + " de fome");
        IO.println("Seu tamagotchi tem " + tamagotchi1.getEnergia() + " de energia");
        IO.println(tamagotchi1.getHumor());
    }

}
