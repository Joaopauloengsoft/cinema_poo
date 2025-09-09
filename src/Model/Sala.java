package Model;

public class Sala {
    private long id;
    private int capacidade;

    public Sala (){
        this.id = 0;
        this.capacidade = 0;
    }

    public Sala(long id, int capacidade) {
        this.id = id;
        this.capacidade = capacidade;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
}
