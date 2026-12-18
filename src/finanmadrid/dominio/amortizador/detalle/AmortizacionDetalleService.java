package finanmadrid.dominio.amortizador.detalle;

import java.math.BigDecimal;
import java.util.Date;

import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AmortizacionDetalleService  {

	/**
	 * 
	 * @param idOper
	 * @param reciboInicial
	 * @param fechaInicio
	 * @param plazo
	 * @throws FinanMadridException
	 */
	public void guardarTablasAmortizacion(Long idOper, Long reciboInicial, Date fechaInicio, Long plazo, Double tasaInteresAnual, Double tasaIva, boolean valorInicial) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param datosOperacion
	 * @param reciboInicial
	 * @param fechaInicio
	 * @param mensualidad
	 * @throws FinanMadridException
	 */
	public void guardarTablasAmortizacion(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Double mensualidad) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param datosOperacion
	 * @param reciboInicial
	 * @param fechaInicio
	 * @param plazo
	 * @throws FinanMadridException
	 */
	public void guardarTablasAmortizacion(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo, boolean valorInicial) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param datosOperacion
	 * @param reciboInicial
	 * @param fechaInicio
	 * @param plazo
	 * @param valorInicial
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarTablasAmortizacionCuotaNivelada(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo, boolean valorInicial) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param datosOperacion
	 * @param reciboInicial
	 * @param fechaInicio
	 * @param plazo
	 * @param mensualidad
	 * @throws FinanMadridException
	 */
	public void guardarTablasAmortizacion(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo, Double mensualidad) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaCobro
	 * @param importePago
	 * @return
	 * @throws FinanMadridException
	 */
	public Amortizaciones guardarReciboReduccionCapital(SqlDatosOperacion datosOperacion, Long numeroRecibo, Date fechaCobro, BigDecimal importePago, Long tipoAmortizaDetalle, Double saldoAutoCapitalTotal, Double saldoVidaCapitalTotal) throws FinanMadridException, ValidationException;
	
	/**
	 * 	
	 * @param datosOperacion
	 * @param numeroRecibo
	 * @param fechaLiqudacion
	 * @param tasa
	 * @param tasaIva
	 * @return
	 * @throws FinanMadridException
	 */
	public Amortizaciones guardarReciboLiquidacion(SqlDatosOperacion datosOperacion, Long numeroRecibo, Date fechaLiqudacion, Double tasa, Double tasaIva) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param recibo
	 * @throws FinanMadridException
	 */
	public void eliminarTablaDesde(Long idOper, Long recibo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param recibo
	 * @throws FinanMadridException
	 */
	public void eliminarBitacora(Long idOper, Long recibo) throws FinanMadridException;

	/**
	 * 
	 * @param idOper
	 * @param recibo
	 * @param idPolizaSeguro
	 * @throws FinanMadridException
	 */
	public void eliminarRelAmoSeg(final Long idOper, final Long recibo, final Long idPolizaSeguro) throws FinanMadridException;

	/**
	 * 
	 * @param datosOperacion
	 * @param reciboInicial
	 * @param fechaInicio
	 * @param plazo
	 * @param tipoSeguro
	 * @param tipoRenovacion
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarTablasAmortizacionNiveladaIncremento(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo, TipoSeguro tipoSeguro,TipoRenovacion tipoRenovacion,Double montoPrimaPolizaExterna, Long idNiveladaRangos, Long numeroRealTablaIncremento) throws FinanMadridException, ValidationException;
	
	
}
