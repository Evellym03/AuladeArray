package utilizandoVetor;

import java.util.Scanner;

public class Vet02 {

	public static void main(String[] args) {
		String[] nomes = new String[5];

		Scanner ler = new Scanner(System.in);

		for (int i = 0; i < nomes.length; i++) {
		System.out.print("Digite o " + (i + 1) + " nome: ");
		nomes[i] = ler.nextLine();
		}

		System.out.println("\nNomes armazenados no vetor:");

		for (int i = 0; i < nomes.length; i++) {
		System.out.println(nomes[i]);
		}

		ler.close();


	}

}
