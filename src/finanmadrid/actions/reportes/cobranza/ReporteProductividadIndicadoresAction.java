package finanmadrid.actions.reportes.cobranza;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FechaUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.cobranza.GestoresIndicadoresBean;
import finanmadrid.beans.cobranza.GestoresIndicadoresPromedioBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.reportes.cobranza.RptProductividadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.cobranza.RptProductividadIndicadoresForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.catalogos.SqlGestores;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadores;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadoresPromesas;

/** 
 * @author MCHAVEZ
 * @version 1.0 
 * Clase que implementa la funcionalidad para generar el Reporte de Productividad e Indicadores del área de Cobranza
 */

public class ReporteProductividadIndicadoresAction extends MenuSiafaAction {

	private RptProductividadService rptProductividadManejador;

	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		
		RptProductividadIndicadoresForm forma = (RptProductividadIndicadoresForm) form;
		
		if(forma.getSubOp().equals("generarActual")){
			
		}else{
			Date currentDate = new Date();
			SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_hhmmss");
			SimpleDateFormat formatMes = new SimpleDateFormat("MM/yyyy");
			String fechaFormateada = format.format(currentDate);
			String nombreArchivo = "Indicadores_"+fechaFormateada;
			String fechaInicio = "";
			String fechaFin = "";
			String fechaInicioMes = "01/"+formatMes.format(currentDate) + " 7:00:00";
			String fechaFinMes = obtenerFechaFinal(currentDate) +" 22:00:00";
			String fechaInicioMesPeriodo = "";
			String mesInicioPeriodo = "";
			String anioInicioPeriodo = "";
			int diasHabiles = 0; 
			
			List<SqlReporteIndicadores> lstIndicadores = new ArrayList<SqlReporteIndicadores>();
			List<SqlReporteIndicadores> lstIndicadoresTotal = new ArrayList<SqlReporteIndicadores>();
			List<SqlReporteIndicadores> lstIndicadoresAverage = new ArrayList<SqlReporteIndicadores>();
			List<SqlReporteIndicadores> lstIndicadoresContacto = new ArrayList<SqlReporteIndicadores>();
			List<SqlReporteIndicadores> lstIndicadoresContactoTotal = new ArrayList<SqlReporteIndicadores>();
			List<SqlReporteIndicadores> lstIndicadoresContactoAverage = new ArrayList<SqlReporteIndicadores>();
			List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesas = new ArrayList<SqlReporteIndicadoresPromesas>();
			List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesasTotal = new ArrayList<SqlReporteIndicadoresPromesas>();
			List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesasAvegare = new ArrayList<SqlReporteIndicadoresPromesas>();
			List<GestoresIndicadoresBean> lstGestoresIndicadores = new ArrayList<GestoresIndicadoresBean>();
			List<GestoresIndicadoresBean> lstGestoresIndicadoresTotal = new ArrayList<GestoresIndicadoresBean>();
			List<GestoresIndicadoresPromedioBean> lstGestoresIndicadoresAverage = new ArrayList<GestoresIndicadoresPromedioBean>();
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();

			diasHabiles = getDiasHabiles(fechaInicioMes, fechaFinMes);
			List<SqlGestores> lstGestores = (List<SqlGestores>) rptProductividadManejador.listaGestores();		

			if(forma.getMes() != null){
				fechaInicioMesPeriodo = forma.getMes().toString();
				anioInicioPeriodo = fechaInicioMesPeriodo.substring(0, 4);
				mesInicioPeriodo = fechaInicioMesPeriodo.substring(4, 6);
				fechaInicioMes = "01/"+mesInicioPeriodo+"/"+anioInicioPeriodo+" 7:00:00";
				SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
				Date fechaFinal = null;
				try {
					fechaFinal = formato.parse(fechaInicioMes);
				} catch (ParseException e) {
					e.printStackTrace();
				}
				fechaFinMes = obtenerFechaFinal(fechaFinal) +" 22:00:00";
			}
			
			try {
				if(!forma.getTxtFechaFin().equals("") && !forma.getTxtFechaInicio().equals("")){
					fechaInicio = forma.getTxtFechaInicio() + " " + forma.getCboHoraIni() + ":" + forma.getCboMinIni() + ":00";
					fechaFin = forma.getTxtFechaFin() + " " + forma.getCboHoraFin() + ":" + forma.getCboMinFin() + ":00";
					lstIndicadores = rptProductividadManejador.listaIndicadores(fechaInicio, fechaFin);
					lstIndicadoresContacto = rptProductividadManejador.listaIndicadoresContacto(fechaInicio, fechaFin);
					lstIndicadoresPromesas = rptProductividadManejador.listaIndicadoresPromesas(fechaInicio, fechaFin, false);  
					forma.setLstIndicadores(lstIndicadores);				
				}else{
					//No se ingresaron datos
				}
				
				lstIndicadoresTotal = rptProductividadManejador.listaIndicadores(fechaInicioMes, fechaFinMes);
				lstIndicadoresContactoTotal = rptProductividadManejador.listaIndicadoresContacto(fechaInicioMes, fechaFinMes);
				lstIndicadoresPromesasTotal = rptProductividadManejador.listaIndicadoresPromesas(fechaInicioMes, fechaFinMes, false);
				
				lstGestoresIndicadores = rptProductividadManejador.listaIndicadoresBean(lstGestores, lstIndicadores, lstIndicadoresContacto, lstIndicadoresPromesas);
				lstGestoresIndicadoresTotal = rptProductividadManejador.listaIndicadoresBean(lstGestores, lstIndicadoresTotal, lstIndicadoresContactoTotal,lstIndicadoresPromesasTotal);
				lstGestoresIndicadoresAverage = rptProductividadManejador.listaIndicadoresBeanPromedio(lstGestores, lstIndicadores, lstIndicadoresContacto, lstIndicadoresPromesas, diasHabiles);
				
				/*for (SqlGestores sqlGestores : lstGestores) {
					GestoresIndicadoresBean gestorIndicador = new GestoresIndicadoresBean();
					Long totalLlamadas = 0L;
					gestorIndicador.setNombre(sqlGestores.getNombre());
					for (SqlReporteIndicadores sqlIndicadores : lstIndicadores) {
						if(sqlGestores.getNombre().equals(sqlIndicadores.getNombre()+" "+sqlIndicadores.getPaterno()+" "+sqlIndicadores.getMaterno())){
							if(sqlIndicadores.getDescripcion().equals("ACLARACION")){
								gestorIndicador.setAclaracion(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("CUELGAN")){
								gestorIndicador.setCuelgan(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("ILOCALIZABLE")){
								gestorIndicador.setIlocalizable(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("MENSAJE EN BUZON")){
								gestorIndicador.setMensajeBuzon(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("MENSAJE FAMILIAR")){
								gestorIndicador.setMensajeFamiliar(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("MENSAJE TERCERO")){
								gestorIndicador.setMensajeTercero(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("NEGATIVA DE PAGO")){
								gestorIndicador.setNegativaDePago(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("NO CONTESTA")){
								gestorIndicador.setNoContesta(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("PROMESA DE PAGO")){
								gestorIndicador.setPromesaDePago(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("SEGUIMIENTO MENSAJE")){
								gestorIndicador.setSeguimientoMensaje(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("SEGUIMIENTO A PROMESA")){
								gestorIndicador.setSeguimientoPromesa(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}else if(sqlIndicadores.getDescripcion().equals("YA PAGO")){
								gestorIndicador.setYaPago(sqlIndicadores.getSubTotal());
								totalLlamadas += sqlIndicadores.getSubTotal();
							}
							gestorIndicador.setUsuario(sqlIndicadores.getUsuario());
						}
					}
					gestorIndicador.setTotalLlamadas(totalLlamadas);
					lstGestoresIndicadores.add(gestorIndicador);
				}*/
				
				//Pasar información al MAP
				ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.INDICADORES);
				
				for (ArchivosExcelHoja hoja: reportesArray) {
					
					if(hoja.getTitulo().equals(SiafaConstantes.INDICADOR_TOTAL)){
						if (lstGestoresIndicadoresTotal != null){
							contenidoMap.put(hoja.getTitulo(), lstGestoresIndicadoresTotal);
						}
					}else if (hoja.getTitulo().equals(SiafaConstantes.INDICADOR_AVERAGE)){
						if (lstGestoresIndicadoresAverage != null){
							contenidoMap.put(hoja.getTitulo(), lstGestoresIndicadoresAverage);
						}
					}else if(hoja.getTitulo().equals(SiafaConstantes.INDICADOR_CONSULTA)){
						if (lstGestoresIndicadores != null){
							contenidoMap.put(hoja.getTitulo(), lstGestoresIndicadores);
						}
					}
				}
				
				generadorExcel.generarArchivo(Archivos.INDICADORES, nombreArchivo, response, contenidoMap);
				//generadorExcel.generarArchivo(Archivos.INDICADORES, response, lstGestoresIndicadores, fechaInicio, fechaFin);
				ejecutarOperacion(forma, response);
			} catch (Exception e) {
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}			
		}
		

	}

