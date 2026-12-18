package finanmadrid.actions.catalogos;

import hildebrando.framework.util.pdf.Decode64;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.sc.ServerClientException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.AplicacionesIndividualesPucBucForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCredencialesPucBuc;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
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

public class AplicacionesIndividualesPucBucAction extends MenuSiafaAction {
	
	private PucBucWsManejador  pucBucWsManejador;
	
	
	@Override
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		@SuppressWarnings("unused")
		AplicacionesIndividualesPucBucForm forma = (AplicacionesIndividualesPucBucForm) form;
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		@SuppressWarnings("unused")
		AplicacionesIndividualesPucBucForm forma = (AplicacionesIndividualesPucBucForm) form;
	}
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		AplicacionesIndividualesPucBucForm forma = (AplicacionesIndividualesPucBucForm) form;

		
		if("ConsultarPersona".equals(forma.getSubOp())){
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) pucBucWsManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getTxtSolicitud()));
			Fisicas fisicas = (Fisicas) pucBucWsManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
			forma.getListaPersona().add(fisicas);
			
		}else if("GuardarPersona".equals(forma.getSubOp())){
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) pucBucWsManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getTxtSolicitud()));
			Fisicas fisicas = (Fisicas) pucBucWsManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
			
			if(forma.getIdActividad()!=null){
				fisicas.setActividad(forma.getIdActividad());
			}
			if(forma.getIdPucBuc()!=null){
				fisicas.setIdPuc(forma.getIdPucBuc());
			}
			siafaManejador.guardar(fisicas);
			forma.setMensajeExitoProceso("Se ha actualizado exitosamente");
		}
		
	}

	
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		AplicacionesIndividualesPucBucForm forma = (AplicacionesIndividualesPucBucForm) form;
		
		TokenPucRes token;
		try {
			DatosPersonaPucResp resultado=new DatosPersonaPucResp();
			DatosDocumentoPucResp resultadoDocs = new DatosDocumentoPucResp();
			DatosContenidoDocPucResp resultadoContenidoDoc = new DatosContenidoDocPucResp();
			token = pucBucWsManejador.generarToken();
			Long idUsuario = null;
			if(token!= null && token.getCodigo().intValue()==0){//
				CatParametros catParametrosB = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);
				if("Token".equals(forma.getOperacion())){
					forma.setTxtRespuesta(token.toString());
					
				}else if("RecuperaDoc".equals(forma.getOperacion())){

					if(catParametrosB.getValor()!= null){
						idUsuario = new Long(catParametrosB.getValor());
						return;
					}

					
					String cadena = forma.getTxtSolicitud();
					String idPUC="172201";//172201/11514
					String idDoc="";
					String idUsuario2="92359";
					String nomArchivo="";
					String arr[]= {};
					if(cadena.contains("-"))
						arr= cadena.split("-");
					if(arr.length>0){	
						idPUC=arr[0];
						idDoc=arr[1];
						idUsuario2=arr[2];
						nomArchivo=arr[3];
					}

					resultadoContenidoDoc=pucBucWsManejador.recuperarDocumento(token.getToken(), 
							idPUC, idDoc, idUsuario2);
					if(resultadoContenidoDoc.getError()!=null&&resultadoContenidoDoc.getError().getCode().intValue()!=0){
						throw new FinanMadridException("Error en consulta de cliente:"+
								resultadoContenidoDoc.getError().getMessage());
					}
					
					byte[] bytes;
					if(resultadoContenidoDoc.getError().getCode().intValue() ==0){
						try {
							bytes = Decode64.getFileByte(resultadoContenidoDoc.getResult());
							ServletOutputStream stream = response.getOutputStream();
							if(nomArchivo.contains(".pdf"))
								response.setContentType("application/pdf");
							else if(nomArchivo.contains(".jpg")){
								response.setContentType("application/jpg");
							}
							response.setContentLength(bytes.length);
							response.setHeader("Content-disposition", "attachment; filename=\"" + nomArchivo);
							response.addHeader("Content-description", "Event Attendees");
							
							stream.write(bytes);
							stream.flush();
							stream.close(); 
							
						} catch (IOException e) {
							e.printStackTrace();
						}
					}
					
					forma.setMensajeExitoProceso(resultadoDocs.getError().getMessage());
					forma.setTxtRespuesta(resultadoDocs.getResult().toString());
					
				}else if("ConsultaDocs".equals(forma.getOperacion())){
					if(catParametrosB.getValor()!= null){
						idUsuario = new Long(catParametrosB.getValor());
					}

					
					resultadoDocs=pucBucWsManejador.consultarDocumentos(token.getToken(),
							forma.getTxtSolicitud(),idUsuario);
					if(resultadoDocs.getError()!=null&&resultadoDocs.getError().getCode().intValue()!=0){
						throw new FinanMadridException("Error en consulta de cliente:"+
								resultadoDocs.getError().getMessage());
					}else{
						forma.setTxtRespuesta(resultadoDocs.getResult().toString());
					}
					
					
				}else if("RecuperaPersona".equals(forma.getOperacion())){
					
					if(catParametrosB.getValor()!= null){
						idUsuario = new Long(catParametrosB.getValor());
					}

					resultado=pucBucWsManejador.consultarPersona(token.getToken(),
							forma.getTxtSolicitud());
					
					if(resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
						throw new FinanMadridException("Error en consulta de cliente:"+
								 resultado.getError().getMessage());
					}
					if(resultado.getError()!=null){
						forma.setMensajeExitoProceso(resultado.getError().getMessage());
						forma.setTxtRespuesta(generaMensaje(resultado));
					}
					
				}else if("Consulta".equals(forma.getOperacion())){
					
						if(catParametrosB.getValor()!= null){
							idUsuario = new Long(catParametrosB.getValor());
						}

						Map<String,String> parametrosMap = new HashMap<String,String>();
						parametrosMap.put("IdProsOper",forma.getTxtSolicitud());
						parametrosMap.put("token", token.getToken());
						parametrosMap.put("idUsuario", catParametrosB.getValor());//85986
						parametrosMap.put("banderaProp", "false");
						
						DatosClientePucResp respuesta = pucBucWsManejador.consultarCliente(parametrosMap, token.getToken());
						forma.setTxtRespuesta(respuesta.getResult().toString());

						if(respuesta.getError()!=null&&respuesta.getError().getCode().intValue()!=0){
						throw new FinanMadridException("Error en consulta de cliente:"+
								 resultado.getError().getMessage());
					}
					forma.setMensajeExitoProceso(respuesta.getError().getMessage());
					
				}else if("Alta".equals(forma.getOperacion())){
					if(catParametrosB.getValor()!= null){
						idUsuario = new Long(catParametrosB.getValor());
					}

					DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),forma.getTxtSolicitud(),"PROSPECTO_INSERT");
					if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
							if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
								if(new Integer(101).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}
						}
					}
					forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
					
