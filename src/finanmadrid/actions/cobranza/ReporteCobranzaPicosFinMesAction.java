package finanmadrid.actions.cobranza;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.ReporteCobranzaPicosFinMesForm;
import finanmadrid.persistencia.filters.cobranza.ReporteCobranzaPicosFinMesSqlFilter;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCobranzaPicosFinMes;
import finanmadrid.persistencia.servicios.FilterService;

public class ReporteCobranzaPicosFinMesAction extends MenuSiafaAction {
	
	private FilterService filterService;
	
	@SuppressWarnings("unchecked")
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		ReporteCobranzaPicosFinMesForm forma = (ReporteCobranzaPicosFinMesForm) form;
		
		if("consultarCsv".equals(forma.getSubOp())){
			
			RegistroTiempos tiempo = new RegistroTiempos("RPT_PICOS_COBRANZA","GENERAR");
			tiempo.start();
			
			ReporteCobranzaPicosFinMesSqlFilter  filter =new ReporteCobranzaPicosFinMesSqlFilter(forma.getComboPicos(),forma.getImporteEntrada());
			List <SqlReporteCobranzaPicosFinMes> lista = (List <SqlReporteCobranzaPicosFinMes>) filterService.findBySqlFilter(filter);

			if(!lista.isEmpty()){
				response.setHeader("Content-Disposition", "attachment; filename=" + "rpt_cobranza_picos_mes.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out;
				try {
					out = response.getWriter();
					out.println("NUMERO_CONTRATO,NOMBRE_COMPLETO,BANCO,FECHA,TIPO_APLICACION,PENDIENTE_TOTAL,BUCKET,PROPIETARIO");				
					for (SqlReporteCobranzaPicosFinMes conta : lista) {
							out.println(mkRegister(conta));
					}
					out.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			tiempo.detener();
			tiempo.imprimir();
			
		}
	}

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteCobranzaPicosFinMesForm forma = (ReporteCobranzaPicosFinMesForm) form;
		forma.setListaCarterasPicos(getCatalogosService().getCatalogoComoClaveDescripcion(Cartera.class, "idCartera", "descripcion", Order.asc("descripcion"),true, "idCartera", (short)7,(short)8,(short)9,(short)6));

	}
	
	/**
	 * Reporte para consultar Picos de deuda para cobranza
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(SqlReporteCobranzaPicosFinMes conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Riesgo Alto Pld...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNombreCompleto()!=null){
				contableTxt.append(conta.getNombreCompleto().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getBanco()!=null){
				String dictamen = conta.getBanco();
				dictamen = dictamen.replace("("," ");
				dictamen = dictamen.replace(")"," ");
				
				dictamen = dictamen.replace("+"," ");
				dictamen = dictamen.replace("-"," ");
				dictamen = dictamen.replace("/"," ");
				dictamen = dictamen.replace("%"," ");
				dictamen = dictamen.replace("&"," ");
				

				dictamen = dictamen.replace("#"," ");
				dictamen = dictamen.replace("!"," ");
				dictamen = dictamen.replace("?"," ");
				dictamen = dictamen.replace("“"," ");
				dictamen = dictamen.replace("‘"," "); 

				dictamen = dictamen.replace("~"," ");
				dictamen = dictamen.replace("|"," ");
				dictamen = dictamen.replace("<"," ");
				
				dictamen = dictamen.replace(">"," ");
				dictamen = dictamen.replace("["," ");
				dictamen = dictamen.replace("]"," ");
				
				dictamen = dictamen.replace("{"," ");
				dictamen = dictamen.replace("}"," ");
				
				dictamen = dictamen.replace(":"," ");
				dictamen = dictamen.replace(";"," ");
				dictamen = dictamen.replace("."," ");
				
				dictamen = dictamen.replaceAll("\n","");
				dictamen = dictamen.replaceAll("\r","");
				dictamen = dictamen.replace (",", "");
				contableTxt.append(dictamen);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFecha()!=null){
				contableTxt.append(conta.getFecha());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTipoAplicacion()!=null){
				contableTxt.append(conta.getTipoAplicacion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPendienteTotal()!=null){
				contableTxt.append(conta.getPendienteTotal());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getBucket()!=null){
				contableTxt.append(conta.getBucket());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPropietario()!=null){
				contableTxt.append(conta.getPropietario());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar descripcion Reporte Cobranza Picos Fin de Mes");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
		
}
