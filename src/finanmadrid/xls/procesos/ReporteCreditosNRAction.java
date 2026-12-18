package finanmadrid.xls.procesos;


import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.ReportesConstantes.ReportesNR;
import finanmadrid.dominio.reportes.credito.ReporteCreditosNRService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.reportes.ReporteCreditosNRForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ClientesBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReservasBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.SeguimientoBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReestructuraBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteCNR;

/**
 * Controlador de pantalla "Reporte Creditos No Revolventes"
 * 
 * Responsable: Crédito 
 * 
 * @author jeanvega
 * 
 * Nueva versión 2024
 * @author MCHAVEZ - 25/03/2024
 *
 */
public class ReporteCreditosNRAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReporteCreditosNRAction.class);
	
	private ReporteCreditosNRService reporteCreditosNRManejador;
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteCreditosNRForm forma = (ReporteCreditosNRForm) form;
		
		if ("generaReporteXLS".equals(forma.getSubOp())) {
			generaReporteXLS(mapping, forma, request, response);
		} else if ("generaReporteTXT".equals(forma.getSubOp())) {
			generaReporteTXT(mapping, forma, request, response);
		}
	}
	
	/***
	 * Metodo para generar reporte de Creditos No Revolventes en formato xls.
	 * 
	 */
	private void generaReporteXLS(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteCreditosNRForm forma = (ReporteCreditosNRForm) form;
			
			
		String bimestre = forma.getCboAnio() + forma.getCboBimestre();
//		Integer propietario = Integer.parseInt(forma.getCboPropietario());
		Integer propietario = 1;
		
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
		
		Calendar fReporte = Calendar.getInstance();
		SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd hh.mm a");
		String fechaReporte = sf.format(fReporte.getTime());

		Integer mesCal = Integer.parseInt(forma.getCboBimestre()) - 1;
		
		String mesCadena = mesCal.toString();
		if(mesCadena.length() == 1) {
			mesCadena = "0" + mesCadena;
		}
		
		Integer anio = Integer.parseInt(forma.getCboAnio());
		//String fechaInicio = forma.getCboAnio() + "-"+ mesCal.toString() + "-01";
		String fechaInicio = "01/" + mesCadena + "/" + forma.getCboAnio();

		String fechaActual = getFechaActual(anio, mesCal, "yyyy-MM-dd");
		
		String diaFinMes = obtenerUltimoDiaMes(bimestre);
		String fechaFinPeriodo = diaFinMes +"/"+bimestre.substring(4, 6)+"/"+bimestre.substring(0, 4);
		Date fechaFin = new Date();
		
		try {
			fechaFin = formato.parse(fechaFinPeriodo);
			Calendar c = Calendar.getInstance();
			c.setTime(fechaFin);
			c.add(Calendar.DATE, 1);
			fechaFin = c.getTime();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		fechaActual = formato.format(fechaFin);
		
		switch(ReportesNR.getByClave(forma.getCboTipoRep())) {
			case CLIENTES:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.CLIENTES.name() +" XLS");

				List<ClientesBIBM> clientesList = reporteCreditosNRManejador.generaReporteClientes(bimestre, propietario, fechaInicio, fechaActual);
				esVacio(clientesList, ReportesNR.CLIENTES.name(),  getBimestre(forma.getCboBimestre()));
				
				//List<ReestructuraBIBM> restructurasList = reporteCreditosNRManejador.generaReporteReestructuras(bimestre, propietario,fechaAnt, fechaActual);
				//esVacio(restructurasList, ReportesNR.CLIENTES.name(),  getBimestre(forma.getCboBimestre()));
				
				ReporteClientesCNRXLS clientesXLS = new ReporteClientesCNRXLS(clientesList,true,22);
				clientesXLS.generarExcel(request, response, "", "","CNR "+ReportesNR.CLIENTES.name()+" " + fechaReporte);
			break;
			case BAJAS:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.BAJAS.name() +" XLS");
				
				//reporteCreditosNRManejador.validarInfoPeridosAnteriores(bimestre, propietario, 1L);
				
				List<BajasBIBM> bajasList = reporteCreditosNRManejador.generaReporteBajas(bimestre, propietario, 1L ,fechaActual);
				esVacio(bajasList, ReportesNR.BAJAS.name(),  getBimestre(forma.getCboBimestre()));
				
				ReporteBajasCNRXLS bajasXLS = new ReporteBajasCNRXLS(bajasList,true,6);
				bajasXLS.generarExcel(request, response, "", "","CNR "+ReportesNR.BAJAS.name()+" " + fechaReporte);					
			break;
			case SEGUIMIENTO:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.SEGUIMIENTO.name() +" XLS");				

				List<SeguimientoBIBM> seguimientoList = reporteCreditosNRManejador.generaReporteSeguimiento(bimestre, propietario, fechaFinPeriodo);
				esVacio(seguimientoList, ReportesNR.SEGUIMIENTO.name(),  getBimestre(forma.getCboBimestre()));
					
				ReporteSeguimientoCNRXLS xls = new ReporteSeguimientoCNRXLS(seguimientoList,true,80);
				xls.generarExcel(request, response, "", "","CNR "+ReportesNR.SEGUIMIENTO.name()+" "+ fechaReporte);
			break;
			case RESERVAS:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.RESERVAS.name() +" XLS");				

				List<ReservasBIBM> reservasList = reporteCreditosNRManejador.generaReporteReservas(bimestre, propietario);
				esVacio(reservasList, ReportesNR.RESERVAS.name(),  getBimestre(forma.getCboBimestre()));
					
				ReporteReservasCNRXLS reservasXls = new ReporteReservasCNRXLS(reservasList,true,19);
				reservasXls.generarExcel(request, response, "", "","CNR "+ReportesNR.RESERVAS.name()+" "+ fechaReporte); 
			break;
			case REESTRUCTURAS:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.REESTRUCTURAS.name() +" XLS");				

				List<ReestructuraBIBM> reestructurasList = reporteCreditosNRManejador.generaReporteReestructuras(bimestre, propietario, fechaInicio, fechaActual);
				esVacio(reestructurasList, ReportesNR.REESTRUCTURAS.name(),  getBimestre(forma.getCboBimestre()));
					
				ReporteReestructurasCNRXLS reestructurasXls = new ReporteReestructurasCNRXLS(reestructurasList,true,7);
				reestructurasXls.generarExcel(request, response, "", "","CNR "+ReportesNR.REESTRUCTURAS.name()+" "+ fechaReporte); 
			break;
			
		}
		forma.setForward(null);

	}

	/***
	 * Metodo para generar reporte de Creditos No Revolventes en formato txt.
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	private void generaReporteTXT(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		
		ReporteCreditosNRForm forma = (ReporteCreditosNRForm) form;

		String bimestre = forma.getCboAnio() + forma.getCboBimestre();
		Integer propietario = Integer.parseInt(forma.getCboPropietario());
		String bim = getBimestre(forma.getCboBimestre());

		Integer mesCal = Integer.parseInt(forma.getCboBimestre()) - 1;
		Integer anio = Integer.parseInt(forma.getCboAnio());
		
		String fechaActual = null; 
		File folder = null;
		
		switch(ReportesNR.getByClave(forma.getCboTipoRep())) {
			case SEGUIMIENTO:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.SEGUIMIENTO.name() +" TXT");
				
				fechaActual = getFechaActual(anio, mesCal, "yyyy/MM/dd");
				
				List<SeguimientoBIBM> seguimientoList = reporteCreditosNRManejador.generaReporteSeguimiento(bimestre, Integer.parseInt(forma.getCboPropietario()), fechaActual);
				esVacio(seguimientoList, ReportesNR.SEGUIMIENTO.name(),  getBimestre(forma.getCboBimestre()));
				
//				TODO: Parametrizar Ruta
				folder = new File("c:/CREDITOS NO REVOLVENTES TXT/SEGUIMIENTO/" + bim + "/");
				folder.mkdirs();
				//AddToZipSeguimiento.compress(request, response, "CNR SEGUIMIENTO ", "c:/CREDITOS NO REVOLVENTES TXT/SEGUIMIENTO/" + bim + "/", seguimientoList);
			break;
			case CLIENTES:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.CLIENTES.name() +" TXT");
				
				String fechaAnt = forma.getCboAnio() + "-" + mesCal.toString() + "-01";
				fechaActual = getFechaActual(anio, mesCal,"yyyy-MM-dd");

				List<ReestructuraBIBM> restructuraList = reporteCreditosNRManejador.generaReporteReestructuras(bimestre, propietario, fechaAnt, fechaActual);
				esVacio(restructuraList, ReportesNR.CLIENTES.name(),  getBimestre(forma.getCboBimestre()));
//				TODO: Parametrizar Ruta
				folder = new File("c:/CREDITOS NO REVOLVENTES TXT/REESTRUCTURAS/" + bim + "/");
				folder.mkdirs();
				AddToZipReestructura.compress(request, response, "CNR REESTRUCTURA ", "c:/CREDITOS NO REVOLVENTES TXT/REESTRUCTURAS/" + bim + "/", restructuraList);
			break;
			case BAJAS:
				log.info(forma.getUsr()+": Generando Reporte de CNR "+ReportesNR.BAJAS.name() +" TXT");
				
				fechaActual = getFechaActual(anio, mesCal,"yyyy-MM-dd");
				
				reporteCreditosNRManejador.validarInfoPeridosAnteriores(bimestre, propietario, 1L);
				
				List<BajasBIBM> bajasList = reporteCreditosNRManejador.generaReporteBajas(bimestre, propietario, 1L, fechaActual);
				esVacio(bajasList, ReportesNR.BAJAS.name(),  getBimestre(forma.getCboBimestre()));
//				TODO: Parametrizar Ruta
				folder = new File("c:/CREDITOS NO REVOLVENTES TXT/BAJAS/" + bim + "/");
				folder.mkdirs();
				AddToZipBaja.compress(request, response, "CNR BAJAS ", "c:/CREDITOS NO REVOLVENTES TXT/BAJAS/" + bim + "/", bajasList);
			break;
			
		}
		
		forma.setForward(null);
	}
	
	
	private void esVacio(List<?> lista, String reporte, String periodo) throws ValidationException {
		
		if (lista == null || lista.isEmpty()) {
			throw new ValidationException("error.validacion", false,"No hay información correspondiente a "+reporte+" para el periodo "+periodo);
		}
	}
	
	/**
	 * OBTENER ULTIMO DIA DE LA FECHA FIN DEL BIMESTRE
	 * 
	 * @param anio
	 * @param mesCal
	 * @param formato
	 * @return
	 */
	private String getFechaActual(Integer anio, Integer mesCal, String formato){

		// OBTENER ULTIMO DIA DE LA FECHA FIN DEL BIMESTRE
		Calendar cal = Calendar.getInstance();
		cal.set(anio, mesCal, 1);
		int maxDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
		cal.set(anio, mesCal, maxDay);
		SimpleDateFormat sdf = new SimpleDateFormat(formato);
		return sdf.format(cal.getTime());
	}


	private String getBimestre(String bimestre) {
		String bim = "";
		if (bimestre.equals("02")) {
			bim = "ENERO-FEBRERO";
		} else if (bimestre.equals("04")) {
			bim = "MARZO-ABRIL";
		} else if (bimestre.equals("06")) {
			bim = "MAYO-JUNIO";
		} else if (bimestre.equals("08")) {
			bim = "JULIO-AGOSTO";
		} else if (bimestre.equals("10")) {
			bim = "SEPTIEMBRE-OCTUBRE";
		} else if (bimestre.equals("12")) {
			bim = "NOVIEMBRE-DICIEMBRE";
		}
		return bim;
	}

	private String obtenerUltimoDiaMes (String bimestre) {

		String anio = bimestre.substring(0, 4);
		String mes = bimestre.substring(4, 6);
		mes = mes.replaceAll("0","");
		int m = Integer.parseInt(mes);
		int a = Integer.parseInt(anio);

		Calendar calendario = Calendar.getInstance();
		calendario.set(a, m-1, 1);
		int d = calendario.getActualMaximum(Calendar.DAY_OF_MONTH);
		String dia = d+"";
		return dia;

		}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteCreditosNRForm forma = (ReporteCreditosNRForm) form;

		forma.setCboTiposCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion", Order.asc("idTipoCartera")));
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setCboPropietarioCarga(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.desc("idPropietario")));			
		
		List<NombreValor> anios = new ArrayList<NombreValor>();
		anios.add(new NombreValor("2012", "2012"));
		anios.add(new NombreValor("2013", "2013"));
		anios.add(new NombreValor("2014", "2014"));
		anios.add(new NombreValor("2015", "2015"));
		anios.add(new NombreValor("2016", "2016"));
		anios.add(new NombreValor("2017", "2017"));
		anios.add(new NombreValor("2018", "2018"));
		anios.add(new NombreValor("2019", "2019"));
		anios.add(new NombreValor("2020", "2020"));
		anios.add(new NombreValor("2021", "2021"));
		anios.add(new NombreValor("2022", "2022"));
		anios.add(new NombreValor("2023", "2023"));
		anios.add(new NombreValor("2024", "2024"));
		anios.add(new NombreValor("2025", "2025"));
		forma.setAnio(anios);
		
		List<NombreValor> bimestres = new ArrayList<NombreValor>();
		bimestres.add(new NombreValor("ENERO - FEBRERO", "02"));
		bimestres.add(new NombreValor("MARZO - ABRIL", "04"));
		bimestres.add(new NombreValor("MAYO - JUNIO", "06"));
		bimestres.add(new NombreValor("JULIO - AGOSTO", "08"));
		bimestres.add(new NombreValor("SEPTIEMBRE - OCTUBRE", "10"));
		bimestres.add(new NombreValor("NOVIEMBRE - DICIEMBRE", "12"));
		forma.setBimestre(bimestres);
		
		List<ClaveDescripcion> propietarios = new ArrayList<ClaveDescripcion>();
		propietarios.add(new ClaveDescripcion(1L, "FINANMADRID"));
		propietarios.add(new ClaveDescripcion(2L, "CI BANCO"));
		forma.setPropietario(propietarios);
		
		
		List<NombreValor> tipoReportes = new ArrayList<NombreValor>();
		tipoReportes.add(new NombreValor(ReportesNR.CLIENTES.getDescrpcion(), ReportesNR.CLIENTES.getClave()));
		tipoReportes.add(new NombreValor(ReportesNR.BAJAS.getDescrpcion(), ReportesNR.BAJAS.getClave()));
		tipoReportes.add(new NombreValor(ReportesNR.SEGUIMIENTO.getDescrpcion(), ReportesNR.SEGUIMIENTO.getClave()));
		tipoReportes.add(new NombreValor(ReportesNR.RESERVAS.getDescrpcion(), ReportesNR.RESERVAS.getClave()));
		tipoReportes.add(new NombreValor(ReportesNR.REESTRUCTURAS.getDescrpcion(), ReportesNR.REESTRUCTURAS.getClave()));

		forma.setTipoReporte(tipoReportes);
		
	}

	public void setReporteCreditosNRManejador( ReporteCreditosNRService reporteCreditosNRManejador) {
		this.reporteCreditosNRManejador = reporteCreditosNRManejador;
	}

}
