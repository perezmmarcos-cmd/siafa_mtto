package finanmadrid.actions.catalogos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.CargaArchivoErrores;
import org.fmm.sc.ServerClientException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacionDetalle;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.MensualidadService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.amortizador.detalle.DifiereMensualidadLoteService;
import finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionProporcionesService;
import finanmadrid.dominio.amortizador.detalle.metodologias.DifiereMensualidadService;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.cobranza.CobranzaConsultasService;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.DifiereMensualidadBatchForm;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlSaldosCobranza;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.amortizacion.SqlPlazos;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;
import finanmadrid.persistencia.pojo.pucBuc.Correo;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosClientePucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosContenidoDocPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosDocumentoPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosPersonaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DomiPersona;
import finanmadrid.persistencia.pojo.pucBuc.PaginaWeb;
import finanmadrid.persistencia.pojo.pucBuc.RelacioneWeb;
import finanmadrid.persistencia.pojo.pucBuc.Telefono;
import finanmadrid.persistencia.pojo.pucBuc.TerceroPers;
import finanmadrid.persistencia.pojo.pucBuc.TokenPucRes;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FechaUtil;
import hildebrando.framework.util.file.FileCobra;
import hildebrando.framework.util.pdf.Decode64;

public class DifiereMensualidadBatchAction extends MenuSiafaAction {
	private DifiereMensualidadLoteService  difiereMensualidadLoteManejador;
	private DifiereMensualidadService difiereMensualidadManejador;
	private CobranzaConsultasService cobranzaConsultasManejador;
	private PucBucWsManejador  pucBucWsManejador;
	
	private ConsultasAmortizacionesService consultasAmortizacionesManejador ;
	private MensualidadService mensualidadManejador;
	private AmortizacionService amortizacionManejador;
	private CotizacionesService cotizacionesManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	private AmortizacionProporcionesService amortizacionProporcionesManejador;
	
//	= (MensualidadService) getApplicationContext().getBean("mensualidadManejador");
	
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		DifiereMensualidadBatchForm forma = (DifiereMensualidadBatchForm) form;
		try {
			String nombreArchivo=forma.getArchivoRechazados().getFileName();
			InputStream contenido = forma.getArchivoRechazados().getInputStream(); 
			Long idUsuario =null;
		
		    difiereMensualidadLoteManejador.procesarContratos(nombreArchivo,contenido,idUsuario);
			
			forma.setCargaArchivo((ArchivoCargado) siafaManejador.findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo));
			
