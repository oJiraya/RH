public class Coordenador extends Funcionario {
    public Coordenador(int id, String nome) { super(id, nome); }
    public boolean podeRegistrarPonto() { return false; }
    public int limiteHorasExtras() { return 5; }
}
