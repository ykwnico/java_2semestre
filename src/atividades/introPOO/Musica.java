package atividades.introPOO;

public class Musica {
        String nomeMusica;
        String nomeCantor;
        String nomeAlbum;
        int duracaoMusica;

        public String tocarMusica(){
                return "Música" + nomeMusica + "tocando agora.";
        }

        public String pararMusica(){
                return "Música" + nomeMusica + "foi pausada.";
        }

        @Override
        public String toString() {
                return  "| Nome da música: " + nomeMusica +
                        "| Nome do cantor: " + nomeCantor +
                        "| Nome do álbum: " + nomeAlbum +
                        "| Duração da música: " + duracaoMusica;
        }
}
