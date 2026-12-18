package finanmadrid.actions.catalogos.sesiones;

import hildebrando.framework.security.CadenaB64;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.catalogos.CuestionarioSesionesForm;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;

public class CuestionarioSesionesPopupAction  extends SiafaAction{
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de CuestionarioSesionesPopupAction..");
			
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
	public ActionForward guardarIngreso(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +":guardando respuesta en pantalla pop-up de preguntas para liberra sesiones desde sistema..");
			String respuestaForma = forma.getRespuesta().toUpperCase();

			RegistroTiempos tiempo = new RegistroTiempos(obtenerUsuario(request.getSession()).getUsuario()+ "_GUARDAR RESPUESTAS_","SESIONES");
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",obtenerUsuario(request.getSession()).getIdUsuario(), forma.getIdBitacPreguntas());
			CadenaB64 cadena = new CadenaB64();
			String cadenaPassword = cadena.cifra(respuestaForma); 
			
			for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
					element.setRespuesta(cadenaPassword);
					siafaManejador.guardar(element);
					forma.setPreguntaViaje(element.getFmatfTCatPreguntasSesion().getDescripcion());
					forma.setMensajeValidado("SE GUARDO LA RESPUESTA");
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
