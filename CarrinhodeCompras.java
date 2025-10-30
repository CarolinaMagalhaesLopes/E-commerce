import java.util.ArrayList;
import java.util.List;

public class CarrinhodeCompras {

    private List<Produto> itens = new ArrayList<>();

    public void adicionarItem(Produto produto){
        this.itens.add(produto);
        System.out.println("\nAdicionando ao carrinho: " + produto.getNome());
    }

    public double calcularTotal(){
        double total= 0;

        for(Produto item:itens){
            total += item.calcularPrecoComImposto(); //total+total= item.calcularPrecoComImposto
        }
        return total;
    
    }
    public double calcularCustoAdicionalTotal() {
        double custototal= 0;
        for (Produto item:itens){
            custototal +=item.calcularCustoAdicional();
        }
        return custototal;
    }

    public void checkout (metodo_pagamento pagamento){
        double subTotal = calcularTotal();
        double CustoAdicional= calcularCustoAdicionalTotal();
        double totalFinal = subTotal + CustoAdicional;

        System.out.println("\n--------------Resumo do chekout--------------------");
        System.out.println("\nSubTotal(Itens c/ imposto): R$"+ String.format("%.2f", subTotal));
        System.out.println("\nCusto Adicional(Frete/Outros): R$"+ String.format("%.2f", CustoAdicional));
        System.out.println("\nTotal final a pagar: R$"+ String.format("%.2f", totalFinal));

        boolean sucesso= pagamento.processarPagamento(totalFinal);
        if (sucesso) {
            System.out.println("\n Transação enviada para processamento. Status: " + pagamento.obterStatus());

            System.out.println("\n ------Iniciando Processo de entrega------");

            for(Produto item:itens){
                if(item instanceof ProdutoFisico){
                    ((ProdutoFisico) item).estimarEntrega();
                }else if (item instanceof ProdutoDigital) {
                    ((ProdutoDigital)item).iniciarDowload();
                    
                }
            }
        }else{
            System.err.println("\n Erro no pagamento. por favor, tente outro método.");
        }

    }
    
}