			if(forma.getCargaArchivo()!=null)
				forma.setDetalleErroresList( (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getCargaArchivo().getIdCargaArchivo())
						);
			forma.getAttPagErrorescarga().setMaxRows(1000);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		DifiereMensualidadBatchForm forma = (DifiereMensualidadBatchForm) form;
		try {
			
			String pathArchivos =cobranzaConsultasManejador.consultarPathArchivos("PATH_ARCHIVO_COBRA");
			String pathFtp =cobranzaConsultasManejador.consultarPathArchivos("PATH_ARCHIVO_FTP_COBRA");
			
			boolean bCompleto= false;
			String completo =cobranzaConsultasManejador.consultarPathArchivos("LAYOUT_SALDOS_COBRANZA_COMPLETO");
			if(!"".equals(completo))
				bCompleto= true;
			
			int respuesta=0;
			String nombArchivo="";
			
			FileCobra.depura(pathArchivos);
			
			if("Saldo".equals(forma.getArchivo())){
				nombArchivo= "FNMSALDOS.COBRANZA."+ new SimpleDateFormat("yyyyMMdd").format(new Date()) ;
			}else if("Inicial".equals(forma.getArchivo())){
				nombArchivo="FNMCARGAINICIAL.COBRANZA."+ new SimpleDateFormat("yyyyMMdd").format(new Date()) ;
			}else{
				nombArchivo="FNMDEMOGRAFICOSCOBRANZA."+ new SimpleDateFormat("yyyyMMdd").format(new Date()) ;
			}
			
			String nombreArchivoComp  =cobranzaConsultasManejador.
					cargarArchivoCobra(forma.isEnviaFtp(),pathArchivos,pathFtp,new Date(),forma.getArchivo(),bCompleto);
			if(!"".equals(nombreArchivoComp)&& !"ERROR_ARCHIVO".equals(nombreArchivoComp)){
				File archivo = null;
			    FileReader fr = null;
			    BufferedReader br = null;
					try {
						response.setContentType("text/plain");
						response.setHeader("Content-Disposition", "attachment;filename="+nombArchivo+".txt");		
						archivo = new File (nombreArchivoComp);
				         fr = new FileReader (archivo);
				         br = new BufferedReader(fr);

				         // Lectura del fichero
				         String linea;
				         PrintWriter out = response.getWriter();
				         while((linea=br.readLine())!=null)
				        	 out.println(linea);
						out.close();
					} catch (Exception e) {
						Logger.log(Logger.ERROR, "txt: " + e.toString());
					}finally{
						try{                    
				            if( null != fr ){   
				               fr.close();     
				            }                  
				         }catch (Exception e2){ 
				            e2.printStackTrace();
				         }
					}
			}
			if("ERROR_ARCHIVO".equals(nombreArchivoComp)){
				forma.setMensajeExitoProceso("ERROR EN LA GENERACION DE ARCHIVO PARA ENVIO POR FTP");
			}
//			if(respuesta==0)
//				forma.setMensajeExitoProceso("TRANSMISION DE ARCHIVO CORRECTA");
//			else if(respuesta==1)
//				forma.setMensajeExitoProceso("ERROR EN LA TRANSMISION DE ARCHIVO POR FTP");
//			else if(respuesta==2)
//				forma.setMensajeExitoProceso("ERROR EN LA GENERACION DE ARCHIVO PARA ENVIO POR FTP");
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		DifiereMensualidadBatchForm forma = (DifiereMensualidadBatchForm) form;
		try {
			
			String pathArchivos =cobranzaConsultasManejador.consultarPathArchivos("PATH_ARCHIVO_COBRA");
			
			String pathFtp =cobranzaConsultasManejador.consultarPathArchivos("PATH_ARCHIVO_FTP_COBRA");
			int respuesta=0;
			
			boolean bCompleto= false;
			String completo =cobranzaConsultasManejador.consultarPathArchivos("LAYOUT_SALDOS_COBRANZA_COMPLETO");
			if(!"".equals(completo))
				bCompleto= true;
			
			String nombArchivo  =cobranzaConsultasManejador.cargarArchivoCobra(false,pathArchivos,pathFtp,new Date(),"",bCompleto);

//			List datos = (List) lista;
//			String tpersona = (String) req.getSession().getAttribute("Tpersona");
//			Iterator ite = datos.iterator();
			String cadena = "";
			SqlSaldosCobranza peran = new SqlSaldosCobranza();
			
			File archivo = null;
		      FileReader fr = null;
		      BufferedReader br = null;
		      
			response.setContentType("text/plain");
			response.setHeader("Content-Disposition", "attachment;filename= ArchivoSaldos.txt");
				try {
					
					archivo = new File (nombArchivo);
			         fr = new FileReader (archivo);
			         br = new BufferedReader(fr);

			         // Lectura del fichero
			         String linea;
			         PrintWriter out = response.getWriter();
			         while((linea=br.readLine())!=null)
			        	 out.println(linea);
//			        	 cadena = cadena.concat(linea);
//			            System.out.println(linea);
					
					
//					while (ite.hasNext()) {
//						peran = (SqlSaldosCobranza) ite.next();
//						String linea = peran.toString();
//						cadena = cadena.concat(linea);
//					}
//					out.println(cadena);
					out.close();
				} catch (Exception e) {
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}finally{
					try{                    
			            if( null != fr ){   
			               fr.close();     
			            }                  
			         }catch (Exception e2){ 
			            e2.printStackTrace();
			         }
				}
			
			
			if(respuesta==0)
				forma.setMensajeExitoProceso("TRANSMISION DE ARCHIVO CORRECTA");
			else if(respuesta==1)
				forma.setMensajeExitoProceso("ERROR EN LA TRANSMISION DE ARCHIVO POR FTP");
			else if(respuesta==2)
				forma.setMensajeExitoProceso("ERROR EN LA GENERACION DE ARCHIVO PARA ENVIO POR FTP");
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		ajustarFechas( mapping,  form,  request,  response);
	}
	
	protected void ajustarFechas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		DifiereMensualidadBatchForm forma = (DifiereMensualidadBatchForm) form;
		try {
			String nombreArchivo=forma.getArchivoRechazados().getFileName();
			InputStream contenido = forma.getArchivoRechazados().getInputStream(); 
			Long idUsuario =null;
			boolean ajustaContingencia = (forma.getChkModConting() == null ? false : true);
			
			Long idOper = new Long(forma.getTxtContratos());
			int  recibo  = new  Integer( forma.getReciboRecorrer()).intValue();
			int meses = new  Integer( forma.getMesesRecorrer()).intValue();
			
		//Long idOper, int meses, int recibo
			difiereMensualidadManejador.ejecutarDatos(idOper,recibo,meses,ajustaContingencia);
			forma.setMensajeExitoProceso("Contrato procesado");
//			forma.setCargaArchivo((ArchivoCargado) siafaManejador.findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo));
			
//			if(forma.getCargaArchivo()!=null)
//				forma.setDetalleErroresList( (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getCargaArchivo().getIdCargaArchivo())
//						);
//			forma.getAttPagErrorescarga().setMaxRows(1000);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Override
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		@SuppressWarnings("unused")
		DifiereMensualidadBatchForm forma = (DifiereMensualidadBatchForm) form;
		forma.setChkModConting( "");
		forma.setOperacion("Alta");
		forma.setTxtSolicitud("187095");
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}
	
	protected void cancelar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		DifiereMensualidadBatchForm forma = (DifiereMensualidadBatchForm) form;
		
		if(forma.getSubOp()!="validas"){
			Long idOper = new Long(forma.getTxtIdOper());
			forma.setMensajeExitoProceso( generarTablasAmortizacion(idOper,forma.getTxtFechaInicio(),forma.getTxtNumeroRecibo(), forma.getTxtMontoAFinanciar()
					,forma.getSubOp())
					);
		}
//		TokenPucRes token;
//		try {
//			DatosPersonaPucResp resultado=new DatosPersonaPucResp();
//			DatosDocumentoPucResp resultadoDocs = new DatosDocumentoPucResp();
//			DatosContenidoDocPucResp resultadoContenidoDoc = new DatosContenidoDocPucResp();
//			token = pucBucWsManejador.generarToken();
//			Long idUsuario = (long) 11514;
//			if(token!= null && token.getCodigo().intValue()==0){//
//				if("Token".equals(forma.getOperacion())) {
//					forma.setMensajeExitoProceso(token.toString());
//				}
//				if("RecuperaDoc".equals(forma.getOperacion())){
//					String cadena = forma.getTxtSolicitud();
//					String idPUC="172201";//172201/11514
//					String idDoc="";
//					String idUsuario2="92359";
//					String nomArchivo="";
//					String arr[]= {};
//					if(cadena.contains("-"))
//						arr= cadena.split("-");
//					if(arr.length>0){	
//						idPUC=arr[0];
//						idDoc=arr[1];
//						idUsuario2=arr[2];
//						nomArchivo=arr[3];
//					}
//
//					resultadoContenidoDoc=pucBucWsManejador.recuperarDocumento(token.getToken(), 
//							idPUC, idDoc, idUsuario2);
//					if(resultadoContenidoDoc.getError()!=null&&resultadoContenidoDoc.getError().getCode().intValue()!=0){
//						throw new FinanMadridException("Error en consulta de cliente:"+
//								resultadoContenidoDoc.getError().getMessage());
//					}
//					
//					byte[] bytes;
//					if(resultadoContenidoDoc.getError().getCode().intValue() ==0){
//						try {
//							bytes = Decode64.getFileByte(resultadoContenidoDoc.getResult());
//							ServletOutputStream stream = response.getOutputStream();
//							if(nomArchivo.contains(".pdf"))
//								response.setContentType("application/pdf");
//							else if(nomArchivo.contains(".jpg")){
//								response.setContentType("application/jpg");
//							}
//							response.setContentLength(bytes.length);
//							response.setHeader("Content-disposition", "attachment; filename=\"" + nomArchivo);
//							response.addHeader("Content-description", "Event Attendees");
//							
//							stream.write(bytes);
//							stream.flush();
//							stream.close(); 
//							
//						} catch (IOException e) {
//							// TODO Auto-generated catch block
//							e.printStackTrace();
//						}
//					}
//					
//					forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
//					forma.setTxtRespuesta(resultadoDocs.getResult().toString());
//					
//				}
//				if("ConsultaDocs".equals(forma.getOperacion())){
//					resultadoDocs=pucBucWsManejador.consultarDocumentos(token.getToken(),
//							forma.getTxtSolicitud(),idUsuario);
//					if(resultadoDocs.getError()!=null&&resultadoDocs.getError().getCode().intValue()!=0){
//						throw new FinanMadridException("Error en consulta de cliente:"+
//								resultadoDocs.getError().getMessage());
//					}else{
//						forma.setTxtRespuesta(resultadoDocs.getResult().toString());
//					}
//					
//					
//				}
//				if("Consulta".equals(forma.getOperacion())){
//					resultado=pucBucWsManejador.consultarPersona(token.getToken(),
//							forma.getTxtSolicitud());
//					if(resultado== null){
//						Map<String,String> parametrosMap = new HashMap<String,String>();
//						//				parametrosMap.put("token", respuesta.getToken());
//										parametrosMap.put("token", token.getToken());
//										parametrosMap.put("idUsuario", "85986");
//										parametrosMap.put("banderaProp", "false");
//										
//										parametrosMap.put("apellMaterno", "OKVUTEE");
//										parametrosMap.put("apellPaterno", "LUCCRKS");
//										parametrosMap.put("nombre", "KOULJX");
//										parametrosMap.put("fchNac", "09/03/1940");
//						DatosClientePucResp respuesta = pucBucWsManejador.consultarCliente(parametrosMap, token.getToken());
//						forma.setTxtRespuesta(respuesta.getResult().toString());
//					}
//					if(resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
//						throw new FinanMadridException("Error en consulta de cliente:"+
//								 resultado.getError().getMessage());
//					}
//					forma.setMensajeExitoProceso(resultado.getError().getMessage());
//					forma.setTxtRespuesta(generaMensaje(resultado));
//				}
//				if("Alta".equals(forma.getOperacion())){
//					DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),forma.getTxtSolicitud(),"PROSPECTO_INSERT");
//					if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
//						throw new FinanMadridException("Error en consulta de cliente:"+
//								resultadoAlta.getError().getMessage());
//					}
//					forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
//					
//					resultado=pucBucWsManejador.consultarPersona(token.getToken(),
//							forma.getTxtSolicitud());
//					if(resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
//						throw new FinanMadridException("Error en consulta de cliente:"+
//								 resultado.getError().getMessage());
//					}
//					forma.setMensajeExitoProceso(resultado.getError().getMessage());
//					forma.setTxtRespuesta(generaMensaje(resultado));
//				}	
//			}
//		} catch (ServerClientException e) {
//			// TODO Auto-generated catch block
//			forma.setMensajeExitoProceso(e.getMessage());
////			forma.addMessage(e.getMessage());
//			e.printStackTrace();
//		}
			
	}
	
