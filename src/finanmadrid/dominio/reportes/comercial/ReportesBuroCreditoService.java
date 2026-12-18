package finanmadrid.dominio.reportes.comercial;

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
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaExcel;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioMoralExcel;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcCiIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcCiXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcFmIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcFmXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiXlsPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmXlsPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiXlsPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmXlsPm;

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
	public List<SqlBuroDiarioFisicaExcel> rptBuroFisicasDiario(String dia, String id_propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBuroDiarioMoralExcel> rptBuroMoralesDiario(String dia, String id_propietario) throws FinanMadridException;
	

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
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBuroDiarioIntf> reporteBuroFisicasDiarioIntf(String dia, String id_propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlBuroDiarioIntf> reporteBuroMoralesDiarioIntf(String dia, String id_propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param dia
	 * @param id_propietario
	 * @return
	 * @throws FinanMadridException
	 */
	//public List<SpBuroDiarioMoralIntf> reporteBuroMoralesDiarioIntf(String dia, String id_propietario) throws FinanMadridException;
	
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
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenFmXlsPm> rptBuroMensualMoralesFnmXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenFmIntfPm> rptBuroMensualMoralesFnmIntf(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenFmXlsPf> rptBuroMensualFisicasFnmXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenFmIntfPf> rptBuroMensualFisicasFnmIntf(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenCiXlsPm> rptBuroMensualMoralesCIXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenCiIntfPm> rptBuroMensualMoralesCIIntf(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenCiXlsPf> rptBuroMensualFisicasCIXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenCiIntfPf> rptBuroMensualFisicasCIIntf(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenBcFmXlsPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenBcFmXlsPf> rptBuroMensualFisicasBcFnmXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenBcFmIntfPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenBcFmIntfPf> rptBuroMensualFisicasBcFnmIntf(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenBcCiXlsPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenBcCiXlsPf> rptBuroMensualFisicasBcCIXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenBcCiIntfPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenBcCiIntfPf> rptBuroMensualFisicasBcCIIntf(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenBcFmXlsPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpFmXlsPf> rptBuroMensualFisicasIpFnmXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenBcFmIntfPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpFmIntfPf> rptBuroMensualFisicasIpFnmIntf(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @return List<RptBuroMenBcFmXlsPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpCiXlsPf> rptBuroMensualFisicasIpCiXLS(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @return List<RptBuroMenBcCiIntfPf>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpCiIntfPf> rptBuroMensualFisicasIpCiIntf(Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpFmXlsPm> rptBuroMensualMoralesIpFnmXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpFmIntfPm> rptBuroMensualMoralesIpFnmIntf(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpCiXlsPm> rptBuroMensualMoralesIpCIXLS(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @return List<RptBuroMenFmXlsPm>
	 * @throws FinanMadridException
	 */
	public List<RptBuroMenIpCiIntfPm> rptBuroMensualMoralesIpCiIntf(Long idPeriodo) throws FinanMadridException;	
	
}
