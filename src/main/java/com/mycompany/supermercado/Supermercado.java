public class Supermercado {
    public static void main(String[] args) {
        // Podutos:
        Produto p1 = new Produto("Arroz", 25.50, 50);
        Perecivel leite = new Perecivel("Leite", 5.0, 10, "10/05/2026");
        ProdutoImportado vinho = new ProdutoImportado("Vinho", 80.0, 5, 25.0);

        // Gestor de vendas
        Venda gestor = new Venda();

        // Vendas 
        gestor.processarItem(p1, 2);      // Normal
        gestor.processarItem(vinho, 1);   // Com taxa 
       
        leite.vender(); 
    }
}