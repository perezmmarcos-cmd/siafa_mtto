package finanmadrid.actions.catalogos.sesiones;

import hildebrando.framework.security.CadenaB64;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.EntradaCredencialesPucBucForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCredencialesPucBuc;

public class EntradaCredencialesPucBucAction  extends MenuSiafaAction{
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#guardar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		EntradaCredencialesPucBucForm forma=(EntradaCredencialesPucBucForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getIdUsuario()+" : Agregando Preguntas para cuestionario de sesiones..");
			CadenaB64 cadena = new CadenaB64();
			RegistroTiempos tiempo = new RegistroTiempos(obtenerUsuario(request.getSession()).getUsuario()+ "_GUARDAR PREGUNTAS_","SESIONES");
			
			FmatfTCredencialesPucBuc fmatfTCredencialesPucBuc = (FmatfTCredencialesPucBuc) getSiafaManejador().
			findUniqueByProperties(FmatfTCredencialesPucBuc.class, "catUsuarios.idUsuario = ? ",obtenerUsuario(request.getSession()).getIdUsuario());
			if(fmatfTCredencialesPucBuc!=null){
				fmatfTCredencialesPucBuc.setCatUsuarios(new CatUsuarios(obtenerUsuario(request.getSession()).getIdUsuario()));
				fmatfTCredencialesPucBuc.setUsuario(forma.getUsuario());
				fmatfTCredencialesPucBuc.setPassword(cadena.cifra(forma.getPassword()));
				fmatfTCredencialesPucBuc.setFecha(new Date());
				siafaManejador.guardar(fmatfTCredencialesPucBuc);
				forma.setMensajeValidado("Se guardo la informacion");
			}else{
				FmatfTCredencialesPucBuc fmatfTCredencialesPucBucNuevo = new FmatfTCredencialesPucBuc();
				fmatfTCredencialesPucBucNuevo.setCatUsuarios(new CatUsuarios(obtenerUsuario(request.getSession()).getIdUsuario()));
				fmatfTCredencialesPucBucNuevo.setUsuario(forma.getUsuario());
				fmatfTCredencialesPucBucNuevo.setPassword(cadena.cifra(forma.getPassword()));
				fmatfTCredencialesPucBucNuevo.setFecha(new Date());
				siafaManejador.guardar(fmatfTCredencialesPucBucNuevo);
				forma.setMensajeValidado("Se guardo la informacion");
			}  
			
			tiempo.imprimirConTiempos();
			forma.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla EntradaCredencialesPucBucAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,
			HttpServletRequest request) throws FinanMadridException,
			ValidationException {
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de EntradaCredencialesPucBucAction..");
		} catch (UserException e) {
			e.printStackTrace();
		}
		EntradaCredencialesPucBucForm forma=(EntradaCredencialesPucBucForm)form;
		forma.setForward("EXITO");

		CadenaB64 cadena = new CadenaB64();
		FmatfTCredencialesPucBuc fmatfTCredencialesPucBuc;
		try {
			fmatfTCredencialesPucBuc = (FmatfTCredencialesPucBuc) getSiafaManejador().
			findUniqueByProperties(FmatfTCredencialesPucBuc.class, "catUsuarios.idUsuario = ? ",obtenerUsuario(request.getSession()).getIdUsuario());

			if(fmatfTCredencialesPucBuc!=null){
				forma.setPassword(cadena.descifra(fmatfTCredencialesPucBuc.getPassword()));
				forma.setUsuario(fmatfTCredencialesPucBuc.getUsuario());
			} 
		} catch (UserException e) {
			e.printStackTrace();
		}
		
	}
	

	
}
