package finanmadrid.actions.cobranza;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.ReporteCondonacionMoratoriosForm;
import finanmadrid.persistencia.filters.cobranza.ReporteCondonacionMoratoriosSqlFilter;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCondonacionMoratorios;
import finanmadrid.persistencia.servicios.FilterService;

public class ReporteCondonacionMoratoriosAction extends MenuSiafaAction {
	
	private FilterService filterService;
	
	@SuppressWarnings("unchecked")
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		ReporteCondonacionMoratoriosForm forma = (ReporteCondonacionMoratoriosForm) form;
		
		if("consultarCsv".equals(forma.getSubOp())){
			
			Date fechaEntrada = Parser.mkDate(forma.getFechaEntrada());
			Date fechaInicialMes = Parser.obtenerFechaEntrada(fechaEntrada);
			Date fechaFinalMes = Parser.obtenerUltimoDiaXmes(fechaEntrada);
			String fechaInicialMesCadena = Parser.shDate(fechaInicialMes);
			String fechaFinalMesCadena = Parser.shDate(fechaFinalMes);
			
			RegistroTiempos tiempo = new RegistroTiempos("RPT_CONDONACION_COBRANZA","GENERAR");
			tiempo.start();
			
			ReporteCondonacionMoratoriosSqlFilter  filter =new ReporteCondonacionMoratoriosSqlFilter(fechaInicialMesCadena,fechaFinalMesCadena,forma.getComboCondonado());
			List <SqlReporteCondonacionMoratorios> lista = (List <SqlReporteCondonacionMoratorios>) filterService.findBySqlFilter(filter);

			if(!lista.isEmpty()){
				response.setHeader("Content-Disposition", "attachment; filename=" + "rpt_cobranza_condonacion.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out;
				try {
					out = response.getWriter();
					out.println("NUMERO_CONTRATO,NOMBRE_COMPLETO,ESTATUS,FECHA_VENCIMIENTO,NUMERO_RECIBO,MORATORIO_ASIGNADO,MORATORIO_CALCULADO_GUARDADO,MORATORIO_PAGADO,DIFERENCIA_CONDONADO,USUARIO_INDIVIDUAL,USUARIO_MASIVO");				
					for (SqlReporteCondonacionMoratorios conta : lista) {
							out.println(mkRegister(conta,forma.getUser().getIdUsuario()));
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
		ReporteCondonacionMoratoriosForm forma = (ReporteCondonacionMoratoriosForm) form;
		forma.setListaCarterasCondona(getCatalogosService().getCatalogoComoClaveDescripcion(Cartera.class, "idCartera", "descripcion", Order.asc("descripcion"),true, "idCartera", (short)7,(short)8,(short)9,(short)6));

	}

	/**
	 * Reporte en CSV de cobranza condonacion
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(SqlReporteCondonacionMoratorios conta, Long idUsuario) throws FinanMadridException {
		System.out.println("Generar Reporte de Cobranza Condonacion...");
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
			
			if(conta.getEstatus()!=null){
				contableTxt.append(conta.getEstatus().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaExigibilidad()!=null){
				String cadenaA = conta.getFechaExigibilidad().substring(8, 10);
				String cadenaB = conta.getFechaExigibilidad().substring(5, 7);
				String cadenaC = conta.getFechaExigibilidad().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getNumeroRecibo()!=null){
				contableTxt.append(conta.getNumeroRecibo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getMoratorioAsignado()!=null){
				contableTxt.append(conta.getMoratorioAsignado());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getMontoCalculadoGuardado()!=null){
					contableTxt.append(conta.getMontoCalculadoGuardado());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getPagoMoratorio()!=null){
				contableTxt.append(conta.getPagoMoratorio());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getDiferenciaDos()!=null){
				contableTxt.append(conta.getDiferenciaDos());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getUsuarioIndividual()!=null){
				contableTxt.append(conta.getUsuarioIndividual());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getUsuarioMasivo()!=null){
				contableTxt.append(conta.getUsuarioMasivo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar descripcion Reporte Cobranza Condonacion");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
		
}
