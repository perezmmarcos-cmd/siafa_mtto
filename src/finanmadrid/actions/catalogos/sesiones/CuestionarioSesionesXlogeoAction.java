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
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.catalogos.CuestionarioSesionesForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatPreguntasSesion;

public class CuestionarioSesionesXlogeoAction  extends SiafaAction{
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			request.getSession().setAttribute("ctUsr", catUsuarios);
			log.info(user +": Ingresando a Pantalla de CuestionarioSesionesXlogeoAction..");
			cargarTablas(request, forma, catUsuarios.getIdUsuario());
			forma.setMensajeValidado("");
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CuestionarioSesionesXlogeoAction, " + e.getMessage());			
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
			
			log.info(user+": Ingresando a Pantalla de preguntar..");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			RegistroTiempos tiempo = new RegistroTiempos(user+"_GUARDAR_","SESIONES");

			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? ",catUsuarios.getIdUsuario());
			
			if(!listaFmatfTBitacPreguntasSesion.isEmpty()){
				for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
					if(!forma.getIdPregunta().equals(element.getFmatfTCatPreguntasSesion().getIdPreguntas())){
							if(listaFmatfTBitacPreguntasSesion.size() < 2){
								FmatfTBitacPreguntasSesion fmatfTBitacPreguntasSesion= new FmatfTBitacPreguntasSesion();
								fmatfTBitacPreguntasSesion.setCatUsuarios(new CatUsuarios(catUsuarios.getIdUsuario()));
								FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) getSiafaManejador().findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ",catUsuarios.getIdUsuario());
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
				fmatfTBitacPreguntasSesion.setCatUsuarios(new CatUsuarios(catUsuarios.getIdUsuario()));
				FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) getSiafaManejador().findUniqueByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ",catUsuarios.getIdUsuario());
				fmatfTBitacPreguntasSesion.setFmatfTBitacoraLogeo(new FmatfTBitacoraLogeo(fmatfTBitacoraLogeo.getIdBitacoraLogeo()));
				fmatfTBitacPreguntasSesion.setFmatfTCatPreguntasSesion(new FmatfTCatPreguntasSesion(forma.getIdPregunta()));
				fmatfTBitacPreguntasSesion.setRespuesta(null);
				siafaManejador.guardar(fmatfTBitacPreguntasSesion);	
				forma.setMensajeValidado("SE AGREGO UNA PREGUNTA");

			}
			cargarTablas(request, forma, catUsuarios.getIdUsuario());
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
	
	
	@SuppressWarnings("unchecked")
	public ActionForward enviarRespuestas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesForm forma=(CuestionarioSesionesForm)form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user+": Ingresando a Pantalla de enviarRespuestas..");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			String respuestaForma = forma.getRespuesta().toUpperCase();

			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",catUsuarios.getIdUsuario(), forma.getIdPregunta());
			
			if(!listaFmatfTBitacPreguntasSesion.isEmpty()){
				for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
					element.setRespuesta(respuestaForma);
					forma.setMensajeValidado("SE GUARDARON LAS RESPUESTAS CORRECTAMENTE");
					siafaManejador.guardar(element);
				}				
			}else{
				forma.setMensajeValidado("ANTES DE RESPONDER, SELECCIONA LAS PREGUNTAS");
			}

			cargarTablas(request, forma, catUsuarios.getIdUsuario());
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
			String user = (String)request.getSession().getAttribute("user");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);

			log.info(user+": Ingresando a Pantalla de eliminarPreguntas..");
			RegistroTiempos tiempo = new RegistroTiempos(user+"_ELIMINAR_","SESIONES");

			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesionEliminar = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario = ? and idBitacPreguntas = ? ",catUsuarios.getIdUsuario(),forma.getIdBitacPreguntas());
			
			if(!listaFmatfTBitacPreguntasSesionEliminar.isEmpty()){
				for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesionEliminar) {
								siafaManejador.eliminar(element);
								forma.setMensajeValidado("LA PREGUNTA: "+element.getFmatfTCatPreguntasSesion().getDescripcion()+" HA SIDO ELIMINADA SATISFACTORIAMENTE.");
				}
			}
			cargarTablas(request, forma, catUsuarios.getIdUsuario());
			tiempo.imprimirConTiempos();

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
		CadenaB64 cadena = new CadenaB64();
		for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
		cont++;
			FmatfTCatPreguntasSesion ccatPreguntasSesion = (FmatfTCatPreguntasSesion) getSiafaManejador().findUniqueByProperties(FmatfTCatPreguntasSesion.class, "idPreguntas = ? ",element.getFmatfTCatPreguntasSesion().getIdPreguntas());
				element.setPregunta(ccatPreguntasSesion.getDescripcion());
				if(element.getRespuesta() != null){
					element.setRespuesta(cadena.descifra(element.getRespuesta()));
				}
				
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
