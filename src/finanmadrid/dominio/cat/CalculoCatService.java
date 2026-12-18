package finanmadrid.dominio.cat;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.CatBean;
import finanmadrid.beans.consulta.ConsultaTasaActualBean;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.FmatfTTasaPromedio;

/**
 * 
 * @author mchavez
 *
 */

public interface CalculoCatService {

	/**
	 * 
	 * @param iva
	 * @param monto
	 * @param tasa
	 * @param plazo
	 * @return
	 * @throws FinanMadridException
	 */
	public CatBean calcularCat(final double iva, final double monto, final double tasa, final int plazo) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTTasaPromedio> consultaTasas() throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
//	public List<ConsultaTasaActualBean> consultaTasaActual() throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
//	public Double consultaPromedioTasaActual() throws FinanMadridException;	
	
	/**
	 * 
	 * @param conceptoCat
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ConsultaTasaActualBean> consultaUniversoCATs(ArchivosExcelHoja conceptoCat) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultaPromedioCat() throws FinanMadridException;
	
	/**
	 * 
	 * @param catPromedio
	 * @param tasaPromedio
	 * @throws FinanMadridException
	 */
	public void guardarPromedioCat(Double catPromedio, Double tasaPromedio) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idUsuario
	 * @param operacionesArray
	 * @throws FinanMadridException
	 */
//	public void ejecutarActualizacionCATLote(Long idPeriodo, Long idUsuario, Long... operacionesArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarUltimoCAT(Long idOper, Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public Date consultarUltimaActualizacion() throws FinanMadridException;
	
	
	/**
	 * 
	 * @param conceptoCat
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ConsultaTasaActualBean> consultaPromedioCatOperado(ArchivosExcelHoja conceptoCat) throws FinanMadridException;
	
	/**
	 * 
	 * @param conceptoCat
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultaPromedioCatConsumoComercial(ArchivosExcelHoja conceptoCat) throws FinanMadridException;
	
	/**
	 * 
	 * @param conceptoCat
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultaPromedioTasaActualConsumoComercial(ArchivosExcelHoja conceptoCat) throws FinanMadridException;
	
	/**
	 * 
	 * @param catPromedioConsumo
	 * @param tasaPromedioConsumo
	 * @param catPromedioComercial
	 * @param tasaPromedioComercial
	 * @param numeroContratosConsumo
	 * @param numeroContratosComercial
	 * @param catPonderadoConsumo
	 * @param catPonderadoComercial
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarPromedioCatConsumoComercial(
			Double catPromedioConsumo, Double tasaPromedioConsumo,
			Double catPromedioComercial, Double tasaPromedioComercial,
			Long numeroContratosConsumo,Long numeroContratosComercial,
			Double catPonderadoConsumo, Double catPonderadoComercial) throws FinanMadridException, ValidationException;	
	
	
	/**
	 * 
	 * @param conceptoCat
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ConsultaTasaActualBean> consultaPromedioCatOperadoForma(ArchivosExcelHoja conceptoCat) throws FinanMadridException;
	
	
}
	
