package Exercicios_Fixacao;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int n;
		int cont = 0;
		System.out.println("Quantos números você vai digitar? ");
		n = scn.nextInt();

		int[] vect = new int[n];

		for (int i = 0; i < vect.length; i++) {

			System.out.print("Digite um número: ");
			vect[i] = scn.nextInt();
		}
		int negativos = 0;
		System.out.println("Os números negativos sao: ");
		for (int i = 0; i < vect.length; i++) {
			if (vect[i] <= 0) {
				System.out.println(vect[i]);
			}
		}
	}

}
