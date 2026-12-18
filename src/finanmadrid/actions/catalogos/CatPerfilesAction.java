package finanmadrid.actions.catalogos;

import hildebrando.framework.logging.Logger;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.dominio.catalogos.CatPerfilesManejador;
import finanmadrid.dominio.catalogos.ObjetosManejador;
import finanmadrid.dominio.catalogos.TreePerfilesManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.catalogos.CatPerfilesForm;
import finanmadrid.persistencia.pojo.CatPantallas;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class CatPerfilesAction extends Action{
	private static final Log log = LogFactory.getLog(CatPerfilesAction.class);	
	/**
	 * 
	 */
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
		throws IOException, ServletException,FinanMadridException{	    
			String forward = "NOSES";
			ActionErrors errores = new ActionErrors();
			CatPerfilesForm forma = (CatPerfilesForm) form;
			CatPerfilesManejador manejador = new CatPerfilesManejador();
			manejador.getCatalogaError().setErrores(errores);
			
			HttpSession session = request.getSession(true);
			CatUsuarios usr = (CatUsuarios) session.getAttribute("ctUsr");
			//usr = new CatUsuarios();
			try{
				Logger.log(Logger.INFO, "USUARIO: " + usr.getUsuario() + " FECHA: " + new java.util.Date() + " CatPerfilesAction");	
			} catch(Exception e){
				manejador.catalogaError(e);
				return mapping.findForward(forward);
			}
			forma.setUsr(usr.getUsuario());
			forma.setMostrarEliminarObj("S");
			forward = "EXITO";
			request.removeAttribute("lstTarifas");
			request.removeAttribute("lstCondiciones");
			
			if (forma.getOp() != null){
				if (forma.getOp().equals("Reporte")){
					forward ="ReportePerfil";
				}
				if (forma.getOp().equals("Consultar")){
					log.info("-Usuario: "+usr.getUsuario()+"- Consultar datos de la tabla de Catalogos Perfiles...");					
					manejador.consultaPerfiles(forma);
				}
				else if (forma.getOp().equals("GuardarPerfil")){
					log.info("-Usuario: "+usr.getUsuario()+"- Guardar Perfil de Catalogos Perfiles ...");					
					manejador.guardaPerfil(forma);
				}
				else if (forma.getOp().equals("CargaPerfil")){
					log.info("-Usuario: "+usr.getUsuario()+"- Cargar perfil de Catalogos Perfiles ...");					
					manejador.cargaPerfil(forma);
				}
				else if (forma.getOp().equals("Condiciones")){	
					
					showTree(forma, request);
				//manejador.muestraRestricciones(forma);
				}
				else if (forma.getOp().equals("Limpiar")){
					log.info("-Usuario: "+usr.getUsuario()+"- Limpiar datos del formulario Catalogos Perfiles...");					
					manejador.limpiarPerfil(forma);
				}
				else if (forma.getOp().equals("CargarObj")){
					log.info("-Usuario: "+usr.getUsuario()+"- Cargar Objeto de Catalogos Perfiles ...");					
					manejador.cargaObjeto(forma);
				}
				else if (forma.getOp().equals("ConsultarPerfiles")){
					log.info("-Usuario: "+usr.getUsuario()+"- Consultar Perfiles de Catalogos Perfiles ...");					
					manejador.consultaPerfiles(forma);
				}
				else if (forma.getOp().equals("LimpiarObj")){
					log.info("-Usuario: "+usr.getUsuario()+"- Limpiar objeto de Catalogos Perfiles ...");					
					manejador.limpiarPerfil(forma);
				}
				else if (forma.getOp().equals("GuardarObj")){
					log.info("-Usuario: "+usr.getUsuario()+"- Guardar objeto de Catalogos Perfiles ...");					
					manejador.guardaObjeto(forma);	
				}
				else if (forma.getOp().equals("EliminarObj")){
					log.info("-Usuario: "+usr.getUsuario()+"- eliminar objeto de Catalogos Perfiles ...");					
					manejador.eliminarObjeto(forma);
				}
				else if (forma.getOp().equals("SaveTree")){									
					log.info("-Usuario: "+usr.getUsuario()+"- salvar arbol de Catalogos Perfiles ...");					
					saveTree( forma, manejador);
					//manejador.saveTree(forma);
					forma.setMostrarEliminarObj("N");
					showTree(forma, request);
					
				}
			}			
			ObjetosManejador objs = new ObjetosManejador();
			objs.cargaObjetos(forma);			
			if (!errores.isEmpty()) {
				saveErrors(request, errores);
				forward = "FALLA";
			}
			request.setAttribute("lstPerfiles", forma.getLstPerfiles());
			request.setAttribute("lstPerfilObjetos", forma.getLstPerfilObjetos());
			request.setAttribute("lstModulosJSP", forma.getLstCompletaModulo());
			request.setAttribute("lstPantallasJSP", forma.getLstCompletaPantalla());
			request.setAttribute("lstObjetosJSP", forma.getLstCompletaObjeto());
			request.setAttribute("lstModulosNumJSP", forma.getLstCompletaModuloNum());
			request.setAttribute("lstPantallasNumJSP", forma.getLstCompletaPantallaNum());
			request.setAttribute("lstObjetosNumJSP", forma.getLstCompletaObjetoNum());
			request.setAttribute("lstUsrRightsJSP", forma.getLstUsrRights());
			
			return mapping.findForward(forward);		
	}
	
	/**
	 * 
	 * @param forma
	 * @param manejador
	 */
	private void saveTree(CatPerfilesForm forma,CatPerfilesManejador manejador){
		String [] objetosCheck=null;
		String [] objetosUnCheck=null;
		if(forma.getCheckSeleconado()!=null&&!forma.getCheckSeleconado().equals("")){
			objetosCheck=forma.getCheckSeleconado().split(",");
		}
		if(forma.getCheckDeSeleccionado()!=null&&!forma.getCheckDeSeleccionado().equals("")){						
			objetosUnCheck=forma.getCheckDeSeleccionado().split(",");
		}
		manejador.updateObject(Long.valueOf(forma.getCvePerfil()),objetosCheck,objetosUnCheck);
	}
	
	/**
	 * 
	 * @param idPerfil
	 * @param request
	 */
	private  void  showTree(CatPerfilesForm forma,HttpServletRequest request){
		forma.setMostrarEliminarObj("N");
		forma.setMostrarGuardaPerfil("N");
		forma.setMostrarObjetos("S");
		TreePerfilesManejador treeMane=new TreePerfilesManejador();	
		String contexto=request.getContextPath();
		CatPantallas catPantallas=new CatPantallas();
		catPantallas.setCvePantallaAnt(null);		
		request.setAttribute("tree",treeMane.getTree(Long.valueOf(forma.getCvePerfil()),contexto));	
	}
}
