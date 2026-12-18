package finanmadrid.actions.catalogos.sesiones;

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
import finanmadrid.forms.catalogos.CuestionarioSesionesAdminForm;
import finanmadrid.persistencia.pojo.FmatfTCatPreguntasSesion;

public class CuestionarioSesionesAdminisEditarPreguntaAction  extends SiafaAction{
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesAdminForm forma=(CuestionarioSesionesAdminForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario()+": Ingresando a Pantalla de CuestionarioSesionesAdminisEditarPreguntaAction..");
			
			List<FmatfTCatPreguntasSesion> listaFmatfTCatPreguntasSesion = (List<FmatfTCatPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTCatPreguntasSesion.class, "idPreguntas = ? ",forma.getIdPregunta());
			for (FmatfTCatPreguntasSesion element : listaFmatfTCatPreguntasSesion) {
				forma.setPreguntaViaje(element.getDescripcion());
			}
			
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
	public ActionForward editarPreguntas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesAdminForm forma=(CuestionarioSesionesAdminForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": editarPreguntas..");
			RegistroTiempos tiempo = new RegistroTiempos(obtenerUsuario(request.getSession()).getUsuario()+"EDITAR_PREGUNTA_","SESIONES ADMIN");

			List<FmatfTCatPreguntasSesion> listaFmatfTCatPreguntasSesion = (List<FmatfTCatPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTCatPreguntasSesion.class, "idPreguntas = ? ",forma.getIdPregunta());
			
			for (FmatfTCatPreguntasSesion element : listaFmatfTCatPreguntasSesion) {
				element.setDescripcion(forma.getNuevoNombrePregunta());
				siafaManejador.guardar(element);	
				forma.setPreguntaViaje(element.getDescripcion());
				forma.setMensajeEditarPreguntas("La pregunta ha sido modificada");
			}
			tiempo.imprimirConTiempos();
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla editarPreguntas, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
}