//	private List<GestoresIndicadoresBean> actualizarPromesas(List<GestoresIndicadoresBean> lstGestoresIndicadores, List<SqlReporteIndicadoresPromesas> lstIndicadoresPromesas) {
//		List<GestoresIndicadoresBean> lstGestoresIndicadoresProm = new ArrayList<GestoresIndicadoresBean>();	
//		for (GestoresIndicadoresBean gestoresIndicadoresBean : lstGestoresIndicadores) {
//			if(gestoresIndicadoresBean.getUsuario() != null){
//				for (SqlReporteIndicadoresPromesas sqlReporteIndicadoresPromesas : lstIndicadoresPromesas) {
//					if(gestoresIndicadoresBean.getUsuario().equals(sqlReporteIndicadoresPromesas.getCobrador())){
//						
//					}
//				}
//			}
//		}
//		return lstGestoresIndicadoresProm;
//	}

	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		
	}
	
	
	private void ejecutarOperacion(BaseForm baseForm, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {

		Logger.log(Logger.INFO, getClass().getName() + "ejecutarOperacion");
		baseForm.setForward(null);

	}	
	
	@SuppressWarnings("unchecked")
	public void cargaCombos(Object obj){
		RptProductividadIndicadoresForm forma = (RptProductividadIndicadoresForm)obj;
		forma.setLstHoraIni(llenaHoraMinutos(24));
		forma.setLstHoraFin(llenaHoraMinutos(24));
		forma.setLstMinIni(llenaHoraMinutos(60));
		forma.setLstMinFin(llenaHoraMinutos(60));
		
		List<CatPeriodosContables> periodosContables;
		try {
			periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
			forma.setPeriodosContables(periodosContables);
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		
		
	}

	private List<NombreValor> llenaHoraMinutos(int i) {
		List<NombreValor> datos = new ArrayList<NombreValor>();
		for (int j = 0; j < i; j++) {
			String.valueOf(j);
			datos.add(new NombreValor(Parser.lpad(String.valueOf(j), '0', 2),
					Parser.lpad(String.valueOf(j), '0', 2)));
		}
		return datos;
	}
	
	public String obtenerFechaFinal (Date currentDate){
		int diaMes = 0;
		SimpleDateFormat formatMes = new SimpleDateFormat("MM");
		SimpleDateFormat formatAnio = new SimpleDateFormat("yyyy");
		String mes = formatMes.format(currentDate);
		String anio = formatAnio.format(currentDate);
		int mesInt = Integer.parseInt(mes);
		int anioInt = Integer.parseInt(anio);
		diaMes = FechaUtil.obtenerDiaDeMes(mesInt, anioInt);
		return diaMes+"/"+mes+"/"+anio;
	}
	
	public int getDiasHabiles(String fechaInicial, String fechaFinal) {
		
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		Date fechaIni = null;
		Date fechaFin = null;
		Calendar calIni = null;
		Calendar calFin = null;
		int diffDays= 0;
		
		try {
			fechaIni = formato.parse(fechaInicial);
			fechaFin = formato.parse(fechaFinal);
			calIni = Calendar.getInstance();
			calIni.setTime(fechaIni);
			calFin = Calendar.getInstance();
			calFin.setTime(fechaFin);
		}catch(ParseException e){
			
		}
 
        //mientras la fecha inicial sea menor o igual que la fecha final se cuentan los dias
        while (calIni.before(calFin) || calIni.equals(calFin)) {
  
        	//si el dia de la semana de la fecha minima es diferente de sabado o domingo
            if (calIni.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY && calIni.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY) {
            	//se aumentan los dias de diferencia entre min y max
            	diffDays++;
            }
            //se suma 1 dia para hacer la validacion del siguiente dia.
            calIni.add(Calendar.DATE, 1);
  
        }
 
        return diffDays;

    }
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		cargaCombos(form);
		//cargaGestores(form);
	}
	
	public void setRptProductividadManejador(RptProductividadService rptProductividadManejador) {
		this.rptProductividadManejador = rptProductividadManejador;
	}

	
}
