package calculadora.dominio;

import java.util.ArrayList;
import java.util.List;

/*
 Representa la calculadora con su estado
 */
public class Calculadora {

	private double resultadoActual = 0;
	private List<Operacion> historial = new ArrayList<>();

	/*
	 Realiza el cálculo sin prioridad de operadores.
	 */
	public double calcular(List<Double> nums, List<TipoOperador> ops, String expresion) {

		double resultado = nums.get(0);

		for (int i = 0; i < ops.size(); i++) {
			double n = nums.get(i + 1);

			switch (ops.get(i)) {
			case SUMA -> resultado += n;
			case RESTA -> resultado -= n;
			case MULTIPLICACION -> resultado *= n;
			case DIVISION -> resultado /= n;
			}
		}

		resultadoActual = resultado;
		historial.add(new Operacion(expresion, resultado));
		return resultado;
	}

	/*
	 Reinicia calculadora
	 */
	public void reset() {
		resultadoActual = 0;
		historial.clear();
	}

	public double getResultadoActual() {
		return resultadoActual;
	}

	public List<Operacion> getHistorial() {
		return historial;
	}
}