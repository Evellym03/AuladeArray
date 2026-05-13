package utilizandoVetor;

import java.util.Scanner;

public class AtividadeVeto01 {

	public static void main(String[] args) {
		   // Cria um vetor com espaço para guardar 5 números inteiros
        int[] numeros = new int[5];

        // Variável que vai guardar a soma dos números
        int soma = 0;

        // Scanner para ler o que o usuário digitar
        Scanner ler = new Scanner(System.in);

        // Laço para repetir 5 vezes
        for (int i = 0; i < numeros.length; i++) {

            // Mostra a mensagem na tela
            System.out.print("Digite o " + (i + 1) + "º valor: ");

            // Guarda o número digitado dentro do vetor
            numeros[i] = ler.nextInt();

            // Soma o valor digitado com a variável soma
            soma = soma + numeros[i];
        }

        // Verifica se a soma é maior que 30
        if (soma > 30) {

            // Mostra a soma na tela
            System.out.println("A soma dos valores é: " + soma);
        }

        // Fecha o Scanner
        ler.close();
    }


	}


