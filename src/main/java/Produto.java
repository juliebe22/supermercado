public class Produto {
    private String nome;
    private double preco; 
    private int estoque;

    public Produto(String n, double p, int e) { 
        this.nome = n;
        setPreco(p);
        setEstoque(e);
    }
    
    public String getNome() {return this.nome;}    
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { 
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

    public void vender(int qtd) {
        if (qtd > 0 && qtd <= this.estoque) {
            this.estoque -= qtd;
            System.out.println("Venda realizada.");
        } else {
            System.out.println("Erro no estoque!");
        }
    }    
    
}