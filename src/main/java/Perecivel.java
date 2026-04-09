public class Perecivel extends Produto {
    private String dataValidade;

    public Perecivel(String n, double p, int e, String data) { 
        super(n, p, e);
        this.dataValidade = data;
    }

    public void vender() {
        System.out.println("Verificando validade: " + dataValidade);
        if (getEstoque() > 0) {
            super.vender(1);
        } else {
            System.out.println("Item indispónivel.");
        }
    }
}