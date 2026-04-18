import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SistemaQuadra {
    private List<Cliente> clientes;
    private List<Horario> horarios;
    private List<Aluguel> alugueis;

    public SistemaQuadra() {
        this.clientes = new ArrayList<>();
        this.horarios = new ArrayList<>();
        this.alugueis = new ArrayList<>();
    }

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void cadastrarHorario(Horario horario) {
        horarios.add(horario);
    }

    public void registrarAluguel(Aluguel aluguel) {
        for (Aluguel existente : alugueis) {
            if (existente.getData().equals(aluguel.getData()) &&
                existente.getHorario().getId() == aluguel.getHorario().getId()) {
                throw new IllegalArgumentException("Este horário já está ocupado nesta data.");
            }
        }
        alugueis.add(aluguel);
    }

    public List<Aluguel> consultarAlugueisPorData(LocalDate data) {
        List<Aluguel> resultado = new ArrayList<>();
        for (Aluguel aluguel : alugueis) {
            if (aluguel.getData().equals(data)) {
                resultado.add(aluguel);
            }
        }
        return resultado;
    }

    public double calcularTotalClienteNoDia(Cliente cliente, LocalDate data) {
        double total = 0;
        for (Aluguel aluguel : alugueis) {
            if (aluguel.getCliente().getId() == cliente.getId() &&
                aluguel.getData().equals(data)) {
                total += aluguel.getValorCobrado();
            }
        }
        return total;
    }
}
