package finanmadrid.actions.catalogos;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class CatCanalesAction extends Action {
//	private transient final CatalogosManejador catMan = new CatalogosManejador();
	private static final Log log = LogFactory.getLog(CatCanalesAction.class);

	public ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {		    
			String forward = "NOSES";

//			ActionErrors errores = new ActionErrors();
//			CatCanalesForm forma = (CatCanalesForm) form;
//			CatCanalesManejador manejador = new CatCanalesManejador();
//			manejador.getCatalogaError().setErrores(errores);
//			
//			if (forma.getOp()==null)
//				forma.setOp("");
//			forma.setMsg("");		
//			HttpSession session = request.getSession(true);			
//			CatUsuarios usr = (CatUsuarios) session.getAttribute("ctUsr");
//			String idUsuario = (String) session.getAttribute("idUsuario");
//		
//			forma.setIdUsuario(idUsuario);
//			
//			// si ya seleccionó un canal
//		if (forma.getCboCanal() != null && forma.getCboCanal() != "")			
//		{
//			// Si selección es Actualizar Usuarios del Canal
//			if (forma.getOp().equals("Actualizar"))
//			{
//				log.info("-Usuario: "+usr.getUsuario()+"- Actualizar datos usuario en Mantenimiento de tareas por canal de Consulta Tarifas ...");				
//				manejador.mtoTarifaCanalUsuario(forma);
//				forma.setMsg("Usuarios Actualizados con Éxito");
//
//			}
//			// Actualiza Canales, Tarifas por canal y Tarifas Vigentes
//			forma.setLstCanal(manejador.getLstCanales());
//			forma.setLstTarifa2(manejador.getLstTarCanal(forma));
//			forma.setLstTarifa(manejador.getLstTarVig(forma.getLstTarifa2()));
//		
//		} else  // Canal no seleccionado
//		{
//			// Inicializa Combos a valores iniciales
//			log.info("-Usuario: "+usr.getUsuario()+"- Inicializa combo de canal en Mantenimiento de tareas por canal de Consulta Tarifas ...");				
//			forma.setLstCanal(manejador.getLstCanales());
//			log.info("-Usuario: "+usr.getUsuario()+"- Inicializa combo de tarifa1 en Mantenimiento de tareas por canal de Consulta Tarifas ...");				
//			forma.setLstTarifa(manejador.getLstTarifasVacia());
//			log.info("-Usuario: "+usr.getUsuario()+"- Inicializa combo de tarifa2 en Mantenimiento de tareas por canal de Consulta Tarifas ...");				
//			forma.setLstTarifa2(manejador.getLstTarifasVacia());
//		}
//		
//		if (!errores.isEmpty()) {
//			saveErrors(request, errores);
//			forward = "FALLA";
//		}else
//			forward = "EXITO";
				
		return mapping.findForward(forward);		
	}
}
