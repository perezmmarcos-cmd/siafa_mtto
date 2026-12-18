package finanmadrid.dominio.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.procesos.liquidados.ReporteLiquidadosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteAvalesSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.RptLiquidadosMes;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAvales;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * @author MCHAVEZ
 * @since 30/07/2019
 */
public class RptAvalesManejador extends SiafaManejador implements RptAvalesService {
	private static Log log = LogFactory.getLog(RptAvalesManejador.class);
	
	private FilterService filterService;
	private SiafaDAO siafaDAO;
	private ReporteLiquidadosService reporteLiquidadosManejador; 
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteAvales> listaAvales(List<Long> lstSolicitudes, Long idPropietario) throws FinanMadridException {
		
		List<SqlReporteAvales> lstAvales = new ArrayList<SqlReporteAvales>();
		List<Long> lstLiqFall = new ArrayList<Long>();
		
		if(idPropietario.equals(1L)){
			for (Long solicitud : lstSolicitudes) {
				List<Operaciones> oper = (List<Operaciones>) siafaDAO.findByProperties(Operaciones.class, "idOper = ? and fmatfTCatPropietario.idPropietario = 1 ", solicitud);
				if(!oper.isEmpty()){
					lstLiqFall.add(oper.get(0).getProspectoOperaciones().getIdProsOper());
				}
			}
		}else if(idPropietario.equals(2L)){
			for (Long solicitud : lstSolicitudes) {
				List<Operaciones> oper = (List<Operaciones>) siafaDAO.findByProperties(Operaciones.class, "idOper = ? and fmatfTCatPropietario.idPropietario between 2 and 79 ", solicitud);
				if(!oper.isEmpty()){
					lstLiqFall.add(oper.get(0).getProspectoOperaciones().getIdProsOper());
				}
			}			
		}else if(idPropietario.equals(80L)){
			for (Long solicitud : lstSolicitudes) {
				List<Operaciones> oper = (List<Operaciones>) siafaDAO.findByProperties(Operaciones.class, "idOper = ? and fmatfTCatPropietario.idPropietario = 80 ", solicitud);
				if(!oper.isEmpty()){
					lstLiqFall.add(oper.get(0).getProspectoOperaciones().getIdProsOper());
				}
			}
		}else{
			for (Long solicitud : lstSolicitudes) {
				List<Operaciones> oper = (List<Operaciones>) siafaDAO.findByProperties(Operaciones.class, "idOper = ? ", solicitud);
				if(!oper.isEmpty()){
					lstLiqFall.add(oper.get(0).getProspectoOperaciones().getIdProsOper());
				}
			}
		}
		

		
//		String solicitudes = "";
//		
//		for (String solicitud : lstSolicitudes) {
//			solicitudes += solicitud+","; 
//		}
//		
//		if(solicitudes.endsWith(","))
//		{
//			solicitudes = solicitudes.substring(0,solicitudes.length() - 1);
//		}
		
		//List<Operaciones> opers = new ArrayList<Operaciones>();
		//opers = (List<Operaciones>) siafaDAO.findByProperties(Operaciones.class, " prospectoOperaciones.idProsOper in (?) and fmatfTCatPropietario.idPropietario = ? ", lstSolicitudes, idPropietario);
		
		ReporteAvalesSqlFilter sqlFilter = new ReporteAvalesSqlFilter(idPropietario, lstLiqFall);
		
		lstAvales = (List<SqlReporteAvales>) filterService.findBySqlFilter(sqlFilter);
		return lstAvales;
	}
	
	@Override
	public List<Long> listaLiqFallidos(Long[] idPropietario, String periodo) throws FinanMadridException {
		List<Long> lstSolicitudes = new ArrayList<Long>();
		List<Long> lstIdProp = new ArrayList<Long>();
		Long[] idProp = idPropietario;
		
		List<FmatfTCatPropietario> propietarios = (List<FmatfTCatPropietario>) siafaDAO.findAll(FmatfTCatPropietario.class);
		for (FmatfTCatPropietario fmatfTCatPropietario : propietarios) {
			lstIdProp.add(fmatfTCatPropietario.getIdPropietario());
		}
		
		for (Long id: idPropietario) {
			if(id.equals(0L)){
				//for (FmatfTCatPropietario fmatfTCatPropietario : propietarios) {
				idProp = lstIdProp.toArray(new Long[(lstIdProp.size())]);//new Long[]{fmatfTCatPropietario.getIdPropietario()};
				//}
			}
		}
		
		List<RptLiquidadosMes> contenido = reporteLiquidadosManejador.ejecutarLiquidados(idProp, null, periodo);		
		
		/*List<FmatfTBitacoraTxns> transacciones = new ArrayList<FmatfTBitacoraTxns>();
		transacciones = (List<FmatfTBitacoraTxns>) siafaDAO.findByProperties(FmatfTBitacoraTxns.class, " fechaTxn between TO_DATE(?,'dd/mm/yyyy') and TO_DATE(?,'dd/mm/yyyy') and (comportamientoFinal like '%LIQ%' OR comportamientoFinal like '%FALL%')", fechaInicio, fechaFin);*/
		
		for (RptLiquidadosMes lstLiquidados : contenido) {
			Long idOper = lstLiquidados.getIdOper();
			
			lstSolicitudes.add(idOper);
		}
		
		return lstSolicitudes;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public SiafaDAO getSiafaDAO() {
		return siafaDAO;
	}

	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}

	public void setReporteLiquidadosManejador(ReporteLiquidadosService reporteLiquidadosManejador) {
		this.reporteLiquidadosManejador = reporteLiquidadosManejador;
	}


}
