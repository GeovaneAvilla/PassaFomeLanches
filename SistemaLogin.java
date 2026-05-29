package passafomelanches;

public class Insumo {
    private int id;
    private String nome;
    private int quantidadeEstoque;
    private String unidadeMedida; // Ex: "unidades", "fatias", "gramas"

    public Insumo(int id, String nome, int quantidadeEstoque, String unidadeMedida) {
        this.id = id;
        this.nome = nome;
        this.quantidadeEstoque = quantidadeEstoque;
        this.unidadeMedida = unidadeMedida;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public String getUnidadeMedida() { return unidadeMedida; }

    // Método que dá baixa real no estoque da matéria-prima
    public void reduzirEstoque(int quantidadeGasta) {
        this.quantidadeEstoque -= quantidadeGasta;
    }
}