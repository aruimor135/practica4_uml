package calculadora.dominio;

/*
 Representa una operación realizada.
 */
public class Operacion {

	private String expresion;
	private double resultado;

	/*
	 Constructor.
	 @param expresion texto introducido por el usuario
	 @param resultado resultado obtenido
	 */
	public Operacion(String expresion, double resultado) {
		this.expresion = expresion;
		this.resultado = resultado;
	}

	public String getExpresion() {
		return expresion;
	}

	public double getResultado() {
		return resultado;
	}

	@Override
	public String toString() {
		return expresion + " = " + resultado;
	}
}
