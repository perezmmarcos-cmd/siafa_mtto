
package finanmadrid.actions.calidad;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.sc.ServerClientException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.ModuloCredito;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.calidad.CalidadDatosManejador;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.calidad.CalidadEstatusForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.calidad.CalidadDatosSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTCalidadBitacora;
import finanmadrid.persistencia.pojo.FmatfTCatStatusCalidad;
import finanmadrid.persistencia.pojo.SqlCalidadDatos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.DatosClientePucResp;
import finanmadrid.persistencia.pojo.pucBuc.TokenPucRes;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.mail.SMTPTempPLD;

public class CalidadEstatusAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CalidadEstatusAction.class);
	
	protected FilterService filterService;
	private PucBucWsManejador  pucBucWsManejador;
	private ServerClientLocator serverClientLocator;
    private CalidadDatosManejador calidadDatosManejador;

	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CalidadEstatusForm forma = (CalidadEstatusForm) form;
		log.info(forma.getUsr() +": CalidadEstatusAction..");
	}
	
	@SuppressWarnings("unchecked")
	public void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		CalidadEstatusForm forma = (CalidadEstatusForm) form;
		log.info(forma.getUsr() +": CalidadEstatusAction..");
		
		Long contadorErrores = SiafaConstantes.CERO_LONG;
		if(new Long(SiafaConstantes.CALIDAD_APROBADO).equals(forma.getComboEstatusCalidad())){
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", forma.getIdProsOper());
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			
			CatParametros catParametrosA = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_PUC_BUC);
			if("ACTIVO".equals(catParametrosA.getValor())){
			     //////////////////////////////////////////PUC_BUC
				CatParametros catParametrosAsesor = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);
				if(catParametrosAsesor.getValor() != null){
					TokenPucRes token=null;
					try {
						token = pucBucWsManejador.generarToken();
					} catch (ServerClientException e) {
						contadorErrores++;
						e.printStackTrace();
					}
					if(token == null){
						forma.setMensajePuc("La Puc Buc no tiene activo el servicio de comunicacion...");
						contadorErrores++;
					}
					if(token.getToken() == null){
						forma.setMensajePuc("La Puc Buc no tiene activo el servicio de comunicacion...");
						contadorErrores++;
					}
					if(token!= null /*&& token.getCodigo().intValue()==0 */&& token.getToken() != null ){
						
						Map<String,String> parametrosMap = new HashMap<String,String>();
						parametrosMap.put("IdProsOper",forma.getIdProsOper().toString());
						parametrosMap.put("token", token.getToken());
						parametrosMap.put("idUsuario", catParametrosAsesor.getValor() );//85986
						parametrosMap.put("banderaProp", "false");
						
						DatosClientePucResp respuesta;
						try {
							respuesta = pucBucWsManejador.consultarCliente(parametrosMap, token.getToken());
							if(respuesta.getResult().isEmpty()){
								DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),forma.getIdProsOper().toString(),"PROSPECTO_INSERT");
								if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
										if(new Integer(101).equals(resultadoAlta.getError().getCode())){
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
											contadorErrores++;
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
											contadorErrores++;
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
											contadorErrores++;
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
											contadorErrores++;
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
											contadorErrores++;
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
											contadorErrores++;
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
											contadorErrores++;
											forma.setMensajePuc(resultadoAlta.getError().getMessage());
										}
								}							
							}else{
								
								DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),forma.getIdProsOper().toString(),"PROSPECTO_UPDATE");
								if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
										if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
											if(new Integer(101).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(406).equals(resultadoAlta.getError().getCode())){
												forma.setMensajePuc(resultadoAlta.getError().getMessage());
											}
									}
								}
								forma.setMensajePuc("La persona de la solicitud "+forma.getIdProsOper()+" ya se encuentra en la PUC BUC  ");
								
							}
						
						
						} catch (ServerClientException e) {
							e.printStackTrace();
						}
						

						
						
					}
				}else{
					contadorErrores++;
					forma.setMensajePuc("Favor de ingresar credenciales de la PUC_BUC en el Menu: SIAFA/Personas/Credenciales Puc Buc, NOTIFICAR AL ASESOR COMERCIAL");
				}
				//////////////////////////////////////////PUC_BUC			
			}
		  }
		}
		
		if(contadorErrores < SiafaConstantes.UNO_LONG){
			calidadDatosManejador.guardarEstatusCalidad(forma.getIdProsOper(), forma.getComboEstatusCalidad(), forma.getUser().getIdUsuario());
			
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
			if("ACTIVO".equals(catParametros.getValor())) {
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", forma.getIdProsOper());
				if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
					if(SiafaConstantes.CALIDAD_APROBADO.equals(forma.getComboEstatusCalidad())) {
						forma.setMensajeAprobacion("Liberacion de Aprobacion Final");
					}
				}				
			}
		}
				
		String contratos = ""; 
		String leyeda =  "";
		String asesor="";
		String email = "";
 		if(new Long(SiafaConstantes.CALIDAD_INBOUND).equals(forma.getComboEstatusCalidad())){
 			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			SqlFilter filter = new CalidadDatosSqlFilter(forma.getIdProsOper(),null, null, null, null,ModuloCredito.CALIDAD.getDescripcion(),catParametros.getValor());
			List<SqlCalidadDatos> datosConsultaLista = (List<SqlCalidadDatos>) filterService.findBySqlFilter(filter/*, paginador.getCurrentIndex(), paginador.getPageSize()*/);
			
			for (SqlCalidadDatos element : datosConsultaLista) {
				asesor = element.getAsesor();
				email = element.geteMail();
			}
			FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());

			try {
				SMTPTempPLD smtp = new SMTPTempPLD();
				
				String direccion= email;
				if(reestructuradosActualizar!= null){  
					direccion = "saguirre@finanmadrid.com.mx";
				}
				
				String ccp[] = new String[1];
				
				if(reestructuradosActualizar!= null){  
					//ccp[0] = "eledezma@cibanco.com";
					//ccp[1] = "csantiago@cibanco.com";
					ccp[2] = "dhernandez@finanmadrid.com.mx";
					//ccp[3] = "cobranza@cibanco.com";
				}else {
					//ccp=new String[0];
					ccp[0] = "dhernandez@finanmadrid.com.mx";
				} 
				contratos += "Asesor: "+asesor+" Solicitud: "+forma.getIdProsOper()+"\n";
				leyeda = "Solo falta VERIFICAR datos con tu cliente para la Aprobación Final "+
				"\n\nEstimado Ejecutivo Comercial: "+
				"\n\n\n\nTu folio ha sido aprobado por la parte de análisis, para concluir con el proceso de Calidad de Datos es necesario que el cliente se comunique al teléfono: "+
				"\n\n(01 55)51406900 solicitar a la extensión 4936/4941/4942 "+
				"\n\nen un horario de lunes a viernes de 9:00 a 18:00 horas (hora centro) "+
				"\n\n\n\nIMPORTANTE "+
				"\n\nPara que la llamada sea válida es necesario que el cliente se comunique de al menos UNO de los teléfonos fijos que declaró en la solicitud, domicilio particular o empleo 'NO MóVIL'. "+
				"\n\nEl cliente al momento de comunicarse con nosotros deberá hacernos mención que 'nos llama para la confirmación de información de su crédito automotriz, deberá proporcionar su nombre completo y datos del vehículo del crédito solicitado',";
//				smtp.sendEstatusInbound
//				(contratos
//						, direccion
//						, ccp
//						, null
//						, null
//						, false
//						, null
//						, null
//						, leyeda
//						, ""
//						,null
//						,new Long(0L));
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
		}
		if(contadorErrores >= SiafaConstantes.UNO_LONG){
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(forma.getMensajePuc(),"msg.error"));
			
		}else{
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Calidad de Datos "));
					
		}
		
		
	}	
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CalidadEstatusForm forma = (CalidadEstatusForm) form;
		forma.setListaEstatusCalidad(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatStatusCalidad.class, "idCatStatusCalidad", "descripcion"));
		FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) getSiafaManejador().findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
		if(fmatfTCalidadBitacora!=null){
			forma.setComboEstatusCalidad(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad());
		}
	}

	
	
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setPucBucWsManejador(PucBucWsManejador pucBucWsManejador) {
		this.pucBucWsManejador = pucBucWsManejador;
	}

	public void setCalidadDatosManejador(CalidadDatosManejador calidadDatosManejador) {
		this.calidadDatosManejador = calidadDatosManejador;
	}
	
}