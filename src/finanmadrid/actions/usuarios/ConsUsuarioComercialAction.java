package finanmadrid.actions.usuarios;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.forms.usuario.ConsUsuarioComercialForm;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;
import finanmadrid.xls.ReporteUsuariosComXLS;

/**
 * 
 * @author Marcos Perez - Versión inicial
 * 
 */
@SuppressWarnings("unchecked")
public class ConsUsuarioComercialAction extends SiafaAction {

	private UsuarioService usuarioManejador;


	public ActionForward init(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) {
		
		//consulta datos del usuario
		
		ConsUsuarioComercialForm forma = (ConsUsuarioComercialForm) form;
		forma.setForward("inicio");
		// Carga combos
		try{
			forma.setGeneraArchivo(false);
			cargaCombos(forma);
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}
		
		request.setAttribute("lstConsultaUsuarios", forma.getLstConsultaUsuarios());	
		request.getSession().setAttribute("lstUsuarios", forma.getLstConsultaUsuarios());
		return mapping.findForward(forma.getForward());
	}

	public ActionForward consultar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException {
		ConsUsuarioComercialForm forma = (ConsUsuarioComercialForm) form;
		forma.setForward("inicio");
		
		log.info("-Usuario: "+forma.getUsr()+"- Consultar datos en  menu Personas...");
		
		request.removeAttribute("lstConsultaUsuarios");
		SqlDatosUsuarios user = new SqlDatosUsuarios();
		
		if(Parser.isCad(forma.getTxtNombreUsuario()))
		{
			user.setUsuario(forma.getTxtNombreUsuario());
		}
		if(Parser.isCad(forma.getTxtNombre()) || Parser.isCad(forma.getTxtPaterno()) || Parser.isCad(forma.getTxtMaterno()))
		{
			if(Parser.isCad(forma.getTxtNombre()))
			{
				user.setNombre(forma.getTxtNombre());
			}
			if(Parser.isCad(forma.getTxtPaterno()))
			{
				user.setPaterno(forma.getTxtPaterno());
			}
			if(Parser.isCad(forma.getTxtMaterno()))
			{
				user.setMaterno(forma.getTxtMaterno());
			}
		}
		Long idPerf = Parser.mkLong(forma.getCboPerfil()); 
		if(idPerf != null)
		{
			user.setCvePerfil(idPerf);
		}
		Long status = Parser.mkLong(forma.getCboStatusUsuario());
		if(status != null)
		{
			user.setCveStatusUsuario(status);
		}
		try{
			forma.setGeneraArchivo(false);
			cargaCombos(forma);
			forma.setLstConsultaUsuarios(usuarioManejador.consultar(user));
			request.setAttribute("lstConsultaUsuarios", forma.getLstConsultaUsuarios());
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}
		
		request.setAttribute("lstConsultaUsuarios", forma.getLstConsultaUsuarios());
		request.getSession().setAttribute("lstUsuarios", forma.getLstConsultaUsuarios());
		return mapping.findForward(forma.getForward());
	}
	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}
	
	public void cargaCombos(Object obj) throws UserException, FinanMadridException  {
		ConsUsuarioComercialForm forma = (ConsUsuarioComercialForm) obj; 
		
		forma.setLstStatusUsuario(usuarioManejador.obtieneLstStatus());
		forma.setLstPerfil(usuarioManejador.consultarPerfiles());
	}	
	public ActionForward exportar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException {
		
		HttpSession session = request.getSession(true);
		ConsUsuarioComercialForm forma = (ConsUsuarioComercialForm) form;
		forma.setForward("inicio");
		String nombreArchivoExport = "ReporteUsuariosComercial";
		try {
			List<SqlDatosUsuarios> listaUsuarios = (List<SqlDatosUsuarios>) session.getAttribute("lstUsuarios");
			forma.setLstConsultaUsuarios(listaUsuarios);
			ReporteUsuariosComXLS repUsuarios = new ReporteUsuariosComXLS(listaUsuarios);
			repUsuarios.generarExcel(request, response, "", "",nombreArchivoExport );
			forma.setGeneraArchivo(true);
			forma.setPathReporte(SiafaConstantes.PATH_ARCHIVOS_SIAFA);
			forma.setNombreArchivoRepo(nombreArchivoExport+ ".xls");
			request.setAttribute("lstConsultaUsuarios", forma.getLstConsultaUsuarios());
			cargaCombos(forma);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
			
		}
		
		return mapping.findForward(forma.getForward());
	}
	public ActionForward limpiar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException {

		ConsUsuarioComercialForm forma = (ConsUsuarioComercialForm) form;
		forma.setForward("inicio");
		forma.setTxtNombreUsuario("");
		forma.setCboStatusUsuario("");
		forma.setCboPerfil("");
		forma.setTxtNombre("");
		forma.setTxtPaterno("");
		forma.setTxtMaterno("");
		forma.setIdDatosPerNivel("");
		forma.setIdUsuario("");
		forma.setLstConsultaUsuarios(null);
		try{
			forma.setGeneraArchivo(false);
			cargaCombos(forma);
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}
		return mapping.findForward(forma.getForward());
	}
	public ActionForward cargar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException {
		HttpSession session = request.getSession(true);
		ConsUsuarioComercialForm forma = (ConsUsuarioComercialForm) form;
		
		session.setAttribute("idDatosPerNivel", forma.getIdDatosPerNivel());
		session.setAttribute("idUsuario", forma.getIdUsuario());
		log.info("-Usuario: "+forma.getUsr()+"- Modificar datos en menu Personas...");
//		manejador.limpiar(forma,true);
		return mapping.findForward("mttoComercial");
	}
}
