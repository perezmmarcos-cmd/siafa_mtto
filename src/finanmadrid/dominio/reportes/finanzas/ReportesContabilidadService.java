package finanmadrid.dominio.reportes.finanzas;
/**
 * @author jeanvega
 */
import java.util.Date;

import java.util.List;

import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlSaldosAfavor;
import finanmadrid.persistencia.pojo.SqlSaldosAfavorPago;
import finanmadrid.persistencia.pojo.reportes.ReporteDetalleConta;
import finanmadrid.persistencia.pojo.reportes.ReporteInconsistenciasConta;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasConceptos;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentas;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentasDet;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasFallidos;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasNoVendidos;
import finanmadrid.persistencia.pojo.VwCriteriosConsulta;
/**
 * 
 * 
 * @author jevega
 * @version version inicial
 * 
 * @author AMARROQUIN
 * @version - integracion de reportes contabilidad
 */
public interface ReportesContabilidadService {

	/**
	 * consultar contratos con saldos a favor del periodo contable correspondiente
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlSaldosAfavor> consultarSaldosAfavor()throws FinanMadridException;
	
	/**
	 * Obtiene la informacion correspondiente para el reporte de inconsistencias contables.
	 * 
	 * @param periodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCifrasConceptos> consultarCifrasCobrosConceptos(Long idPeriodo, Long propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCifrasCuentas> consultarCifrasCobrosCuentas(Long idPeriodo, Long propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCifrasFallidos> consultarCifrasCobrosFallidos(Long idPeriodo, Long propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCifrasNoVendidos> consultarCifrasCobrosNoVendidos(Long idPeriodo) throws FinanMadridException;
	
	
	/**
	 * Obtiene la informacion correspondiente para el reporte de detalles contables.
	 * 
	 * @param periodo
	 * @param idOperaciones
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ReporteDetalleConta> consultarDetalleContabilidad(String periodo, String idOperaciones) throws FinanMadridException;

	/**
	 * @param periodo
	 * 
	 * @param propietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ReporteInconsistenciasConta> consultarInconsistenciasConta(String periodo, Long[] propietario) throws FinanMadridException;
	
	/**
	 * 
	 * @param vo
	 * @param ext
	 * @return
	 */
	public String mkFileName(ContableRptBean vo, String ext);
	
	
	/**
	 * 
	 * @param ContratoPago
	 * @param NombrePago
	 * @param PaternoPago
	 * @param MaternoPago
	 * @param PropietarioPago
	 * @param PeriodoLiquidacionPago
	 * @param FechaInicioPago
	 * @param CboHoraIni
	 * @param CboMinIni
	 * @param FechaFinalPago
	 * @param CboHoraFin
	 * @param CboMinFin
	 * @param Bancos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<String> generarTxtPagoSaldosPendientesBancomer(
			String ContratoPago,
			String NombrePago,
			String PaternoPago,
			String MaternoPago,
			Long   PropietarioPago,
			Long   PeriodoLiquidacionPago,
			String FechaInicioPago,
			String CboHoraIni,
			String CboMinIni,
			String FechaFinalPago,
			String CboHoraFin,
			String CboMinFin,
			Long Bancos,
			String multibancos
	) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param ContratoPago
	 * @param NombrePago
	 * @param PaternoPago
	 * @param MaternoPago
	 * @param PropietarioPago
	 * @param PeriodoLiquidacionPago
	 * @param FechaInicioPago
	 * @param CboHoraIni
	 * @param CboMinIni
	 * @param FechaFinalPago
	 * @param CboHoraFin
	 * @param CboMinFin
	 * @param Bancos
	 * @return
	 * @throws FinanMadridException
	 */
	public List<String> generarTxtPagoSaldosPendientesInterbancario(
			String ContratoPago,
			String NombrePago,
			String PaternoPago,
			String MaternoPago,
			Long   PropietarioPago,
			Long   PeriodoLiquidacionPago,
			String FechaInicioPago,
			String CboHoraIni,
			String CboMinIni,
			String FechaFinalPago,
			String CboHoraFin,
			String CboMinFin,
			Long Bancos) throws FinanMadridException;

	public VwCriteriosConsulta consultarDatosClienteSTP(String referencia) throws FinanMadridException;

	public VwCriteriosConsulta consultarDatosClienteSTPBncpl(String referencia) throws FinanMadridException;

	VwCriteriosConsulta consultarDatosClienteSTPFinsus(String referencia) throws FinanMadridException;

	List<SqlCifrasCuentasDet> consultarCifrasCobrosCuentasDet(Long idPeriodo, Long propietario)
			throws FinanMadridException;
		
}
