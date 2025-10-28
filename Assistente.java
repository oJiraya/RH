public class Assistente extends Funcionario {
    public Assistente(int id, String nome) { super(id, nome); }
    public boolean podeRegistrarPonto() { return true; }
    public int limiteHorasExtras() { return 3; }
}
