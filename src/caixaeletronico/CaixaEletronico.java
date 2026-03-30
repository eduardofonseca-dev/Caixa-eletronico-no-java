package caixaeletronico;

import java.util.Scanner;

public class CaixaEletronico {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Olá, João");
		double saldo = 1000.00;
		int opcao = 1;
		
		
		while(opcao!=3) {
			System.out.println("Opção 1 - Ver Saldo");
			System.out.println("--------------");
			System.out.println("Opção 2 - Sacar dinheiro");
			System.out.println("--------------");
			System.out.println("Opção 3 - Sair");
			System.out.println("--------------");
			System.out.println("Escolha a sua opção: ");
			
			opcao = sc.nextInt();
		
          
          
		switch(opcao) {
		case 1:
			System.out.println(saldo);
			break;
			
		case 2: 
			System.out.println("Insira o valor que deseja sacar: ");
			double valordosaque = sc.nextDouble();
		   
			if(valordosaque<= 1000) {
		    	saldo = saldo - valordosaque;
		    	System.out.println("Novo saldo = " + saldo);
		    	System.out.println("---------------------");
			} else if (valordosaque > saldo) {
		        System.out.println("Saldo insuficiente");
			    System.out.println("---------------------");
			} else
		        System.out.println("Valor inválido");
			    System.out.println("---------------------");
			break;
			
			
		case 3: 
			System.out.println("Encerrando sistema, até logo");
			break;
			
			
			}
		
		
		}
		

	}

}
