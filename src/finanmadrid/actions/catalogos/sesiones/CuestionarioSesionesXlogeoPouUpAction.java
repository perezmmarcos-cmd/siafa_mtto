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
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;

public class CuestionarioSesionesXlogeoPouUpAction  extends SiafaAction{
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			request.getSession().setAttribute("ctUsr", catUsuarios);
			log.info(user +": Ingresando a Pantalla de CuestionarioSesionesXlogeoPouUpAction..");
			forma.setMensajeValidado("");
			
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",catUsuarios.getIdUsuario(), forma.getIdBitacPreguntas());
			for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
				forma.setPreguntaViaje(element.getFmatfTCatPreguntasSesion().getDescripcion());
			}
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CuestionarioSesionesXlogeoPouUpAction, " + e.getMessage());			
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
			String user = (String)request.getSession().getAttribute("user");
			CatUsuarios catUsuarios = 
				(CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			log.info(user +": guardando respuesta desde pantalla de preguntas para desbloqueo de sesiones en login ..");
			RegistroTiempos tiempo = new RegistroTiempos(user+"_GUARDAR_","SESIONES");
			String respuestaForma = forma.getRespuesta().toUpperCase();

			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",catUsuarios.getIdUsuario(), forma.getIdBitacPreguntas());
			CadenaB64 cadena = new CadenaB64();
			String cadenaPassword = cadena.cifra(respuestaForma); 

			for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
					element.setRespuesta(cadenaPassword);
					siafaManejador.guardar(element);
					forma.setMensajeValidado("SE GUARDO LA RESPUESTA");
					forma.setPreguntaViaje(element.getFmatfTCatPreguntasSesion().getDescripcion());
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
