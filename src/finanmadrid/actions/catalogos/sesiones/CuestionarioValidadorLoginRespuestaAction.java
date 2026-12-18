package finanmadrid.actions.catalogos.sesiones;

import hildebrando.framework.security.CadenaB64;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.constantes.LoginConstantes.AccesoLogeo;
import finanmadrid.constantes.LoginConstantes.TipoSesion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.catalogos.CuestionarioSesionesForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatAccesoLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatTipoSesion;

public class CuestionarioValidadorLoginRespuestaAction  extends SiafaAction{
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user+": Ingresando a Pantalla de CuestionarioValidadorLoginRespuestaAction..");
			
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
//			request.getSession().setAttribute("ctUsr", catUsuarios);
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",obtenerUsuario(request.getSession()).getIdUsuario(), forma.getIdBitacPreguntas());
			for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
				forma.setPreguntaViaje(element.getFmatfTCatPreguntasSesion().getDescripcion());
			}
			
			forma.setMensajeValidado("");
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CuestionarioSesionesAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward compararRespuestas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			
			String respuestaForma = forma.getRespuesta().toUpperCase();
			
			String user = (String)request.getSession().getAttribute("user");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			log.info(user+": compararRespuestas..");
			RegistroTiempos tiempo = new RegistroTiempos(user+"_COMPARA RESPUESTAS_","SESIONES");

			forma.setMensajeValidado("LA RESPUESTA ES INCORRECTA; NO SE LIBERO LA SESIÓN ");
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",catUsuarios.getIdUsuario(),forma.getIdBitacPreguntas());
			CadenaB64 cadena = new CadenaB64();

			
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasValidaErrores = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? ",catUsuarios.getIdUsuario());

			
			Long contadorErrores = 0L;
			for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasValidaErrores) {
				if(element.getContadorIntentosFallidos()!=null){
					contadorErrores = contadorErrores+element.getContadorIntentosFallidos();
				}
			}
			
			if(contadorErrores < 2){
				for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
					
					if(!"".equals(cadena.descifra(respuestaForma))){
						String cadenaDescifrada = cadena.descifra(element.getRespuesta());
							if(respuestaForma.equals(cadenaDescifrada)){
								element.setContadorIntentosFallidos(SiafaConstantes.CERO_LONG);
								forma.setMensajeValidado("SE LIBERO LA SESIÓN");
								forma.setPreguntaViaje(element.getFmatfTCatPreguntasSesion().getDescripcion());

							}else{
								forma.setPreguntaViaje(element.getFmatfTCatPreguntasSesion().getDescripcion());
								if(element.getContadorIntentosFallidos()!=null){
									element.setContadorIntentosFallidos(SiafaConstantes.UNO_LONG+element.getContadorIntentosFallidos());
								}else{
									element.setContadorIntentosFallidos(SiafaConstantes.UNO_LONG);

								}
							}
					}
					siafaManejador.guardar(element);
				}				
			}else{
				
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo =(FmatfTBitacoraLogeo) siafaManejador.findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", catUsuarios.getIdUsuario());
				fmatfTBitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(AccesoLogeo.BLOQUEADO_POR_RESPUESTAS_EQUIVOCADAS.getClave()));
				forma.setMensajeValidado("SU USUARIO HA SIDO BLOQUEADO. FAVOR DE COMUNICARSE CON LA OSI PARA REACTIVARLO ");
				siafaManejador.guardar(fmatfTBitacoraLogeo);
			}

			
			if(forma.getMensajeValidado().equals("SE LIBERO LA SESIÓN")) {
				
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) getSiafaManejador().findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ",catUsuarios.getIdUsuario());
				fmatfTBitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(TipoSesion.ACTIVA.getClave()));
				fmatfTBitacoraLogeo.setControlSesiones(SiafaConstantes.CERO_LONG);
				fmatfTBitacoraLogeo.setFechaUltimaSesion(new Date());
				siafaManejador.guardar(fmatfTBitacoraLogeo);
				
				
				request.getSession().removeAttribute("perfiles");
				request.getSession().removeAttribute("frmlogin");
				request.getSession().removeAttribute("msgIndex");
				request.getSession().removeAttribute("validLogin");
				request.getSession().removeAttribute("org.apache.struts.action.LOCALE");

				request.getSession().removeAttribute("validLogin");
				request.getSession().removeAttribute("ctUsr");
				request.getSession().removeAttribute("user");
				
				request.getSession().removeAttribute("userName");
				request.getSession().removeAttribute("perfiles");
				
				
			}
			tiempo.imprimirConTiempos();

			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla preguntar, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
}
