package Model;

public class Pagamento {
    private long id;
    private float valor;
    private String tipoPagamento;

    public Pagamento() {
        this.id = 0;
        this.valor = 0;
        this.tipoPagamento = "";
    }

    public Pagamento(long id, float valor, String tipoPagamento) {
        this.id = id;
        this.valor = valor;
        this.tipoPagamento = tipoPagamento;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public String getTipoPagamento() {
        return tipoPagamento;
    }

    public void setTipoPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }
}