	public String  generarTablasAmortizacion(Long idOper,String pFechaInicio, String sNumReciboPivote, String montoFinanciar,String operacion)  {//"01/09/2021"
		String respuesta="";
		try {
			Date fechaInicio = Parser.mkDate(pFechaInicio);		
			Double tasaBaseInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
			Double tasaIva = 0.16;
			Double importeFinanciado = new Double(montoFinanciar); // 185651.03;
			Double mensualidadSuma=0.0;
			Long numReciboPivote= new Long(sNumReciboPivote);
			
			SqlPlazos plazos = consultasAmortizacionesManejador.consultarPlazos(idOper,fechaInicio);
			Long plazo = plazos.getPlazoRemanente();
			
			SqlDatosOperacion datosOperacion = generaSaldosDetalle( idOper,numReciboPivote );
			
			Double saldoRemante= datosOperacion.getPrincipal() + datosOperacion.getSeguroAuto()
					+ datosOperacion.getSeguroVida() + datosOperacion.getComisionApertura()
					+ datosOperacion.getIvaComisionApertura();
			
			saldoRemante =Math.round(saldoRemante.doubleValue()*100.0)/100.0;
			
//			if(saldoRemante.compareTo(importeFinanciado)!=0){
//				if(Math.abs(saldoRemante-importeFinanciado)>0.01){
//					System.out.println("Saldos no coinciden");
//					throw new FinanMadridException("Error en consulta de cliente, Saldos no coinciden " );	
//				}
//			}
			if("valida".equals(operacion) ){
				respuesta= "EL saldo total del contrato es:"+ saldoRemante;	
			}else{
				datosOperacion.setTasaInteres(tasaBaseInteres);
				datosOperacion.setTasaIva(tasaIva);
				Map<Date,Double> extraordinariosMap = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, fechaInicio);
				Double varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, tasaBaseInteres, tasaIva, extraordinariosMap);
				Double mensualidad = mensualidadManejador.calcularMensualidad(importeFinanciado, plazo, tasaBaseInteres, tasaIva, varianza,0L,0.0);
				System.out.println("Mensualidad previa:" + mensualidad );
				
				List<Amortizaciones> recibosList = amortizacionManejador.generarTablaAmortizacion(idOper, numReciboPivote, fechaInicio, importeFinanciado, mensualidad);			    
				for (Amortizaciones recibo : recibosList) {
			    	mensualidadSuma= recibo.getAmortizacion()+ recibo.getExtra() +recibo.getInteres()+ recibo.getIva();
			    	System.out.println(recibo.getNumeroRecibo() 
							+ "\t" + FechaUtil.getFechaFormateada(recibo.getFechaInicio(), "dd/MM/yyyy") 
							+ "\t" + FechaUtil.getFechaFormateada(FechaUtil.sumarDias(recibo.getFechaFin(), 1), "dd/MM/yyyy") 
							+ "\t" + recibo.getInsoluto()
							+ "\t" + recibo.getAmortizacion()
							+ "\t" + recibo.getExtra()
							+ "\t" + recibo.getInteres()
							+ "\t" + recibo.getIva()
							+ "\t" + mensualidadSuma
							);	
			}
			
//			List<CobrosAmortizacion> lstCobros = (List<CobrosAmortizacion>) findByProperties(CobrosAmortizacion.class, "id.amortizaciones.id.operaciones.idOper = ? and id.amortizaciones.id.numeroRecibo = ? ", idOper, numReciboPivote);
//			if(!lstCobros.isEmpty()){
//				for (CobrosAmortizacion cobrosAmortizacion : lstCobros) {
//					if(cobrosAmortizacion.getAmortizacion().equals(0.0) && cobrosAmortizacion.getInteres().equals(0.0) && cobrosAmortizacion.getIva().equals(0.0)){
//						amortizacionDetalleManejador.eliminar(cobrosAmortizacion);
//					}
//				}
//			}
				
				amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
				
				Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					amortizacionDetalleManejador.guardarTablasAmortizacionCuotaNivelada(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente(),false);
				}else {
					amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente(),false);
				}
				
				 List<FmatfTAmortizacionesDetalle> detalleList = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, recibosList,TipoAmortizacionDetalle.NORMAL_TABLA.getId());
				 for (FmatfTAmortizacionesDetalle recibo : detalleList) {
				    	mensualidadSuma= recibo.getCapital()+recibo.getExtraordinario()+recibo.getInteres()+recibo.getIva();
				    			//recibo.getAmortizacion()+ recibo.getExtra() +recibo.getInteres()+ recibo.getIva();
				    	System.out.println("\t" +recibo.getId().getNumeroRecibo()
				    			+ "\t" + recibo.getId().getIdAccesorio()
				    			+ "\t" + FechaUtil.getFechaFormateada(FechaUtil.sumarDias(recibo.getFechaFin(), 1), "dd/MM/yyyy") 
								+ "\t" + recibo.getInsoluto()
								+ "\t" + recibo.getCapital()
								+ "\t" + recibo.getExtraordinario()
								+ "\t" + recibo.getInteres()
								+ "\t" + recibo.getIva()
								+ "\t" + mensualidadSuma
								);	
				}	
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return respuesta;
	}
	private SqlDatosOperacion generaSaldosDetalle(Long idOper,Long numReciboPivote ) throws FinanMadridException{
		
//		Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, fechaHoy);
		Double tasaBaseInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
		
		
		SqlDatosOperacion datosOperacionCobrados= difiereMensualidadManejador.consultarCapitalCobrado(idOper,numReciboPivote);
		SqlDatosOperacion datosOperacion =  new SqlDatosOperacion(idOper,0.0,0.0,0.0,0.0,0.0);
		SqlDatosOperacion datosOperacionInicial = new SqlDatosOperacion(idOper,0.0,0.0,0.0,0.0,0.0);
		
		Operaciones criterios =(Operaciones )siafaManejador.findById(idOper,Operaciones.class);
		
		VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) 
				siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",criterios.getProspectoOperaciones().getIdProsOper());
				
		
		Double comisionapertura  	=  vwProsAccesoriosFinanciados.getComisionApertura()/(vwProsAccesoriosFinanciados.getIva() +1);
		Double ivaComisionApertura  =comisionapertura*vwProsAccesoriosFinanciados.getIva() ;
		
		datosOperacionInicial.setComisionApertura(comisionapertura);
		datosOperacionInicial.setIvaComisionApertura(ivaComisionApertura);
		datosOperacionInicial.setSeguroAuto(vwProsAccesoriosFinanciados.getSeguroAuto());
		datosOperacionInicial.setSeguroVida(vwProsAccesoriosFinanciados.getSeguroVida());
		
		datosOperacionInicial.setPrincipal(
				vwProsAccesoriosFinanciados.getAuto()+ 
				vwProsAccesoriosFinanciados.getLocalizador()+
				vwProsAccesoriosFinanciados.getGarantiaExtendida()+
				vwProsAccesoriosFinanciados.getAccesorios() + 
				vwProsAccesoriosFinanciados.getAsistenciaIntegral()+
				vwProsAccesoriosFinanciados.getGarantiaEstetica()+
				vwProsAccesoriosFinanciados.getCeroDeducible()+
				vwProsAccesoriosFinanciados.getLlantaRin()+
				vwProsAccesoriosFinanciados.getCarCover()+
				vwProsAccesoriosFinanciados.getOtrosGastos());
		
		datosOperacionInicial.setTasaIva(vwProsAccesoriosFinanciados.getIva());
		datosOperacionInicial.setTasaInteres(tasaBaseInteres);	
		
		SqlReciboIncremento reciboIncremento = difiereMensualidadManejador.consultaIncrementosSeguros(idOper,numReciboPivote);
		
		datosOperacion.setPrincipal(datosOperacionInicial.getPrincipal() - datosOperacionCobrados.getPrincipal());;
		if(reciboIncremento.getMontoAuto()==0.0){
			datosOperacion.setSeguroAuto(datosOperacionInicial.getSeguroAuto() - datosOperacionCobrados.getSeguroAuto());	
		}else{
			datosOperacion.setSeguroAuto(datosOperacionInicial.getSeguroAuto()+reciboIncremento.getMontoAuto() - datosOperacionCobrados.getSeguroAuto());
		}
		if(reciboIncremento.getMontoVida()==0.0){
			datosOperacion.setSeguroVida(datosOperacionInicial.getSeguroVida() - datosOperacionCobrados.getSeguroVida());
		}else{
			datosOperacion.setSeguroVida(datosOperacionInicial.getSeguroVida()+reciboIncremento.getMontoVida() - datosOperacionCobrados.getSeguroVida());
		}
		
		datosOperacion.setComisionApertura(datosOperacionInicial.getComisionApertura() - datosOperacionCobrados.getComisionApertura());
		datosOperacion.setIvaComisionApertura(datosOperacionInicial.getIvaComisionApertura() - datosOperacionCobrados.getIvaComisionApertura());
		
		
		
		Double SaldoInicial =datosOperacionInicial.getPrincipal()
				+ datosOperacionInicial.getSeguroAuto()
				+ datosOperacionInicial.getSeguroVida()
				+ datosOperacionInicial.getComisionApertura()
				+ datosOperacionInicial.getIvaComisionApertura()
				+ reciboIncremento.getMontoAuto()
				+ reciboIncremento.getMontoVida();
		System.out.println("Saldo capital inicial:" +SaldoInicial );
		
		Double totalSaldocobros=datosOperacionCobrados.getPrincipal() + datosOperacionCobrados.getSeguroAuto()+datosOperacionCobrados.getSeguroVida()+
				datosOperacionCobrados.getComisionApertura()+datosOperacionCobrados.getIvaComisionApertura();
		System.out.println("Capital total cobrado: " +totalSaldocobros );
