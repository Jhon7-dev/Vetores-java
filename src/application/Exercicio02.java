package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Produto;

public class Exercicio02 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner scn = new Scanner(System.in);
		int n;
		
		//double media = 0.0;
		
		
		System.out.println("digite um número");
		n = scn.nextInt();
		//scn.nextLine();
		
		Produto [] vetor = new Produto[n]; 
		
		
		for(int i = 0;i<n;i++) {
			System.out.println("digite o nome ");
			String nome = scn.nextLine();
			scn.nextLine();
			System.out.println("digite o preço ");
			double preco = scn.nextDouble();
			vetor[i] = new Produto(nome,preco);
			//scn.nextLine();
			
		}
		System.out.println("Produtos ");
	//	System.out.println();
		//for(int i= 0;i<n;i++) {
			// vetor[i].getNome();
		//}
		double soma = 0.0;
		for(int i = 0;i<n;i++) {
			soma = soma + vetor[i].getPreco();
		}
	   double   media = soma/n;
	    System.out.print("Média de preços: " + media);
	    scn.close();
	//	System.out.println("Pordutos cadastrados com sucesso!");
		
	 
		 
	}

}
