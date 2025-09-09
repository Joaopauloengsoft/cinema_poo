package Model;

public class Filme {
    private long id;
    private String titulo;
    private int duracao;
    private String genero;

    public Filme(){
        this.id = 0;
        this.titulo = "";
        this.duracao = 0;
        this.genero = "";
    }

    public Filme(long id, String titulo, int duracao, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.duracao = duracao;
        this.genero = genero;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
