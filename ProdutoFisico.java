public class ProdutoFisico extends Produto {
    private double pesoKg;
    private final double custoFrete = 15.00;
    private static final double impostoPadrao = 0.10; // Exemplo de 10% de imposto

    public ProdutoFisico(String nome, double precoBase, double pesoKg) {
        super(nome, precoBase);
        this.pesoKg = pesoKg;
    }

    @Override
    public double calcularPrecoComImposto() {
        // Preço final = Preço base + (Preço base * imposto padrão)
        return getPrecoBase() * (1 + impostoPadrao);
    }

    @Override
    public double calcularCustoAdicional() {
        return custoFrete + (pesoKg * 2.0);
    }

    //metodo próprio do ProdutoFisico
    public void estimarEntrega(){
        System.out.println("\nFrete Estimado: R$"+ String.format("%.2f" , calcularCustoAdicional()));
        System.out.println("\nPrazo de entrega: de 5 a 7 dias úteis");
    }
}
