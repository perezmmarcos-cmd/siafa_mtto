package finanmadrid.actions.reportes.finanzas;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.LectorExcel;
import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.procesos.renovacionesSeguros.ReversoRenovacionSeguroBean;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.finanzas.RptInteresesDiferidosForm;
import finanmadrid.persistencia.filters.cobranza.ReestructurasReporteSqlFilter;
import finanmadrid.persistencia.pojo.SqlReestructuras;
public class RptInteresesDiferidosAction extends MenuSiafaAction {
	@SuppressWarnings("unused")
	private Log log = LogFactory.getInstance(RptInteresesDiferidosAction.class);
	@SuppressWarnings("unused")
	private LectorExcel<ReversoRenovacionSeguroBean> lectorExcel;
	@SuppressWarnings("unused")
	private ArchivosService archivosManejador;

	@SuppressWarnings("unchecked")
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptInteresesDiferidosForm forma = (RptInteresesDiferidosForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("CONSULTA RPT_REESTRUCTURAS","REPORTE REESTRUCTURAS");
		tiempo.imprimirConTiempos();

		List<SqlReestructuras> reporteList = null;
		ReestructurasReporteSqlFilter filter = new ReestructurasReporteSqlFilter(null);
		reporteList = (List<SqlReestructuras>) filterService.findBySqlFilter(filter);
		//generadorExcel.generarArchivo(Archivos.REESTRUCTURAS, response, reporteList);
			
		if ( reporteList == null || reporteList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}

		
		if(!reporteList.isEmpty()){

			response.setHeader("Content-Disposition", "attachment; filename=" + "rpt_reestructuras.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out;
			try {
				out = response.getWriter();
				out.println("identificador,contrato_viejo,plazo_viejo,financiado_viejo,fecha_firma_viejo,fecha_activacion_viejo,fecha_vigencia_viejo,reestructura_viejo,mensualidad_vieja,contrato_nuevo,plazo_nuevo,financiado_nuevo,deuda_covid_interes,deuda_covid_iva,fecha_firma_nuevo,fecha_activacion_nuevo,fecha_vigencia_nuevo,reestructura_nuevo,mensualidad_nueva,solicitud_nueva,nombre_cliente,propietario,nivelada");				
				for (SqlReestructuras element : reporteList) {
						out.println(mkRegisterReestructuras(element));
				}
				out.close();				
				
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	tiempo.imprimirConTiempos();

		forma.setForward(null);
	}
	
	
	/**
	 * reporte de reestructuras
	 * @param element
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterReestructuras(SqlReestructuras element) throws FinanMadridException {
		System.out.println("Generar mkRegisterReestructuras...");
		try {
					
			StringBuilder colocar = new StringBuilder();
			
			if(element.getIdentificador()!=null){
				colocar.append(element.getIdentificador());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getContratoViejo()!=null){
				colocar.append(element.getContratoViejo().replace (",", ""));
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getPlazoViejo()!=null){
				colocar.append(element.getPlazoViejo());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFinanciadoViejo()!=null){
				colocar.append(element.getFinanciadoViejo());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFechaFirmaViejo()!=null){
				String cadenaA = element.getFechaFirmaViejo().toString().substring(8, 10);
				String cadenaB = element.getFechaFirmaViejo().toString().substring(5, 7);
				String cadenaC = element.getFechaFirmaViejo().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				colocar.append(cadenaFecha);
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFechaActivacionViejo()!=null){
				String cadenaA = element.getFechaActivacionViejo().toString().substring(8, 10);
				String cadenaB = element.getFechaActivacionViejo().toString().substring(5, 7);
				String cadenaC = element.getFechaActivacionViejo().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				colocar.append(cadenaFecha);
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFechaVigenciaViejo()!=null){
				String cadenaA = element.getFechaVigenciaViejo().toString().substring(8, 10);
				String cadenaB = element.getFechaVigenciaViejo().toString().substring(5, 7);
				String cadenaC = element.getFechaVigenciaViejo().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				colocar.append(cadenaFecha);
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getReestructuraViejo()!=null){
				colocar.append(element.getReestructuraViejo());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getMensualidadVieja()!=null){
				colocar.append(element.getMensualidadVieja());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getContratoNuevo()!=null){
				colocar.append(element.getContratoNuevo());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getPlazoNuevo()!=null){
				colocar.append(element.getPlazoNuevo());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFinanciadoNuevo()!=null){
				colocar.append(element.getFinanciadoNuevo());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getDeudaCovidInteres()!=null){
				colocar.append(element.getDeudaCovidInteres());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getDeudaCovidIva()!=null){
				colocar.append(element.getDeudaCovidIva());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFechaFirmaNuevo()!=null){
				String cadenaA = element.getFechaFirmaNuevo().toString().substring(8, 10);
				String cadenaB = element.getFechaFirmaNuevo().toString().substring(5, 7);
				String cadenaC = element.getFechaFirmaNuevo().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				colocar.append(cadenaFecha);
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFechaActivacionNuevo()!=null){
				String cadenaA = element.getFechaActivacionNuevo().toString().substring(8, 10);
				String cadenaB = element.getFechaActivacionNuevo().toString().substring(5, 7);
				String cadenaC = element.getFechaActivacionNuevo().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				colocar.append(cadenaFecha);
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getFechaVigenciaNuevo()!=null){
				String cadenaA = element.getFechaVigenciaNuevo().toString().substring(8, 10);
				String cadenaB = element.getFechaVigenciaNuevo().toString().substring(5, 7);
				String cadenaC = element.getFechaVigenciaNuevo().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				colocar.append(cadenaFecha);
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getReestructuraNuevo()!=null){
				colocar.append(element.getReestructuraNuevo());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			
			if(element.getMensualidadNueva()!=null){
				colocar.append(element.getMensualidadNueva());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getSolicitudNueva()!=null){
				colocar.append(element.getSolicitudNueva());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			
			if(element.getNombreCliente()!=null){
				colocar.append(element.getNombreCliente());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			
			if(element.getPropietario()!=null){
				colocar.append(element.getPropietario());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			
			if(element.getNivelada()!=null){
				colocar.append(element.getNivelada());
			}else{
				colocar.append("");
			}
			colocar.append(",");
			

			return colocar.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterReestructuras");
		}
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}

	public void setLectorExcel(LectorExcel<ReversoRenovacionSeguroBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}


	
}
