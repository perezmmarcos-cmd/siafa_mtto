package finanmadrid.actions.reportes.mapfre;

import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ReportesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.mapfre.ReporteLocalizadoresForm;
import finanmadrid.persistencia.filters.reportes.ConsultaLocalizadoresSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteGarantiaEsteticaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteLocalizadoresSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.reportes.ReporteGarantiaEstetica;
import finanmadrid.persistencia.pojo.reportes.ReporteLocalizadores;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaLocalizadores;
import hildebrando.framework.security.CadenaB64;

public class ReporteLocalizadoresAction extends MenuSiafaAction {
	private static final Log log = LogFactory.getLog(ReporteLocalizadoresAction.class);
	@SuppressWarnings("unchecked")
	@Override
	public void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteLocalizadoresForm forma = (ReporteLocalizadoresForm) form;
		String fechaInicio = forma.getFechaInicio(); 
		String fechaFin = forma.getFechaFin();
		String nombreArchivo = "ReporteLocalizadores_";
		try{
			if("consultaXls".equals(forma.getSubOp())) {
				log.info(forma.getUsr()+": consultaXls...");
				
				RegistroTiempos tiempo = new RegistroTiempos("REPORTE_LOCALIZADORES_XLS","CONSULTAR");
				tiempo.start();
				
				Map<String,List<?>>  contenidoMap = new HashMap<String, List<?>>();
				ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.LOCALIZADORES);
				
				for (ArchivosExcelHoja hoja: reportesArray) {
					if(hoja.getTitulo().equals(SiafaConstantes.LOC_1)){
						ReporteLocalizadoresSqlFilter filter = new ReporteLocalizadoresSqlFilter (fechaInicio,fechaFin);
						List <ReporteLocalizadores> contenidoList = (List <ReporteLocalizadores>) getFilterService().findBySqlFilter(filter);
						if (contenidoList != null){
							contenidoMap.put(hoja.getTitulo(), contenidoList);
						}
					}else if (hoja.getTitulo().equals(SiafaConstantes.LOC_2)){
						ReporteGarantiaEsteticaSqlFilter filter = new ReporteGarantiaEsteticaSqlFilter (fechaInicio,fechaFin);
						List <ReporteGarantiaEstetica> contenidoList = (List <ReporteGarantiaEstetica>) getFilterService().findBySqlFilter(filter);
						if (contenidoList != null){
							contenidoMap.put(hoja.getTitulo(), contenidoList);
						}
					}
				}
				generadorExcel.generarArchivo(Archivos.LOCALIZADORES, nombreArchivo, response, contenidoMap);
				
				tiempo.detener();
				tiempo.imprimir();
				
			}else if("consultaCsv".equals(forma.getSubOp())) {
				log.info(forma.getUsr()+": consultaCsv...");
				
				RegistroTiempos tiempo = new RegistroTiempos("REPORTE_LOCALIZADORES_CSV","CONSULTAR");
				tiempo.start();
				
				String cadenaOpers = forma.getIdOperaciones();
				
				if(!"".equals(cadenaOpers)) {
					Parser.validarCadenaOpers(cadenaOpers);
					
				}
				
				
				ConsultaLocalizadoresSqlFilter filter = new ConsultaLocalizadoresSqlFilter (fechaInicio,fechaFin,cadenaOpers);
				List <SqlConsultaLocalizadores> list = (List <SqlConsultaLocalizadores>) getFilterService().findBySqlFilter(filter);
				
				if (list.isEmpty()) {
					throw new ValidationException("msg.rpt.noRegistros");
				}
				
				if(!list.isEmpty()){
					try {
						response.setHeader("Content-Disposition", "attachment; filename=" + "consulta_localizadores.csv");
						response.setContentType("text/plain");//application/CSV
						PrintWriter out = response.getWriter();
						out.println("NUMERO_CONTRATO,FECHA_ACTIVACION,ESTATUS,FECHA_FIRMA,PLAZO,PLAZO_LOC,INSOLUTO,LOCALIZADOR,LOCALIZADOR_FINANCIADO,FISICO_MORAL,CLIENTE,RFC,DOMICILIO_INSTALADO,COLONIA,CIUDAD,ESTADO,OFICINA,ASESOR,COORDINADOR,MARCA,TIPO,VEHICULO,MODELO,SERIE,CORREO,TELEFONO,FECHA_CAPTURA,FECHA_INSTALACION,HORA_INSTALACION,NOMBRE_CONTACTO,ESTATUS_INSTALACION,CONTRATO_ESPEJO,USUARIO,PASSWORD");				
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
			
		}catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		
		forma.setForward(null);	
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteLocalizadoresForm forma = (ReporteLocalizadoresForm) form;
		
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setCmbPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.desc("idPropietario")));
	
		CatParametros perfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",ReportesConstantes.PERFILES_REPORTE_LOCALIZADORES);
		final String[] perfilesF = perfil.getValor().split(",");
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesF.length; i++) {
				if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
					forma.setPerfilesReporteLocalizadores(true);
				}
			}
		}
	
	}
	
	
	/**
	 * csv para reporte de localizadores
	 * @param element
	 * @return
	 * @throws FinanMadridException
	 */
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
			
			if(element.getPlazoLocalizador()!=null){
				elementbleTxt.append(element.getPlazoLocalizador());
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
			
			if(element.getUsuario()!=null){
				elementbleTxt.append(element.getUsuario());
			}else{
				elementbleTxt.append("NA");
			}
			elementbleTxt.append(",");
			
			if(element.getAcceso()!=null){
				
				CadenaB64 cadena = new CadenaB64();
				elementbleTxt.append(cadena.descifra(element.getAcceso()));
				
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

}

