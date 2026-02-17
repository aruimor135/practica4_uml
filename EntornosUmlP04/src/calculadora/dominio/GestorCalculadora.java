package calculadora.dominio;

import java.util.List;

/*
 Clase que gestiona los comandos del usuario
 */
public class GestorCalculadora {

	private Calculadora calculadora = new Calculadora();

	/*
	 Ejecuta una acción según el análisis.
	 */
	public boolean ejecutar(ResultadoAnalisis res, String entrada) {

		switch (res.comando()) {

		case CALCULO -> {
			double r = calculadora.calcular(res.numeros(), res.operadores(), entrada);
			System.out.println("Resultado: " + r);
		}

		case LIST -> mostrarHistorial();

		case RESET -> {
			calculadora.reset();
			System.out.println("Calculadora reiniciada");
		}

		case RESULT -> System.out.println("Resultado actual: " + calculadora.getResultadoActual());

		case QUIT -> {
			return false;
		}

		case ERROR -> System.out.println("ERROR: " + res.mensajeError());
		}

		return true;
	}

	/*
	 Muestra historial
	 */
	private void mostrarHistorial() {
		List<Operacion> ops = calculadora.getHistorial();
		int i = 1;

		for (Operacion op : ops) {
			System.out.println(i + ". " + op);
			i++;
		}

		System.out.println("Resultado actual: " + calculadora.getResultadoActual());
	}

	public double getResultadoActual() {
		return calculadora.getResultadoActual();
	}
}
