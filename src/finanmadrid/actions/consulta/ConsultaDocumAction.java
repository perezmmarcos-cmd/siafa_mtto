package finanmadrid.actions.consulta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.upload.FormFile;
import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.fmm.procesos.ProcesosActivos;
import org.fmm.procesos.ProcesosException;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.NumeracionTipoValidarExpedientes;
import finanmadrid.constantes.SiafaConstantes.ProcesoNegocio;
import finanmadrid.dominio.expedientes.Expediente;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.expedientes.ValidacionExpedienteService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ConsultaDocumForm;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTBitExpedienteGuardado;
import finanmadrid.persistencia.pojo.FmatfTCatExpedientes;
import finanmadrid.persistencia.pojo.FmatfTCatValidaExpediente;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.FmatfTestatusSaldos;
import finanmadrid.persistencia.pojo.FmatfTexpedienteRevisado;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.mail.SMTPTempPLD;

/**
 * Controlador ABC Expendiente
 * 
 *
 */
@SuppressWarnings("unchecked")
public class ConsultaDocumAction extends SiafaBaseAction {
	private Log log = LogFactory.getInstance(ConsultaDocumAction.class);

//	private ConsultaDocumManejador manejador = new ConsultaDocumManejador();
	private PldService pldManejador;
	private ExpedientesService expedientesManejador;
	private ValidacionExpedienteService validacionExpedienteManejador;
	private ProcesosActivosService procesosActivosManejador;
	private PucBucWsManejador  pucBucWsManejador;
	private ServerClientLocator serverClientLocator;
	
	
	private FilterService filterService;	
	
	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.SiafaBaseAction#preOperacion(finanmadrid.forms.BaseForm, javax.servlet.http.HttpSession, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ConsultaDocumForm forma = (ConsultaDocumForm) baseForm;
		
		if (request.getParameter("idProsOper") != null) {
			forma.setIdProsOper((String) request.getParameter("idProsOper"));
		}
		
		if (forma.getUser() != null) {
			forma.setIdUsuario(forma.getUser().getIdUsuario());
		}
		
		forma.setCliente((VwClientesProspecto) siafaManejador.findById(Parser.mkLong(forma.getIdProsOper()), VwClientesProspecto.class));
		forma.setEnFormalizacion(validacionEnFormalizacion(forma.getCliente().getProspectoOperaciones().
				getFmatfTCatStatusFormatopago().getIdStatusFormatopago()));
		
