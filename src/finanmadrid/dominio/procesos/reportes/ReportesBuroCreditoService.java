package finanmadrid.dominio.procesos.reportes;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SpBuroDiarioFisicaIntf;
import finanmadrid.persistencia.pojo.SpBuroDiarioFisicaXls;
import finanmadrid.persistencia.pojo.SpBuroDiarioMoralIntf;
import finanmadrid.persistencia.pojo.SpBuroDiarioMoralXls;
import finanmadrid.persistencia.pojo.SpBuroMensualFisicaCIBIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualFisicaCIBXls;
import finanmadrid.persistencia.pojo.SpBuroMensualFisicaFNMIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualFisicaFNMXls;
import finanmadrid.persistencia.pojo.SpBuroMensualMoralCIBIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualMoralCIBXls;
import finanmadrid.persistencia.pojo.SpBuroMensualMoralFNMIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualMoralFNMXls;

/**
 * 
 * @author amarroqu
 *
 */
public interface ReportesBuroCreditoService {
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroDiarioFisicaXls> rptBuroFisicasDiario(String dia, String id_propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroDiarioMoralXls> rptBuroMoralesDiario(String dia, String id_propietario) throws FinanMadridException;
	

	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroDiarioFisicaIntf> rptBuroFisicasDiarioIntf(String dia, String id_propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroDiarioMoralIntf> rptBuroMoralesDiarioIntf(String dia, String id_propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaFin
	 * @param idPropietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualFisicaFNMXls> rptBuroMensualFisicasFnmXLS(Date fechaFin, String idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaFin
	 * @param idPropietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualFisicaCIBXls> rptBuroMensualFisicasCibXLS(Date fechaFin, String idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualMoralFNMXls> rptBuroMensualMoralesFnmXLS(Date fechaFin, String idPropietario) throws FinanMadridException;
		
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualMoralCIBXls> rptBuroMoralesMensualXlsCIB(Date fechaFin, String idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaFin
	 * @param idPropietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualFisicaFNMIntf> rptBuroFisicasMensualIntfFNM(Date fechaFin, String idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaFin
	 * @param idPropietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualFisicaCIBIntf> rptBuroFisicasMensualIntfCIB(Date fechaFin, String idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualMoralFNMIntf> rptBuroMoralesMensualIntfFNM(Date fechaFin, String idPropietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SpBuroMensualMoralCIBIntf> rptBuroMoralesMensualIntfCIB(Date fechaFin, String idPropietario) throws FinanMadridException;
}
