package finanmadrid.dominio.procesos.pagos;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.fmm.parametros.ParametrosSistema;
import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.procesos.pagos.PagoProveedoresForm;
import finanmadrid.persistencia.DAO.CatalogosDAO;
import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;
import finanmadrid.persistencia.filters.proceso.pagos.ProveedoresConsSqlFilter;
import finanmadrid.persistencia.filters.proceso.pagos.ProveedoresLayoutCibSqlFilter;
import finanmadrid.persistencia.filters.proceso.pagos.ProveedoresLayoutSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteAsistenciasFunerariaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCarCoverPPSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCeroDedSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteKeySqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteLlantaRinSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteServicioAsistenciaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteServicioGarantiaSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.ReporteAsistenciasFuneraria;
import finanmadrid.persistencia.pojo.reportes.ReporteCarCoverPP;
import finanmadrid.persistencia.pojo.reportes.ReporteCeroDed;
import finanmadrid.persistencia.pojo.reportes.ReporteKey;
import finanmadrid.persistencia.pojo.reportes.ReporteLlantaRin;
import finanmadrid.persistencia.pojo.reportes.ReporteServicioAsistencia;
import finanmadrid.persistencia.pojo.reportes.ReporteServicioAsistenciaEstetica;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class PagoProveedoresManejador extends SiafaManejador implements PagoProveedoresService 
{
	private FilterService filterService;
	private transient CatalogosDAO cat = new CatalogosDAO();
	

	public List<VwLayoutPagosProv> consultaDatosProveedores(Date fini, Date ffin, int tipoReporte) throws FinanMadridException {
//		log.debug("Consulta los datos para crear las inscripciones");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
			
			ProveedoresConsSqlFilter sqlFilter = new ProveedoresConsSqlFilter(fini,ffin,tipoReporte,catParametros.getValor());  
			
			List<VwLayoutPagosProv> lstdatos = (List<VwLayoutPagosProv>) filterService.findBySqlFilter(sqlFilter );
			return lstdatos;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	public List<VwLayoutPagosProv> consultaDatosProveedoresInterbancario(Date fini, Date ffin,  String accesorios) throws FinanMadridException {
//		log.debug("Consulta los datos para crear las inscripciones");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
			
			ProveedoresLayoutSqlFilter sqlFilter =null;
			sqlFilter = new ProveedoresLayoutSqlFilter(fini,ffin,"", accesorios,catParametros.getValor());
			
			List<VwLayoutPagosProv> lstdatos = (List<VwLayoutPagosProv>) filterService.findBySqlFilter(sqlFilter );
			return lstdatos;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	public List<VwLayoutPagosProv> consultaDatosProveedoresBancomer(Date fini, Date ffin, String accesorios) throws FinanMadridException {
//		log.debug("Consulta los datos para crear las inscripciones");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);

			ProveedoresLayoutSqlFilter sqlFilter =null;
			sqlFilter = new ProveedoresLayoutSqlFilter(fini,ffin,DataHard.BANCOMER_CLAVE,accesorios,catParametros.getValor());
			
			List<VwLayoutPagosProv> lstdatos = (List<VwLayoutPagosProv>) filterService.findBySqlFilter(sqlFilter );
			return lstdatos;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	public List<VwLayoutPagosProv> consultaDatosProveedoresCibInterbancario(Date fini, Date ffin,  String accesorios) throws FinanMadridException {
//		log.debug("Consulta los datos para crear las inscripciones");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
			
			ProveedoresLayoutCibSqlFilter sqlFilter =null;
			sqlFilter = new ProveedoresLayoutCibSqlFilter(fini,ffin,"", accesorios,catParametros.getValor());
			
			List<VwLayoutPagosProv> lstdatos = (List<VwLayoutPagosProv>) filterService.findBySqlFilter(sqlFilter );
			return lstdatos;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar la extraccion para p fisicas," + e.getMessage());
		}
	}
	public void lstPagos(PagoProveedoresForm bean)
	{
		if (Parser.isCad(bean.getTxtFechaInicio()))
			bean.setFechaIni(Parser.mkDateTime(Parser.mkDate(bean.getTxtFechaInicio()),Parser.mkInteger(bean.getCboHoraIni()),
				Parser.mkInteger(bean.getCboMinIni()),0,0));
		if (Parser.isCad(bean.getTxtFechaFin()))
			bean.setFechaFin(Parser.mkDateTime(Parser.mkDate(bean.getTxtFechaFin()),Parser.mkInteger(bean.getCboHoraFin()),
				Parser.mkInteger(bean.getCboHoraFin()),59,59));
	}
	
	public void limpiar(Object obj)
	{
		limpia(obj, true);
	}
	
	public void btnComision(Object obj){
		PagoProveedoresForm forma = (PagoProveedoresForm)obj;
		if (Parser.isCad(forma.getCboTipoReporte())){
			try {
				
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
				if("ACTIVO".equals(catParametros.getValor())) {

					if (forma.getCboTipoReporte().equals("2") || forma.getCboTipoReporte().equals("11")//ACCS PLUS KEY
							|| forma.getCboTipoReporte().equals("12")//ACCS CERO DEDUCIBLE
							|| forma.getCboTipoReporte().equals("13")//LANTAS
							|| forma.getCboTipoReporte().equals("14")//(Funerarios
							|| forma.getCboTipoReporte().equals("15")//(Car cover
							|| forma.getCboTipoReporte().equals("5")){//Localizador
						forma.setMuestraProv("ACCES");
					}else{
						forma.setMuestraProv("PROV");
					}
				}else {
					
					if (forma.getCboTipoReporte().equals("2") || forma.getCboTipoReporte().equals("11")//ACCS PLUS KEY
							|| forma.getCboTipoReporte().equals("12")//ACCS CERO DEDUCIBLE
							|| forma.getCboTipoReporte().equals("13")//LANTAS
							|| forma.getCboTipoReporte().equals("14")//(Funerarios
							|| forma.getCboTipoReporte().equals("15")){//(Car cover
							
						forma.setMuestraProv("ACCES");
					}else{
						forma.setMuestraProv("PROV");
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
				
		}else
			forma.setMuestraProv("");
	}
	
	
	public void limpia(Object obj, boolean todo)
	{
		PagoProveedoresForm forma = (PagoProveedoresForm)obj;		
		forma.setTxtFechaFin("");
		forma.setTxtFechaInicio("");
		forma.setCboMinIni("00");
		forma.setCboHoraIni("00");
		forma.setCboMinFin("00");
		forma.setCboHoraFin("00");
		forma.setCboTipoReporte("");
		forma.setCboPeriodos("");
		forma.setMuestraPagos("");
		forma.setMuestraProv("");
		if (todo){
		  forma.setMsg("");
		  forma.setLstPagos(null);
		  forma.setMuestraPagos("N");
		  forma.setEjecutaArchivos("");
		}
	}
	
	public void consultar(Object obj){
		PagoProveedoresForm forma = (PagoProveedoresForm)obj;
		

		int tipoReporte =0;
		if(!forma.getCboTipoReporte().equals(null))
			tipoReporte = new Integer(forma.getCboTipoReporte()).intValue();
			



		try {
			forma.setLstPagos(consultaDatosProveedores(forma.getFechaIni(),forma.getFechaFin(),tipoReporte ));
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block 
			e.printStackTrace();
		} 
		if (forma.getLstPagos()!=null && forma.getLstPagos().size()>0){
			forma.setMuestraPagos("S");
			forma.setMsg("");
		}
		else {
			forma.setMuestraPagos("N");
			forma.setMsg("No existen Datos a Mostrar....");
		}
		forma.setEjecutaArchivos("");
	}
	
	public void cargaCombos(Object obj){
		PagoProveedoresForm forma = (PagoProveedoresForm)obj;
		forma.setLstTipoReporte(lstTipo());
		forma.setLstHoraIni(llenaHoraMinutos(24));
		forma.setLstHoraFin(llenaHoraMinutos(24));
		forma.setLstMinIni(llenaHoraMinutos(60));
		forma.setLstMinFin(llenaHoraMinutos(60));
		
		List<CatPeriodosContables> periodos;
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		
		try {
			periodos = (List<CatPeriodosContables>)cat.findCatalog(CatPeriodosContables.class, Order.desc("idPeriodo"));
			listaDatos.add(new NombreValor("Seleccione...",""));
			
			for (CatPeriodosContables periodo : periodos){
//				if(periodo.getAbierto().equals("N"))
					listaDatos.add(new NombreValor(periodo.getPeriodo(),periodo.getIdPeriodo()));	
			}
			
			String param = ParametrosSistema.obtenerValor("LAYOUT_CIBANCO_ACT");
			if(param!=null && !param.isEmpty()) {
				if("ACTIVO".equals(param)) {
					forma.setRadBanco("1");	
				}else {
					forma.setRadBanco("2");
				}
			}else {
				forma.setRadBanco("2");
			}
			
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		forma.setLstPeriodos(listaDatos);
	}
	
	public List<NombreValor> llenaHoraMinutos(int i) {
		List<NombreValor> datos = new ArrayList<NombreValor>();
		for (int j = 0; j < i; j++) {
			String.valueOf(j);
			datos.add(new NombreValor(Parser.lpad(String.valueOf(j), '0', 2),
					Parser.lpad(String.valueOf(j), '0', 2)));
		}
		return datos;
	}
	
	public List<NombreValor> lstTipo(){
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		listaDatos.add(new NombreValor("Seleccione...",""));
		listaDatos.add(new NombreValor("PROVEEDORES","1"));
		listaDatos.add(new NombreValor("SERV_ASISTENC & ESTETICA","2"));
		listaDatos.add(new NombreValor("PLUS KEY","11"));
		listaDatos.add(new NombreValor("CERO DEDUCIBLE","12"));
		listaDatos.add(new NombreValor("LLANTA & RIN","13"));
		listaDatos.add(new NombreValor("ASIST. FUNERARIA","14"));
		listaDatos.add(new NombreValor("CAR COVER","15"));
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
			if("ACTIVO".equals(catParametros.getValor())) {
				listaDatos.add(new NombreValor("LOCALIZADOR","5"));	
			}			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listaDatos;
	}
	public Date obtenerFechaFinMes(Long idPeriodoContable){//throws FinanMadridException{
		try {
			String periodoContableAnio = "";
			String periodoContableMes = "";
			Date fechaContable;
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) cat.findUniqueFromCatalog(CatPeriodosContables.class, idPeriodoContable);
			periodoContableMes = catPeriodosContables.getPeriodo().substring(4,6);
			periodoContableAnio = catPeriodosContables.getPeriodo().substring(0,4);
			
			Calendar fechaPeriodoContable = Calendar.getInstance();
			fechaPeriodoContable.set(Integer.parseInt(periodoContableAnio), Integer.parseInt(periodoContableMes)-1,1);
			fechaPeriodoContable.set(fechaPeriodoContable.get(Calendar.YEAR) , fechaPeriodoContable.get(Calendar.MONTH) , fechaPeriodoContable.getActualMaximum(Calendar.DAY_OF_MONTH),23,59);
			fechaContable = fechaPeriodoContable.getTime();
			return fechaContable;
			
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException("Error al generar obtenerFechaFinMes");
		}
		return null;
	}
	public Date obtenerFechaInicioMes(Long idPeriodoContable){//throws FinanMadridException{
		try {
			String periodoContableAnio = "";
			String periodoContableMes = "";
			Date fechaContable;
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) cat.findUniqueFromCatalog(CatPeriodosContables.class, idPeriodoContable);
			periodoContableMes = catPeriodosContables.getPeriodo().substring(4,6);
			periodoContableAnio = catPeriodosContables.getPeriodo().substring(0,4);
			
			Calendar fechaPeriodoContable = Calendar.getInstance();
			fechaPeriodoContable.set(Integer.parseInt(periodoContableAnio), Integer.parseInt(periodoContableMes)-1,1);
			fechaPeriodoContable.set(fechaPeriodoContable.get(Calendar.YEAR) , fechaPeriodoContable.get(Calendar.MONTH) , fechaPeriodoContable.getActualMinimum(Calendar.DAY_OF_MONTH),0,0);
			fechaContable = fechaPeriodoContable.getTime();
			return fechaContable;//Parser.shDate(fechaContable);
			
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException("Error al generar obtenerFechaFinMes");
		}
		return null;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	private List<ReporteServicioAsistencia> consultarServicioAsistencia(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteServicioAsistencia> lista = (List<ReporteServicioAsistencia>) filterService.findBySqlFilter(new ReporteServicioAsistenciaSqlFilter(fechaInicio));
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte "+hoja.name());
		}
	}	
	
	private List<ReporteServicioAsistenciaEstetica> consultarServicioEstetica(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteServicioAsistenciaEstetica> lista = (List<ReporteServicioAsistenciaEstetica>) filterService.findBySqlFilter(new ReporteServicioGarantiaSqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte "+hoja.name());
		}
	}
	
	private List<ReporteKey> consultarKey(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteKey> lista = (List<ReporteKey>) filterService.findBySqlFilter(new ReporteKeySqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte "+hoja.name());
		}
	}
	private List<ReporteCeroDed> consultarCeroDed(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteCeroDed> lista = (List<ReporteCeroDed>) filterService.findBySqlFilter(new ReporteCeroDedSqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte "+hoja.name());
		}
	}
	private List<ReporteLlantaRin> consultarLlantaRin(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteLlantaRin> lista = (List<ReporteLlantaRin>) filterService.findBySqlFilter(new ReporteLlantaRinSqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte "+hoja.name());
		}
	}
	private List<ReporteAsistenciasFuneraria> consultarAsistenciaFuneraria(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteAsistenciasFuneraria> lista = (List<ReporteAsistenciasFuneraria>) filterService.findBySqlFilter(new ReporteAsistenciasFunerariaSqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte "+hoja.name());
		}
	}
	private List<ReporteCarCoverPP> consultarCarCover(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
//		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteCarCoverPP> lista = (List<ReporteCarCoverPP>) filterService.findBySqlFilter(new ReporteCarCoverPPSqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte "+hoja.name());
		}
	}









	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteMultivaService#constularMultivaPagos(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja[], java.lang.Long, java.util.Date, java.util.Date)
	 */
	@Override
	public Map<String,List<?>> consultarReportesDiario(final Date fechaInicio) throws FinanMadridException {
		try {
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
			
			ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.PAGO_PROVEEDORES);
			
			for (ArchivosExcelHoja hoja: reportesArray) {
				
				if (hoja.getTitulo().equals(SiafaConstantes.PP_1)){
					List<ReporteServicioAsistencia> contenidoList = consultarServicioAsistencia(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.PP_2)){
					List<ReporteServicioAsistenciaEstetica> contenidoList = consultarServicioEstetica(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.PP_3)){
					List<ReporteKey> contenidoList = consultarKey(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.PP_4)){
					List<ReporteCeroDed> contenidoList = consultarCeroDed(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}
				else if (hoja.getTitulo().equals(SiafaConstantes.PP_5)){
					List<ReporteLlantaRin> contenidoList = consultarLlantaRin(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}
				else if (hoja.getTitulo().equals(SiafaConstantes.PP_6)){
					List<ReporteAsistenciasFuneraria> contenidoList = consultarAsistenciaFuneraria(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}
				else if (hoja.getTitulo().equals(SiafaConstantes.PP_7)){
					List<ReporteCarCoverPP> contenidoList = consultarCarCover(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}

				
				
				
				

				
			}
			
			return contenidoMap;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar Seguimiento Comercial Diario");
		}
	}
}