		String identificadorUnicoPucBuc = "";
		List<Fisicas> fisicaslist = (List<Fisicas>) siafaManejador.findByProperties(Fisicas.class , "idPersona = ?  ",forma.getCliente().getIdPersona());
		if(!fisicaslist.isEmpty()){
			for (Fisicas element : fisicaslist) {
				if(element.getIdPuc() != null){
					identificadorUnicoPucBuc = "Identificador unico: "+element.getIdPuc();
				}
			}
		}
		forma.setMensajePuc(identificadorUnicoPucBuc);	
		
		
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_VER_EXP_AUDITORIA);
		forma.setMostrarMecanismoDocumentos(true);
		List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		if(!consultalist.isEmpty()){
			for (RelUsuarioPerfiles element : consultalist) {
				if(Parser.mkLong(catParametros.getValor()).equals(element.getId().getCatPerfiles().getCvePerfil())) {
					forma.setMostrarMecanismoDocumentos(false);
				}
			}
		}
		
		CatParametros catParametrosMasivoZip = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.VISUALIZAR_MASIVO_EXP_DESCARGA);
		forma.setMostrarMasivoZip(false);
		if("ACTIVO".equals(catParametrosMasivoZip.getValor())) {
			forma.setMostrarMasivoZip(true);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.SiafaBaseAction#ejecutarOperacion(finanmadrid.forms.BaseForm, javax.servlet.http.HttpSession, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
			throws ValidationException, FinanMadridException, Exception {
			
		ConsultaDocumForm forma = (ConsultaDocumForm) form;

		Long idProsOper = Parser.mkLong(forma.getIdProsOper());
		
		if (forma.getOp() != null && !"consulta".equals(forma.getOp()) && !"eliminar".equals(forma.getOp()) && !"actualizaControl".equals(forma.getOp())  &&
				!"validarExpediente".equals(forma.getOp()) && !"cambioEstatus".equals(forma.getOp())  && !"revisar".equals(forma.getOp())  &&
				!"zipear".equals(forma.getOp()) && !"zipearMasivo".equals(forma.getOp()) ) {
			
			forma.setMensajeGuardadoArchivo(cargarDocumento(forma.getFileArchivo(), idProsOper, forma.getCliente().getRfc(), Parser.mkLong(forma.getCboTipoDocumento()), forma.getUser()));

		} else if ("consulta".equals(forma.getOp())) {
			
			descargar(forma.getIdDoc(), forma.getNombreArchivo(), forma.getUser(), response,idProsOper);
			forma.setForward(null);
			
		} else if ("revisar".equals(forma.getOp())) {
			
			String nombredocumento = request.getParameter("nombre");
			String categoria = request.getParameter("categoria");
			String idDoc = request.getParameter("idDoc");
			
			expedientesManejador.guardarRevisarDocumento(idDoc, nombredocumento, categoria, idProsOper, forma.getUser());
			
			
		}  else if ("zipear".equals(forma.getOp())) {

			List<Expediente> expedienteList = new ArrayList<Expediente>();
			
			
			List<String> completalist = new ArrayList<String>();
			//completalist.add("276577");
			//completalist.add("277222");
			completalist.add(idProsOper.toString());
			
			for (String element : completalist) {
			    List<Expediente> parciales = expedientesManejador.descargarMultiplesArchivos(element, forma.getCliente().getRfc(), forma.getUser());
			    if (parciales != null && !parciales.isEmpty()) {
			        expedienteList.addAll(parciales);
			    }
			}
			
			subirResponseZip(expedienteList, response,idProsOper.toString());
			forma.setForward(null);
			
		} else if ("zipearMasivo".equals(forma.getOp())) {
						
			List<String> completalist = new ArrayList<String>(Arrays.asList(forma.getIdSolicitudes().split(",")));
			List<Expediente> expedienteList = new ArrayList<Expediente>();
			
			//completalist.add("276577");
			//completalist.add("277222");
			//completalist.add(idProsOper.toString());
			
			if(!completalist.isEmpty()) {
				for (String element : completalist) {
				    List<Expediente> parciales = expedientesManejador.descargarMultiplesArchivos(element, forma.getCliente().getRfc()
				    		, forma.getUser());
				    if (parciales != null && !parciales.isEmpty()) {
				        expedienteList.addAll(parciales);
				    }
				}
				
				subirResponseZip(expedienteList, response,idProsOper.toString());
			}
			
			forma.setForward(null);
			
		}else if ("eliminar".equals(forma.getOp())) {
			
			log.info(forma.getIdProsOper()+"_"+forma.getUser().getUsuario()+"_ELIMINAR_DOCUMENTO",ProcesosLog.IMPRIMIR_XML);
			RegistroTiempos tiempo = new RegistroTiempos("ELIMINAR_DOCUMENTO_","WS");
				
		 	String nombredocumento = request.getParameter("nombre");
			String categoria = request.getParameter("categoria");
			String idDoc = request.getParameter("idDoc");
			String fechaCreacion = "";
			Date   fechaActivacion = null;
			Long conteoElimina = 0L;
			CatParametros catParametrosAntesActivacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_WS_ELIMINA_ANTES_ACTIVACION);
			if("ACTIVO".equals(catParametrosAntesActivacion.getValor())) {
				
				fechaCreacion = request.getParameter("fechaCreacion");
				
				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, " prospectoOperaciones.idProsOper = ? ",Parser.mkLong(forma.getIdProsOper()));
			    if(operaciones != null){
				    if(operaciones.getFechaActivacion() != null){
				    	String fechaActivacionCadena = Parser.shDate(operaciones.getFechaActivacion());
				    	fechaActivacion = Parser.mkDate(fechaActivacionCadena);
				    	
				    	if(fechaActivacion.after(Parser.mkDate(fechaCreacion)) || fechaActivacion.equals(Parser.mkDate(fechaCreacion))) {
				    		conteoElimina = SiafaConstantes.CERO_LONG;
				    	}else {
				    		conteoElimina = SiafaConstantes.CERO_LONG;
				    		
							List<FmatfTBitExpedienteGuardado> fmatfTBitExpedienteGuardadoList = (List<FmatfTBitExpedienteGuardado>) siafaManejador.findByProperties(FmatfTBitExpedienteGuardado.class, " prospectoOperaciones.idProsOper = ? and categoria = ? and nombreArchivo = ? ",Parser.mkLong(forma.getIdProsOper()),consultarCategoria(categoria),nombredocumento);
				    		
				    		if(!fmatfTBitExpedienteGuardadoList.isEmpty()) {
				    			for (FmatfTBitExpedienteGuardado element : fmatfTBitExpedienteGuardadoList) {
					    			if(element.getCatUsuarios() != null) {
						    			if(element.getCatUsuarios().getIdUsuario() != null) {
						    				if(forma.getUser().getIdUsuario().equals(element.getCatUsuarios().getIdUsuario())) {
						    					conteoElimina = SiafaConstantes.UNO_LONG;
						    				}
						    			}
					    			}
				    				
								}
				    		}
				    	}
				    }else {
				    	conteoElimina = SiafaConstantes.UNO_LONG;
				    }
			    }else {
			    	conteoElimina = SiafaConstantes.UNO_LONG;
			    }
				
			}else {
				conteoElimina = SiafaConstantes.UNO_LONG;
			}
		    
			CatParametros catParametrosUsuariosHabilitados = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_USUARIOS_REMUEVE_DOCUMENTOS);
			if("ACTIVO".equals(catParametrosUsuariosHabilitados.getValor())) {
				
				
				CatParametros catParametrosUsuariosElimina = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.USUARIOS_REMUEVE_DOCUMENTOS);
				final String[] usuariosVisualizar = catParametrosUsuariosElimina.getValor().split(",");
	    		
				List<CatUsuarios> usuarioElimina = (List<CatUsuarios>) siafaManejador.findByProperties(CatUsuarios.class,"idUsuario = ? ",forma.getUser().getIdUsuario());
				for (CatUsuarios element : usuarioElimina) {
					for (int i = 0; i < usuariosVisualizar.length; i++) {
						if(usuariosVisualizar[i].equals(element.getIdUsuario().toString())){
							
							if(fechaActivacion == null) {
								conteoElimina = SiafaConstantes.CERO_LONG;
								List<FmatfTBitExpedienteGuardado> fmatfTBitExpedienteGuardadoList = (List<FmatfTBitExpedienteGuardado>) siafaManejador.findByProperties(FmatfTBitExpedienteGuardado.class, " prospectoOperaciones.idProsOper = ? and categoria = ? and nombreArchivo = ? ",Parser.mkLong(forma.getIdProsOper()),consultarCategoria(categoria),nombredocumento);
					    		if(!fmatfTBitExpedienteGuardadoList.isEmpty()) {
					    			for (FmatfTBitExpedienteGuardado element2 : fmatfTBitExpedienteGuardadoList) {
						    			if(element2.getCatUsuarios() != null) {
							    			if(element2.getCatUsuarios().getIdUsuario() != null) {
							    				if(forma.getUser().getIdUsuario().equals(element2.getCatUsuarios().getIdUsuario())) {
							    					conteoElimina = SiafaConstantes.UNO_LONG;
							    				}
							    			}
						    			}
									}
					    		}
							}
						}
					}
				}			
			}
			
		    if(conteoElimina.equals(SiafaConstantes.UNO_LONG)) {

				CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
				if("ACTIVO".equals(catParametros.getValor())){
			
					List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(!fmatFtExpedienteCibancoLista.isEmpty()) {
						//expedientesManejador.eliminarExpedienteCiBanco(idDoc,nombredocumento,categoria,idProsOper, forma.getUser());
					}else {
						expedientesManejador.eliminarExpediente(idDoc,nombredocumento,categoria,idProsOper, forma.getUser());
					}
					
				}else {
					expedientesManejador.eliminarExpediente(idDoc,nombredocumento,categoria,idProsOper, forma.getUser());
				}
		    }

			tiempo.imprimirConTiempos();
			
		} else if ("actualizaControl".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("CONTROL_DOCUMENTO_","WS");
			validacionExpedienteManejador.guardarDatoControl(idProsOper);
			tiempo.imprimirConTiempos();
			
		} else if ("validarExpediente".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("VALIDA_EXPEDIENTE","GUARDAR");
			validacionExpedienteManejador.guardarValidarExpediente(idProsOper);
			tiempo.imprimirConTiempos();
			
		} else if("cambioEstatus".equals(forma.getOp())){
			
			if(validacionExpedienteManejador.validarSolicitudConLocalizador(Parser.mkLong(forma.getIdProsOper()),"FORMALIZACION")){
				
				forma.setMensajeValidacionPld("No se envia hasta que se capture la instalacion del localizador");
				
			}else {
				
				String validacionPld = pldManejador.consultarImpresionDictamenPld(new Long(forma.getIdProsOper()));
				if(AperturaConstantes.IMPRIMIR_SOLICITUD.equals(validacionPld)) {
					
					
					CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_AMORTIZACION_COTIZACION);
					
					
					if("ACTIVO".equals(catParametros.getValor())){
						// CANDADO EVALUA MENSUALIDAD ENTRE TABLA Y COTIZACION
						Double mensualidadAmortizacion= null;
						Double mensualidadCotizacion= null;
						Double mensualidadDiferencia= null;
						
						Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
						List<Amortizaciones> consultalist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
						for (Amortizaciones element : consultalist) {
							if(!new Long(1L).equals(element.getNumeroRecibo())  ){
								if(!new Long(consultalist.size()).equals(element.getNumeroRecibo()) ){
									if(new Double(0.0).equals(element.getExtra())){
										mensualidadAmortizacion = element.getAmortizacion()+element.getExtra()+element.getInteres()+element.getIva();
										break;
									}
								}
						    }
						}
						VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
						Cotizaciones cotizaciones = (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
						mensualidadCotizacion = cotizaciones.getMensualidad();
						
						mensualidadDiferencia = mensualidadAmortizacion -  mensualidadCotizacion;
						mensualidadDiferencia =Math.abs(mensualidadDiferencia); 
						
						if(mensualidadDiferencia > 1){
							forma.setMensajeBloqueoExpediente("Existe defecto en tabla de amortización");
						}else{
							RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
							validacionExpedienteManejador.ejecutarEnvioFormatoPago(idProsOper, forma.getIdUsr());
							forma.setEnFormalizacion(true);
							tiempo.imprimirConTiempos();
						}
						
					}else{
						RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
						validacionExpedienteManejador.ejecutarEnvioFormatoPago(idProsOper, forma.getIdUsr());
						forma.setEnFormalizacion(true);
						tiempo.imprimirConTiempos();
					}
					
				
				
				} else {
				 	forma.setMensajeValidacionPld(validacionPld);
				}
			}
			

		}
			
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.SiafaBaseAction#postOperacion(finanmadrid.forms.BaseForm, javax.servlet.http.HttpSession, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ConsultaDocumForm forma = (ConsultaDocumForm) baseForm;
		Long idProsOper = Parser.mkLong(forma.getIdProsOper());
		
		
		/////////////////BLOQUE PARA CONSULTA MASIVA
