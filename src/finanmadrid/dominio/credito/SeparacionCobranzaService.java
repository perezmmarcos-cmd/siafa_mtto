package finanmadrid.dominio.credito;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.model.nopersistente.credito.SqlSeparacionCobranza;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;
import finanmadrid.persistencia.pojo.reportes.ReportePolizasPrev;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranza;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranzaDes;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface SeparacionCobranzaService {

	/**
	 * 
	 * @param idPeriodo
	 * @param idPropietario
	 * @param idUsuario
	 * @param rptCobranzaBean
	 * @throws FinanMadridException
	 */
	public void guardarSeparacion(Long idPeriodo, Long idPropietario, Long idUsuario, RptCobranzaBean rptCobranzaBean) throws FinanMadridException;
	public void guardarSeparacionNvo(Long idPeriodo, Long idPropietario, Long idUsuario, RptCobranzaBeanNvo rptCobranzaBean) throws FinanMadridException ;
	/**
	 * 
	 * @param idPeriodo
	 * @param idTipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List <ReporteCobranza> consultarSeparacion(Long idPropietario, Long idPeriodo) throws FinanMadridException;
	public List <ReportePolizasPrev> generarPolizas(Long idPropietario, Long idPeriodo) throws FinanMadridException ;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idTipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List <FmatfTReporteCobranzaDes> consultarCobranzaNvo(Long idPropietario, Long idPeriodo) throws FinanMadridException;
	

	/**
	 * 
	 * @param idPeriodo
	 * @param idTipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlSeparacionCobranza> consultarBaseSeparacion(Long idPropietario, Long idPeriodo, boolean completo) throws FinanMadridException;
	public void guardarSaldosOperaciones(Long idPeriodo, Long idPropietario) throws FinanMadridException ;
	public List <RptCobranzaBeanNvo> consultarCobranzaNvoRPT(Long idPropietario, Long idPeriodo) throws FinanMadridException ;
	public void traspasarCobranza(Long idPropietario, Long idPeriodo,Long idUsuario) throws  FinanMadridException, ValidationException ;
}

