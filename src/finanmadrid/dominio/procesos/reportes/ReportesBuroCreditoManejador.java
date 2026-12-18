package finanmadrid.dominio.procesos.reportes;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioNQFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroMensualFisicasNQFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroMensualMoralesNQFilter;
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
import finanmadrid.persistencia.servicios.FilterService;


/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ReportesBuroCreditoManejador extends SiafaManejador implements ReportesBuroCreditoService {
	private static Log log = LogFactory.getLog(ReportesBuroCreditoManejador.class);
	
	private FilterService filterService;
	
	private static String XLS = "1";
	private static String INTF = "2";
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.reportes.ReporteBuroService#rptBuroFisicasDiario(java.lang.String, java.lang.String)
	 */
	@Override
	public List<SpBuroDiarioFisicaXls> rptBuroFisicasDiario(String dia, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro diario fisicas XLS...");
		try {
			RptBuroDiarioNQFilter nqFilter = new RptBuroDiarioNQFilter("rptBuroDiarioFIsicas", dia, id_propietario);
			List<SpBuroDiarioFisicaXls> xls = (List<SpBuroDiarioFisicaXls>) filterService.findByNQFilter(nqFilter);
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro diario fisicas XLS");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.reportes.ReporteBuroService#rptBuroMoralesDiario(java.lang.String, java.lang.String)
	 */
	@Override
	public List<SpBuroDiarioMoralXls> rptBuroMoralesDiario(String dia, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro diario morales XLS...");
		try {
			RptBuroDiarioNQFilter nqFilter = new RptBuroDiarioNQFilter("rptBuroDiaMor", dia, id_propietario);
			List<SpBuroDiarioMoralXls> xls = (List<SpBuroDiarioMoralXls>) filterService.findByNQFilter(nqFilter);
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro diario morales XLS");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.reportes.ReporteBuroService#rptBuroFisicasDiarioIntf(java.lang.String, java.lang.String)
	 */
	@Override
	public List<SpBuroDiarioFisicaIntf> rptBuroFisicasDiarioIntf(String dia, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro diario fisicas formato INTF...");
		try {
			RptBuroDiarioNQFilter nqFilter = new RptBuroDiarioNQFilter("rptBuroDiarioFIsicasIntf", dia, id_propietario);
			List<SpBuroDiarioFisicaIntf> xls = (List<SpBuroDiarioFisicaIntf>) filterService.findByNQFilter(nqFilter);
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al buro diario fisicas formato INTF");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.reportes.ReporteBuroService#rptBuroMoralesDiarioIntf(java.lang.String, java.lang.String)
	 */
	@Override
	public List<SpBuroDiarioMoralIntf> rptBuroMoralesDiarioIntf(String dia, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro diario morales formato INTF...");
		try {
			RptBuroDiarioNQFilter nqFilter = new RptBuroDiarioNQFilter("rptBuroDiarioMoralIntf", dia, id_propietario);
			List<SpBuroDiarioMoralIntf> xls = (List<SpBuroDiarioMoralIntf>) filterService.findByNQFilter(nqFilter);
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro diario morales formato INTF");
		}
	}
	
	@Override
	public List<SpBuroMensualFisicaFNMXls> rptBuroMensualFisicasFnmXLS(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual fisicas Finanmadrid XLS: "+fechaFin.toString());
		List<SpBuroMensualFisicaFNMXls> xls = null;
		try {			
			RptBuroMensualFisicasNQFilter nqFilter = new RptBuroMensualFisicasNQFilter("rptBuroMenFisFNM", fechaFin, id_propietario, XLS);
			xls = (List<SpBuroMensualFisicaFNMXls>) filterService.findByNQFilter(nqFilter);
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas Finanmadrid XLS");
		}
	}
	
	@Override
	public List<SpBuroMensualFisicaCIBXls> rptBuroMensualFisicasCibXLS(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual fisicas CIBanco XLS: "+fechaFin.toString());
		List<SpBuroMensualFisicaCIBXls> xls = null;
		
		try {
			
			RptBuroMensualFisicasNQFilter nqFilter = new RptBuroMensualFisicasNQFilter("rptBuroMenFisCIB", fechaFin, id_propietario, XLS);
			xls = (List<SpBuroMensualFisicaCIBXls>) filterService.findByNQFilter(nqFilter);
						 			
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas CIBanco XLS");
		}
	}
	
	
	@Override
	public List<SpBuroMensualFisicaFNMIntf> rptBuroFisicasMensualIntfFNM(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual fisicas Finanmadrid formato INTF: "+fechaFin.toString());
		
		try {	
			List<SpBuroMensualFisicaFNMIntf> intf = null;						
			
			RptBuroMensualFisicasNQFilter nqFilter = new RptBuroMensualFisicasNQFilter("rptBuroMenFisIntfFNM", fechaFin, id_propietario, INTF);
			intf = (List<SpBuroMensualFisicaFNMIntf>) filterService.findByNQFilter(nqFilter);
			
			return intf;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas Finanmadrid formato INTF");
		}
	}
	
	@Override
	public List<SpBuroMensualFisicaCIBIntf> rptBuroFisicasMensualIntfCIB(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual fisicas CIBanco formato INTF: "+fechaFin.toString());
		
		try {	
			List<SpBuroMensualFisicaCIBIntf> intf = null;
						
			RptBuroMensualFisicasNQFilter nqFilter = new RptBuroMensualFisicasNQFilter("rptBuroMenFisIntfCIB", fechaFin, id_propietario, INTF);
			intf = (List<SpBuroMensualFisicaCIBIntf>) filterService.findByNQFilter(nqFilter);		
			
			return intf;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas CIBanco formato INTF");
		}
	}

	@Override
	public List<SpBuroMensualMoralFNMXls> rptBuroMensualMoralesFnmXLS(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual morales Finanmadrid XLS: "+fechaFin.toString());
		try {
			List<SpBuroMensualMoralFNMXls> xls = null; 
			
			RptBuroMensualMoralesNQFilter nqFilter = new RptBuroMensualMoralesNQFilter("rptBuroMenMorFNM", fechaFin);
			xls = (List<SpBuroMensualMoralFNMXls>) filterService.findByNQFilter(nqFilter);
						
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales Finanmadrid XLS");
		}
	}
	
	@Override
	public List<SpBuroMensualMoralCIBXls> rptBuroMoralesMensualXlsCIB(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual morales CIBanco XLS: "+fechaFin.toString());
		try {
			List<SpBuroMensualMoralCIBXls> xls = null; 
			
			RptBuroMensualMoralesNQFilter nqFilter = new RptBuroMensualMoralesNQFilter("rptBuroMenMorCIB", fechaFin);
			xls = (List<SpBuroMensualMoralCIBXls>) filterService.findByNQFilter(nqFilter);
						
			return xls;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales CIBanco XLS");
		}
	}
	
	@Override
	public List<SpBuroMensualMoralFNMIntf> rptBuroMoralesMensualIntfFNM(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual morales formato INTF: "+fechaFin.toString());
		try {
			List<SpBuroMensualMoralFNMIntf> intf = null; 
			
			RptBuroMensualMoralesNQFilter nqFilter = new RptBuroMensualMoralesNQFilter("rptBuroMenMorIntfFNM", fechaFin);
			intf = (List<SpBuroMensualMoralFNMIntf>) filterService.findByNQFilter(nqFilter);
						
			return intf;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales formato INTF");
		}
	}
	
	@Override
	public List<SpBuroMensualMoralCIBIntf> rptBuroMoralesMensualIntfCIB(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.info("Consultando buro mensual morales formato INTF: "+fechaFin.toString());
		try {
			List<SpBuroMensualMoralCIBIntf> intf = null; 
			
			RptBuroMensualMoralesNQFilter nqFilter = new RptBuroMensualMoralesNQFilter("rptBuroMenMorIntfCIB", fechaFin);
			intf = (List<SpBuroMensualMoralCIBIntf>) filterService.findByNQFilter(nqFilter);
						
			return intf;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales formato INTF");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
