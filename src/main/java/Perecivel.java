public class Perecivel extends Produto {
    private String dataValidade;

    public Perecivel(String n, float p, int e, String data) {
        super(n, p, e); // Passa os dados para o construtor da "mãe"
        this.dataValidade = data;
    }

    // Sobrescrita do método vender para verificar validade (Missão 2)
    public void vender() {
        System.out.println("Verificando validade do item (Validade: " + dataValidade + ")...");
        
        if (getEstoque() > 0) {
            super.vender(1); // Chama o vender da mãe para tirar 1 do estoque
            System.out.println("Item perecível processado com sucesso.");
        } else {
            System.out.println("Item indisponível no estoque!");
        }
    }
}
