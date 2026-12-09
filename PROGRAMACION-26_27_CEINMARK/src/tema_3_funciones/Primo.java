package tema_3_funciones;

import java.util.Scanner;

public class Primo {

	// método esPrimo
	public static boolean esPrimo(int n) {

		// comprombamos que el nº introducido es (-, 0 o 1)
		if (n <= 1) {
			return false;
		}

		// sí tiene algún divisor aparte del 1 y él mismo no es primo
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;

	}

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);

		System.out.println("¿Cúantos nº primos quieres mostrar?");
		int n = t.nextInt();

		int encontrados = 0;
		int candidato = 2;

		while (encontrados < n) {
			if (esPrimo(candidato)) {
				System.out.println(candidato + " ");
				encontrados++;
			}
			candidato++;
		}
		t.close();
	}

}
