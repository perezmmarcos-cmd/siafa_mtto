package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.util.Date;

import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface Liquidacion2Service {

	/**
	 * 
	 * @param operacion
	 * @param fechaLiquidacion
	 * @return
	 * @throws FinanMadridException
	 */
	public double calculaLiquidacion(Long idOper, Date fechaLiquidacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param tipoAplicacion
	 * @param fechaCobro
	 * @param importePago
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarLiquidacionAnticipada(Long idOper, TiposAplicacion tipoAplicacion, Date fechaCobro, Double importePago) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param operacion
	 * @param detCobro
	 * @param tiposAplicacion
	 * @param importePago
	 * @param numAdelantos
	 * @param contabilidad
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public BigDecimal guardarCobroLiquidacionAnticipada(Long idOper,Long idTipoSeguro,Long primerReciboApagar, Long cveStatusOperativo, 
			DetCobros detCobro, TiposAplicacion tiposAplicacion, BigDecimal importePago, 
			Integer numAdelantos, Contabilidad contabilidad, CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param operacion
	 * @param detCobro
	 * @param tipoAplicacion
	 * @param cobroRemanente
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void liquidarOperacion(Long idOper, Long idProsOper, DetCobros detCobro, TiposAplicacion tipoAplicacion, BigDecimal cobroRemanente, Long idUsuario,Long reciboPagoComision,Contabilidad contabilidad) throws FinanMadridException;
}
