import java.time.LocalDate;

public class Aluguel {
    private int id;
    private Cliente cliente;
    private Horario horario;
    private LocalDate data;
    private double valorCobrado;

    public Aluguel(int id, Cliente cliente, Horario horario, LocalDate data) {
        if (cliente == null) {
            throw new IllegalArgumentException("O cliente deve ser informado.");
        }
        if (horario == null) {
            throw new IllegalArgumentException("O horário deve ser informado.");
        }
        if (data == null) {
            throw new IllegalArgumentException("A data deve ser informada.");
        }
        this.id = id;
        this.cliente = cliente;
        this.horario = horario;
        this.data = data;
        this.valorCobrado = horario.getValor();
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Horario getHorario() {
        return horario;
    }

    public LocalDate getData() {
        return data;
    }

    public double getValorCobrado() {
        return valorCobrado;
    }

    @Override
    public String toString() {
        return "Aluguel{id=" + id +
                ", cliente='" + cliente.getNome() + '\'' +
                ", horario='" + horario.getFaixaHorario() + '\'' +
                ", data=" + data +
                ", valorCobrado=" + valorCobrado +
                '}';
    }
}
