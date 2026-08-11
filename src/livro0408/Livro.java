package livro0408;

public class Livro {

    public String nomeLivro;
    public String autorLivro;
    public String editoraLivro;
    public Double valorLivro;

    public Livro(String nomeLivro,  String autorLivro, String editoraLivro, Double valorLivro) {
        this.nomeLivro = nomeLivro;
        this.autorLivro = autorLivro;
        this.editoraLivro = editoraLivro;
        this.valorLivro = valorLivro;
    }

    
    @Override
    public String toString() {
        return " | Nome do livro: " + nomeLivro +
                "\n | Nome do autor: " + autorLivro +
                "\n | Nome da editora: " + editoraLivro +
                "\n | Valor do livro: R$ " + valorLivro;
    }
}
