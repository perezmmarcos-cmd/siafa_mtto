package finanmadrid.actions.procesos.pagos;

import java.io.PrintWriter;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.contabilidad.ExtraccionContableService;
import finanmadrid.dominio.procesos.pagos.PagoProveedoresService;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.pagos.PagoProveedoresForm;
import finanmadrid.persistencia.filters.reportes.ConsultaLocalizadoresSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaLocalizadores;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;

public class PagoProveedoresAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(PagoProveedoresAction.class);
	
	private PagoProveedoresService pagoProveedoresManejador;
	private ExtraccionContableService extraccionContableManejador;		
	private ReportesContabilidadService ReportesContabilidadManejador; 
	private FilterService filterService;
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub

	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		// TODO Auto-generated method stub
//		String forward = "NOSES";
		PagoProveedoresForm forma = (PagoProveedoresForm) baseForm;
		CatUsuarios cu = (CatUsuarios) forma.getUser();
		if (cu == null)
			return;// mapping.findForward(forward);
		forma.setUsr(cu.getUsuario());
		forma.setIdUsr(cu.getIdUsuario());
//		forward = "EXITO";
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, PagoProveedoresAction.class.getName()
					+ " user: " + forma.getUsr() + " op: " + forma.getOp());
			if (forma.getOp().equals("limpiar")) {
				pagoProveedoresManejador.limpiar(forma);
			}else if (forma.getOp().equals("consultaAcc")) {
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_PAGO_PROVEEDORES", "CONSULTAR");
				tiempo.start();
				
				forma.setFechaFin(pagoProveedoresManejador
						.obtenerFechaFinMes(new Long(forma
								.getCboPeriodos())));
				forma.setFechaIni(pagoProveedoresManejador
						.obtenerFechaInicioMes(new Long(forma
								.getCboPeriodos())));
				pagoProveedoresManejador.consultar(forma);
				
				tiempo.detener();
				tiempo.imprimir();
				request.setAttribute("lstPagosResul", forma.getLstPagos());

				session.setAttribute("val1", forma.getFechaIni());
				session.setAttribute("val2", forma.getFechaFin());
				session.setAttribute("idPeriodoProveedor",new Integer(forma.getCboPeriodos()));
				session.setAttribute("idTipoReporte",new Integer(forma.getCboTipoReporte()));
			}else if (forma.getOp().equals("consultaProveedor")) {
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_PAGO_PROVEEDORES", "CONSULTAR");
				tiempo.start();
				
				pagoProveedoresManejador.lstPagos(forma);
				pagoProveedoresManejador.consultar(forma);
						
				tiempo.detener();
				tiempo.imprimir();
				request.setAttribute("lstPagosResul", forma.getLstPagos());

				session.setAttribute("val1", forma.getFechaIni());
				session.setAttribute("val2", forma.getFechaFin());
				if(forma.getCboPeriodos()!=null)
					session.setAttribute("idPeriodoProveedor",new Integer(forma.getCboPeriodos()));
				if(forma.getCboTipoReporte()!=null)
					session.setAttribute("idTipoReporte",new Integer(forma.getCboTipoReporte()));
			} else if (forma.getOp().equals("btnComision")) {
				pagoProveedoresManejador.btnComision(forma);
			}else if (forma.getOp().equals("reporte")) {
				generarArchivo( forma, request, response) ;
			}else if (forma.getOp().equals("reporteLocalizador")) {
				log.info(forma.getUsr()+": consultaCsv...");
				
				RegistroTiempos tiempo = new RegistroTiempos("REPORTE_LOCALIZADORES_CSV","CONSULTAR");
				tiempo.start();
				
				forma.setFechaIni(pagoProveedoresManejador.obtenerFechaInicioMes(new Long(forma.getCboPeriodos())));
				forma.setFechaFin(pagoProveedoresManejador.obtenerFechaFinMes(new Long(forma.getCboPeriodos())));
				
				ConsultaLocalizadoresSqlFilter filter = new ConsultaLocalizadoresSqlFilter (Parser.shDate(forma.getFechaIni()),Parser.shDate(forma.getFechaFin()),"");
				@SuppressWarnings("unchecked")
				List <SqlConsultaLocalizadores> list = (List <SqlConsultaLocalizadores>) filterService.findBySqlFilter(filter);
				
				if (list.isEmpty()) {
					throw new ValidationException("msg.rpt.noRegistros");
				}
				
				if(!list.isEmpty()){
					try {
						response.setHeader("Content-Disposition", "attachment; filename=" + "consulta_localizadores.csv");
						response.setContentType("text/plain");//application/CSV
						PrintWriter out = response.getWriter();
						out.println("NUMERO_CONTRATO,FECHA_ACTIVACION,ESTATUS,FECHA_FIRMA,PLAZO,INSOLUTO,LOCALIZADOR,LOCALIZADOR_FINANCIADO,FISICO_MORAL,CLIENTE,RFC,DOMICILIO_INSTALADO,COLONIA,CIUDAD,ESTADO,OFICINA,ASESOR,COORDINADOR,MARCA,TIPO,VEHICULO,MODELO,SERIE,CORREO,TELEFONO,FECHA_CAPTURA,FECHA_INSTALACION,HORA_INSTALACION,NOMBRE_CONTACTO,ESTATUS_INSTALACION,CONTRATO_ESPEJO");				
						for (SqlConsultaLocalizadores element : list) {
								out.println(mkRegisterLocalizadores(element));
						}
						out.close();
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				tiempo.detener();
				tiempo.imprimir();
			}
		}
	}
	/*
	 * (non-Javadoc)
	 * 
	 */
	public void generarArchivo(ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		PagoProveedoresForm forma = (PagoProveedoresForm) form;
		forma.setFechaIni(pagoProveedoresManejador.obtenerFechaInicioMes(new Long(forma.getCboPeriodos())));
		String fechaFormateada = Parser.mkAnioMesDia(new Date());
		fechaFormateada = fechaFormateada.replace("/", "");
		
		String nombreArchivo = "PagoProveedores"+fechaFormateada;
		
		try {
			
			forma.setFechaFin(pagoProveedoresManejador.obtenerFechaFinMes(new Long(forma.getCboPeriodos())));
			
			Map<String,List<?>>  contenidoMap =pagoProveedoresManejador.consultarReportesDiario(forma.getFechaFin());  
			
			generadorExcel.generarArchivo(Archivos.PAGO_PROVEEDORES,nombreArchivo,response, contenidoMap);
			ejecutarOperacion(forma, response);
			
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} 
	}
	private void ejecutarOperacion(BaseForm baseForm, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {

		Logger.log(Logger.INFO, getClass().getName() + "ejecutarOperacion");
		baseForm.setForward(null);

	}
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		PagoProveedoresForm forma = (PagoProveedoresForm) baseForm;
		pagoProveedoresManejador.cargaCombos(baseForm);
		
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.LOCALIZADOR_OPERA_INDIVIDUAL);
		if("ACTIVO".equals(catParametros.getValor())) {
			forma.setFuncionalidadLocalizadorIndiv(true);
		}else {
			forma.setFuncionalidadLocalizadorIndiv(false);
		}
	}

	
	public String mkRegisterLocalizadores(SqlConsultaLocalizadores element) throws FinanMadridException {
		System.out.println("Generar mkRegisterLocalizadores...");
		try {
					
			StringBuilder elementbleTxt = new StringBuilder();
			
			if(element.getNumeroContrato()!=null){
				elementbleTxt.append(element.getNumeroContrato());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getFechaActivacion()!=null){
				
				String fecha = Parser.shDate(element.getFechaActivacion());
				String cadenaA = fecha.substring(0, 2);
				String cadenaB = fecha.substring(3, 5);
				String cadenaC = fecha.substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementbleTxt.append(cadenaFecha);
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getEstatus()!=null){
				elementbleTxt.append(element.getEstatus());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getFechaFirma()!=null){
				
				String fecha = Parser.shDate(element.getFechaFirma());
				String cadenaA = fecha.substring(0, 2);
				String cadenaB = fecha.substring(3, 5);
				String cadenaC = fecha.substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementbleTxt.append(cadenaFecha);
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getPlazo()!=null){
				elementbleTxt.append(element.getPlazo());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getInsoluto()!=null){
				elementbleTxt.append(element.getInsoluto());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getLocalizador()!=null){
				elementbleTxt.append(element.getLocalizador());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getLocalizadorFinanciado()!=null){
				elementbleTxt.append(element.getLocalizadorFinanciado());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getFisicoMoral()!=null){
				elementbleTxt.append(element.getFisicoMoral());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");

			if(element.getCliente()!=null){
				elementbleTxt.append(element.getCliente());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getRfc()!=null){
				elementbleTxt.append(element.getRfc());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getDomicilioInstalado()!=null){
				
				String dictamen = element.getDomicilioInstalado();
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
				elementbleTxt.append(dictamen);
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getColonia()!=null){
				elementbleTxt.append(element.getColonia());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getCiudad()!=null){
				elementbleTxt.append(element.getCiudad());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getEstado()!=null){
				elementbleTxt.append(element.getEstado());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getOficina()!=null){
				elementbleTxt.append(element.getOficina());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getAsesor()!=null){
				elementbleTxt.append(element.getAsesor());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getCoordinador()!=null){
				elementbleTxt.append(element.getCoordinador());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getMarca()!=null){
				elementbleTxt.append(element.getMarca());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getTipo()!=null){
				elementbleTxt.append(element.getTipo());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getVehiculo()!=null){
				
				String dictamen = element.getVehiculo();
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
				elementbleTxt.append(dictamen);
				
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getModelo()!=null){
				elementbleTxt.append(element.getModelo());
			}else{
				elementbleTxt.append("");
			}
			elementbleTxt.append(",");
			
			if(element.getSerie()!=null){
				elementbleTxt.append(element.getSerie());
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getCorreo()!=null){
				
				String dictamen = element.getCorreo();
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
				elementbleTxt.append(dictamen);
				
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getTelefono()!=null){
				elementbleTxt.append(element.getTelefono());
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");

			if(element.getFechaCaptura()!=null){
				
				String fecha = Parser.shDate(element.getFechaCaptura());
				String cadenaA = fecha.substring(0, 2);
				String cadenaB = fecha.substring(3, 5);
				String cadenaC = fecha.substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementbleTxt.append(cadenaFecha);
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getFechaInstalacion()!=null){
				
				String fecha = Parser.shDate(element.getFechaInstalacion());
				String cadenaA = fecha.substring(0, 2);
				String cadenaB = fecha.substring(3, 5);
				String cadenaC = fecha.substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementbleTxt.append(cadenaFecha);
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getHoraInstalacion()!=null){
				elementbleTxt.append(element.getHoraInstalacion());
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getNombreContacto()!=null){
				
				String dictamen = element.getNombreContacto();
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
				elementbleTxt.append(dictamen);
				
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getEstatusInstalacion()!=null){
				elementbleTxt.append(element.getEstatusInstalacion());
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getContratoEspejo()!=null){
				elementbleTxt.append(element.getContratoEspejo());
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			return elementbleTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterLocalizadores");
		}
	}
	
	public void setPagoProveedoresManejador(
			PagoProveedoresService pagoProveedoresManejador) {
		this.pagoProveedoresManejador = pagoProveedoresManejador;
	}

	public void setExtraccionContableManejador(
			ExtraccionContableService extraccionContableManejador) {
		this.extraccionContableManejador = extraccionContableManejador;
	}

	public void setReportesContabilidadManejador(
			ReportesContabilidadService reportesContabilidadManejador) {
		ReportesContabilidadManejador = reportesContabilidadManejador;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}