//					resultado=pucBucWsManejador.consultarPersona(token.getToken(),forma.getTxtSolicitud());
//					if(resultado.getError()!=null&&resultado.getError().getCode().intValue()!=0){
//						throw new FinanMadridException("Error en consulta de cliente:"+
//								 resultado.getError().getMessage());
//					}
//					forma.setMensajeExitoProceso(resultado.getError().getMessage());
//					forma.setTxtRespuesta(generaMensaje(resultado));
				}else if("Actualizar".equals(forma.getOperacion())){
					if(catParametrosB.getValor()!= null){
						idUsuario = new Long(catParametrosB.getValor());
					}

					DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),forma.getTxtSolicitud(),"PROSPECTO_UPDATE");
					if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
							if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
								if(new Integer(101).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}
						}
					}
					forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
					
				}else if("Cliente".equals(forma.getOperacion())){
					if(catParametrosB.getValor()!= null){
						idUsuario = new Long(catParametrosB.getValor());
					}

					DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),forma.getTxtSolicitud(),"CLIENTE");
					if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
							if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
								if(new Integer(101).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
									forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
								}
						}
					}
					forma.setMensajeExitoProceso(resultadoAlta.getError().getMessage());
					
				}	
				
				
				
				
				
			}
		} catch (ServerClientException e) {
			e.printStackTrace();
		}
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
	
	public void setPucBucWsManejador(PucBucWsManejador pucBucWsManejador) {
		this.pucBucWsManejador = pucBucWsManejador;
	}

	
}
