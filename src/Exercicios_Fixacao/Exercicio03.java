package Exercicios_Fixacao;

import java.util.Locale;
import java.util.Scanner;

import entities.Pessoa;

public class Exercicio03 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner scn = new Scanner(System.in);
		int n = 0;
		double alturaMedia = 0.0;
		double soma = 0.0;
		int somaIdade = 0;
		double idadeMedia = 0.0;
		int cont = 0;
		System.out.print("Quantas Pessoas serão digitadas? ");
		n = scn.nextInt();
		scn.nextLine();
		Pessoa[] vetor = new Pessoa[n];

		for (int i = 0; i < vetor.length; i++) {
			System.out.println("Dados da " + (i + 1) + "ª pessoa:");

			System.out.print("Nome: ");
			String nome = scn.nextLine();

			System.out.print("Idade: ");
			int idade = scn.nextInt();
			scn.nextLine();

			System.out.print("Altura: ");
			double altura = scn.nextDouble();
			scn.nextLine();

			vetor[i] = new Pessoa(nome,idade,altura);
			soma += altura;
			somaIdade += idade;

			if (vetor[i].getIdade() < 16) {
				cont++;
			}
		}

		System.out.println();
		idadeMedia = (cont * 100.0) /n;
		alturaMedia = soma / vetor.length;

		System.out.print("Altura Média: " + alturaMedia + "\n");
		System.out.println("Pessoas com menos de 16 anos: " + idadeMedia + "%");
		for (int i = 0; i < vetor.length; i++) {
			if (vetor[i].getIdade() <= 16) {
				System.out.println(vetor[i].getNome());
			}
		}
	}
}
