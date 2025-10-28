public class Gerente extends Funcionario {
    public Gerente(int id, String nome) { super(id, nome); }
    public boolean podeRegistrarPonto() { return false; }
    public int limiteHorasExtras() { return 0; }
}
