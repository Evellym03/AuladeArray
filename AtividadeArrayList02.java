package utilizandoVetor;

import java.util.ArrayList;
import java.util.Scanner;

public class AtividadeArrayList02 {

	public static void main(String[] args) {
		

		        // Cria o ArrayList
                 ArrayList<Integer> numeros = new ArrayList<Integer>(); {

		        // Scanner
		        Scanner ler = new Scanner(System.in);

		        // Variável para verificar os números
		        boolean positivos = true;


		        // Entrada dos números
		        for (int i = 0; i < 5; i++) {

		            System.out.print("Digite o " + (i + 1) + "º número: ");

		            int numero = ler.nextInt();

		            // Adiciona no ArrayList
		            numeros.add(numero);

		            // Verifica se o número é negativo
		            if (numero < 0) {
		                positivos = false;
		            }
		        }


		        // Mostra os números
		        System.out.println("\nNúmeros digitados:");
		        System.out.println(numeros);


		        // Verifica o resultado
		        if (positivos == true) {
		            System.out.println("\nTodos os números são positivos.");
		        } else {
		            System.out.println("\nExiste número negativo.");
		        }


		        // Fecha o Scanner
		        ler.close();
		    }
		}

	}


