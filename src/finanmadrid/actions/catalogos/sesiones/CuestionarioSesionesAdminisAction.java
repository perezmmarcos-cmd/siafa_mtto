package finanmadrid.actions.catalogos.sesiones;

import java.util.Date;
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
import finanmadrid.forms.catalogos.CuestionarioSesionesAdminForm;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatAccesoLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTCatTipoSesion;

public class CuestionarioSesionesAdminisAction  extends SiafaAction{
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesAdminForm forma=(CuestionarioSesionesAdminForm)form;
		try {
			
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de CuestionarioSesionesAdminisAction..");
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());
			forma.setForward("EXITO");
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CuestionarioSesionesAdminisAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}

	
	@SuppressWarnings("unchecked")
	public ActionForward activarDesactivar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesAdminForm forma=(CuestionarioSesionesAdminForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de activarDesactivar..");
			RegistroTiempos tiempo = new RegistroTiempos(obtenerUsuario(request.getSession()).getUsuario()+"_DESACTIVAR_PREGUNTA_","ADMIN SESIONES");

			List<FmatfTCatPreguntasSesion> listaFmatfTCatPreguntasSesion = (List<FmatfTCatPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTCatPreguntasSesion.class, "idPreguntas > ? ",SiafaConstantes.CERO_LONG);

			
//			if(listaFmatfTCatPreguntasSesionActivos.size() == 1 ||listaFmatfTCatPreguntasSesionActivos.size() == 2 ){
//				forma.setMensajeEditarPreguntas("Existen menos de 2 Preguntas Activas");
//			}else{

				for (FmatfTCatPreguntasSesion element : listaFmatfTCatPreguntasSesion) {
					if(element.getIdPreguntas().equals(forma.getIdPregunta())){
						if(SiafaConstantes.NO_ACTIVO.equals(element.getEstatus())){ 
							element.setEstatus(SiafaConstantes.ACTIVO);
						}else if(SiafaConstantes.ACTIVO.equals(element.getEstatus())){
						
							List<FmatfTCatPreguntasSesion> listaFmatfTCatPreguntasSesionActivos = (List<FmatfTCatPreguntasSesion>) getSiafaManejador().
							findByProperties(FmatfTCatPreguntasSesion.class, "idPreguntas > ? and estatus = ? ",SiafaConstantes.CERO_LONG,SiafaConstantes.ACTIVO );
							 
							if(listaFmatfTCatPreguntasSesionActivos.size() >= 3 ){
								element.setEstatus(SiafaConstantes.NO_ACTIVO);
								forma.setMensajeEditarPreguntas("");
							}else{
								forma.setMensajeEditarPreguntas("Existen menos de 2 Preguntas Activas");
							}
							
						}
					}
					siafaManejador.guardar(element);	
					forma.getListaCuestionarioActivo().add(element);
				}
				
			//}
			
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());
			tiempo.imprimirConTiempos();

			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CuestionarioSesionesAdminisAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward agregarPregunta(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesAdminForm forma=(CuestionarioSesionesAdminForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de agregarPregunta..");
			RegistroTiempos tiempo = new RegistroTiempos(obtenerUsuario(request.getSession()).getUsuario()+"_GUARDAR_AGREGAR_PREGUNTA_","ADMIN SESIONES");

			FmatfTCatPreguntasSesion fmatfTCatPreguntasSesion = new FmatfTCatPreguntasSesion();
			fmatfTCatPreguntasSesion.setDescripcion(forma.getPreguntaTexto());
			fmatfTCatPreguntasSesion.setEstatus(SiafaConstantes.ACTIVO);
			siafaManejador.guardar(fmatfTCatPreguntasSesion);
			
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());
			forma.setPreguntaTexto("");
			tiempo.imprimirConTiempos();

			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla agregarPregunta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward desbloquear(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuestionarioSesionesAdminForm forma=(CuestionarioSesionesAdminForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de desbloquear..");
			RegistroTiempos tiempo = new RegistroTiempos(obtenerUsuario(request.getSession()).getUsuario()+"_DESBLOQUEAR_USUARIO","ADMIN SESIONES");

			FmatfTBitacoraLogeo fmatfTBitacoraLogeo =(FmatfTBitacoraLogeo) siafaManejador.findUniqueByProperties(FmatfTBitacoraLogeo.class , "idBitacoraLogeo = ? ", forma.getIdBitacoraLogeo());
			fmatfTBitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(SiafaConstantes.UNO_LONG));
			fmatfTBitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.UNO_LONG));
			fmatfTBitacoraLogeo.setControlSesiones(SiafaConstantes.CERO_LONG);
			fmatfTBitacoraLogeo.setFechaUltimaSesion(new Date());
			Long idUsuario = fmatfTBitacoraLogeo.getCatUsuarios().getIdUsuario();
			siafaManejador.guardar(fmatfTBitacoraLogeo);
			
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesion = (List<FmatfTBitacPreguntasSesion>) getSiafaManejador().
			findByProperties(FmatfTBitacPreguntasSesion.class, "catUsuarios.idUsuario= ? ",idUsuario);
			for (FmatfTBitacPreguntasSesion element : listaFmatfTBitacPreguntasSesion) {
				element.setContadorIntentosFallidos(SiafaConstantes.CERO_LONG);
				siafaManejador.guardar(element);
			}
			
			cargarTablas(request, forma, obtenerUsuario(request.getSession()).getIdUsuario());

			tiempo.imprimirConTiempos();

			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla agregarPregunta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	

	@SuppressWarnings("unchecked")
	private void cargarTablas(HttpServletRequest request,CuestionarioSesionesAdminForm forma,Long idUsuario) throws FinanMadridException {
		
		List<FmatfTCatPreguntasSesion> listaFmatfTCatPreguntasSesion = (List<FmatfTCatPreguntasSesion>) getSiafaManejador().findByProperties(FmatfTCatPreguntasSesion.class, "idPreguntas > ? ",SiafaConstantes.CERO_LONG);
		forma.getListaCuestionarioActivo().clear();
		for (FmatfTCatPreguntasSesion element : listaFmatfTCatPreguntasSesion) {
			forma.getListaCuestionarioActivo().add(element);
		}
		request.setAttribute("listaCuestionarioActivo", forma.getListaCuestionarioActivo());
	
		List<FmatfTBitacoraLogeo> listaFmatfTBitacoraLogeo = (List<FmatfTBitacoraLogeo>) getSiafaManejador().findByProperties(FmatfTBitacoraLogeo.class, "idBitacoraLogeo > ? and fmatfTCatAccesoLogeo.idAccesoLogeo = ? ",SiafaConstantes.CERO_LONG,4L);
//		for (FmatfTBitacoraLogeo element : listaFmatfTBitacoraLogeo) {
//			forma.getListaFmatfTBitacoraLogeo().add(element);
//		}
		
		request.setAttribute("listaFmatfTBitacoraLogeo", listaFmatfTBitacoraLogeo);

	}

	
}
