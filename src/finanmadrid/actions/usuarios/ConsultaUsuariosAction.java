package finanmadrid.actions.usuarios;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.seguridad.ConsultaUsuariosForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatStatusUsuario;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;
import finanmadrid.xls.ReporteUsuariosXLS;

/**
 * 
 * @author AMARROQUIN
 * @since 20190508
 */
public class ConsultaUsuariosAction extends MenuSiafaAction {
	private static final Log log = LogFactory.getLog(ConsultaUsuariosAction.class);	
	
	private UsuarioService usuarioManejador;
	
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		log.debug("Consultando lista de usuarios...");
		
		ConsultaUsuariosForm forma = (ConsultaUsuariosForm) form;
		
		List<SqlDatosUsuarios> usuariosList = usuarioManejador.consultar(forma.getNombreUsuario(), forma.getNombre(), forma.getPaterno(), forma.getMaterno(), forma.getCvePerfil(), forma.getCveStatusUsuario());
		forma.setUsuariosList(usuariosList);
		
	}
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ConsultaUsuariosForm forma = (ConsultaUsuariosForm) form;
		
		List<SqlDatosUsuarios> usuariosList = usuarioManejador.consultar(forma.getNombreUsuario(), forma.getNombre(), forma.getPaterno(), forma.getMaterno(), forma.getCvePerfil(), forma.getCveStatusUsuario());
		ReporteUsuariosXLS repUsuarios = new ReporteUsuariosXLS(usuariosList);
		String nombreArchivoExport = "ReporteUsuarios";
		repUsuarios.generarExcel(request, response, "", "",nombreArchivoExport );
//		forma.setPathReporte(SiafaConstantes.PATH_ARCHIVOS_SIAFA);
//		forma.setNombreArchivoRepo(nombreArchivoExport+ ".xls");
		
	}
		
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		ConsultaUsuariosForm forma = (ConsultaUsuariosForm) form;
		
		if (forma.getSubOp().equals("nuevo")){
			
			log.debug(forma.getUsr()+"- Nuevo en Personas...");
			forma.setIdDatosPerNivel(null);
			forma.setIdUsuario(null);
			forma.setForward("NUEVO");
		} else if (forma.getSubOp().equals("modificar")) {
			
			log.debug(forma.getUsr()+": Modificar datos en menu Personas...");
			request.getSession().setAttribute("idDatosPerNivel", forma.getIdDatosPerNivel().toString());
			request.getSession().setAttribute("idUsuario", forma.getIdUsuario().toString());
			forma.setForward("NUEVO");
		}
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ConsultaUsuariosForm forma = (ConsultaUsuariosForm) form;
		
		forma.setPerfilesList(catalogosService.getCatalogoComoClaveDescripcion(CatPerfiles.class, "cvePerfil", "descripcion", Order.asc("descripcion")));
		forma.setEstatusUsuarioList(catalogosService.getCatalogoComoClaveDescripcion(CatStatusUsuario.class, "cveStatusUsuario", "descripcion", Order.asc("descripcion")));
	
	}

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}
	
}