////		 
//		List<SqlProspectoOperaciones> listaProspectoOperaciones = null;
//		List<DocumentumBean> lstDocumWW = null;
//		CatUsuarios catUsuarios = new CatUsuarios(); 
//		catUsuarios.setIdUsuario(2686L);
//		catUsuarios.setUsuario("SOPORTEPRO");
//		
//		ConsultaDocumentosSqlFilter filter = new ConsultaDocumentosSqlFilter();
//		listaProspectoOperaciones = (List<SqlProspectoOperaciones>) filterService.findBySqlFilter(filter);
//		int conta= 0;
//		
//		int contaREGI_C= 0;
//		int contaREGI_I= 0;
//		int contaREGI_SE= 0;
//		int contaREGI_D= 0;
//		int contaREGI_N= 0;
//		int contaREGI_S= 0;
//		int contaREGI_BU= 0;
//		
//		
//		for (SqlProspectoOperaciones element : listaProspectoOperaciones) {
//			
//			try {
//				lstDocumWW = expedientesManejador.consultarExpedientes(element.getIdProsOper().toString(), element.getRfc(), catUsuarios);
//				
//			} catch (Exception e) {
//				System.out.println("solicitud "+element.getIdProsOper()+" contaREGI_C:"+contaREGI_C+" contaREGI_I:"+contaREGI_I+" contaREGI_SE:"+contaREGI_SE+" contaREGI_D:"+contaREGI_D+" contaREGI_N:"+contaREGI_N+" contaREGI_S:"+contaREGI_S+" contaREGI_BU:"+contaREGI_BU+"\n");
//				continue;
//			}
//			
//			contaREGI_C= 0;
//			contaREGI_I= 0;
//			contaREGI_SE= 0;
//			contaREGI_D= 0;
//			contaREGI_N= 0;
//			contaREGI_S= 0;
//			contaREGI_BU= 0;
//			conta =0;
//			for (DocumentumBean documentumBean : lstDocumWW) {
//				conta++;
//				if(documentumBean.getCategoria().equals("REGI_C")){
//					if(contaREGI_C == 0){
//						contaREGI_C++; 
//					}
//				}else if(documentumBean.getCategoria().equals("REGI_I")){
//					if(contaREGI_I == 0){
//						contaREGI_I++; 
//					}
//				}else if(documentumBean.getCategoria().equals("REGI_SE")){
//					if(contaREGI_SE == 0){
//						contaREGI_SE++; 
//					}
//				}else if(documentumBean.getCategoria().equals("REGI_D")){
//					if(contaREGI_D == 0){
//						contaREGI_D++; 
//					}
//				}else if(documentumBean.getCategoria().equals("REGI_N")){
//					if(contaREGI_N == 0){
//						contaREGI_N++; 
//					}
//				}else if(documentumBean.getCategoria().equals("REGI_S")){
//					if(contaREGI_S == 0){
//						contaREGI_S++; 
//					}
//				}else if(documentumBean.getCategoria().equals("REGI_BU")){
//					if(contaREGI_BU == 0){
//						contaREGI_BU++; 
//					}
//				}
//					
//				if(lstDocumWW.size() == conta ){
//					if(((contaREGI_C + contaREGI_I + contaREGI_SE + contaREGI_D + contaREGI_N + contaREGI_S + contaREGI_BU)< 7) ){
//						System.out.println("solicitud "+documentumBean.getContrato()+" contaREGI_C:"+contaREGI_C+" contaREGI_I:"+contaREGI_I+" contaREGI_SE:"+contaREGI_SE+" contaREGI_D:"+contaREGI_D+" contaREGI_N:"+contaREGI_N+" contaREGI_S:"+contaREGI_S+" contaREGI_BU:"+contaREGI_BU+"\n");
//					}					
//				}
//			}
//		}
//		System.out.println("Fin del ciclo");
		
		///////////////////
		
