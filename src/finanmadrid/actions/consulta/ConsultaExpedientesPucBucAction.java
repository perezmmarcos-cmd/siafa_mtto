package finanmadrid.actions.consulta;

import hildebrando.framework.util.pdf.Decode64;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;
import org.fmm.sc.ServerClientException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.consulta.PucBucDocumentoFormateadoBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.expedientes.ValidacionExpedienteService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ConsultaExpedientePucBucForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTCredencialesPucBuc;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.pucBuc.DatosContenidoDocPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosDocumentoPucResp;
import finanmadrid.persistencia.pojo.pucBuc.ResultDatosDocumento;
import finanmadrid.persistencia.pojo.pucBuc.TokenPucRes;
import finanmadrid.persistencia.servicios.FilterService;

public class ConsultaExpedientesPucBucAction extends MenuSiafaAction {
	
	private PldService pldManejador;
	private ExpedientesService expedientesManejador;
	private ValidacionExpedienteService validacionExpedienteManejador;
	private ProcesosActivosService procesosActivosManejador;
	private PucBucWsManejador  pucBucWsManejador;
	private ServerClientLocator serverClientLocator;
	private FilterService filterService;	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,
			HttpServletRequest request) throws FinanMadridException,
			ValidationException {
		ConsultaExpedientePucBucForm forma = (ConsultaExpedientePucBucForm) form;		
		Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
		forma.setNumeroContrato(operaciones.getNumeroContrato());
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
		forma.setNombreCliente(vwClientesProspecto.getNombreCompletoN());
		
		RegistroTiempos tiempo1 = new RegistroTiempos("DETALLE_OPERACION_EXPEDIENTE_PUC_BUC","CONSULTAR");
		tiempo1.start();

		Long contadorErrores = SiafaConstantes.CERO_LONG;
		List<PucBucDocumentoFormateadoBean> documentosFormatList = new ArrayList<PucBucDocumentoFormateadoBean>();
		TokenPucRes token = null;
		try {
			DatosDocumentoPucResp resultadoDocs = new DatosDocumentoPucResp();
			token = pucBucWsManejador.generarToken();

			if(token == null){
				forma.setMensajeExitoProceso("La Puc Buc no tiene activo el servicio de comunicacion...");
				contadorErrores++;
				return;
			}
			if(token.getToken() == null){
				forma.setMensajeExitoProceso("La Puc Buc no tiene activo el servicio de comunicacion...");
				contadorErrores++;
				return;
			}
			
			CatParametros catParametrosB = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);

			
			if(catParametrosB.getValor() == null){
				forma.setMensajeExitoProceso("Siafa no tiene las credenciales del Asesor Comercia, proporcionadas por PUC BUC ...");
				contadorErrores++;
				return;
			}
			
			
			Long idUsuario = /*(long)11514*/ Long.valueOf(catParametrosB.getValor());
			if(token!= null && token.getCodigo().intValue()==0){
					resultadoDocs=pucBucWsManejador.consultarDocumentos(token.getToken(),
							forma.getIdProsOper().toString()/*"199235"*/,idUsuario);
					
					if(new Integer(250).equals(resultadoDocs.getError().getCode())){
						contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}if(new Integer(101).equals(resultadoDocs.getError().getCode())){
						//contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}else if(new Integer(500).equals(resultadoDocs.getError().getCode())){
						//contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}else if(new Integer(501).equals(resultadoDocs.getError().getCode())){
						contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}else if(new Integer(0).equals(resultadoDocs.getError().getCode())){
						contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}else if(new Integer(301).equals(resultadoDocs.getError().getCode())){
						contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}else if(new Integer(100).equals(resultadoDocs.getError().getCode())){
						contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}else if(new Integer(203).equals(resultadoDocs.getError().getCode())){
						contadorErrores++;
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						return;
					}
					
					if(contadorErrores < SiafaConstantes.UNO_LONG){
						forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
						forma.setTxtRespuesta(resultadoDocs.getResult().toString());
						if(!resultadoDocs.getResult().isEmpty()){
							for (ResultDatosDocumento element : resultadoDocs.getResult()) {
								if(element.getIdDoc()!=null){
									if(element.getIdPUC()!=null){
										if(element.getIdUsuario()!=null){
											if(element.getNombreArchivo()!=null){
												PucBucDocumentoFormateadoBean pucBucDocumentoFormateadoBean = new PucBucDocumentoFormateadoBean();	
												pucBucDocumentoFormateadoBean.setIdDoc(element.getIdDoc());
												pucBucDocumentoFormateadoBean.setIdPuc(element.getIdPUC());
												pucBucDocumentoFormateadoBean.setIdUsuario(element.getIdUsuario());
												pucBucDocumentoFormateadoBean.setNombredocumento(element.getNombreArchivo());
												pucBucDocumentoFormateadoBean.setNombreCategoria(obtenerNombreCategoria(element.getCveDocumento()));
												documentosFormatList.add(pucBucDocumentoFormateadoBean);
											}
										}	
									}	
								}
							}
						}
						forma.setListaFormateadaPucBuc(documentosFormatList);
					}
					
			}
		} catch (ServerClientException e) {
			e.printStackTrace();
		}
		tiempo1.detener();
		tiempo1.imprimir();
	}
	
	
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) 
	throws FinanMadridException,ValidationException {		
		ConsultaExpedientePucBucForm forma = (ConsultaExpedientePucBucForm) form;
		ServletOutputStream stream =null;
		
		RegistroTiempos tiempo1 = new RegistroTiempos("DETALLE_OPERACION_EXPEDIENTE_PUC_BUC","CONSULTAR");
		tiempo1.start();
		
		byte[] bytes;

		try {
				TokenPucRes token;
				DatosContenidoDocPucResp resultadoContenidoDoc = new DatosContenidoDocPucResp();
				token = pucBucWsManejador.generarToken();

				String idPUC="";
				String idDoc="";
				String idUsuario2="";
				String nomArchivo="";
				idPUC =forma.getIdPucParametro();
				idDoc= forma.getIdDocParametro();
				idUsuario2 = forma.getIdUsuarioParametro();
				nomArchivo= forma.getNombredocumentoParametro();

				resultadoContenidoDoc=pucBucWsManejador.recuperarDocumento(token.getToken(), 
						idPUC, idDoc, idUsuario2);
				if(resultadoContenidoDoc.getError()!=null&&resultadoContenidoDoc.getError().getCode().intValue()!=0){
					throw new FinanMadridException("Error en consulta de cliente:"+
							resultadoContenidoDoc.getError().getMessage());
				}
				
				if(resultadoContenidoDoc.getError().getCode().intValue() ==0){
					try {
						bytes = Decode64.getFileByte(resultadoContenidoDoc.getResult());
						stream = response.getOutputStream();
						if(nomArchivo.contains(".pdf")){
							response.setContentType("application/pdf");
						}else if(nomArchivo.contains(".jpg")){
							response.setContentType("image/jpg");
						}else if(nomArchivo.contains(".docx")){
							response.setContentType("application/docx");
						}else if(nomArchivo.contains(".doc")){
							response.setContentType("application/doc");
						}else if(nomArchivo.contains(".tif")){
							response.setContentType("image/tif");
						}else if(nomArchivo.contains(".xlsx")){
							response.setContentType("application/vnd.ms-excel");
						}else if(nomArchivo.contains(".xls")){
							response.setContentType("application/vnd.ms-excel");
						}
						response.setContentLength(bytes.length);
						response.setHeader("Content-disposition", "attachment; filename=\"" + nomArchivo);
						response.addHeader("Content-description", "Event Attendees");
						stream.write(bytes);
											
					} catch (IOException e) {
						e.printStackTrace();
					}finally{
						try {
							stream.flush();
							stream.close(); 
						} catch (IOException e) {
							e.printStackTrace();
						}
					}
				}
				
		} catch (ServerClientException e) {
			e.printStackTrace();
		}
		
		tiempo1.detener();
		tiempo1.imprimir();
		
		forma.setForward(null);
	}

	 /**
	  * 
	  * @param claveDocumento
	  * @return
	  */
	  private String obtenerNombreCategoria(String claveDocumento){
		  String nombreCategoria = "NA";
		  if("1".equals(claveDocumento)){
			  nombreCategoria = "ACTA CONSTITUTIVA";
			  
		  }else if("2".equals(claveDocumento)){
			  nombreCategoria = "AUTORIZACION LINEA CONTRAPARTE";
			  
		  }else if("3".equals(claveDocumento)){
			  nombreCategoria = "CARTA AUT. CONSULTA BURO CRED";
			  
		  }else if("4".equals(claveDocumento)){
			  nombreCategoria = "CARTA COMPROMISO DEL CLIENTE";
			  
		  }else if("5".equals(claveDocumento)){
			  nombreCategoria = "CARTA DESLINDE RESPONSABILIDAD";
			  
		  }else if("6".equals(claveDocumento)){
			  nombreCategoria = "CARTA INSTRUCCION GENERICA";
			  
		  }else if("7".equals(claveDocumento)){
			  nombreCategoria = "CARTAS INSTRUCCION ESPECIFICAS";
			  
		  }else if("8".equals(claveDocumento)){
			  nombreCategoria = "CCOMPROBANTES DIVERSOS";
			  
		  }else if("9".equals(claveDocumento)){
			  nombreCategoria = "CEDULA FISCAL";
			  
		  }else if("10".equals(claveDocumento)){
			  nombreCategoria = "COMPROBANTE DE DOMICILIO";
			  
		  }else if("11".equals(claveDocumento)){
			  nombreCategoria = "CONTRATO MARCO";
			  
		  }else if("12".equals(claveDocumento)){
			  nombreCategoria = "CTAS P. FISC. Y/O PAIS NO COOP";
			  
		  }else if("13".equals(claveDocumento)){
			  nombreCategoria = "CTO MCO CV DIV EFECTIVO";
			  
		  }else if("14".equals(claveDocumento)){
			  nombreCategoria = "CUESTIONARIO CARS";
			  
		  }else if("15".equals(claveDocumento)){
			  nombreCategoria = "CUMPLIMIENTO";
			  
		  }else if("16".equals(claveDocumento)){
			  nombreCategoria = "CURRIC. ACCIONISTAS PER. FIS";

		  }else if("17".equals(claveDocumento)){
			  nombreCategoria = "DOCUMENTO UNICO";
  
		  }else if("18".equals(claveDocumento)){
			  nombreCategoria = "DICTAMEN JURIDICO";
			  
		  }else if("19".equals(claveDocumento)){
			  nombreCategoria = "DOCUMENTOS OBLIGATORIOS COMP";
			  
		  }else if("20".equals(claveDocumento)){
			  nombreCategoria = "DOCUMENTOS OPCIONALES COMP";
			  
		  }else if("21".equals(claveDocumento)){
			  nombreCategoria = "EDOS.FIN. NO MAYOR A 2 MESES";
			  
		  }else if("22".equals(claveDocumento)){
			  nombreCategoria = "EDOS.FINANCIEROS EJER CURSO";
			  
		  }else if("23".equals(claveDocumento)){
			  nombreCategoria = "EDOS.FINANCIEROS ULT 2 EJER";
			  
		  }else if("24".equals(claveDocumento)){
			  nombreCategoria = "EDOS.FIN.ULT 2 EJER.AUDITADOS";
			  
		  }else if("25".equals(claveDocumento)){
			  nombreCategoria = "FACULTADES DE REPRES LEGALES";
			  
		  }else if("26".equals(claveDocumento)){
			  nombreCategoria = "IDENTIFICACION OFICIAL";
			  
		  }else if("27".equals(claveDocumento)){
			  nombreCategoria = "IDENTIFICACION OFICIAL REPRES";
			  
		  }else if("28".equals(claveDocumento)){
			  nombreCategoria = "PODERES";
			  
		  }else if("29".equals(claveDocumento)){
			  nombreCategoria = "REGISTRO DE CUENTAS";
			  
		  }else if("30".equals(claveDocumento)){
			  nombreCategoria = "REGISTRO FED. CONTRIBUYENTES";
			  
		  }else if("31".equals(claveDocumento)){
			  nombreCategoria = "RELACIONES ANALITICAS DE CTAS";
			  
		  }else if("32".equals(claveDocumento)){
			  nombreCategoria = "REPORTE DE VISITA AL CLIENTE";
			  
		  }else if("33".equals(claveDocumento)){
			  nombreCategoria = "RESULTADO DEL BURO DE CREDITO";
			  
		  }else if("34".equals(claveDocumento)){
			  nombreCategoria = "SOL. LINEA RIESGO AMPLIACION";
			  
		  }else if("35".equals(claveDocumento)){
			  nombreCategoria = "SOLICITUD DERECHOS ARCO";
			  
		  }else if("36".equals(claveDocumento)){
			  nombreCategoria = "SOLICITUD LINEA DE RIESGO";
			  
		  }else if("37".equals(claveDocumento)){
			  nombreCategoria = "TARJETA DE FIRMAS";
			  
		  }else if("38".equals(claveDocumento)){
			  nombreCategoria = "ULT. DECLARACION ANUAL";
			  
		  }else if("39".equals(claveDocumento)){
			  nombreCategoria = "ULT.DECLARACION ANUAL";
			  
		  }else if("40".equals(claveDocumento)){
			  nombreCategoria = "CARS";
			  
		  }else if("41".equals(claveDocumento)){
			  nombreCategoria = "FIRMA ELECTRÓNICA";
			  
		  }else if("42".equals(claveDocumento)){
			  nombreCategoria = "SOLICITUD CLIENTE PUC";
			  
		  }else if("43".equals(claveDocumento)){
			  nombreCategoria = "SOLICITUD DE PLD";
			  
		  }else if("44".equals(claveDocumento)){
			  nombreCategoria = "SOLICITUD CAMBIOS";
			  
		  }else if("45".equals(claveDocumento)){
			  nombreCategoria = "FOTO PROPIETARIO REAL";
			  
		  }else if("46".equals(claveDocumento)){
			  nombreCategoria = "INE Anverso";
			  
		  }else if("47".equals(claveDocumento)){
			  nombreCategoria = "INE Reverso";
			  
		  }else if("48".equals(claveDocumento)){
			  nombreCategoria = "Pasaporte";
			  
		  }else if("49".equals(claveDocumento)){
			  nombreCategoria = "Rostro";
			  
		  }else if("50".equals(claveDocumento)){
			  nombreCategoria = "Comprobante de Autenticación";
			  
		  }else if("51".equals(claveDocumento)){
			  nombreCategoria = "Cédula de Enrolamiento";
			  
		  }else if("52".equals(claveDocumento)){
			  nombreCategoria = "Comprobante de excepciones";
			  
		  }else if("53".equals(claveDocumento)){
			  nombreCategoria = "Comprobante de validación";
			  
		  }else if("54".equals(claveDocumento)){
			  nombreCategoria = "Comprobante de verificación";
			  
		  }else if("55".equals(claveDocumento)){
			  nombreCategoria = "Comprobante de autenticación firmado";
			  
		  }else if("56".equals(claveDocumento)){
			  nombreCategoria = "Cédula de enrolamiento firmada";
			  
		  }else if("57".equals(claveDocumento)){
			  nombreCategoria = "Aviso de datos";
			  
		  }else if("58".equals(claveDocumento)){
			  nombreCategoria = "Comprobate de excepciones firmado";
			  
		  }else if("59".equals(claveDocumento)){
			  nombreCategoria = "Aviso de datos Firmado";
			  
		  }else if("60".equals(claveDocumento)){
			  nombreCategoria = "Comprobante de validación Firmado";
			  
		  }else if("61".equals(claveDocumento)){
			  nombreCategoria = "Comprobante de verificación Firmado";
			  
		  }else if("62".equals(claveDocumento)){
			  nombreCategoria = "CÉDULA PROFESIONAL";
			  
		  }else if("63".equals(claveDocumento)){
			  nombreCategoria = "CARTILLA DEL SERVICIO MILITAR NACIONAL";
			  
		  }else if("64".equals(claveDocumento)){
			  nombreCategoria = "CERTIFICADO DE MATRÍCULA CONSULAR";
			  
		  }else if("65".equals(claveDocumento)){
			  nombreCategoria = "LICENCIA PARA CONDUCIR";
			  
		  }else if("66".equals(claveDocumento)){
			  nombreCategoria = "FORMA MIGRATORIA NO INMIGRANTE (ANTERIORMENTE FM3)";
			  
		  }else if("67".equals(claveDocumento)){
			  nombreCategoria = "FORM MIGRATORIA DE INMIGRACIÓN (ANTERIORMENTE FM2)";
			  
		  }else if("68".equals(claveDocumento)){
			  nombreCategoria = "FORMA TARJETA DE VISITANTE Y RESIDENTE";
			  
		  }else if("69".equals(claveDocumento)){
			  nombreCategoria = "TARJETA DE ACREDITACIÓN QUE EXPIDA LA SECRETARIA DE RELACIONES EXTERIORES A CUERPOS DIPLOMATICOS O CONSULARES";
			  
		  }else if("71".equals(claveDocumento)){
			  nombreCategoria = "AVISO SIN NOTIFICACIÓN FIRMADO";
			  
		  }
		  return nombreCategoria;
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
		public void setFilterService(FilterService filterService) {
			this.filterService = filterService;
		}


}
