package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class RecibosUtil {
	private static Log log = LogFactory.getLog(RecibosUtil.class);

	/**
	 * 
	 * @param sqlRecibosList
	 * @return
	 * @throws FinanMadridException
	 */
	protected static List<Amortizaciones> convertir(List<SqlRecibo> sqlRecibosList) throws FinanMadridException {
		log.debug("Convirtiendo List<SqlRecibo> a List<Amortizaciones>...");
		try {
			List<Amortizaciones> amortizacionesList = new ArrayList<Amortizaciones>();
			
			for (SqlRecibo sqlRecibo : sqlRecibosList) {
				Amortizaciones amortizacion = convertir(sqlRecibo);		
				amortizacionesList.add(amortizacion);
			}
			return amortizacionesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al convertir List<SqlRecibo> a List<Amortizaciones>");
		}
	}
	
	/**
	 * 
	 * @param sqlRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	protected static Amortizaciones convertir(SqlRecibo sqlRecibo) throws FinanMadridException {
		log.debug("Convirtiendo List<SqlRecibo> a List<Amortizaciones>...");
		try {
			Amortizaciones amortizacion = new Amortizaciones(sqlRecibo.getNumeroRecibo(), sqlRecibo.getIdOper());			
			BeanUtils.copyProperties(amortizacion, sqlRecibo);
			amortizacion.setAmortizacion(sqlRecibo.getCapital());
			amortizacion.setExtra(sqlRecibo.getExtraordinario());
			return amortizacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al convertir List<SqlRecibo> a List<Amortizaciones>");
		}
	}
}
