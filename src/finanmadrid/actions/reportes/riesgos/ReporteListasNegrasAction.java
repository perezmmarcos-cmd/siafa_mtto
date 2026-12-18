package finanmadrid.actions.reportes.riesgos;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.riesgos.ReporteListasNegrasForm;
import finanmadrid.persistencia.filters.credito.ReporteListasNegrasSqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaListasNegras;
import finanmadrid.persistencia.servicios.FilterService;


public class ReporteListasNegrasAction extends MenuSiafaAction{

	private FilterService filterService;
	
	@SuppressWarnings("unchecked")
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		
	  ReporteListasNegrasForm forma = (ReporteListasNegrasForm) form;
		
	  ReporteListasNegrasSqlFilter  filter =new ReporteListasNegrasSqlFilter(forma.getFechaInicio(), forma.getFechaFinal());
	  List <SqlConsultaListasNegras> lista = (List <SqlConsultaListasNegras>) filterService.findBySqlFilter(filter);

	  
		RegistroTiempos tiempo = new RegistroTiempos("REPORTE_LISTAS_NEGRAS","CONSULTAR");
		tiempo.start();
		response.setHeader("Content-Disposition", "attachment; filename=" + "listas_negras_credito.csv");
		response.setContentType("text/plain");//application/CSV
		PrintWriter out;
		try {
			out = response.getWriter();
			out.println("SOLICITUD,NOMBRE,PATERNO,MATERNO,RFC,ROL,TIPO_CARGA,INSTITUCION_BANCARIA,IDENTIFICACION,COMPROBANTE_INGRESOS,ESTUDIO_VISITA,COMENTARIOS_RELEVANTES,PRESUNTAMENTE,ESTATUS,FECHA");				
			for (SqlConsultaListasNegras dato : lista) {
					out.println(mkRegisterListasNegras(dato));
			}
			out.close();
			
		} catch (IOException e) {
			e.printStackTrace();
		}

		tiempo.detener();
		tiempo.imprimir();
	
	  forma.setForward(null);
		

	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}

	/**
	 * 
	 * @param dato
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterListasNegras(SqlConsultaListasNegras dato) throws FinanMadridException {
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(dato.getIdProsOper()!=null){
				contableTxt.append(dato.getIdProsOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(dato.getNombre()!=null){
				contableTxt.append(dato.getNombre());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(dato.getPaterno()!=null){
				contableTxt.append(dato.getPaterno());
			}else{
				contableTxt.append("X");
			}
			contableTxt.append(",");
			
			if(dato.getMaterno()!=null){
				contableTxt.append(dato.getMaterno());
			}else{
				contableTxt.append("X");
			}
			contableTxt.append(",");
			
			if(dato.getRfc()!=null){
				contableTxt.append(dato.getRfc());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(dato.getRol()!=null){
				contableTxt.append(dato.getRol());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(dato.getTipoCarga()!=null){
				contableTxt.append(dato.getTipoCarga().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(dato.getInstitucionBancaria()!=null){
				contableTxt.append(dato.getInstitucionBancaria().replace (",", ""));
			}else{
				contableTxt.append("NA");
			}
			contableTxt.append(",");
			
			if(dato.getIdentificacion()!=null){
				contableTxt.append(dato.getIdentificacion().replace (",", ""));
			}else{
				contableTxt.append("NA");
			}
			contableTxt.append(",");
			
			if(dato.getComprobanteIngresos()!=null){
				contableTxt.append(dato.getComprobanteIngresos().replace (",", ""));
			}else{
				contableTxt.append("NA");
			}
			contableTxt.append(",");
			
			if(dato.getEstudioVisita()!=null){
				contableTxt.append(dato.getEstudioVisita().replace (",", ""));
			}else{
				contableTxt.append("NA");
			}
			contableTxt.append(",");
			
			if(dato.getComentariosRelevantes()!=null){
				String cadena = dato.getComentariosRelevantes().replace (",", "");
				contableTxt.append(cadena);
			}else{
				contableTxt.append("NA");
			}
			contableTxt.append(",");

			if(dato.getPresuntamente()!=null){
				contableTxt.append(dato.getPresuntamente().replace (",", ""));
			}else{
				contableTxt.append("NA");
			}
			contableTxt.append(",");
			
			if(dato.getEstatus()!=null){
				contableTxt.append(dato.getEstatus());
			}else{
				contableTxt.append("NA");
			}
			contableTxt.append(",");
			
			if(dato.getFecha()!=null){
				
				String fecha = Parser.shDate(dato.getFecha());
				String cadenaA = fecha.substring(0, 2);
				String cadenaB = fecha.substring(3, 5);
				String cadenaC = fecha.substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
				
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterListasNegras");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	

}
