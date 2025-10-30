public class ProdutoDigital extends Produto {
    
    private String linkDowload;
    private double impostoReduzido = 0.05;

    public ProdutoDigital(String nome, double precoBase, String linkDowload){
        super(nome, precoBase);
        this.linkDowload= linkDowload;
    }

    @Override
    public double calcularPrecoComImposto(){
        return getPrecoBase() * (1 + impostoReduzido);

    }

    @Override
    public double calcularCustoAdicional(){
        return 0.0;
    }
    
    public void iniciarDowload() {
        System.out.println("\n Link de Dowload Liberado" + linkDowload);
        System.out.println("\nComeçando o Dowload....(Entrega imediata)");
    }
}
