package atividades.introPOO;

import java.time.LocalDate;

public class Main {
    static void main(){

        Playlist playlist1 = new Playlist();
        playlist1.nomePlaylist = "Playlist 1";
        playlist1.descricaoPlaylist = "Essa é a minha primeira playlist.";
        playlist1.nomePerfil = "ykwnico";
        playlist1.qtdMusicas = 15;
        playlist1.dataDeCriacao = LocalDate.now();

        System.out.println(playlist1);
    }
}
