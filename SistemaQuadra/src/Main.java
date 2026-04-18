import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SistemaQuadra sistema = new SistemaQuadra();

        Cliente cliente1 = new Cliente(1, "Carlos", "44999999999");
        Cliente cliente2 = new Cliente(2, "João", "44988888888");

        Horario horario1 = new Horario(1, "08:00 às 09:00", 100.0);
        Horario horario2 = new Horario(2, "09:00 às 10:00", 120.0);
        Horario horario3 = new Horario(3, "10:00 às 11:00", 110.0);

        sistema.cadastrarCliente(cliente1);
        sistema.cadastrarCliente(cliente2);
        sistema.cadastrarHorario(horario1);
        sistema.cadastrarHorario(horario2);
        sistema.cadastrarHorario(horario3);

        LocalDate hoje = LocalDate.now();

        sistema.registrarAluguel(new Aluguel(1, cliente1, horario1, hoje));
        sistema.registrarAluguel(new Aluguel(2, cliente1, horario2, hoje));
        sistema.registrarAluguel(new Aluguel(3, cliente2, horario3, hoje));

        try {
            sistema.registrarAluguel(new Aluguel(4, cliente2, horario1, hoje));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao registrar aluguel: " + e.getMessage());
        }

        System.out.println("\nAluguéis do dia " + hoje + ":");
        List<Aluguel> alugueisDoDia = sistema.consultarAlugueisPorData(hoje);
        for (Aluguel aluguel : alugueisDoDia) {
            System.out.println(aluguel);
        }

        double totalCliente1 = sistema.calcularTotalClienteNoDia(cliente1, hoje);
        System.out.println("\nTotal de " + cliente1.getNome() + " no dia: R$ " + totalCliente1);
    }
}
