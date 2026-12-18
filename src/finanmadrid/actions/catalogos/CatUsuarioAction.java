package finanmadrid.actions.catalogos;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.catalogos.CatUsuarioManejador;
import finanmadrid.forms.catalogos.CatUsuarioForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class CatUsuarioAction extends Action{	
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
		throws IOException, ServletException {
			String forward = "NOSES";
			ActionErrors errores = new ActionErrors();
			CatUsuarioForm forma = (CatUsuarioForm) form;
			CatUsuarioManejador catUsuarioManejador = new CatUsuarioManejador();
			catUsuarioManejador.getCatalogaError().setErrores(errores);
			
			HttpSession session = request.getSession(true);
			forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
			if(forma.getUser() == null){
				return mapping.findForward(forward);
			} 
			forward = "EXITO";
			
			String idUsuario = (String) session.getAttribute("idUsuario");
			String idDatosPerNivel = (String) session.getAttribute("idDatosPerNivel");
			if (Parser.isCad(idUsuario) && Parser.isCad(idDatosPerNivel))
			{
				forma.setOp("Cargar");
				forma.setIdUsuario(idUsuario);
				forma.setIdDatosPerNivel(idDatosPerNivel);
			}
			session.removeAttribute("idUsuario");
			session.removeAttribute("idDatosPerNivel");
			
			if (forma.getOp() != null) {
				Logger.log(Logger.INFO, getClass().getName() + " USUARIO: " + forma.getUsr() + " op: " + forma.getOp());
				if (forma.getOp().equals("Guardar")) {
				
					catUsuarioManejador.guardarUsuario(forma,forma.getUser().getUsuario());
				} else if (forma.getOp().equals("Cargar")) {
					catUsuarioManejador.cargarDatos(forma);
				}
			}
			
			catUsuarioManejador.cargaCombos(forma);
			
			CatalogosManejador cat= new CatalogosManejador();

			if(Parser.isCad(forma.getTxtCp())) {
				List<NombreValor> list[] = cat.mkListCp(forma.getTxtCp());
				forma.setListCd(list[0]);
				forma.setListCol(list[1]);
				forma.setListEdo(list[2]);
				if (list[0].size() == 0) {
					session.setAttribute("msgCP", "0");
					forma.setTxtCp("");
				} else {
					session.setAttribute("msgCP", "1");
				}
			}
		
			if (!errores.isEmpty()){
				saveErrors(request, errores);
				forward = "FALLA";
			}
			return mapping.findForward(forward);
	}
}
