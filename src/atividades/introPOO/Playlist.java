package atividades.introPOO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Playlist {
    String nomePlaylist;
    String descricaoPlaylist;
    String nomePerfil;
    int qtdMusicas;
    LocalDate dataDeCriacao;

    List<Musica> musicas = new ArrayList<>();


    public String adicionarMusica(){
        return "Música adicionada a playlist " + nomePlaylist  ;
    }

    public String excluirMusica(){
        return "Música excluida da playlist." + nomePlaylist;
    }

    public String tocarPlaylist(){
        return "Playlist" + nomePlaylist + "sendo tocada agora.";
    }

    @Override
    public String toString() {
        return  " | Playlist: " + nomePlaylist +
                "\n | Descrição: " + descricaoPlaylist +
                "\n | Criada por: " + nomePerfil +
                "\n | Quantidade de músicas: " +  qtdMusicas +
                "\n | Data de criação: " + dataDeCriacao;
    }
}


