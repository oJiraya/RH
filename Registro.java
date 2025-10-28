import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;

public class Registro {
    private LocalDate dia;
    private LocalTime entrada;
    private LocalTime saida;
    private double horasTrabalhadas;

    public Registro(LocalDate dia, LocalTime entrada, LocalTime saida) {
        this.dia = dia;
        this.entrada = entrada;
        this.saida = saida;
        this.horasTrabalhadas = Duration.between(entrada, saida).toHours() - 1;
    }

    public double getHorasTrabalhadas() { return horasTrabalhadas; }

    public String toString() {
        return "Dia: " + dia + " | Entrada: " + entrada + " | Saída: " + saida + " | Horas: " + horasTrabalhadas;
    }
}
