package finanmadrid.actions.catalogos.sesiones;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.catalogos.CuestionarioSesionesForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;

public class CuestionarioValidadorSesionesLoginAction  extends SiafaAction{
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
//			String user = (String)request.getSession().getAttribute("user");
			log.info(forma.getTxtuid()+": Ingresando a Pantalla de CuestionarioSesionesAction..");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", forma.getTxtuid());
			request.getSession().setAttribute("ctUsr", catUsuarios);
			
			cargarTablas(request, forma, catUsuarios.getIdUsuario());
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
	private void cargarTablas(HttpServletRequest request,CuestionarioSesionesForm forma,Long idUsuario)throws FinanMadridException{
		
		List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
		findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? ",idUsuario);
		int cont = 0;
		for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
			cont++;
			if(cont == 1) {
				forma.setIdBitacoraPregunta1(element.getIdBitacPreguntas());
				forma.setMostrarPegunta1(element.getFmatfTCatPreguntasSesion().getDescripcion());
			}
			if(cont == 2) {
				forma.setIdBitacoraPregunta2(element.getIdBitacPreguntas());
				forma.setMostrarPegunta2(element.getFmatfTCatPreguntasSesion().getDescripcion());
			}
			forma.getListaFmatfTBitacPreguntasSesionActivo().add(element);
		}
		cont = 0;
		request.setAttribute("listaFmatfTBitacPreguntasSesionActivo", forma.getListaFmatfTBitacPreguntasSesionActivo());
	}

	
	
	public ActionForward ingreso(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			request.getSession().setAttribute("ctUsr", catUsuarios);
			
			log.info(user+": Ingresando a Pantalla de CuestionarioSesionesAction..");
			forma.setForward("EXITO");
			cargarTablas(request, forma, catUsuarios.getIdUsuario());
			forma.setMensajeValidado("");

			FmatfTBitacoraLogeo fmatfTBitacoraLogeo =(FmatfTBitacoraLogeo) siafaManejador.findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", catUsuarios.getIdUsuario());
			if(SiafaConstantes.UNO_LONG.equals(fmatfTBitacoraLogeo.getFmatfTCatTipoSesion().getIdTipoSesion())){
				//fmatfTBitacoraLogeo.getFmatfTCatTipoSesion().setIdTipoSesion(SiafaConstantes.DOS_LONG);
				//fmatfTBitacoraLogeo.setControlSesiones(SiafaConstantes.UNO_LONG);
				//siafaManejador.guardar(fmatfTBitacoraLogeo);
				forma.setForward("ACTPASS");
			}else{

				forma.setForward("EXITO");
				forma.setMensajeValidado("La sesión no se libero");

			}
			
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CuestionarioSesionesAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}

}
