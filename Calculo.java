import java.util.*;
import java.time.*;

public class Calculo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Classe c = new Classe();

        while (true) {
            System.out.println("\n=== PORTAL RH ===");
            System.out.println("1 - Criar funcionário");
            System.out.println("2 - Remover funcionário");
            System.out.println("3 - Listar funcionários");
            System.out.println("4 - Registrar ponto");
            System.out.println("5 - Listar registros");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");
            int op = sc.nextInt(); sc.nextLine();

            if (op == 1) {
                System.out.println("1-Gerente  2-Coordenador  3-Analista  4-Assistente  5-Estagiario");
                int tipo = sc.nextInt(); sc.nextLine();
                System.out.print("Id: ");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                Funcionario f = switch (tipo) {
                    case 1 -> new Gerente(id, nome);
                    case 2 -> new Coordenador(id, nome);
                    case 3 -> new Analista(id, nome);
                    case 4 -> new Assistente(id, nome);
                    case 5 -> new Estagiario(id, nome);
                    default -> null;
                };
                if (f != null) c.criar(f);
                else System.out.println("Opção inválida");
            }
            else if (op == 2) {
                System.out.print("Id: ");
                int id = sc.nextInt();
                c.remover(id);
            }
            else if (op == 3) {
                c.listar();
            }
            else if (op == 4) {
                System.out.print("Id: ");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("Data (AAAA-MM-DD): ");
                LocalDate data = LocalDate.parse(sc.nextLine());
                System.out.print("Entrada (HH:MM): ");
                LocalTime entrada = LocalTime.parse(sc.nextLine());
                System.out.print("Saída (HH:MM): ");
                LocalTime saida = LocalTime.parse(sc.nextLine());
                c.registrar(id, data, entrada, saida);
            }
            else if (op == 5) {
                System.out.print("Id: ");
                int id = sc.nextInt();
                c.listarRegistros(id);
            }
            else if (op == 6) {
                System.out.println("Saindo...");
                break;
            }
            else System.out.println("Opção inválida");
        }
    }
}
