package Desafios.DesafioFinal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Principal {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Cartao cartaoNubank = new Cartao();
        ArrayList<Compra> listaDeCompras = new ArrayList<>();
        int x = 1;

        System.out.println("Digite o limite do cartão");
        cartaoNubank.setLimite(sc.nextDouble());
        while (x != 0){
            Compra compra = new Compra();
            sc.nextLine();
            System.out.println("Digite a descrição da compra:");
            compra.setCompra(sc.nextLine());
            System.out.println("Digite o valor da compra:");
            compra.setValor(sc.nextDouble());
            if (compra.getValor() <= cartaoNubank.getLimite()){
                listaDeCompras.add(compra);
                System.out.println("Digite 0 para sair ou 1 para continuar");
                x = sc.nextInt();
                cartaoNubank.saldo(compra.getValor());
            } else{
                System.out.println("Limite insuficiente");
                x = 0;
            }
        }

        System.out.println("***********************");
        System.out.println("COMPRAS REALIZADAS");
        Collections.sort(listaDeCompras);
        System.out.println(listaDeCompras);
        System.out.println("\nSaldo do cartão: " + cartaoNubank.getLimite());
        System.out.println("***********************");
        sc.close();
    }
}
