public class Produto {
    private String nome;
    private float preco;
    private int estoque;

    public Produto(String n, float p, int e) {
        this.nome = n;
        setPreco(p); // Usa o setter para validar o preço inicial
        setEstoque(e); // Usa o setter para validar o estoque inicial
    }

    // --- GETTERS E SETTERS (Missão 1) ---
    public String getNome() { return nome; }
    
    public float getPreco() { return preco; }
    public void setPreco(float preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Erro: Preço não pode ser negativo!");
        }
    }

    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) {
        if (estoque >= 0) {
            this.estoque = estoque;
        } else {
            System.out.println("Erro: Estoque não pode ser negativo!");
        }
    }

    // --- MÉTODOS DE NEGÓCIO ---
    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            this.estoque += qtd;
        }
    }

    public void vender(int qtd) {
        if (qtd > 0 && qtd <= this.estoque) {
            this.estoque -= qtd;
            System.out.println("Venda de " + qtd + " unidades de " + nome + " realizada.");
        } else {
            System.out.println("Erro: Estoque insuficiente ou quantidade inválida para " + nome);
        }
    }
}