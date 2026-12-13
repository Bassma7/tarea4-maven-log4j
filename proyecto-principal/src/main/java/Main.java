import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import es.iesguzmanes.utiles.Calculadora;

public class Main {
	private static final Logger logger = LogManager.getLogger(Main.class);

	public static void main(String[] args) {
		int resultado = Calculadora.sumar(2, 3);
		logger.info("Resultado de Calculadora.sumar(2, 3): {}", resultado);

		try {
			int fallo = 10 / 0;
			logger.info("Esto no se verá: {}", fallo);
		} catch (ArithmeticException e) {
			logger.error("Error provocado al dividir entre cero", e);
		}
	}
}