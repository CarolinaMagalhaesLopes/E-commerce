import java.util.Random;

public class boleto implements metodo_pagamento {
    private String statusPagamento= "Aguadando Pagamento";
    private final String codigoBarras;

    public boleto(){
        this.codigoBarras="00190.000009 01234.567890 1234.67890 2 987600000" +(new Random().nextInt(100)+1);
    }

    @Override
    public boolean processarPagamento(double valor){
        // Boleto é sempre "processado" emitido, mas o status é "Pendente"
        this.statusPagamento="Bpleto Emitido";
        System.out.println("\n Boleto de R$" + valor+ "Gerado com sucesso.");
         System.out.println("\n Código de BArras" + codigoBarras);

    return true;//A emissão é bem-sucedida
    }

    @Override
    public String obterStatus(){
        //Boleto tem um status que muda ao longo do tempo
        return "Status do boleto:"+ statusPagamento+". Confirmação leva até 3 dias úteis";
    }


    
}
