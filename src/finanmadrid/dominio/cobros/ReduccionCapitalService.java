package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.util.Date;

import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ReduccionCapitalService {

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
	public BigDecimal guardarCobroReduccionCapital(Long idOper,Long idTipoSeguro,Long primerReciboApagar, Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobro, TiposAplicacion tiposAplicacion, BigDecimal importePago, Integer numAdelantos, Contabilidad contabilidad, CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param operacion
	 * @param datosOperacion
	 * @param tiposAplicacion
	 * @param detCobro
	 * @param importePago
	 * @param numReciboPivote
	 * @param fechaInicio
	 * @param contabilidad
	 * @param usuario
	 * @throws FinanMadridException
	 */
	public BigDecimal guardarTablaAmortizacion(Long idOper, Long cveEstatusOperativo, Long idEstatusCartera, SqlDatosOperacion datosOperacion, TiposAplicacion tiposAplicacion, DetCobros detCobro, BigDecimal importePago, Long numReciboPivote, Date fechaInicio, Contabilidad contabilidad, CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
}
