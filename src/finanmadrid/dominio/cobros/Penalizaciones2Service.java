package finanmadrid.dominio.cobros;

import java.math.BigDecimal;

import finanmadrid.beans.amortizador.DiferimientoBean;
import finanmadrid.constantes.CobrosConstantes.ConceptoCobro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;



/**
 * 
 * @author AMARROQUIN
 *
 */
public interface Penalizaciones2Service {

	/**
	 * 
	 * @param idDetCobro
	 * @param importe
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public BigDecimal guardarCobroPenalizacion(Contabilidad contabilidad, Long idDetCobro, BigDecimal importePago,Long idOper, Long numeroRecibo, ConceptoCobro conceptoCobro) throws FinanMadridException;
	
	/**
	 * 
	 * @param idDetCobro
	 * @param importe
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public CobrosPenalizacion guardarCobroPenalizacionLiq(DetCobros detCobro, Double monto, Long idOper, Long numeroRecibo, Long idUsuario) throws FinanMadridException;

	/***
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public Penalizaciones consultarSaldoPenalizacion(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
	
	/**
	 * 
	 * @param contabilidad
	 * @param idDetCobro
	 * @param importePago
	 * @param idOper
	 * @param numeroRecibo
	 * @param conceptoCobro
	 * @return
	 * @throws FinanMadridException
	 */
	public DiferimientoBean guardarCobroComisionInteres(DiferimientoBean diferimientoBean, Contabilidad contabilidad, DetCobros idDetCobro, BigDecimal importePago,Long idOper, SqlRecibo sqlRecibo , ConceptoCobro conceptoCobro) throws FinanMadridException;
	

}
