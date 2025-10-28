public class Analista extends Funcionario {
    public Analista(int id, String nome) { super(id, nome); }
    public boolean podeRegistrarPonto() { return true; }
    public int limiteHorasExtras() { return 3; }
}
