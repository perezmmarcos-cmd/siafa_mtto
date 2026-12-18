/**
 * 
 */
package finanmadrid.dominio.cobranza.catalogos;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.EmpresaCarteraSubzona;
import finanmadrid.persistencia.pojo.EmpresaCarteraZona;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.RelCarteraEmpresa;

/**
 * @author amarroqu
 * @since 18/01/2011
 */
public interface EmpresasCobranzaService extends SiafaService {
	
	/**
	 * 
	 * @param catEmpresasCobranza
	 * @throws FinanMadridException
	 */
	public void eliminarRelCartera(final Integer idEmpresaCartera, final Short idCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param catEmpresasCobranza
	 * @throws FinanMadridException
	 */
	public void eliminarRelCarteras(final Integer idEmpresaCartera) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param catEmpresasCobranza
	 * @throws FinanMadridException
	 */
	public void guardarEmpresa(final EmpresasCartera empresasCobranza) throws FinanMadridException;
	
	/**
	 * 
	 * @param catEmpresasCobranza
	 * @throws FinanMadridException
	 */
	public List<EmpresasCartera> consutlarEmpresas(final EmpresasCartera empresasCartera, final Short idCartera, final int index, final int pageSize) throws FinanMadridException;
	
	/**
	 * 
	 * @param empresasCartera
	 * @param idCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public Integer consutlarTotalEmpresas(final EmpresasCartera empresasCartera, final Short idCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param empresasCartera
	 * @param cartera
	 * @throws FinanMadridException
	 */
	public void guardarCartera(Integer idEmpresasCartera, Short idCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @param cvesZona
	 * @throws FinanMadridException
	 */
	public void guardarCartera(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZona) throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @param cvesZona
	 * @throws FinanMadridException
	 */
	public void guardarCartera(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZona, final List<Long> cvesZonaEliminar) throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<EmpresaCarteraZona> consultarZonas(final Integer idEmpresasCartera, final  Short idCartera)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @param cvesZonas
	 * @return
	 * @throws FinanMadridException
	 */
	public List<EmpresaCarteraZona> consultarZonas(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZonas)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatEstados> consultarEstadosPorZonas(final Integer idEmpresasCartera, final  Short idCartera)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @param cvesZonas
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatEstados> consultarEstadosPorZonas(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZonas)  throws FinanMadridException;
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Long> consultarClavesDeZonas(final Integer idEmpresasCartera, final  Short idCartera)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @param cvesZonas
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Long> consultarClavesDeZonas(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZonas)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresaCartera
	 * @param idCartera
	 * @param cvesZona
	 * @throws FinanMadridException
	 */
	public void eliminarZonas(final Integer idEmpresaCartera, final Short idCartera, final List<Long> cvesZona)  throws FinanMadridException;
	
	/**
	 * 
	 * @param relCarteraEmpresa
	 * @param cvesZona
	 * @throws FinanMadridException
	 */
	public void guardarZonas(final RelCarteraEmpresa relCarteraEmpresa, final List<Long> cvesZona) throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresaCartera
	 * @param idCartera
	 * @param cvesZona
	 * @throws FinanMadridException
	 */
	public void guardarZonas(final Integer idEmpresaCartera, final Short idCartera, final List<Long> cvesZona) throws FinanMadridException;

	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @param zona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Long> consultarClavesDeSubzonas(final Integer idEmpresasCartera, final  Short idCartera, final Long zona)  throws FinanMadridException;
	

	/**
	 * 
	 * @param idEmpresasCartera
	 * @param idCartera
	 * @param cveZona
	 * @param cvesSubzonas
	 * @return
	 * @throws FinanMadridException
	 */
	public List<EmpresaCarteraSubzona> consultarSubzonas(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona, final List<Long> cvesSubzonas)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresaCartera
	 * @param idCartera
	 * @param cveZona
	 * @param cvesSubzona
	 * @throws FinanMadridException
	 */
	public void eliminarSubzonas(final Integer idEmpresaCartera, final Short idCartera, final Long cveZona, final List<Long> cvesSubzona)  throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresaCartera
	 * @param idCartera
	 * @param cveZona
	 * @param cvesSubzona
	 * @throws FinanMadridException
	 */
	public void guardarSubzonas(final Integer idEmpresaCartera, final Short idCartera, final Long cveZona, final List<Long> cvesSubzona) throws FinanMadridException;
	
	/**
	 * 
	 * @param empresaCarteraZona
	 * @param cveSubzonas
	 * @throws FinanMadridException
	 */
	public void guardarSubzonas(final EmpresaCarteraZona empresaCarteraZona, final List<Long> cveSubzonas) throws FinanMadridException;
	
	/**
	 * 
	 * @param idEmpresaCartera
	 * @param idCartera
	 * @param cveZona
	 * @param cvesZona
	 * @param cvesZonaEliminar
	 * @throws FinanMadridException
	 */
	public void guardarSubzonas(final Integer idEmpresaCartera, final  Short idCartera, final Long cveZona, final List<Long> cvesZona, final List<Long> cvesZonaEliminar) throws FinanMadridException;
	
	
}
