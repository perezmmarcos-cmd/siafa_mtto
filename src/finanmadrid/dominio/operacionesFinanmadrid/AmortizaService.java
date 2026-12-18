package finanmadrid.dominio.operacionesFinanmadrid;

import java.util.Calendar;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.exceptions.CotizadorException;

public interface AmortizaService {

	/**
	 * 
	 * @param bean
	 */
	public void iniCotiza(CotizadorBean bean);
	
	/**
	 * 
	 * @param object
	 * @param bExtra
	 */
	public void genMensual(ValueObject object, boolean bExtra);
	
	/**
	 * 
	 * @param bean
	 * @throws CotizadorException
	 */
	public void genMensualExtra(AmortizadorBean bean) throws CotizadorException;

	/**
	 * 
	 * @param bean
	 * @param cal
	 */
	public void setDates(Aplazable bean, Calendar cal);
	
	/**
	 * 
	 * @param object
	 */
	public void mkAmortiza(ValueObject object);
}
