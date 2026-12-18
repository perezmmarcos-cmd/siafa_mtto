package finanmadrid.actions.reportes.seguros;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.seguros.RptCarteraSegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.seguros.RptCarteraSegurosForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCarteraSeguros;

/** 
 * @author MCHAVEZ
 * @version 1.0 	Clase que implementa la funcionalidad para generar el Reporte de Cartera de Seguros
 */

public class ReporteCarteraSegurosAction extends MenuSiafaAction {

	private RptCarteraSegurosService rptCarteraSegurosManejador;
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptCarteraSegurosForm forma = (RptCarteraSegurosForm) form;
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		forma.setExcel("2");
		forma.setVersion("2");
	}
	
	/**
	 * Consulta datos Información Cartera Comercial registrados 
	 * @throws ArchivoException 
	 * 
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException, ArchivoException {
		RptCarteraSegurosForm forma = (RptCarteraSegurosForm) form;
		
		List<SqlReporteCarteraSeguros> carteraSegurosList = new ArrayList<SqlReporteCarteraSeguros>();
		Long periodo = null;
		String fechaIni = "";
		String fechaFin = "";
		
		if(forma.getMes() != null){
			periodo = forma.getMes();
			String splitAnio = periodo.toString();
			splitAnio = splitAnio.substring(0,4);
			String splitMes = periodo.toString();
			splitMes = splitMes.substring(4,6);
			
			Calendar calFin = Calendar.getInstance();		
			//mpm revisar
//			calFin.set(Integer.parseInt(splitAnio), Integer.parseInt(splitMes)-1, calFin.getActualMaximum(Integer.parseInt(splitMes)));
			int dia = calFin.getActualMaximum(Calendar.DAY_OF_MONTH);
			
			fechaIni = "01/"+splitMes+"/"+splitAnio;
			fechaFin = String.valueOf(dia)+"/"+splitMes+"/"+splitAnio;
		}
		
		if(forma.getVersion()==null ||"1".equals(forma.getVersion())){
			
			RegistroTiempos tiempo = new RegistroTiempos("REPORTE CARTERA SEGUROS" , "QUERY");
			
			if(forma.getMes() != null){
				carteraSegurosList = (List<SqlReporteCarteraSeguros>) rptCarteraSegurosManejador.listaCarteraVivaMes(fechaIni, fechaFin);
			}else{
				carteraSegurosList = (List<SqlReporteCarteraSeguros>) rptCarteraSegurosManejador.listaCarteraViva();
			}
			
			if (carteraSegurosList == null || carteraSegurosList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			tiempo.imprimir();
			
			RegistroTiempos tiempoExcel = new RegistroTiempos("REPORTE CARTERA SEGUROS" , "EXCEL");
			
			if(forma.getExcel()==null ||"2".equals(forma.getExcel())){
				String encabezado="CREDITO,STATUS CREDITO,POLIZA AUTO,INIVIGPOL_MULTI,FINVIGPOL_MULTI,FINCREDITO,PLAZO,PATERNO,MATERNO,NOMBRE,COMPLETO,FECHA NACIM/CONSTI,EDAD,GENERO/SEXO,DOMICILIO,COLONIA,POBLACION,CP,ESTADO,CVE_MAPFRE,MARCA,TIPO,SUB_TIPO,TRANSM,PUERTAS,OPCIONAL,CILIND,AUTO,MODELO,MOTOR,SERIE,ASEGURADORA,TIPREG,SIN TEL,EMAIL,CASA,OFICINA,CELULAR,CASA2,NEXTEL,OTRO3,PERSONA JURIDICA (F/M),NOMBRE EMPRESA,PRIMA SEGURO AUTO,PRIMA NETA,DERECHO_POLIZA,IVA,MONTO ANUAL,SEG AUTO FIN,ORIGEN SEGURO AUTO,PRIMA SEGURO VIDA,SEG VIDA FINAN,POLIZA VIDA,INIVIG_VIDA,FINVIG_VIDA,VALOR FACTURA VEHICULO,INSOLUTO SIN SEGUROS,ID COTIZACION,BROKER,FECHA_FIN_REAL_CONTRATO";
				generadorExcel.generarArchivoCsv(encabezado,Archivos.CARTERA_SEGUROS, response, carteraSegurosList, fechaIni, fechaFin);
			}else{
				generadorExcel.generarArchivo(Archivos.CARTERA_SEGUROS, response, carteraSegurosList, fechaIni, fechaFin);	
			}
			
			tiempoExcel.imprimir();
		}else {		
		
			RegistroTiempos tiemponvo = new RegistroTiempos("NVO REPORTE CARTERA SEGUROS" , "QUERY");
			
			if(forma.getMes() != null){
				carteraSegurosList = (List<SqlReporteCarteraSeguros>) rptCarteraSegurosManejador.nvaListaCarteraVivaMes(fechaIni, fechaFin);
			}else{
				carteraSegurosList = (List<SqlReporteCarteraSeguros>) rptCarteraSegurosManejador.nvaListaCarteraViva();
			}
			
			if (carteraSegurosList == null || carteraSegurosList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			tiemponvo.imprimir();
			
			RegistroTiempos tiempoExcelnvo = new RegistroTiempos("NVO REPORTE CARTERA SEGUROS" , "EXCEL");
			
			if(forma.getExcel()==null ||"2".equals(forma.getExcel())){
				String encabezado="CREDITO,STATUS CREDITO,POLIZA AUTO,INIVIGPOL_MULTI,FINVIGPOL_MULTI,FINCREDITO,PLAZO,PATERNO,MATERNO,NOMBRE,COMPLETO,FECHA NACIM/CONSTI,EDAD,GENERO/SEXO,DOMICILIO,COLONIA,POBLACION,CP,ESTADO,CVE_MAPFRE,MARCA,TIPO,SUB_TIPO,TRANSM,PUERTAS,OPCIONAL,CILIND,AUTO,MODELO,MOTOR,SERIE,ASEGURADORA,TIPREG,SIN TEL,EMAIL,CASA,OFICINA,CELULAR,CASA2,NEXTEL,OTRO3,PERSONA JURIDICA (F/M),NOMBRE EMPRESA,PRIMA SEGURO AUTO,PRIMA NETA,DERECHO_POLIZA,IVA,MONTO ANUAL,SEG AUTO FIN,ORIGEN SEGURO AUTO,PRIMA SEGURO VIDA,SEG VIDA FINAN,POLIZA VIDA,INIVIG_VIDA,FINVIG_VIDA,VALOR FACTURA VEHICULO,INSOLUTO SIN SEGUROS,ID COTIZACION,BROKER,FECHA_FIN_REAL_CONTRATO";
				generadorExcel.generarArchivoCsv(encabezado,Archivos.CARTERA_SEGUROS, response, carteraSegurosList, fechaIni, fechaFin);
			}else{
				generadorExcel.generarArchivo(Archivos.CARTERA_SEGUROS, response, carteraSegurosList, fechaIni, fechaFin);	
			}
			
			tiempoExcelnvo.imprimir();	
		}
			
		
		
		forma.setForward(null);
		
	}
	
	public void setRptCarteraSegurosManejador(RptCarteraSegurosService rptCarteraSegurosManejador) {
		this.rptCarteraSegurosManejador = rptCarteraSegurosManejador;
	}









}
