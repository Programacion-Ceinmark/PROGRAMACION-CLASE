package tema_3_funciones;

import java.util.Scanner;

public class ValidadorContraseña {

	public static boolean tieneLongitudMinima(String contra) {
		return contra.length() >= 8;
	}

	public static boolean tieneMayuscula(String contra) {
		for (int i = 0; i < contra.length(); i++) {
			char c = contra.charAt(i);
			if ((c >= 'A' && c <= 'Z')) {
				return true;
			}
		}
		return false;
	}

	public static boolean tieneNumero(String contra) {
		for (int i = 0; i < contra.length(); i++) {
			char c = contra.charAt(i);
			// Comprueba directamente si el carácter está entre '0' y '9'
			if (c >= '0' && c <= '9') {
				return true;
			}
		}
		return false;
	}

	// Verificamos que se cumplan las 3 condiciones a la vez
	// Sí no se cumple alguna no es una contraseña válida
	public static boolean esPasswordSegura(String contra) {
		return tieneLongitudMinima(contra) && tieneMayuscula(contra) && tieneNumero(contra);
	}

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);
		String contraseña;

		do {
			System.out.print("Crea una contraseña: ");
			contraseña = t.nextLine();
			if (!esPasswordSegura(contraseña)) {
				System.out.println(
						"Contraseña NO VÁLIDA. Debe tener (como mínimo) 8 carácteres, una mayúscula y un número.");
			}
		} while (!esPasswordSegura(contraseña));
		
		System.out.println("Contraseña VÁLIDA y SEGURA");
		t.close();
	}

}
