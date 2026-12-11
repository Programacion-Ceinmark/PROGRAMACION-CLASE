package tema_3_repasoMix;

import java.util.Iterator;
import java.util.Scanner;

public class JuegoAhorcado {

	public static void mostrarProgreso(char[] p) {
		for (int i = 0; i < p.length; i++) {
			System.out.print(p[i] + " ");
		}
		System.out.println();
	}
	
	// devuelve TRUE cuando no queden '_'s
	public static boolean estaCompleto(char[] p) {
		for (int i = 0; i < p.length; i++) {
			if (p[i] == '_') {
				return false;
			}
		}
		return true;
	}
	
	// destapar todas las letras adivinadas y devuelve TRUE sí hay al menos 1 acierto
	public static boolean comprobarLetra(char[] s, char[] p, char letra_introducida) {
		boolean acierto = false;
		for (int i = 0; i < s.length; i++) {
			// mira si coinciden alguna letra de la palabra a adivinar con la que hemos metido
			// si coincide, sustituimos esa letra en la misma posicion en el progreso(p)
			if(s[i] == letra_introducida) { 
				p[i] = letra_introducida;
				acierto = true;
			}
		}
		return acierto;
	}
	
	// FUNCIONES PARA LA GESTIÓN DE FALLOS
	public static void mostrarFallos(char[] letrasFalladas, int fallos_permitidos) {
		System.out.print("Letras falladas: ");
		for (int i = 0; i < fallos_permitidos; i++) {
			System.out.print(letrasFalladas[i] + " ");
		}
		System.out.println(); // salto de línea
	}
	
	public static boolean yaFallado(char[] letrasF, int total_f, char letra_intro) {
		for (int i = 0; i < letrasF.length; i++) {
			if (letrasF[i] == letra_intro) {
				return true;
			}
		}
		return false;
	}
	
	
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		// monto el array con la palabra a adivinar
		char[] secreta = {'f','r','u','c','t','o','s','a'};
		// monto el array con tantas '_' cómo letras tenga la palabra a adivinar
		char[] progreso = new char[secreta.length];
		// relleno la lista de progreso con '_'s
		for (int i = 0; i < progreso.length; i++) {
			progreso[i] = '_';
		}
		
		int fallos = 0;
		final int MAX_FALLOS = 6;
		char[] letrasFalladas = new char[MAX_FALLOS];
		
		// hasta que el usuario no supere el límite de fallos y no haya adivinado la palabra
		// hace cosas
		while (fallos < MAX_FALLOS && !estaCompleto(progreso)) {
			System.out.println("\nFALLOS: " + fallos + " / " + MAX_FALLOS);
			if (fallos > 0) {
				mostrarFallos(letrasFalladas, MAX_FALLOS);
			}
			mostrarProgreso(progreso);
			
			// Pedida de la letra
			System.out.print("Introduce una letra: ");
			char letra = teclado.next().toLowerCase().charAt(0);
			
			if (yaFallado(letrasFalladas, MAX_FALLOS, letra)) {
				System.out.println("Ya has fallado con la letra '" + letra + "' antes! Vuelve a intentarlo jefe");
				continue; // sigue con la ejecución del programa
			}
			
			// Comprobamos si adivina o no
			if (comprobarLetra(secreta, progreso, letra)) {
				System.out.println("ACIERTO!");
			}else { // en caso de no adivinar -> incrementar los fallos
				letrasFalladas[fallos] = letra;
				fallos++;
				System.out.println("LETRA INCORRECTA!");
			}
		}
		
		// Lógica del juego TERMINADO
		// bien haya adivinado la palabra
		// o haya superado el límite de fallos
		
		if (estaCompleto(progreso)) {
			System.out.println("\n¡HAS GANADO! La palabra era: " + new String(secreta));
		} else {
			System.out.println("\n¡HAS PERDIDO! La palabra era: " + new String(secreta));
		}
		teclado.close();
	}
	
}
