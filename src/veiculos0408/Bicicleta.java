package veiculos0408;

public class Bicicleta {

    public String tipoPneu;
    public int aro;
    public String tipoSuspensao;

    public String trocarMarcha(){
        return "A bicicleta trocou de marcha.";
    }
    public String pedalar(){
        return "Pedalando.";
    }

    public Bicicleta(String tipoPneu, int aro, String tipoSuspensao) {
        this.tipoPneu = tipoPneu;
        this.aro = aro;
        this.tipoSuspensao = tipoSuspensao;
    }

    public Bicicleta(String tipoPneu, int aro) {
        this.tipoPneu = tipoPneu;
        this.aro = aro;
    }

    @Override
    public String toString() {
        return "--------- Bicicleta --------- \n" +
                " | Tipo de Pneu: " + tipoPneu +
                "\n | Aro da bicicleta:  " + aro +
                "\n | Tipo de suspensão:  " + tipoSuspensao + "\n";
    }
}
