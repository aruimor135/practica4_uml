package calculadora.app;

import java.util.Scanner;

import calculadora.dominio.GestorCalculadora;
import calculadora.dominio.ResultadoAnalisis;

/*
 Maneja la interacción con el usuario.
 */
public class Consola {

	private Scanner sc = new Scanner(System.in);
	private Analizador analizador = new Analizador();
	private GestorCalculadora gestor = new GestorCalculadora();

	/*
	 Inicia el bucle principal
	 */
	public void iniciar() {

		System.out.println("CALCULADORA");
		System.out.println("-----------------");

		boolean seguir = true;

		while (seguir) {
			System.out.print("> ");
			String entrada = sc.nextLine();

			ResultadoAnalisis res = analizador.analizar(entrada, gestor.getResultadoActual());

			seguir = gestor.ejecutar(res, entrada);
		}
	}
}