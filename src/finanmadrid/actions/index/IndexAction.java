package finanmadrid.actions.index;

import java.io.IOException;
import java.util.Set;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.login.LoginService;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.index.IndexForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class IndexAction extends Action {
	
	private final Log log = LogFactory.getLog(IndexAction.class);
	
	private UsuarioService usuarioManejador;
	private LoginService loginManejador;

	
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException,ValidationException {	
		IndexForm forma = (IndexForm) form;
		
		try {
			
			request.getSession().removeAttribute("perfiles");
			request.getSession().removeAttribute("frmlogin");
			request.getSession().removeAttribute("msgIndex");
			request.getSession().removeAttribute("validLogin");
			request.getSession().removeAttribute("org.apache.struts.action.LOCALE");
			
			if (Str.tieneValor(forma.getOp())) {
				
				if ("Valida".equals(forma.getOp())) {
					
					String ip = request.getRemoteAddr();
					
					CatUsuarios usuario = loginManejador.validarCredenciales(forma.getTxtuid(),forma.getTxtpwd());
					
					try {
						
						loginManejador.validarSesion(usuario);
						
					} catch (ValidationException e) {
						
						if ("SESION_BLOQUEADA".equals(e.getKey())) {
							forma.setForward("PREG");
						} else if ("SIN_PREGUNTAS".equals(e.getKey())) {
							forma.setForward("VALIDA");
						} else if (SiafaConstantes.PASSW.equals(e.getKey())) {
							forma.setForward(SiafaConstantes.PASSW);
						} else {
							throw e;
						}
						
					}
					
					while (request.getSession().getAttributeNames().hasMoreElements()) {
						request.getSession().removeAttribute((String) request.getSession().getAttributeNames().nextElement());
					}
				
					request.getSession().setAttribute("validLogin", "true");
					request.getSession().setAttribute("ctUsr", usuario);
					request.getSession().setAttribute("user", forma.getTxtuid());
				
					String nombrePersona = usuarioManejador.obtenerNombrePersonal(usuario.getIdUsuario());
					request.getSession().setAttribute("userName", nombrePersona);
				
					Set<CatPerfiles> perfilesList = usuarioManejador.consultarPerfiles(usuario.getIdUsuario());
					request.getSession().setAttribute("perfiles", perfilesList);
				
				}
				
			} else {
				
				forma.setForward(SiafaConstantes.FALLA);
				iniciaDatos(forma);
				
			}
			 
		
		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
		} 

		if (!forma.getMensajes().isEmpty()) {
			saveMessages(request, forma.getMensajes());
		}
		
		if (!forma.getErrores().isEmpty()) {
			saveErrors(request, forma.getErrores());
		}
		
		request.getSession().setAttribute("msgIndex",forma.getMsg() != null ? forma.getMsg() : "");
		
		
		return mapping.findForward(forma.getForward());
	}
	
	
	private void iniciaDatos(IndexForm bean) {
		bean.setMsg("");
		bean.setTxtpwd("");
		bean.setTxtuid("");
		bean.setOp("");
	}
	

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}
	
	public void setLoginManejador(LoginService loginManejador) {
		this.loginManejador = loginManejador;
	}
	
}