//		List<DocumentumBean> lstDocum = null;
		cargarCombo(forma);
//		obtenerLeyendaControlExpediente(forma, forma.getNumeroContrato(), forma.getIdProsOper());
		forma.setMensajeBloqueoExpediente(validacionExpedienteManejador.obtenerLeyendaControlExpediente(forma.getNumeroContrato(), forma.getIdProsOper()));
		
		// obtiene los documentos
		
		if(forma.getCliente() != null) {
			List<DocumentumBean> lstDocum = null;
			
			CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
			if("ACTIVO".equals(catParametrosExpedientes.getValor())){
			
				List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
				if(!fmatFtExpedienteCibancoLista.isEmpty()) {
					lstDocum = expedientesManejador.consultarExpedientesCiBanco(forma.getIdProsOper(), forma.getCliente().getRfc(), forma.getUser());
				}else{
					lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper(), forma.getCliente().getRfc(), forma.getUser());
				}
			
			}else {
				lstDocum = expedientesManejador.consultarExpedientes(forma.getIdProsOper(), forma.getCliente().getRfc(), forma.getUser());
				
			}
			 	
			 	
			 	Collections.sort(lstDocum);
			 	
			 	setearRevisado(lstDocum);
				
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_VALIDAR_AVALES_DOCUMENTOS);
				if("ACTIVO".equals(catParametros.getValor())){
					
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) 
					siafaManejador.findByProperties(VwConsultaAvales.class , "id.idProsOper = ? and id.statusActivo = 'S' ",Parser.mkLong(forma.getIdProsOper()));

					if(vwAvalesProspectoList.isEmpty()){
						forma.setControlValidaExpedientes(validacionExpedienteManejador.validarExpedientes(lstDocum));
					}else{
						forma.setControlValidaExpedientes(validacionExpedienteManejador.validarExpedientesAvales(lstDocum));
					}
					
				}else{
					forma.setControlValidaExpedientes(validacionExpedienteManejador.validarExpedientes(lstDocum));
					
				}
				
				
				if(forma.getIdProsOper() != null){
					Operaciones ope = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
					String contrato = "S/N";
					if(ope!=null) {
						forma.setNumeroContrato(ope.getNumeroContrato());
					} else {
						forma.setNumeroContrato(contrato);
					}
				}
				
				request.setAttribute("NOMBRE", Decora.getFullName(forma.getCliente()));
				request.setAttribute("CONTRATO", forma.getIdProsOper());
				request.setAttribute("idProsOper", forma.getIdProsOper());
			
				if(lstDocum != null && !lstDocum.isEmpty()) {
					
					Long perfilUsuario = 0L;
					List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
					if(!relUsuarioPerfiles.isEmpty()) {
						for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
							if(element != null) {
								if(element.getId()!= null) {
									if(element.getId().getCatPerfiles() != null) {
										if(element.getId().getCatPerfiles().getCvePerfil() != null) {
											perfilUsuario = element.getId().getCatPerfiles().getCvePerfil();
										}
									}
								}
							}
						}
					}
					
					forma.setListFormateado(expedientesManejador.obtenerListaFormateadaDocumentos(lstDocum,perfilUsuario));
				}
				
				if (lstDocum == null || lstDocum.size() <= 0) {
					request.setAttribute("MSG", "No Existen Registros para Mostrar");
					request.setAttribute("WS_DOCVIEW", "");
				} else {
					request.setAttribute("MSG", "");
				}
			
		} else {
				request.setAttribute("MSG", "");
		}
		
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
		forma.setControlProspectoPuc("NO_EXISTE_ID_PUCBUC");
		if(vwClientesProspecto != null){
			if(vwClientesProspecto.getIdPersona() != null){
				Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
				if(fisicas!=null){
					if(fisicas.getIdPuc()!=null){
						forma.setControlProspectoPuc("EXISTE_ID_PUCBUC");
					}
				}
			}
			
		}
		
		String mostrarExpedienteMultiEmpresa =  "";
		CatParametros catParametrosExpedientes = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
		if("ACTIVO".equals(catParametrosExpedientes.getValor())){
		
			List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(!fmatFtExpedienteCibancoLista.isEmpty()) {
				mostrarExpedienteMultiEmpresa = "Servidor de Expedientes MultiEmpresa";
			}else {
				mostrarExpedienteMultiEmpresa= "";
			}
		}else {
			mostrarExpedienteMultiEmpresa= "";
		}	
		
		forma.setMensajeServidorExpedientes(mostrarExpedienteMultiEmpresa);
		
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.LEYENDA_PROVEEDOR_AUTO);
		if("ACTIVO".equals(catParametros.getValor())){
			if(forma.getIdProsOper() != null) {
				if(!"".equals(forma.getIdProsOper())) {
					
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
					if(vwProsVehiculoCotizacion.getCotizaciones() != null) {
						RelPagoProveedor relPagoProveedor = (RelPagoProveedor) siafaManejador.findUniqueByProperties(RelPagoProveedor.class, "id.residenciaMovtosCotizacion.id.cotizaciones.idCotizacion = ? and id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),1L);
						CatProveedores catProveedores = (CatProveedores) siafaManejador.findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", relPagoProveedor.getId().getCatProveedores().getIdProveedor());
						CatBancos catBancos = (CatBancos) siafaManejador.findUniqueByProperties(CatBancos.class, "idBanco = ? ", catProveedores.getCatBancos().getIdBanco());
						forma.setCuentaCompletaAuto(catProveedores.getNombre()+" || "+catProveedores.getNumCuenta()+" || "+catBancos.getDescripcion()+" || "+catProveedores.getProvRfc());
					}
				}
			}
		}
		
		forma.setMostrarAgencia(false);
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		if(!relUsuarioPerfiles.isEmpty()) {
			for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
				if(element != null) {
					if(element.getId()!= null) {
						if(element.getId().getCatPerfiles() != null) {
							if(element.getId().getCatPerfiles().getCvePerfil() != null) {
								if(SiafaConstantes.ASESOR_FMM.equals(element.getId().getCatPerfiles().getCvePerfil()) || SiafaConstantes.PERFIL_FORMALIZADOR.equals(element.getId().getCatPerfiles().getCvePerfil()) ) {
									forma.setMostrarAgencia(true);
								}
							}
						}
					}
				}
				
				
			}
			
		}
		
		
		
	}
	
	private boolean validacionEnFormalizacion(final Long idStatusFormatopago) throws FinanMadridException {
		try {
			return !(SiafaConstantes.ESTATUS_SOLICITUD_SA.equals(idStatusFormatopago) || SiafaConstantes.ESTATUS_SOLICITUD_AN.equals(idStatusFormatopago));
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar estatus solicitud");
		}
		
	}

	
	/**
	 * Metodo observado por SerializadorProcesosAOP
	 * 
	 * @param idDoc
	 * @param nombreArchivo
	 * @param usuario
	 * @param response
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void descargar(String idDoc,String nombreArchivo, CatUsuarios usuario, HttpServletResponse response, Long idProsOper) throws FinanMadridException, ValidationException, ProcesosException {
		ProcesosActivos procesoActivo = null;
		try {
			try {	
				procesoActivo = procesosActivosManejador.guardarInicioProceso(ProcesoNegocio.DESCARGA_ARCHIVO.getId(), idDoc,  usuario.getIdUsuario());
				Expediente expediente = null;			
				RegistroTiempos tiempo = new RegistroTiempos("DESCARGA_DOCUMENTO_","WS");

				CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
				if("ACTIVO".equals(catParametros.getValor())){
					List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(!fmatFtExpedienteCibancoLista.isEmpty()) {
						expediente = expedientesManejador.descargarExpedienteCiBanco(idDoc, usuario,nombreArchivo);
					}else {
						expediente = expedientesManejador.descargarExpediente(idDoc, usuario);
					}
					
				}else {
					expediente = expedientesManejador.descargarExpediente(idDoc, usuario);
					
				}	
				
				Double tamanioArchivoDown = subirResponseArchivo(nombreArchivo, expediente.getContenido(), response, expediente.getExtension());
				
				tiempo.setSizeFile(tamanioArchivoDown);
				tiempo.imprimirConTiempos();
			
			} finally {
				if (procesoActivo != null) { 
					procesosActivosManejador.guardarFinalizarProceso(procesoActivo.getId());
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al descargar documento");

		}
	}
	
	/**
	 * P
	 * @param archivo
	 * @param cliente
	 * @param idCatExpedientes
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private String cargarDocumento(FormFile archivo, Long idProsOper, String rfc, Long idCatExpedientes, CatUsuarios usuario) throws FinanMadridException, ValidationException {
		try {
			RegistroTiempos tiempo = new RegistroTiempos("SUBIR_DOCUMENTO_","WS");
			String mensaje = "";
			
			if(archivo != null) {
				boolean evaluaSeguros = false;
				Long cvePerfil = null;
				CatParametros perfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_SEGUROS_SUBIDA_DOCUMENTUM);
				final String[] perfilesF = perfil.getValor().split(",");
				List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",usuario.getIdUsuario());
				for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
					cvePerfil = element.getId().getCatPerfiles().getCvePerfil();
					for (int i = 0; i < perfilesF.length; i++) {
						// si es verdadero puede ver boton de controlar
						if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
							evaluaSeguros =  true;
						}
					}
				}
				
				boolean evaluaCatego = false;
				CatParametros perfilCatego = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_SUBIR_EXP_POST_VIGENTE);
				final String[] perfilesFcatego = perfilCatego.getValor().split(",");
					for (int i = 0; i < perfilesFcatego.length; i++) {
						if(perfilesFcatego[i].equals(idCatExpedientes.toString())) {
							evaluaCatego =  true;
						}
					}
				
				if(evaluaSeguros && !evaluaCatego) {
					
//					if(evaluaSeguros && !Long.valueOf(2L).equals(idCatExpedientes) && !Long.valueOf(17L).equals(idCatExpedientes)
//							&& !Long.valueOf(108L).equals(idCatExpedientes) && !Long.valueOf(122L).equals(idCatExpedientes)) {	
					
					mensaje = "No se puede guardar el archivo con el tipo de documento seleccionado.";
					
				}else {
						
					if(archivo.getFileName() != null && !Parser.validarNombreArchivo(archivo.getFileName())){
						mensaje = "El archivo tiene nombre con caracteres invalidos";
					}else{
						
						if(SiafaConstantes.GERENTE_CONTABILIDAD.equals(cvePerfil)){
							if("ARCHIVO_SALDOS.pdf".equals(archivo.getFileName()) ||  "ARCHIVO_SALDOS_COMPLEMENTO.pdf".equals(archivo.getFileName() )){
								Operaciones operaciones = 
									(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
									List<FmatfTSaldosDevoluciones> consultaBitacoralist = (List<FmatfTSaldosDevoluciones>) 
									siafaManejador.findByProperties(FmatfTSaldosDevoluciones.class,"operaciones.idOper = ?",operaciones.getIdOper());	
									try {
										SMTPTempPLD smtp = new SMTPTempPLD();
										String direccion= "itinajeros@finanmadrid.com.mx";
										String [] ccp = {"salejandro@finanmadrid.com.mx","maguirre@finanmadrid.com.mx"};
										
//										for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
//											smtp.sendSaldosAfavorCobra(
//													"Creditos con saldo a favor Por Validar"
//													, direccion
//													, ccp
//													, null
//													, null
//													, false
//													, null
//													, null
//													, "Nombre: "+element.getNombre()+" "+element.getPaterno()+" "+element.getMaterno()+" Contrato: "+element.getOperaciones().getNumeroContrato()+" Saldo a Favor: "+Parser.toMoneda(element.getSaldoAfavor())
//													, ""
//													, null
//													, new Long(0L));
//										}
										
										for (FmatfTSaldosDevoluciones element : consultaBitacoralist) {
											if(SiafaConstantes.NOTIFICADO.equals(element.getFmatfTestatusSaldos().getIdEstatusSaldos())){
												element.setFmatfTestatusSaldos(new FmatfTestatusSaldos(SiafaConstantes.POR_VALIDAR));
												siafaManejador.guardar(element);
											}
										}
											
									} catch (Exception e) {
										e.printStackTrace();
									}
							}
								
						}
						
						log.info(idProsOper+"_"+usuario.getUsuario()+"_SUBIR_DOCUMENTO",ProcesosLog.IMPRIMIR_XML);
						
						CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
						if("ACTIVO".equals(catParametros.getValor())){
							List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class
									, "prospectoOperaciones.idProsOper = ? ",idProsOper);
							
							if(!fmatFtExpedienteCibancoLista.isEmpty()) {
								expedientesManejador.guardarExpedienteCibanco(idProsOper+"", 
										rfc, archivo.getFileName(), archivo.getInputStream(),idCatExpedientes,usuario,archivo.getFileSize());							
							}else {
								expedientesManejador.guardarExpediente(idProsOper+"", 
										rfc, archivo.getFileName(), archivo.getInputStream(),idCatExpedientes,usuario,archivo.getFileSize());							
							}
						}else{
							expedientesManejador.guardarExpediente(idProsOper+"", 
									rfc, archivo.getFileName(), archivo.getInputStream(),idCatExpedientes,usuario,archivo.getFileSize());							
						}
			
					}
					
				}
				
				tiempo.setSizeFile(archivo.getFileSize());
			}
			
			tiempo.imprimirConTiempos();
			
			return mensaje;
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar documento");
		}
	}
	
	
	/** 
	 * carga el combo de documentos
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void cargarCombo(ConsultaDocumForm forma)throws FinanMadridException {
		try {
			
			String where = "idCatExpedientes is not null and idCatExpedientes != 24 ";
			String proyeccion = "model.idCatExpedientes, model.descripcion";
			List<FmatfTCatExpedientes> lista = (List<FmatfTCatExpedientes>) siafaManejador.consultarConProyeccionYwhere(proyeccion, where, FmatfTCatExpedientes.class);
			forma.getListTipoDocumento().add(new FmatfTCatExpedientes(0L, "  --- Seleccionar ---  "));
			forma.getListTipoDocumento().addAll((List<FmatfTCatExpedientes>)lista);
			
			if(forma.getIdProsOper() != null) {

				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
				if(operaciones!=null) {
					if(operaciones.getFmatfTCatValidaExpediente()!= null) {
						FmatfTCatValidaExpediente fmatfTCatValidaExpediente = (FmatfTCatValidaExpediente) siafaManejador.findUniqueByProperties(FmatfTCatValidaExpediente.class, "idValidaExpediente = ? ", operaciones.getFmatfTCatValidaExpediente().getIdValidaExpediente());
						forma.setMensajeExpedienteValido(fmatfTCatValidaExpediente.getDescripcion());
					} else {
						forma.setMensajeExpedienteValido(""+NumeracionTipoValidarExpedientes.EXPEDIENTE_NO_VALIDADO);
					}
				} else {
					forma.setMensajeExpedienteValido(""+NumeracionTipoValidarExpedientes.EXPEDIENTE_NO_VALIDADO);
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar combo");
		}
	}
	
	private void setearRevisado(List<DocumentumBean> lstDocum)throws FinanMadridException {
		try {			
			if(!lstDocum.isEmpty()) {
			 	for (DocumentumBean element : lstDocum) {
			 		
					FmatfTexpedienteRevisado catExpedientes =(FmatfTexpedienteRevisado) siafaManejador.findUniqueByProperties(FmatfTexpedienteRevisado.class, "idDoc = ?", Parser.mkLong(element.getId()));
					if(catExpedientes != null) {
						if(catExpedientes.getIdDoc() != null) {
							if(Parser.mkLong(element.getId()).equals(catExpedientes.getIdDoc())) {
								element.setRevisado(catExpedientes.getRevisado());
							}							
						}
					}
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "setearRevisado");
		}
	}
	
	/**
	 * regresa  
	 * @param categoria
	 * @return
	 * @throws FinanMadridException
	 */
	private String consultarCategoria(String categoria)throws FinanMadridException {
		try {			
			String claveCategoria="";
			
			if(categoria.equals("CONTRATO_FACTURAS")) {
				claveCategoria = "REGI_C";
			}else if(categoria.equals("SEGUROS")) {
				claveCategoria = "REGI_SE";
			}else if(categoria.equals("LOCALIZADORES")) {
				claveCategoria = "REGI_LO";
			}else if(categoria.equals("IDENTIFICACION_TITULAR")) {
				claveCategoria = "REGI_I";
			}else if(categoria.equals("COMPROBANTE_DOMI_TITULAR")) {
				claveCategoria = "REGI_D";
			}else if(categoria.equals("INGRESOS")) {
				claveCategoria = "REGI_N";
			}else if(categoria.equals("SOLICITUD")) {
				claveCategoria = "REGI_S";
			}else if(categoria.equals("BURO")) {
				claveCategoria = "REGI_BU";
			}else if(categoria.equals("CARATULA_AUTORIZACION")) {
				claveCategoria = "REGI_CA";
			}else if(categoria.equals("ESTUDIO_SOCIOECONOMICO")) {
				claveCategoria = "REGI_ES";
			}else if(categoria.equals("FORMATO_CARS")) {
				claveCategoria = "REGI_FC";
			}else if(categoria.equals("ACTA")) {
				claveCategoria = "REGI_AC";
			}else if(categoria.equals("RFC")) {
				claveCategoria = "REGI_RFC";
			}else if(categoria.equals("ESTADOS_FINANCIEROS")) {
				claveCategoria = "REGI_EF";
			}else if(categoria.equals("DECLARACIONES")) {
				claveCategoria = "REGI_DE";
			}else if(categoria.equals("DICTAMINADOS")) {
				claveCategoria = "REGI_DI";
			}else if(categoria.equals("FORMATO_PAGO")) {
				claveCategoria = "REGI_FP";
			}else if(categoria.equals("VERIFICACION")) {
				claveCategoria = "REGI_V";
			}else if(categoria.equals("ACUSE_ENTREGA")) {
				claveCategoria = "REGI_ACU";
			}else if(categoria.equals("OTRO_DOCUMENTO")) {
				claveCategoria = "REGI_O";
			}else if(categoria.equals("PLD")) {
				claveCategoria = "REGI_PLD";
			}else if(categoria.equals("FACT_LOCALIZADOR")) {
				claveCategoria = "REGI_FACTLOCALIZAD";
			}else if(categoria.equals("CALIDAD_DE_DATOS")) {
				claveCategoria = "REGI_CALIDAD";
			}else if(categoria.equals("IDENTIFICACION_AVAL")) {
				claveCategoria = "REGI_I_AVAL";
			}else if(categoria.equals("COMPROBANTE_DOMI_AVAL")) {
				claveCategoria = "REGI_D_AVAL";
			}
			return claveCategoria;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "consultarCategoria");
		}
	}
	
	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}

	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}

	public void setValidacionExpedienteManejador(ValidacionExpedienteService validacionExpedienteManejador) {
		this.validacionExpedienteManejador = validacionExpedienteManejador;
	}

	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}
	
	public void setPucBucWsManejador(PucBucWsManejador pucBucWsManejador) {
		this.pucBucWsManejador = pucBucWsManejador;
	}
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}
	
}