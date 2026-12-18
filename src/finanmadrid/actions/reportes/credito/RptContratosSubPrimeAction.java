package finanmadrid.actions.reportes.credito;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.RptProductividadCreditoForm;
import finanmadrid.persistencia.filters.autorizaciones.RptContratosSubPrimeSqlFilter;
import finanmadrid.persistencia.pojo.SqlContratosSubPrime;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class RptContratosSubPrimeAction extends MenuSiafaAction {

	private FilterService filterService;
	
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptProductividadCreditoForm forma = (RptProductividadCreditoForm) form;
		
		if("contratosPrime".equals(forma.getSubOp())){
			List<SqlContratosSubPrime> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- contratosPrime...");
			RptContratosSubPrimeSqlFilter filterRiesgo= new RptContratosSubPrimeSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlContratosSubPrime>) filterService.findBySqlFilter(filterRiesgo);
				
					response.setHeader("Content-Disposition", "attachment; filename=" + "contratos_subprime.csv");
					response.setContentType("text/plain");//application/CSV
					PrintWriter out;
					try {
						out = response.getWriter();
						out.println("Fecha Activacion,Numero de Solicitud,Contrato,Nombre Cliente,Personalidad,Unidad Version,Anio Modelo,Numero de Motor,Valor unidad,Enganche,Porcentaje Enganche,Monto Financiado,Tasa,Plazo,Proveedor,Oficina Zona");				
						for (SqlContratosSubPrime conta : reporteRiesgosOperacionList) {
								out.println(mkRegister(conta));
						}
						out.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					//generadorExcel.generarArchivo(Archivos.CONTRATOS_SUBPRIME, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}
		
		
		
	}

	
	
	public String mkRegister(SqlContratosSubPrime conta) throws FinanMadridException {
		log.debug("Generar Reporte de Contratos Subprime...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			
			
			if(conta.getFechaActivacion()!=null){
				String cadenaA = conta.getFechaActivacion().substring(8, 10);
				String cadenaB = conta.getFechaActivacion().substring(5, 7);
				String cadenaC = conta.getFechaActivacion().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getSolicitud()!=null){
				contableTxt.append(conta.getSolicitud());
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
			
			if(conta.getCliente()!=null){
				contableTxt.append(conta.getCliente().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTipoPersonalidad()!=null){
				contableTxt.append(conta.getTipoPersonalidad().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getUnidad()!=null){
				contableTxt.append(conta.getUnidad().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getModelo()!=null){
				contableTxt.append(conta.getModelo().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getMotor()!=null){
				contableTxt.append(conta.getMotor().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getValorVehiculo()!=null){
				contableTxt.append(conta.getValorVehiculo().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEnganche()!=null){
				contableTxt.append(conta.getEnganche());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPorcentajeEnganche()!=null){
				contableTxt.append(conta.getPorcentajeEnganche());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImporteFinanciado()!=null){
				contableTxt.append(conta.getImporteFinanciado().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTasa()!=null){
				contableTxt.append(conta.getTasa());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPlazo()!=null){
				contableTxt.append(conta.getPlazo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getProveedor()!=null){
				contableTxt.append(conta.getProveedor().replace (",", ""));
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
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Contratos Subprime");
		}
	}
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	

}
