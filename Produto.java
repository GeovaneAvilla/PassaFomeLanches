package passafomelanches;

public class Cliente {
    private int id;
    private String nome;

    public Cliente(int id, String nome, String cpf, String tel, String email) {
        this.id = id;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Certifique-se de que este método não tenha o "throw new UnsupportedOperationException"
    public String toUpperCase() {
        return nome != null ? nome.toUpperCase() : "";
    }
}