//		System.out.println("Saldos capital cobros:");
//		System.out.println("Total Principal "+datosOperacionCobrados.getPrincipal() 
//				+ " Total seg auto "+datosOperacionCobrados.getSeguroAuto()
//				+" Total seg vida "+datosOperacionCobrados.getSeguroVida()
//				+" total com apert "+datosOperacionCobrados.getComisionApertura()
//				+" total ivacome "+datosOperacionCobrados.getIvaComisionApertura());
		Double saldo= datosOperacion.getPrincipal()
				+ datosOperacion.getSeguroAuto()
				+ datosOperacion.getSeguroVida()
				+ datosOperacion.getComisionApertura()
				+ datosOperacion.getIvaComisionApertura();
		System.out.println("Capital total remanente: " +saldo );
//		System.out.println( "\t" + "principal"+ "\t" + "segAuto"+ "\t" + "segIva"+ "\t" + "Comision"+ "\t" + "IvaComision" + "\t" + "Total saldo");
//		System.out.println( "\t" + datosOperacion.getPrincipal()
//		+ "\t" + datosOperacion.getSeguroAuto()
//		+ "\t" + datosOperacion.getSeguroVida()
//		+ "\t" + datosOperacion.getComisionApertura()
//		+ "\t" + datosOperacion.getIvaComisionApertura()
//		+ "\t" + saldo);
		return datosOperacion;
		
	}
	private String generaMensaje(DatosPersonaPucResp resultado){
		String respuesta=resultado.getResult().toString();
		
		System.out.println("DATOS DE PERSONA:"+ resultado.getResult().toString());
		
		if(resultado.getResult().getDomicilios().size()!=0){
			for(DomiPersona dom :resultado.getResult().getDomicilios()){
				System.out.println("DATOS DE DOMICLIOS:"+ dom.toString());
				respuesta=respuesta+ "\n"+dom.toString();
			}
		}
		if(resultado.getResult().getEmpleo()!=null){
			System.out.println("DATOS DE EMPLEO:"+ resultado.getResult().getEmpleo().toString());
			respuesta=respuesta+ "\n"+resultado.getResult().getEmpleo().toString();
		}
		if(resultado.getResult().getCorreos().size()!=0){
			for(Correo correo :resultado.getResult().getCorreos()){
				System.out.println("DATOS DE CORREOS:"+ correo.toString());
				respuesta=respuesta+ "\n"+correo.toString();
			}
		}
		if(resultado.getResult().getTelefonos().size()!=0){
			for(Telefono tel :resultado.getResult().getTelefonos()){
				System.out.println("DATOS DE TELEFONO:"+ tel.toString());
				respuesta=respuesta+ "\n"+tel.toString();
			}
		}
		
		if(resultado.getResult().getPaginasWeb()!= null&&resultado.getResult().getPaginasWeb().size()!=0){
			for(PaginaWeb pagina :resultado.getResult().getPaginasWeb()){
				System.out.println("DATOS DE PAGINAS WEB:"+ pagina.toString());
				respuesta=respuesta+ "\n"+pagina.toString();
			}
		}
		if(resultado.getResult().getPep()!=null){
			System.out.println("DATOS DE EMPLEO:"+ resultado.getResult().getPep().toString());
		}
		
		if(resultado.getResult().getRelsWeb().size()!=0){
			for(RelacioneWeb relacion :resultado.getResult().getRelsWeb()){
				System.out.println("DATOS DE RELACIONES WEB:"+ relacion.toString());
				respuesta=respuesta+ "\n"+relacion.toString();
			}
		} 
		if(resultado.getResult().getTerceros().size()!=0){
			for(TerceroPers tercero :resultado.getResult().getTerceros()){
				System.out.println("DATOS DE RELACIONES WEB:"+ tercero.toString());
				respuesta=respuesta+ "\n"+tercero.toString(); 
//				if(tercero.getDomicilios().size()!=0){
//					for(DomiPersona dom :tercero.getDomicilios()){
//						System.out.println("DATOS DE DOMICLIOS TERCS:"+ dom.toString());
//						respuesta=respuesta+ "\n"+dom.toString();
//					}
//				}
//				if(tercero.getTelefonos().size()!=0){
//					for(TelefonoTerc tel :tercero.getTelefonos()){
//						System.out.println("DATOS DE DOMICLIOS TERCS:"+ tel.toString());
//						respuesta=respuesta+ "\n"+tel.toString();
//					}
//				}	
//				if(tercero.getCorreos().size()!=0){
//					for(CorreoTerc correoTerc :tercero.getCorreos()){
//						System.out.println("DATOS DE TELEFONOS TERCS:"+ correoTerc.toString());
//						respuesta=respuesta+ "\n"+correoTerc.toString();
//					}
//				}
			}
		}
		return respuesta;
		
	}
	protected double subirResponseArchivo(String nameArchivo, byte[] bytes, HttpServletResponse response, String extension) throws FinanMadridException {
		ServletOutputStream stream = null;
		try {extension="."+extension;
			double tamanioArchivoDown = 0.0;
			stream = response.getOutputStream();
			if(extension.equals(".pdf")){
				response.setContentType("application/pdf");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".docx")){
				response.setContentType("application/docx");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".doc") && extension.equals(".docx")){
				response.setContentType("application/doc");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".tif")){
				response.setContentType("image/tif");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".xlsx") || extension.equals(".xls")){
				response.setContentType("application/vnd.ms-excel");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			if(extension.equals(".jpg")){
				response.setContentType("image/jpg");
				response.setContentLength(bytes.length);
				if(bytes!=null){
					tamanioArchivoDown = Integer.valueOf(bytes.length+"");
				}

			}
			
			response.setHeader("Content-disposition", "attachment; filename=\"" + nameArchivo);
			response.addHeader("Content-description", "Event Attendees");
			stream.write(bytes);
			stream.flush();
			
			return tamanioArchivoDown;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al ejecutar operacioón con expediente");
		} finally {
			if (stream != null) {
				try {
					stream.close();	
				} catch (Exception e2) {
					throw new FinanMadridException(e2, "error.general", "Al liberar memoria de archivo cargado");
				}
				
			}
		}
		
	}
	
	public void setDifiereMensualidadLoteManejador(
			DifiereMensualidadLoteService difiereMensualidadLoteManejador) {
		this.difiereMensualidadLoteManejador = difiereMensualidadLoteManejador;
	}

	public void setDifiereMensualidadManejador(
			DifiereMensualidadService difiereMensualidadManejador) {
		this.difiereMensualidadManejador = difiereMensualidadManejador;
	}
	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}

	public void setPucBucWsManejador(PucBucWsManejador pucBucWsManejador) {
		this.pucBucWsManejador = pucBucWsManejador;
	}

	public void setConsultasAmortizacionesManejador(
			ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setMensualidadManejador(MensualidadService mensualidadManejador) {
		this.mensualidadManejador = mensualidadManejador;
	}

	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setAmortizacionProporcionesManejador(
			AmortizacionProporcionesService amortizacionProporcionesManejador) {
		this.amortizacionProporcionesManejador = amortizacionProporcionesManejador;
	}

	public void setAmortizacionDetalleManejador(
			AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}
	
}
