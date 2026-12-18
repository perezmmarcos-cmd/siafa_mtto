package finanmadrid.dominio.reportes.comercial;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioFisicas2SqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioFisicasEncSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioFisicasExcelSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioFisicasFinSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioFisicasSumatoriaSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioMoralesAccionistasSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioMoralesEncSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioMoralesExcelSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioMoralesFinSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioMoralesSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioMoralesSumatoriaSqlFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroDiarioNQFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroMensualFisicasNQFilter;
import finanmadrid.persistencia.filters.reportes.RptBuroMensualMoralesNQFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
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
import finanmadrid.persistencia.pojo.SqlBuroDiarioAccIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaExcel;
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaSumatoriaIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioMoralExcel;
import finanmadrid.persistencia.pojo.SqlBuroDiarioMoralesSumatoriaIntf;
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
	public List<SqlBuroDiarioFisicaExcel> rptBuroFisicasDiario(String dia, String id_propietario) throws FinanMadridException {
		log.debug("Consultando buro diario fisicas XLS...");
		try {
			//RptBuroDiarioNQFilter nqFilter = new RptBuroDiarioNQFilter("rptBuroDiarioFIsicas", dia, id_propietario);
			//List<SpBuroDiarioFisicaXls> xls = (List<SpBuroDiarioFisicaXls>) filterService.findByNQFilter(nqFilter);
			
			String periodo = "";
			String anio = dia.substring(4,8);
			String mes = dia.substring(2,4);
			
			periodo = anio + mes;
			CatPeriodosContables catPeriodo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "periodo = ?", periodo);			
			
			RptBuroDiarioFisicasExcelSqlFilter sqlFilter = new RptBuroDiarioFisicasExcelSqlFilter(dia, id_propietario, catPeriodo.getIdPeriodo(), catPeriodo.getPeriodo());
			List<SqlBuroDiarioFisicaExcel> xls = (List<SqlBuroDiarioFisicaExcel>) filterService.findBySqlFilter(sqlFilter);			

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
	public List<SqlBuroDiarioMoralExcel> rptBuroMoralesDiario(String dia, String id_propietario) throws FinanMadridException {
		log.debug("Consultando buro diario morales XLS...");
		try {
			//RptBuroDiarioNQFilter nqFilter = new RptBuroDiarioNQFilter("rptBuroDiaMor", dia, id_propietario);
			//List<SpBuroDiarioMoralXls> xls = (List<SpBuroDiarioMoralXls>) filterService.findByNQFilter(nqFilter);
			
			String periodo = "";
			String anio = dia.substring(4,8);
			String mes = dia.substring(2,4);
			
			periodo = anio + mes;
			CatPeriodosContables catPeriodo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "periodo = ?", periodo);
			
			RptBuroDiarioMoralesExcelSqlFilter sqlFilter = new RptBuroDiarioMoralesExcelSqlFilter(dia, id_propietario, catPeriodo.getIdPeriodo());
			List<SqlBuroDiarioMoralExcel> xls = (List<SqlBuroDiarioMoralExcel>) filterService.findBySqlFilter(sqlFilter);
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
	public List<SqlBuroDiarioIntf> reporteBuroFisicasDiarioIntf(String dia, String id_propietario) throws FinanMadridException {
		log.debug("Consultando buro diario fisicas formato INTF...");
		try {
			List<SqlBuroDiarioIntf> listaFinal = new ArrayList<SqlBuroDiarioIntf>();
			List<SqlBuroDiarioIntf> listFisIntf = new ArrayList<SqlBuroDiarioIntf>();
			String periodo = "";
			String anio = dia.substring(4,8);
			String mes = dia.substring(2,4);
			
			periodo = anio + mes;
			CatPeriodosContables catPeriodo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "periodo = ?", periodo);
			
			SqlBuroDiarioFisicaSumatoriaIntf objSumatoria = new SqlBuroDiarioFisicaSumatoriaIntf();
			RptBuroDiarioFisicasSumatoriaSqlFilter sqlFilter = new RptBuroDiarioFisicasSumatoriaSqlFilter(dia, id_propietario);
			List<SqlBuroDiarioFisicaSumatoriaIntf> listSumatoria = (List<SqlBuroDiarioFisicaSumatoriaIntf>) filterService.findBySqlFilter(sqlFilter);
			
			for(SqlBuroDiarioFisicaSumatoriaIntf obj : listSumatoria){
				objSumatoria = obj;
			}
			
			if(objSumatoria.getCountIdOper().equals(0L)){
				objSumatoria.setSumSaldoPendiente(0.0);
				objSumatoria.setSumSaldoVencido(0.0);
			}
			
			RptBuroDiarioFisicasEncSqlFilter sqlFisIntfEnc = new RptBuroDiarioFisicasEncSqlFilter(dia, id_propietario, catPeriodo.getIdPeriodo(), objSumatoria);
			List<SqlBuroDiarioIntf> listFisIntfEnc = (List<SqlBuroDiarioIntf>) filterService.findBySqlFilter(sqlFisIntfEnc);
			listaFinal.addAll(listFisIntfEnc);
			if(objSumatoria.getCountIdOper() > 0){
				RptBuroDiarioFisicas2SqlFilter sqlFisIntf = new RptBuroDiarioFisicas2SqlFilter(dia, id_propietario, catPeriodo.getIdPeriodo(), catPeriodo.getPeriodo(), objSumatoria);
				listFisIntf = (List<SqlBuroDiarioIntf>) filterService.findBySqlFilter(sqlFisIntf);
				listaFinal.addAll(listFisIntf);
			}

			RptBuroDiarioFisicasFinSqlFilter sqlFisIntfFin = new RptBuroDiarioFisicasFinSqlFilter(dia, id_propietario, catPeriodo.getIdPeriodo(), objSumatoria);
			List<SqlBuroDiarioIntf> listFisIntfFin = (List<SqlBuroDiarioIntf>) filterService.findBySqlFilter(sqlFisIntfFin);
			listaFinal.addAll(listFisIntfFin);
			
			return listaFinal;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al buro diario fisicas formato INTF");
		}
	}

	@Override
	public List<SqlBuroDiarioIntf> reporteBuroMoralesDiarioIntf(String dia, String idPropietario) throws FinanMadridException {
		log.debug("Consultando buro diario morales formato INTF...");
		try {
			List<SqlBuroDiarioIntf> listaFinal = new ArrayList<SqlBuroDiarioIntf>();
			List<SqlBuroDiarioIntf> listMorIntf = new ArrayList<SqlBuroDiarioIntf>();
			List<SqlBuroDiarioAccIntf> listMorAcc = new ArrayList<SqlBuroDiarioAccIntf>();
			String periodo = "";
			String anio = dia.substring(4,8);
			String mes = dia.substring(2,4);
			
			periodo = anio + mes;
			CatPeriodosContables catPeriodo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "periodo = ?", periodo);
			
			SqlBuroDiarioMoralesSumatoriaIntf objSumatoria = new SqlBuroDiarioMoralesSumatoriaIntf();
			RptBuroDiarioMoralesSumatoriaSqlFilter sqlFilter = new RptBuroDiarioMoralesSumatoriaSqlFilter(dia, idPropietario);
			List<SqlBuroDiarioMoralesSumatoriaIntf> listSumatoria = (List<SqlBuroDiarioMoralesSumatoriaIntf>) filterService.findBySqlFilter(sqlFilter);
			
			for(SqlBuroDiarioMoralesSumatoriaIntf obj : listSumatoria){
				objSumatoria = obj;
			}
			if(objSumatoria.getCountIdOper().equals(0L)){
				objSumatoria.setSumCantidad(0.0);
			}
			
			RptBuroDiarioMoralesEncSqlFilter sqlMorIntfEnc = new RptBuroDiarioMoralesEncSqlFilter(dia, idPropietario, catPeriodo.getIdPeriodo(), objSumatoria);
			List<SqlBuroDiarioIntf> listMorIntfEnc = (List<SqlBuroDiarioIntf>) filterService.findBySqlFilter(sqlMorIntfEnc);
			listaFinal.addAll(listMorIntfEnc);
			if(objSumatoria.getCountIdOper() > 0){
				RptBuroDiarioMoralesSqlFilter sqlMorIntf = new RptBuroDiarioMoralesSqlFilter(dia, idPropietario, catPeriodo.getIdPeriodo(), objSumatoria);
				listMorIntf = (List<SqlBuroDiarioIntf>) filterService.findBySqlFilter(sqlMorIntf);
				
				//TODO Agregar Accionistas
				for (SqlBuroDiarioIntf sqlBuroDiarioIntf : listMorIntf) {
					RptBuroDiarioMoralesAccionistasSqlFilter sqlMorAcc = new RptBuroDiarioMoralesAccionistasSqlFilter(sqlBuroDiarioIntf.getIdOper());
					listMorAcc = (List<SqlBuroDiarioAccIntf>) filterService.findBySqlFilter(sqlMorAcc);
					if(!listMorAcc.isEmpty()){
						String accionistas = "";
						String cadenaClave = "CRCR00";
						String primeraParte = "";
						String ultimaParte = "";
						int indexI = 0;
						int indexF = sqlBuroDiarioIntf.getLinea().length();
						int indexClaveFin = sqlBuroDiarioIntf.getLinea().indexOf(cadenaClave); //Ultima posición
						primeraParte = sqlBuroDiarioIntf.getLinea().substring(indexI, indexClaveFin);
						ultimaParte = sqlBuroDiarioIntf.getLinea().substring(indexClaveFin, indexF);
					
						for (SqlBuroDiarioAccIntf sqlBuroDiarioAccIntf : listMorAcc) {
							accionistas += sqlBuroDiarioAccIntf.getAccionistas();
						}
						sqlBuroDiarioIntf.setLinea(primeraParte+accionistas+ultimaParte);
						System.out.println(sqlBuroDiarioIntf.getLinea());
						
					}
				}				
				
				listaFinal.addAll(listMorIntf);
			}
			RptBuroDiarioMoralesFinSqlFilter sqlMorIntfFin = new RptBuroDiarioMoralesFinSqlFilter(dia, idPropietario, catPeriodo.getIdPeriodo(), objSumatoria);
			List<SqlBuroDiarioIntf> listMorIntfFin = (List<SqlBuroDiarioIntf>) filterService.findBySqlFilter(sqlMorIntfFin);
			listaFinal.addAll(listMorIntfFin);
			
			return listaFinal;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al buro diario morales formato INTF");
		}
	}
	
	@Override
	public List<SpBuroDiarioFisicaIntf> rptBuroFisicasDiarioIntf(String dia, String id_propietario) throws FinanMadridException {
		log.debug("Consultando buro diario físicas formato INTF...");
		
		try{
			RptBuroDiarioNQFilter nqFilter = new RptBuroDiarioNQFilter("rptBuroDiarioFIsicasIntf", dia, id_propietario);
			List<SpBuroDiarioFisicaIntf> xls = (List<SpBuroDiarioFisicaIntf>) filterService.findByNQFilter(nqFilter);
			return xls;
		}catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro diario físicas formato INTF");
		}


	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.reportes.ReporteBuroService#rptBuroMoralesDiarioIntf(java.lang.String, java.lang.String)
	 */
	@Override
	public List<SpBuroDiarioMoralIntf> rptBuroMoralesDiarioIntf(String dia, String id_propietario) throws FinanMadridException {
		log.debug("Consultando buro diario morales formato INTF...");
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
		log.debug("Consultando buro mensual fisicas Finanmadrid XLS: "+fechaFin.toString());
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
		log.debug("Consultando buro mensual fisicas CIBanco XLS: "+fechaFin.toString());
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
		log.debug("Consultando buro mensual fisicas Finanmadrid formato INTF: "+fechaFin.toString());
		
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
		log.debug("Consultando buro mensual fisicas CIBanco formato INTF: "+fechaFin.toString());
		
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
	public List<RptBuroMenFmXlsPf> rptBuroMensualFisicasFnmXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas Finanmadrid XLS");
		try{
			List<RptBuroMenFmXlsPf> xls = null;
			//xls = (List<RptBuroMenFmXlsPf>) findAll(RptBuroMenFmXlsPf.class);
			xls = (List<RptBuroMenFmXlsPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenFmXlsPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas Finanmadrid XLS");
		}

	}

	@Override
	public List<RptBuroMenFmIntfPf> rptBuroMensualFisicasFnmIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas Finanmadrid INTF");
		try{
			//Order order = "idOper";
			List<RptBuroMenFmIntfPf> xls = null;
			//xls = (List<RptBuroMenFmIntfPf>) findAll(RptBuroMenFmIntfPf.class, order);
			xls = (List<RptBuroMenFmIntfPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenFmIntfPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas Finanmadrid INTF");
		}
	}
	
	@Override
	public List<RptBuroMenFmXlsPm> rptBuroMensualMoralesFnmXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales Finanmadrid XLS");
		try{
			List<RptBuroMenFmXlsPm> xls = null;
			//xls = (List<RptBuroMenFmXlsPm>) findAll(RptBuroMenFmXlsPm.class);
			xls = (List<RptBuroMenFmXlsPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenFmXlsPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales Finanmadrid XLS");
		}

	}
	
	@Override
	public List<RptBuroMenFmIntfPm> rptBuroMensualMoralesFnmIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales Finanmadrid INTF");
		try{
			//String order = "idOper";
			List<RptBuroMenFmIntfPm> xls = null;
			//xls = (List<RptBuroMenFmIntfPm>) findAll(RptBuroMenFmIntfPm.class, order);
			xls = (List<RptBuroMenFmIntfPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenFmIntfPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales Finanmadrid INTF");
		}
	}
	
	@Override
	public List<RptBuroMenCiXlsPm> rptBuroMensualMoralesCIXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales CI Banco XLS");
		try{
			List<RptBuroMenCiXlsPm> xls = null;
			//xls = (List<RptBuroMenCiXlsPm>) findAll(RptBuroMenCiXlsPm.class);
			xls = (List<RptBuroMenCiXlsPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenCiXlsPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales CI Banco XLS");
		}
	}

	@Override
	public List<RptBuroMenCiIntfPm> rptBuroMensualMoralesCIIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales CI Banco INTF");
		try{
			//String order = "idOper";
			List<RptBuroMenCiIntfPm> xls = null;
			//xls = (List<RptBuroMenCiIntfPm>) findAll(RptBuroMenCiIntfPm.class, order);
			xls = (List<RptBuroMenCiIntfPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenCiIntfPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales CI Banco INTF");
		}
	}

	@Override
	public List<RptBuroMenCiXlsPf> rptBuroMensualFisicasCIXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas CI Banco XLS");
		try{
			List<RptBuroMenCiXlsPf> xls = null;
			//xls = (List<RptBuroMenCiXlsPf>) findAll(RptBuroMenCiXlsPf.class);
			xls = (List<RptBuroMenCiXlsPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenCiXlsPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas CI Banco XLS");
		}
	}

	@Override
	public List<RptBuroMenCiIntfPf> rptBuroMensualFisicasCIIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas CI BANCO INTF");
		try{
			//String order = "idOper";
			List<RptBuroMenCiIntfPf> xls = null;
			//xls = (List<RptBuroMenCiIntfPf>) findAll(RptBuroMenCiIntfPf.class, order);
			xls = (List<RptBuroMenCiIntfPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenCiIntfPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas CI BANCO INTF");
		}
	}
	
	@Override
	public List<SpBuroMensualMoralFNMXls> rptBuroMensualMoralesFnmXLS(Date fechaFin, String id_propietario) throws FinanMadridException {
		log.debug("Consultando buro mensual morales Finanmadrid XLS: "+fechaFin.toString());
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
		log.debug("Consultando buro mensual morales CIBanco XLS: "+fechaFin.toString());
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
		log.debug("Consultando buro mensual morales formato INTF: "+fechaFin.toString());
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
		log.debug("Consultando buro mensual morales formato INTF: "+fechaFin.toString());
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

	@Override 
	public List<RptBuroMenBcFmXlsPf> rptBuroMensualFisicasBcFnmXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas BANCOPPEL-Finanmadrid XLS");
		try{
			List<RptBuroMenBcFmXlsPf> xls = null;
			xls = (List<RptBuroMenBcFmXlsPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenBcFmXlsPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas BANCOPPEL-Finanmadrid XLS");
		}

	}

	@Override
	public List<RptBuroMenBcFmIntfPf> rptBuroMensualFisicasBcFnmIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas BANCOPPEL-Finanmadrid INTF");
		try{
			List<RptBuroMenBcFmIntfPf> xls = null;
			xls = (List<RptBuroMenBcFmIntfPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenBcFmIntfPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas BANCOPPEL-Finanmadrid INTF");
		}
	}	
	
	@Override
	public List<RptBuroMenBcCiXlsPf> rptBuroMensualFisicasBcCIXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas BANCOPPEL-CI Banco XLS");
		try{
			List<RptBuroMenBcCiXlsPf> xls = null;
			xls = (List<RptBuroMenBcCiXlsPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenBcCiXlsPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas BANCOPPEL-CI Banco XLS");
		}
	}

	@Override
	public List<RptBuroMenBcCiIntfPf> rptBuroMensualFisicasBcCIIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas BANCOPPEL-CI BANCO INTF");
		try{
			List<RptBuroMenBcCiIntfPf> xls = null;
			xls = (List<RptBuroMenBcCiIntfPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenBcCiIntfPf.class, Order.asc("idOper"));
			
			return xls; 
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas BANCOPPEL-CI BANCO INTF");
		}
	}	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	@Override 
	public List<RptBuroMenIpFmXlsPf> rptBuroMensualFisicasIpFnmXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas IPANEMA-Finanmadrid XLS");
		try{
			List<RptBuroMenIpFmXlsPf> xls = null;
			xls = (List<RptBuroMenIpFmXlsPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenIpFmXlsPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas IPANEMA-Finanmadrid XLS");
		}

	}

	@Override
	public List<RptBuroMenIpFmIntfPf> rptBuroMensualFisicasIpFnmIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas IPANEMA-Finanmadrid INTF");
		try{
			List<RptBuroMenIpFmIntfPf> xls = null;
			xls = (List<RptBuroMenIpFmIntfPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenIpFmIntfPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas IPANEMA-Finanmadrid INTF");
		}
	}	
	
	@Override 
	public List<RptBuroMenIpCiXlsPf> rptBuroMensualFisicasIpCiXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas IPANEMA-CI BANCO XLS");
		try{
			List<RptBuroMenIpCiXlsPf> xls = null;
			xls = (List<RptBuroMenIpCiXlsPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenIpCiXlsPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas IPANEMA-CI BANCO XLS");
		}

	}

	@Override
	public List<RptBuroMenIpCiIntfPf> rptBuroMensualFisicasIpCiIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual fisicas IPANEMA-Finanmadrid INTF");
		try{
			List<RptBuroMenIpCiIntfPf> xls = null;
			xls = (List<RptBuroMenIpCiIntfPf>) findByProperty("idPeriodo", idPeriodo.toString(), RptBuroMenIpCiIntfPf.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual fisicas IPANEMA-Finanmadrid INTF");
		}
	}		
	
	
	@Override
	public List<RptBuroMenIpFmXlsPm> rptBuroMensualMoralesIpFnmXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales Finanmadrid XLS");
		try{
			List<RptBuroMenIpFmXlsPm> xls = null;
			//xls = (List<RptBuroMenFmXlsPm>) findAll(RptBuroMenFmXlsPm.class);
			xls = (List<RptBuroMenIpFmXlsPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenIpFmXlsPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales Finanmadrid XLS");
		}

	}
	
	@Override
	public List<RptBuroMenIpFmIntfPm> rptBuroMensualMoralesIpFnmIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales IPANEMA-Finanmadrid INTF");
		try{
			//String order = "idOper";
			List<RptBuroMenIpFmIntfPm> xls = null;
			//xls = (List<RptBuroMenIpFmIntfPm>) findAll(RptBuroMenFmIntfPm.class, order);
			xls = (List<RptBuroMenIpFmIntfPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenIpFmIntfPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales IPANEMA-Finanmadrid INTF");
		}
	}
	
	@Override
	public List<RptBuroMenIpCiXlsPm> rptBuroMensualMoralesIpCIXLS(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales CI Banco XLS");
		try{
			List<RptBuroMenIpCiXlsPm> xls = null;
			//xls = (List<RptBuroMenCiXlsPm>) findAll(RptBuroMenCiXlsPm.class);
			xls = (List<RptBuroMenIpCiXlsPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenIpCiXlsPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales CI Banco XLS");
		}
	}

	@Override
	public List<RptBuroMenIpCiIntfPm> rptBuroMensualMoralesIpCiIntf(Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando buro mensual morales IPANEMA-CI Banco INTF");
		try{
			//String order = "idOper";
			List<RptBuroMenIpCiIntfPm> xls = null;
			xls = (List<RptBuroMenIpCiIntfPm>) findByProperty("idPeriodo", idPeriodo, RptBuroMenIpCiIntfPm.class, Order.asc("idOper"));
			
			return xls;
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar buro mensual morales IPANEMA-CI Banco INTF");
		}
	}	
	
	
}
