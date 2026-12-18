package finanmadrid.dominio.comisiones;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.SqlComisionAperturaReporte;

/**
 * 
 * @author cchora
 * @author amarroqu
 *
 */
public interface ComisionAperturaService extends SiafaService {
	
	/**
	 * 
	 * @param periodo
	 * @param idPropietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlComisionAperturaReporte> consultarProvisionComisionApertura(final long periodo, final Long[] idPropietario, final Long[] carterasCIBanco,Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param universo
	 */
	public void ejecutarContabilizarProvision() throws FinanMadridException;
	
	/**
	 * 
	 * @param contratosArray
	 * @throws FinanMadridException
	 */
	public void ejecutarContabilizacionAjusteTxt(final Long... contratosArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPerido
	 * @param contratosArray
	 * @throws FinanMadridException
	 */
	public void ejecutarContabilizacionAjusteTxt(final Long[] contratosArray, final Long idPerido) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idPerido
	 * @param contratosArray
	 * @throws FinanMadridException
	 */
	public void ejecutarContabilizacionAjusteTxt(final Long contrato, final Long[] txtArray) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
//	public List<GuiableOperacion> consultarOperacionesAProvisionar() throws FinanMadridException;
	
	/**
	 * 
	 * @param cotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularComision(Cotizaciones cotizacion) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
//	public List<GuiableOperacion> consultarOperacionesAProvisionar2() throws FinanMadridException;
}
