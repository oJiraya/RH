public class Estagiario extends Funcionario {
    public Estagiario(int id, String nome) { super(id, nome); }
    public boolean podeRegistrarPonto() { return false; }
    public int limiteHorasExtras() { return 0; }
}
