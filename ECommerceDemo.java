import java.util.Scanner;

public class ECommerceDemo {

    public static void main(String[] args) {
        System.out.println("\n==Sistema E-Commerce: Demostração de TAD Interativa");

        Scanner leia= new Scanner(System.in);

        ProdutoFisico livro= new ProdutoFisico("Livro Inglês tecnico programação", 80.00, 1.05);

        ProdutoDigital eCurso= new ProdutoDigital("Curso DATABASE", 250.00, "http");

        livro.exibirDetalhes();
        eCurso.exibirDetalhes();

        CarrinhodeCompras carrinho= new CarrinhodeCompras();

        carrinho.adicionarItem(eCurso);
        carrinho.adicionarItem(livro);

        metodo_pagamento metodoEscolhido= null;

        System.out.println("\n----------------------------------------------------------------------------");
        System.out.println("\nSelecione o Método de Pagamento:");
        System.out.println("\n1- Cartão de crédito");
        System.out.println("\n2- Boleto Bancário");
        System.out.println("\nDigite 1 ou 2:");
        int escolha = leia.nextInt();

        switch (escolha) {
            case 1:
                System.out.println("\nDigite os  4 últimos dígitos do cartão");
                String ultimosDigitos=leia.nextLine();
                metodoEscolhido= new cartao_credito("5555.xxxx.xxxx" + ultimosDigitos);
                break;
            case 2:
            metodoEscolhido= new boleto();
            break;

        
            default:
            System.out.println("\n Opção Iválida. Usando o cartão de créditp como padrão.");
            metodoEscolhido = new cartao_credito("0000.xxxx.xxxx.0000");
                break;
        }

        if (metodoEscolhido != null) {
            carrinho.checkout(metodoEscolhido);
            System.out.println("Status final de Transação:" + metodoEscolhido.obterStatus());
            
        }else{
            System.out.println("\nNão foi possível obter Status");
        }
        leia.close();
    }
    
}
