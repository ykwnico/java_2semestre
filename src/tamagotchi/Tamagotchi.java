package tamagotchi;

public class Tamagotchi {

    private int fome;
    private int energia;
    private int humor;

    public void setFome(int fome) {
        if (fome < 0){
            this.fome = 0;
        } else if (fome > 100) {
            this.fome = 100;
        } else {
            this.fome = fome;
        }
    }

    public int getFome() {
        return fome;
    }

    public void setEnergia(int energia) {
        if (energia < 0){
            this.energia = 0;
        } else if (energia > 100) {
            this.energia = 100;
        } else{
            this.energia = energia;
        }
    }

    public int getEnergia() {
        return energia;
    }

    public void setHumor() {
        int saciedade = 100 - fome;
        humor = (saciedade + energia) / 2;
    }

    public int getHumor() {
        if (humor <= 24) {
            IO.println("Seu Tamagotchi está muito triste :((");
        } else if (humor <= 49) {
            IO.println("Seu Tamagotchi está triste :(");
        } else if (humor <= 74) {
            IO.println("Seu Tamagotchi está feliz :)");
        } else {
            IO.println("Seu Tamagotchi está muito feliz :))");
        }
        return humor;
    }

}