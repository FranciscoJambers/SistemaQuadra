public class Horario {
    private int id;
    private String faixaHorario;
    private double valor;

    public Horario(int id, String faixaHorario, double valor) {
        if (faixaHorario == null || faixaHorario.trim().isEmpty()) {
            throw new IllegalArgumentException("A faixa de horário não pode ser vazia.");
        }
        if (valor < 0) {
            throw new IllegalArgumentException("O valor do horário não pode ser negativo.");
        }
        this.id = id;
        this.faixaHorario = faixaHorario.trim();
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public String getFaixaHorario() {
        return faixaHorario;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Horario{id=" + id + ", faixaHorario='" + faixaHorario + "', valor=" + valor + "}";
    }
}
