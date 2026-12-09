package tema_3_repasoMix;
import java.util.Scanner;

public class JuegoAhorcado {

    public static void mostrarProgreso(char[] progreso) {
        for (int i = 0; i < progreso.length; i++) {
            System.out.print(progreso[i] + " ");
        }
        System.out.println();
    }

    // Destapa todas las apariciones de 'intento' y devuelve true si hubo al menos un acierto
    public static boolean comprobarLetra(char[] secreta, char[] progreso, char intento) {
        boolean acierto = false;
        for (int i = 0; i < secreta.length; i++) {
            if (secreta[i] == intento) {
                progreso[i] = intento;
                acierto = true;
            }
        }
        return acierto;
    }

    // Comprueba si ya no queda ningún guion bajo sin destapar
    public static boolean estaCompleto(char[] progreso) {
        for (int i = 0; i < progreso.length; i++) {
            if (progreso[i] == '_') {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] secreta = {'s', 'a', 'l', 't', 'a', 'm', 'o', 'n', 't', 'e', 's'};
        char[] progreso = new char[secreta.length];

        // Inicializamos el progreso con guiones bajos
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        int fallos = 0;
        final int MAX_FALLOS = 6;

        while (fallos < MAX_FALLOS && !estaCompleto(progreso)) {
            System.out.println("\nFallos: " + fallos + " / " + MAX_FALLOS);
            mostrarProgreso(progreso);

            System.out.print("Introduce una letra: ");
            char letra = sc.next().toLowerCase().charAt(0);

            if (comprobarLetra(secreta, progreso, letra)) {
                System.out.println("¡Acierto!");
            } else {
                fallos++;
                System.out.println("Letra incorrecta.");
            }
        }

        if (estaCompleto(progreso)) {
            System.out.println("\n¡HAS GANADO! La palabra era: " + new String(secreta));
        } else {
            System.out.println("\nHAS PERDIDO. La palabra era: " + new String(secreta));
        }

        sc.close();
    }
}