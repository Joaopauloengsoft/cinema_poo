package Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Sessao {
    private long id;
    private List<Sala> sala;
    private List<Filme> filme;
    private Date horario;
    private int ingressoVendidos;
    private String status;


    public Sessao() {
        this.id = 0;
        this.sala = new ArrayList<>();
        this.filme = new ArrayList<>();
        this.horario = new Date();
        this.ingressoVendidos = 0;
        this.status = "";
    }

    public Sessao(long id, List<Sala> sala, List<Filme> filme, Date horario, int ingressoVendidos, String status) {
        this.id = id;
        this.sala = sala;
        this.filme = filme;
        this.horario = horario;
        this.ingressoVendidos = ingressoVendidos;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public List<Sala> getSala() {
        return sala;
    }

    public void setSala(List<Sala> sala) {
        this.sala = sala;
    }

    public List<Filme> getFilme() {
        return filme;
    }

    public void setFilme(List<Filme> filme) {
        this.filme = filme;
    }

    public Date getHorario() {
        return horario;
    }

    public void setHorario(Date horario) {
        this.horario = horario;
    }

    public int getIngressoVendidos() {
        return ingressoVendidos;
    }

    public void setIngressoVendidos(int ingressoVendidos) {
        this.ingressoVendidos = ingressoVendidos;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
