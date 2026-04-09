public class Supermercado {
    public static void main(String[] args) {
        // Criando produtos para teste
        Produto p1 = new Produto("Arroz", 25.50f, 50);
        Perecivel leite = new Perecivel("Leite", 5.0f, 10, "10/05/2026");

        System.out.println("=== TESTE DE VENDAS ===");
        
        p1.vender(5); // Vende arroz normal
        
        leite.vender(); // Vende leite com verificação de validade

        System.out.println("\n=== STATUS FINAL DO ESTOQUE ===");
        System.out.println("Produto: " + p1.getNome() + " | Estoque: " + p1.getEstoque());
        System.out.println("Produto: " + leite.getNome() + " | Estoque: " + leite.getEstoque());
    }
}