package hildebrando.framework.util;

/**
 * Clase utilizada para el formateo de numeros telefonicos
 * @author Julieta Gonzàlez
 *
 * Toma el string y quita cualquier caràcter que sea diferente de nùmero
 * incluyendo espacios
 */

public class OperacionesUtil {
	
	public static Double calcularPorcentaje(double cantidad, double total){
		Double indice = null;
		if (total > 0) { 
			indice = (cantidad * 100) / total;
		} 
		return indice;
	}
}
