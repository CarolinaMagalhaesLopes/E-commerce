import java.util.Random;

public class cartao_credito implements metodo_pagamento {

    private String statusPagamento= " PENDENTE";
    private final String numeroCartao;
    

    public cartao_credito(String numeroCartao){
        this.numeroCartao = numeroCartao;
    }


    @Override
    public boolean processarPagamento(double valor){
        if(new Random().nextDouble() < 0.20){
            this.statusPagamento = "Recusado pela Operadora";
            System.out.println("\nPagamento R$" + valor+ "Recusado para o cartão"+ numeroCartao.substring(0,4)+"...");
            return false;
        }else{
            this.statusPagamento="APROVADO";
            System.out.println("\n Pagamento R$ " + valor + "aprovado com Cartão de Crédito.....");
            return true;
        }
    }
    public String obterStatus(){
        return " Status do Cartão:" +statusPagamento;
    }
}
