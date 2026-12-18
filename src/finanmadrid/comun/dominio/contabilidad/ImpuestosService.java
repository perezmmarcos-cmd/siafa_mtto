package finanmadrid.comun.dominio.contabilidad;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatIva;

/**
 * @author amarroqu
 *
 */
public interface ImpuestosService {

	/**
	 * 
	 * @param idOper
	 * @param fecha
	 * @param comisionista
	 * @param pago
	 * @return
	 * @throws FinanMadridException
	 */
	public PagoComisionImportesBean calcularImpuestosComisionista(final Long idOper,final Date fecha,final CatComisionistas comisionista, final Double pago) throws FinanMadridException;
	
	/**
	 * 
	 * @param monto
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularIsrRetenido(final Double monto) throws FinanMadridException;
	
	
	/**
	 * Calcula El iva retenido que es del 15%
	 * 
	 * @param idOper
	 * @param monto
	 * @param fechaPago
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularIvaRetenido(final Long idOper,final Double monto,final Date fechaPago ) throws FinanMadridException;
	
	/**
	 * 
	 * @param monto
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularIvaRetenido(final Double monto) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param monto
	 * @param fechaPago
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularIvaAcreditable(final Long idOper,final Double monto,final Date fechaPago )  throws FinanMadridException;
	
	
	/**
	 * obtiene el iva enbase a su idOperacion O idPropectoOperacion O idCotizacion
	 * 
	 * @param idOper
	 * @param idProsOper
	 * @param idCotiza
	 * @param at
	 * @return
	 */
	public  double obtenerIvaAcreditable(final Long idOper, final Date fechaPago)  throws FinanMadridException;
	
	/**
	 * 
	 * @param iva
	 * @param fechaPago
	 * @return
	 */
	public  double getIva(double iva, Date fechaPago) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatIva> consultarCatalogoIVAActivo(final Date fecha) throws FinanMadridException;
	
	/**
	 * 
	 * @param fecha
	 * @param idTipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatIva> consultarCatalogoIVAActivo(final Date fecha, final Long idTipoCartera) throws FinanMadridException;
	
	/**
	 * 
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatIva> consultarCatalogoIVA() throws FinanMadridException;
	
	
	/**
	 * 
	 * @param cveIva
	 * @param fecha
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarVigenciaIVA(final Long cveIva, final Date fecha) throws FinanMadridException, ValidationException;

	Double calcularIsrRetenidoRSimplificado(Double monto) throws FinanMadridException;

	Double calcularIvaRetenidoRSimplificado(Long idOper, Double monto, Date fechaPago) throws FinanMadridException;
	
}
