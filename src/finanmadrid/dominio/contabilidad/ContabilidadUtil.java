package finanmadrid.dominio.contabilidad;

import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang.time.DateUtils;

import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ContabilidadUtil {
	
	/**
	 * 
	 * @param estatusOperacion
	 * @param estatusCartera
	 * @param fechaFinRecibo
	 * @param fechaAplicacion
	 * @return
	 * @throws FinanMadridException
	 */
	public static Transaccion obtenerTransaccion(Long estatusOperacion,Long estatusCartera, Date fechaFinRecibo, Date fechaAplicacion) throws FinanMadridException {
		try {
			Transaccion transaccion = null;
			if (OperaStsParams.FALLIDO.equals(estatusOperacion)) {
				transaccion = Transaccion.COBRO_FALLIDO;
		    } else  {
				
				if (EstatusCartera.VIGENTE.getId().equals(estatusCartera)) {		
					if (DateUtils.truncate(fechaAplicacion,Calendar.DATE).after(DateUtils.truncate(fechaFinRecibo, Calendar.DATE))) {
//					if (!ExtractUtil.recExige(fechaFinRecibo, fechaAplicacion)) {
						transaccion = Transaccion.COBRO_VIG_EXIGIBLE;
						
					} else {
						transaccion = Transaccion.COBRO_VIG_NO_EXIGIBLE;
					}
				} else if (EstatusCartera.VENCIDO.getId().equals(estatusCartera)) {
					if (DateUtils.truncate(fechaAplicacion,Calendar.DATE).after(DateUtils.truncate(fechaFinRecibo, Calendar.DATE))) {
//					if (!ExtractUtil.recExige(fechaFinRecibo, fechaAplicacion)) {
						transaccion = Transaccion.COBRO_VEN_EXIGIBLE;
					} else {
						transaccion = Transaccion.COBRO_VEN_NO_EXIGIBLE;
					}
				}
			}
			return transaccion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al obtener la transaccion");
		}
	}
	
}
