package finanmadrid.dominio.cobros;

import java.util.List;

import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.comun.dominio.parser.Parser;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CobrosUtil {
	
	/**
	 * 
	 * @param impDebe
	 * @param bean
	 * @return
	 */
//	public static double verificaSolvencia(double impDebe, PagosBean bean) {
//		double impPagar = 0;
//		
//		if (bean.getImpPago() > 0 && impDebe > 0) {
//			
//			if (bean.getImpPago() >= impDebe) {
//				impPagar = impDebe;
//			} else {
//				impPagar = bean.getImpPago();
//			}
//			
//			bean.setImpPago(Parser.round(bean.getImpPago() - impDebe));
//		}
//		return impPagar;
//	}
	
	
	public static double calcularImporteAPagar(double impDebe, double impPago) {
		double impPagar = 0;
		
		if (Parser.redondear(impPago,6) > 0 && Parser.redondear(impDebe,6) > 0) {
			
			if (Parser.redondear(impPago,6) >= Parser.redondear(impDebe,6)) {
				impPagar = impDebe;
			} else {
				impPagar = impPago;
			}
			
		}
		return impPagar;
	}

	
	public static double ajustarUnCentavo(double importeAplicado, double importeRemanente) {
		double impPagar = importeAplicado;
		
		if (Math.abs(importeRemanente - importeAplicado) <= 0.0199999 ) {
			impPagar += (importeRemanente - importeAplicado);
		} 
		
		return impPagar;
	}
	
	/**
	 * 
	 * @param st
	 * @param op
	 * @return
	 */
	public static boolean operaForPay(Long st, Long... indiceParametros) {
		
		for (Long indice: indiceParametros) {
			List<Long> operacionesList = Parser.cadenaAListaLongs(ParametrosSistema.obtenerValor(indice));
			if(operacionesList != null && !operacionesList.isEmpty()) {
				return operacionesList.contains(st);
			}
		}
		return false;	
	}
	
}
