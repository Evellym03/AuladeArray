package utilizandoVetor;

import java.util.Scanner;

public class AtividadeVeto02 {

	public static void main(String[] args) {
		// Cria os vetores
        int[] A = new int[5];
        int[] B = new int[5];

        // Vetor C vai guardar os valores de A e B juntos
        int[] C = new int[10];

        Scanner ler = new Scanner(System.in);

        // Preenche o vetor A
        for (int i = 0; i < A.length; i++) {
            System.out.print("Digite um valor para A: ");
            A[i] = ler.nextInt();
        }

        // Preenche o vetor B
        for (int i = 0; i < B.length; i++) {
            System.out.print("Digite um valor para B: ");
            B[i] = ler.nextInt();
        }

        // Copia os valores de A para C
        for (int i = 0; i < A.length; i++) {
            C[i] = A[i];
        }

        // Copia os valores de B para C
        for (int i = 0; i < B.length; i++) {
            C[i + 5] = B[i];
        }

        // Mostra vetor A
        System.out.println("\nVetor A:");
        for (int i = 0; i < A.length; i++) {
            System.out.println(A[i]);
        }

        // Mostra vetor B
        System.out.println("\nVetor B:");
        for (int i = 0; i < B.length; i++) {
            System.out.println(B[i]);
        }

        // Mostra vetor C
        System.out.println("\nVetor C:");
        for (int i = 0; i < C.length; i++) {
            System.out.println(C[i]);
        }

        ler.close();
    }


	}


