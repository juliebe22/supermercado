public class Venda {
    public void processarItem(Produto p, int quantidade) {
        System.out.println("--- Recibo ---");
        System.out.println("Item: " + p.getNome());
        
        double total = p.getPreco() * quantidade;
        
        p.vender(quantidade);
        
        System.out.println("Valor Total da Compra: R$ " + total);
    }
}
