package Exercicios_Fixacao;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner scn = new Scanner(System.in);
		int n = 0;
		double soma = 0.0;
		double media = 0.0;
		
		System.out.print("Quantos números você vai digitar? ");
		n = scn.nextInt();
		double [] vet = new double [n];
		for(int i = 0;i<vet.length;i++) {
			System.out.print("digite um número: ");
			vet[i] = scn.nextDouble();
			soma += vet[i];
			
		}
		System.out.println("Valores: ");
		for(int i = 0;i<vet.length;i++) {
			System.out.println(vet[i]);
		}
		media = soma/vet.length;
		System.out.println("Soma: " + soma);
		System.out.println("Média: " + media );

	}

}
