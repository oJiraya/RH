import java.util.*;
import java.time.*;

public class Classe {
    private Map<Integer, Funcionario> lista = new HashMap<>();
    private Map<Integer, List<Registro>> registros = new HashMap<>();

    public void criar(Funcionario f) {
        if (lista.containsKey(f.getId())) {
            System.out.println("Id já cadastrado");
            return;
        }
        lista.put(f.getId(), f);
        System.out.println("Funcionário criado: " + f.getNome());
    }

    public void remover(int id) {
        if (lista.remove(id) != null) System.out.println("Removido");
        else System.out.println("Id não encontrado");
    }

    public void listar() {
        if (lista.isEmpty()) System.out.println("Nenhum funcionário");
        else lista.values().forEach(f -> System.out.println(f.getId() + " - " + f.getNome() + " (" + f.getClass().getSimpleName() + ")"));
    }

    public void registrar(int id, LocalDate dia, LocalTime entrada, LocalTime saida) {
        Funcionario f = lista.get(id);
        if (f == null) {
            System.out.println("Funcionário não encontrado");
            return;
        }
        if (!f.podeRegistrarPonto()) {
            System.out.println(f.getClass().getSimpleName() + " não registra ponto");
            return;
        }
        if (!validarHorario(entrada, saida)) return;

        double horas = Duration.between(entrada, saida).toHours() - 1;
        int extras = (int) (horas - 8);
        if (extras > f.limiteHorasExtras()) {
            System.out.println("Limite de horas extras excedido para " + f.getClass().getSimpleName());
            return;
        }
        Registro r = new Registro(dia, entrada, saida);
        registros.putIfAbsent(id, new ArrayList<>());
        registros.get(id).add(r);
        System.out.println("Registro salvo");
    }

    private boolean validarHorario(LocalTime entrada, LocalTime saida) {
        if (!saida.isAfter(entrada)) {
            System.out.println("Saída não pode ser antes ou igual à entrada");
            return false;
        }
        if (entrada.isBefore(LocalTime.of(6, 0))) {
            System.out.println("Entrada antes das 6h inválida");
            return false;
        }
        if (saida.isAfter(LocalTime.of(22, 0))) {
            System.out.println("Saída após 22h inválida");
            return false;
        }
        return true;
    }

    public void listarRegistros(int id) {
        List<Registro> listaR = registros.get(id);
        if (listaR == null || listaR.isEmpty()) System.out.println("Nenhum registro encontrado");
        else listaR.forEach(System.out::println);
    }
}
