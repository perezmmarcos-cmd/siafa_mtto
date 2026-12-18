package finanmadrid.dominio.amortizador;

import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.VariantesExtra;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AmortizacionService  {


	/**
	 * Regresa el monto de la mensualidad actual de la tabla de amortización 
	 * 
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public Double obtenerMensualidadActual(Long idOper) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public Long obtenerPlazoActual(Long idOper, Date fecha) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaInicio
	 * @param importeFinanciado
	 * @param mensualidad
	 * @param tasaBaseInteres
	 * @param tasaIva
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Amortizaciones> generarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double importeFinanciado, Double mensualidad) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaInicio
	 * @param importeFinanciado
	 * @param mensualidad
	 * @param tasaAnual
	 * @param tasaIva
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Amortizaciones> generarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double mensualidad, Double tasaAnual, Double tasaIva, Double importeFinanciado, Map<Date,Double> extraordinarios) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaInicio
	 * @param importeFinanciado
	 * @param mensualidad
	 * @param tasaAnual
	 * @param tasaIva
	 * @throws FinanMadridException
	 */
	public void guardarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double importeFinanciado, Double mensualidad, Double tasaAnual, Double tasaIva) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaInicio
	 * @param importeFinanciado
	 * @param mensualidad
	 * @throws FinanMadridException
	 */
	public void guardarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double importeFinanciado, Double mensualidad) throws FinanMadridException;
	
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
	public void eliminarBitacora(final Long idOper, final Long recibo) throws FinanMadridException;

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
	 * @param cotizacion
	 * @param fechaCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	//public List<Amortizaciones> construirTablaAmortizacion(Cotizaciones cotizacion, Date fechaCotizacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param cotizacion
	 * @param fechaCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Amortizaciones> construirTablaAmortizacionSinIva(Cotizaciones cotizacion, Date fechaCotizacion, Double montoFinanciado,String tipoPoliza,Double importeSeguroVida, Double importeSeguroAuto, boolean seguroExternoActivo, boolean seguroGratisActivo, boolean seguroContadoActivo, Double montoSubsecuente) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaCobro
	 * @param importePago
	 * @return
	 * @throws FinanMadridException
	 */
	public Amortizaciones construirReciboReduccionCapital(Long idOper, Long numeroRecibo, Double insoluto, Date fechaCobro, Double importePago) throws FinanMadridException;

	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaLiqudacion
	 * @param tasa
	 * @param tasaIva
	 * @return
	 * @throws FinanMadridException
	 */
	public Amortizaciones construirLiquidacion(Long idOper, Long numeroRecibo, Double insoluto, Date fechaLiqudacion, Double tasa, Double tasaIva) throws FinanMadridException;

	
//	public Double calculaInteresRecibo1( Double tasaAnualInteres, Double tasaIva,Double insoluto,boolean parcial,Date fechaInicio, Date fechaFin  );
	public Double calculaComisionCarencia (int intPlazoCarencia, Double tasaInt, Double tasaIva,Double insoluto,Date fechaInicio, Date fechaFin );


	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaInicio
	 * @param mensualidad
	 * @param tasaAnual
	 * @param tasaIva
	 * @param importeFinanciado
	 * @param extraordinarios
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Amortizaciones> generarTablaAmortizacionDoceMeses(Long idOper, Long numeroRecibo, Date fechaInicio, 
			Double mensualidad, Double tasaAnual, Double tasaIva, 
			Double importeFinanciado, Map<Date,Double> extraordinarios) throws FinanMadridException;
	
	List<Amortizaciones> construirTablaAmortizacionSinIva(List<VariantesExtra> catExtra, Date fechaCotizacion,
			Double montoFinanciado, String tipoPoliza, Double importeSeguroVida, Double importeSeguroAuto,
			boolean seguroExternoActivo, boolean seguroGratisActivo, boolean seguroContadoActivo,
			Double montoSubsecuente, int plazo, Double tasaBase, Double IVA, Double comisionApertura)
			throws FinanMadridException;

}
