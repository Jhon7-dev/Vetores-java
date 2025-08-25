package application;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner scn = new Scanner(System.in);
		int n;
		double soma = 0.0;
		double media = 0.0 ;
		// double alt;
		

		System.out.println("Digite um número: ");
		n = scn.nextInt();
		double[] alt = new double[n];
		for (int i = 0; i < n; i++) {
			System.out.print("Digite a Altura: ");
			alt[i] = scn.nextDouble();
			soma = soma + alt[i];
		}
		System.out.println("As alturas são");
		for(int j = 0; j<n;j++) {
			System.out.println(alt[j]);
		}
		media = soma/n;
		System.out.println("Média aritmetica das alturas ");
		System.out.println(media);
		
		System.out.println("Encerrado");
		
	}

}
