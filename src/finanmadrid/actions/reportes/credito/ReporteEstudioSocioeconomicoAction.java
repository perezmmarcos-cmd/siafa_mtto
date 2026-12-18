package finanmadrid.actions.reportes.credito;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReporteEstudioSocioeconomicoForm;
import finanmadrid.persistencia.filters.credito.ConsultarEstudioSocioeconomicoSqlFilter;
import finanmadrid.persistencia.pojo.SqlEstudioSocioeconomico;

@SuppressWarnings("unchecked")
public class ReporteEstudioSocioeconomicoAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReporteEstudioSocioeconomicoAction.class);

	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		ReporteEstudioSocioeconomicoForm forma = (ReporteEstudioSocioeconomicoForm) form;
		getReporte(forma, request, response);
		forma.setForward(null);
	}

	private void getReporte(ReporteEstudioSocioeconomicoForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		log.debug(form.getUser().getUsuario() + ": Generando ReporteEstudioSocioeconomicoAction");
		try {

			RegistroTiempos tiempo = new RegistroTiempos("RPT_ESTUDIO_SOCIOECONOMICO","CONSULTAR");
			tiempo.start();

			ConsultarEstudioSocioeconomicoSqlFilter  filter =new ConsultarEstudioSocioeconomicoSqlFilter(form.getFechaInicio(),form.getFechaFin());
			List <SqlEstudioSocioeconomico> lista = (List <SqlEstudioSocioeconomico>) filterService.findBySqlFilter(filter);
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "rpt_estudio_socioeconomico.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("FECHA,SOLICITUD,CONTRATO,CLIENTE,ESTUDIO,casa_opcion,casa_finanmadrid,casa_prospecto,empleo_opcion,empleo_finanmadrid,empleo_prospecto,observaciones_analisis,OFICINA,ASESOR,ANALISTA");				
			for (SqlEstudioSocioeconomico conta : lista) {
					out.println(mkRegisterSocioeconomico(conta));
			}
			out.close();
			
			tiempo.imprimir();
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar  ReporteEstudioSocioeconomicoAction");
		}
	}


	/**
	 * generacion de reporte en csv para control de estudios socioeconomicos
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	private String mkRegisterSocioeconomico(SqlEstudioSocioeconomico conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Estudio socioeconomico...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getFecha()!=null){
				contableTxt.append(conta.getFecha());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdProsOper()!=null){
				contableTxt.append(conta.getIdProsOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNombre()!=null){
				contableTxt.append(conta.getNombre().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEstudio()!=null){
				contableTxt.append(conta.getEstudio());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCasaOpcion()!=null){
				
				String dato = "";
				if(SiafaConstantes.CERO_LONG.equals(conta.getCasaOpcion())){
					dato = "";
				}else if(SiafaConstantes.UNO_LONG.equals(conta.getCasaOpcion())){
					dato = "SI";
				}else if(SiafaConstantes.DOS_LONG.equals(conta.getCasaOpcion())){
					dato = "NO";
				}else{
					dato = "";
				}
				contableTxt.append(dato);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCasaFinanmadrid()!=null){
				String dato = "";
				if(SiafaConstantes.CERO_LONG.equals(conta.getCasaFinanmadrid())){
					dato = "";
				}else if(SiafaConstantes.UNO_LONG.equals(conta.getCasaFinanmadrid())){
					dato = "SI";
				}else if(SiafaConstantes.DOS_LONG.equals(conta.getCasaFinanmadrid())){
					dato = "NO";
				}else{
					dato = "";
				}
				contableTxt.append(dato);

			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCasaProspecto()!=null){
				String dato = "";
				if(SiafaConstantes.CERO_LONG.equals(conta.getCasaProspecto())){
					dato = "";
				}else if(SiafaConstantes.UNO_LONG.equals(conta.getCasaProspecto())){
					dato = "SI";
				}else if(SiafaConstantes.DOS_LONG.equals(conta.getCasaProspecto())){
					dato = "NO";
				}else{
					dato = "";
				}
				contableTxt.append(dato);

			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEmpleoOpcion()!=null){
				String dato = "";
				if(SiafaConstantes.CERO_LONG.equals(conta.getEmpleoOpcion())){
					dato = "";
				}else if(SiafaConstantes.UNO_LONG.equals(conta.getEmpleoOpcion())){
					dato = "SI";
				}else if(SiafaConstantes.DOS_LONG.equals(conta.getEmpleoOpcion())){
					dato = "NO";
				}else{
					dato = "";
				}
				contableTxt.append(dato);

			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEmpleoFinanmadrid()!=null){
				String dato = "";
				if(SiafaConstantes.CERO_LONG.equals(conta.getEmpleoFinanmadrid())){
					dato = "";
				}else if(SiafaConstantes.UNO_LONG.equals(conta.getEmpleoFinanmadrid())){
					dato = "SI";
				}else if(SiafaConstantes.DOS_LONG.equals(conta.getEmpleoFinanmadrid())){
					dato = "NO";
				}else{
					dato = "";
				}
				contableTxt.append(dato);

			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEmpleoProspecto()!=null){
				String dato = "";
				if(SiafaConstantes.CERO_LONG.equals(conta.getEmpleoProspecto())){
					dato = "";
				}else if(SiafaConstantes.UNO_LONG.equals(conta.getEmpleoProspecto())){
					dato = "SI";
				}else if(SiafaConstantes.DOS_LONG.equals(conta.getEmpleoProspecto())){
					dato = "NO";
				}else{
					dato = "";
				}
				contableTxt.append(dato);

			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getObservacionesAnalisis()!=null){
				contableTxt.append(conta.getObservacionesAnalisis());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getOficina()!=null){
				contableTxt.append(conta.getOficina());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getAsesor()!=null){
				contableTxt.append(conta.getAsesor());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getUsuario()!=null){
				contableTxt.append(conta.getUsuario());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de Estudio socioeconomico");
		}
	}

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}
	

}
