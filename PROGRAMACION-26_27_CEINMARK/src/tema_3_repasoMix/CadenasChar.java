package tema_3_repasoMix;

import java.util.Scanner;

public class CadenasChar {

	public static int contarVocales(char[] letras) {
		int contador = 0;
		for (int i = 0; i < letras.length; i++) {
			char c = letras[i];
			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				contador++;
			}
		}
		return contador;
	}
	
	// Modifica el array de caracteres directamente
	public static void sustituirCaracter(char[] letras, char antiguo, char nuevo) {
		for (int i = 0; i < letras.length; i++) {
			if(letras[i] == antiguo) {
				letras[i] = nuevo;
			}
		}
	}
	
	// palindromo = que se lee igual de inicio a fin que de fin a inicio 
	public static boolean esPalindromo(char[] letras) {
		for (int i = 0; i < letras.length / 2; i++) {
			if (letras[i] != letras[letras.length - 1 - i]) {
				return false;
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		// Cosas que piden antes de los métodos/funciones
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce la palabra: ");
		String palabra = teclado.nextLine().toLowerCase();
		char[] letrasPalabra = palabra.toCharArray();

		// Llamada a funciones
		System.out.println("Número de vocales: " + contarVocales(letrasPalabra));
		System.out.println("¿Es palíndroma?: " + (esPalindromo(letrasPalabra) ? "Sí":"No"));
		
		System.out.print("¿Qué letra quieres sustituir?: ");
		char antigua = teclado.next().toLowerCase().charAt(0);
		System.out.print("¿Por cuál quieres cambiarla?: ");
		char nueva = teclado.next().toLowerCase().charAt(0);
		
		sustituirCaracter(letrasPalabra, antigua, nueva);
		System.out.println(new String(letrasPalabra));
		
		teclado.close();
	}

}
