package Model;

import java.util.ArrayList;
import java.util.List;

public class Ingresso {
    private long id;
    private String tipo; // EX: Meia, inteira...
    private List<Sessao> sessao;
    private List<Cliente> cliente;
    private String assento;
    private float preco;

    public Ingresso() {
        this.id = 0;
        this.tipo = "";
        this.sessao = new ArrayList<Sessao>();
        this.cliente = new ArrayList<Cliente>();
        this.assento = "";
        this.preco = 0;
    }

    public Ingresso(long id, String tipo, List<Sessao> sessao, List<Cliente> cliente, String assento, float preco) {
        this.id = id;
        this.tipo = tipo;
        this.sessao = sessao;
        this.cliente = cliente;
        this.assento = assento;
        this.preco = preco;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Sessao> getSessao() {
        return sessao;
    }

    public void setSessao(List<Sessao> sessao) {
        this.sessao = sessao;
    }

    public List<Cliente> getCliente() {
        return cliente;
    }

    public void setCliente(List<Cliente> cliente) {
        this.cliente = cliente;
    }

    public String getAssento() {
        return assento;
    }

    public void setAssento(String assento) {
        this.assento = assento;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }
}
