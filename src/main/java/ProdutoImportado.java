public class ProdutoImportado extends Produto {
    private double taxaImportacao;
    
    public ProdutoImportado(String n, double p, int e, double taxa) {
        super(n, p, e);
        this.taxaImportacao = taxa;
    }
    @Override
    public void vender(int qnt) {
        double precoComTaxa = getPreco() + taxaImportacao;
        System.out.println("Venda de Importado: " + getNome());
        System.out.println("Preço unitário com taxa: " + precoComTaxa);
        super.vender(qnt);
    }
}
