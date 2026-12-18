package finanmadrid.dominio.cobros;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.DetCobros;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AplicacionCobrosDetalleService {

	
	/**
	 * 
	 * @param detCobros
	 * @param contabilidad
	 * @param usuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void ejecutarAplicacionDeCobro(DetCobros detCobros, Long idContabilidad, Long idUsuario) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idConcepto
	 * @param accesorioImpagado
	 * @param importePago
	 * @param cobroDetalle
	 * @return
	 * @throws FinanMadridException
	 */
//	public BigDecimal dispersarCobro(Long idConcepto, SqlReciboDetalle accesorioImpagado, BigDecimal importePago, FmatfTCobroAmortizaDetalle cobroDetalle) throws FinanMadridException;

	/**
	 * 
	 * @param tipoConceptoCobro
	 * @param accesorioImpagado
	 * @param importePago
	 * @param cobroDetalle
	 * @return
	 * @throws FinanMadridException
	 */
//	public BigDecimal dispersarCobro(TipoConceptoCobro tipoConceptoCobro, SqlReciboDetalle accesorioImpagado, BigDecimal importePago, FmatfTCobroAmortizaDetalle cobroDetalle) throws FinanMadridException;
}
