package finanmadrid.actions.procesos.cobros;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.ConsultaCobrosAplicadosForm;
import finanmadrid.persistencia.filters.procesos.cobros.ConsultaCobrosAplicadosSqlFilter;
import finanmadrid.persistencia.pojo.SqlCobrosAplicados;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class ConsultaCobrosAplicadosAction extends SiafaBaseAction{
	private FilterService filterService;
	@SuppressWarnings("unused")
	private CatalogosService catalogosService; 

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		ConsultaCobrosAplicadosForm forma = (ConsultaCobrosAplicadosForm) baseForm;		
		
		if (forma.getOp() != null){
			if("consultarCobros".equals(forma.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("CONSULTA","RPT_COBROS_APLICADOS");
					ConsultaCobrosAplicadosSqlFilter filter = new ConsultaCobrosAplicadosSqlFilter
					(forma.getTxtContrato(),forma.getTxtFechaInicio(),forma.getTxtFechaFin(),
							forma.getTxtNombre(),forma.getTxtPaterno(),forma.getTxtMaterno(),
							("".equals(forma.getCboBancos())?SiafaConstantes.CERO_LONG:new Long(forma.getCboBancos())));
					List<SqlCobrosAplicados> solicitantesList = (List<SqlCobrosAplicados>) filterService.findBySqlFilter(filter);
					forma.setLstCobrosAplicados(solicitantesList);
				tiempo.imprimir();
			}
			if("generarReporte".equals(forma.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("EXPORTAR_CSV","RPT_COBROS_APLICADOS");
					ConsultaCobrosAplicadosSqlFilter filter = new ConsultaCobrosAplicadosSqlFilter
					(forma.getTxtContrato(),forma.getTxtFechaInicio(),forma.getTxtFechaFin(),
							forma.getTxtNombre(),forma.getTxtPaterno(),forma.getTxtMaterno(),
							("".equals(forma.getCboBancos())?SiafaConstantes.CERO_LONG:new Long(forma.getCboBancos())));
					List<SqlCobrosAplicados> solicitantesList = (List<SqlCobrosAplicados>) filterService.findBySqlFilter(filter);
					
					response.setHeader("Content-Disposition", "attachment; filename=" + "consulta_cobros_aplicados.csv");
					response.setContentType("text/plain");//application/CSV
					PrintWriter out = response.getWriter();
					out.println("CONTRATO,STATUS CONTRATO,FECHA DEPOSITO,FECHA EXIGIBILIDAD,CLIENTE,FORMA PAGO,BANCO,RECIBO,MONTO DEPOSITADO,TIPO APLICACION,AMORTIZACION,INTERES,IVA,INTERES COVID,IVA COVID,IMPORTE DISPERSO,INT MORATORIO,IVA INT MORATORIO,TOTAL MORATORIO,SALDO A FAVOR,ESTATUS_RECIBO");				
					for (SqlCobrosAplicados conta : solicitantesList) {
							out.println(mkRegister(conta));
					}
					out.close();
				tiempo.imprimir();
			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		@SuppressWarnings("unused")
		ConsultaCobrosAplicadosForm forma = (ConsultaCobrosAplicadosForm) baseForm;		
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ConsultaCobrosAplicadosForm forma = (ConsultaCobrosAplicadosForm) baseForm;		
		//forma.setListaEstatusCalidad(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatStatusCalidad.class, "idCatStatusCalidad", "descripcion"));

		
		CatalogosManejador catalogos = new CatalogosManejador();
		List<Long> bancosIdsList = Parser.cadenaAListaLongs(ParametrosSistema.obtenerValor(IndiceParametros.BANCOS_CARGA_COBROS));		
		forma.setLstBancos(catalogos.lstBancosbyPropertyIn("idBanco", bancosIdsList));
		
	}

	
	
	
	public String mkRegister(SqlCobrosAplicados conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Cobros Aplicados...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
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
			
			if(conta.getFechaCobro()!=null){
				String cadenaA = conta.getFechaCobro().toString().substring(8, 10);
				String cadenaB = conta.getFechaCobro().toString().substring(5, 7);
				String cadenaC = conta.getFechaCobro().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaExigibilidad()!=null){
				String cadenaA = conta.getFechaExigibilidad().toString().substring(8, 10);
				String cadenaB = conta.getFechaExigibilidad().toString().substring(5, 7);
				String cadenaC = conta.getFechaExigibilidad().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNombre()!=null){
				String paterno = "";
				String materno = "";
				if(conta.getPaterno()!=null){
					paterno = conta.getPaterno();
				}
				if(conta.getMaterno()!=null){
					materno = conta.getMaterno();
				}
				String completo = conta.getNombre()+" "+paterno+" "+materno;
				contableTxt.append(completo.replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFormaPago()!=null){
				contableTxt.append(conta.getFormaPago().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getBanco()!=null){
				contableTxt.append(conta.getBanco().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getId().getNumeroRecibo()!=null){
				contableTxt.append(conta.getId().getNumeroRecibo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImpCobro()!=null){
				contableTxt.append(conta.getImpCobro());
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
			
			if(conta.getAmortizacion()!=null){
				contableTxt.append(conta.getAmortizacion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getInteres()!=null){
				contableTxt.append(conta.getInteres());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIva()!=null){
				contableTxt.append(conta.getIva());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getInteresComision()!=null){
				contableTxt.append(conta.getInteresComision());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIvaComision()!=null){
				contableTxt.append(conta.getIvaComision());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getImporteNominal()!=null){
				contableTxt.append(conta.getImporteNominal());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getMoratorios()!=null){
				contableTxt.append(conta.getMoratorios());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getIvaMoratorios()!=null){
				contableTxt.append(conta.getIvaMoratorios());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getTotalMoratorio()!=null){
				contableTxt.append(conta.getTotalMoratorio());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getSaldoFavor()!=null){
				contableTxt.append(conta.getSaldoFavor());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEstatusRecibo()!=null){
				contableTxt.append(conta.getEstatusRecibo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de Cobros Aplicados");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}
	
	
	
}
