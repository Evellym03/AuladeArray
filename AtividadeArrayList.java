package utilizandoVetor;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class AtividadeArrayList {

	public static void main(String[] args) {
		
		 // Cria o ArrayList 
        ArrayList<Integer> numeros = new ArrayList<Integer>(); {

        // Scanner para leitura
        Scanner ler = new Scanner(System.in);

        // Variável da soma
        int soma = 0;


        // Entrada dos números
        for (int i = 0; i < 5; i++) {

            System.out.print("Digite o " + (i + 1) + "º número: ");

            int numero = ler.nextInt();

            // Adiciona
            numeros.add(numero);

            // Soma os números
            soma = soma + numero;
        }


        // Exibe os números 
        System.out.println("\nNúmeros armazenados:");
        System.out.println(numeros);


        // Exibe a soma na tela do úsuario
        System.out.println("\nSoma dos números:");
        System.out.println(soma);


        // Fecha o programa
        ler.close();
    }

	
	}
	}


