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
import finanmadrid.persistencia.pojo.FmatfTCatPreguntasSesion;

public class CuestionarioSesionesLoginAction  extends SiafaAction{
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de CuestionarioSesionesAction..");
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());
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
			log.info(obtenerUsuario(request.getSession()).getIdUsuario() +": Ingresando a Pantalla de preguntar..");
			
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? ",obtenerUsuario(request.getSession()).getIdUsuario());
			
			if(!listaFmatfTBitacPreguntasSesion.isEmpty()){
				for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
					if(!forma.getIdPregunta().equals(element.getFmatfTCatPreguntasSesion().getIdPreguntas())){
							if(listaFmatfTBitacPreguntasSesion.size() < 2){
								FmatfTBitacPreguntasSesion fmatfTBitacPreguntasSesion= new FmatfTBitacPreguntasSesion();
								fmatfTBitacPreguntasSesion.setCatUsuarios(new CatUsuarios(obtenerUsuario(request.getSession()).getIdUsuario()));
								FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) getSiafaManejador().findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ",obtenerUsuario(request.getSession()).getIdUsuario());
								fmatfTBitacPreguntasSesion.setFmatfTBitacoraLogeo(new FmatfTBitacoraLogeo(fmatfTBitacoraLogeo.getIdBitacoraLogeo()));
								fmatfTBitacPreguntasSesion.setFmatfTCatPreguntasSesion(new FmatfTCatPreguntasSesion(forma.getIdPregunta()));
								fmatfTBitacPreguntasSesion.setRespuesta(null);
								siafaManejador.guardar(fmatfTBitacPreguntasSesion);	
								forma.setMensajeValidado("SE AGREGO UNA PREGUNTA");
							}else{
								forma.setMensajeValidado("NO SE PUEDE AGREGAR LA PREGUNTA DEBIDO A QUE EXISTE UN MAXIMO DE DOS PREGUNTAS");
							}
					}else{
						forma.setMensajeValidado("NO SE PUEDE AGREGAR LA PREGUNTA DEBIDO A QUE YA ESTA GUARDADA ANTERIORMENTE");
					} 
				}
			}
			
			if(listaFmatfTBitacPreguntasSesion.isEmpty()){
				FmatfTBitacPreguntasSesion fmatfTBitacPreguntasSesion= new FmatfTBitacPreguntasSesion();
				fmatfTBitacPreguntasSesion.setCatUsuarios(new CatUsuarios(obtenerUsuario(request.getSession()).getIdUsuario()));
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) getSiafaManejador().findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ",obtenerUsuario(request.getSession()).getIdUsuario());
				fmatfTBitacPreguntasSesion.setFmatfTBitacoraLogeo(new FmatfTBitacoraLogeo(fmatfTBitacoraLogeo.getIdBitacoraLogeo()));
				fmatfTBitacPreguntasSesion.setFmatfTCatPreguntasSesion(new FmatfTCatPreguntasSesion(forma.getIdPregunta()));
				fmatfTBitacPreguntasSesion.setRespuesta(null);
				siafaManejador.guardar(fmatfTBitacPreguntasSesion);	
				forma.setMensajeValidado("SE AGREGO UNA PREGUNTA");

			}
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla preguntar, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward enviarRespuestas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getIdUsuario() +": Ingresando a Pantalla de enviarRespuestas..");
			
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? ",obtenerUsuario(request.getSession()).getIdUsuario());
			for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
				if(!"".equals(forma.getRespuesta1())){
					if(element.getIdBitacPreguntas().equals(forma.getIdBitacoraPregunta1())){
						element.setRespuesta(forma.getRespuesta1());
					}
				}
				if(!"".equals(forma.getRespuesta2())){
					if(element.getIdBitacPreguntas().equals(forma.getIdBitacoraPregunta2())){
						element.setRespuesta(forma.getRespuesta2());
					}
				}				
				siafaManejador.guardar(element);
			}
			forma.setRespuesta1("");
			forma.setRespuesta2("");
			forma.setMensajeValidado("SE AGREGARON LAS RESPUESTAS INGRESADAS");
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla preguntar, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarPreguntas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getIdUsuario() +": Ingresando a Pantalla de eliminarPreguntas..");
		
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesionEliminar = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",obtenerUsuario(request.getSession()).getIdUsuario(),forma.getIdBitacPreguntas());
			
			if(!listaFmatfTBitacPreguntasSesionEliminar.isEmpty()){
				for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesionEliminar) {
								siafaManejador.eliminar(element);
								forma.setMensajeValidado("LA PREGUNTA: "+element.getFmatfTCatPreguntasSesion().getDescripcion()+" HA SIDO ELIMINADA SATISFACTORIAMENTE.");
				}
			}
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla eliminarPreguntas, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}


	@SuppressWarnings("unchecked")
	private void cargarTablas(HttpServletRequest request,CuestionarioSesionesForm forma,Long idUsuario)throws FinanMadridException{
		//lista de preguntas disponibles
		List<FmatfTCatPreguntasSesion> listaFmatfTCatPreguntasSesion = (List<FmatfTCatPreguntasSesion>) getSiafaManejador().
		findByProperties(FmatfTCatPreguntasSesion.class, "estatus = ? ",SiafaConstantes.ACTIVO);
		for (FmatfTCatPreguntasSesion element : listaFmatfTCatPreguntasSesion) {
			forma.getListaCuestionarioActivo().add(element);
		}
		
		//lista de preguntas seleccionadas
		List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
		findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? ",idUsuario);
		int cont = 0;
		for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
		cont++;
			FmatfTCatPreguntasSesion ccatPreguntasSesion = (FmatfTCatPreguntasSesion) getSiafaManejador().findUniqueByProperties(FmatfTCatPreguntasSesion.class, "idPreguntas = ? ",element.getFmatfTCatPreguntasSesion().getIdPreguntas());
				element.setPregunta(ccatPreguntasSesion.getDescripcion());
				if(cont == 1){
					forma.setMostrarPegunta1(ccatPreguntasSesion.getDescripcion());
					forma.setIdBitacoraPregunta1(element.getIdBitacPreguntas());
				}
				if(cont == 2){
					forma.setIdBitacoraPregunta2(element.getIdBitacPreguntas());
					forma.setMostrarPegunta2(ccatPreguntasSesion.getDescripcion());
				}
				forma.getListaFmatfTBitacPreguntasSesionActivo().add(element);
		}
		cont = 0;
		request.setAttribute("listaCuestionarioActivo", forma.getListaCuestionarioActivo());
		request.setAttribute("listaFmatfTBitacPreguntasSesionActivo", forma.getListaFmatfTBitacPreguntasSesionActivo());
	}
	

	
}
