package finanmadrid.actions.consulta;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ConsultaObservForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SQLObserv;

public class ConsultaObservAction extends SiafaBaseAction {

	@SuppressWarnings({ "unchecked"})
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		ActionErrors errores = new ActionErrors();
		ConsultaObservForm forma = (ConsultaObservForm) baseForm;	
		
		CatUsuarios usr = forma.getUser();
		forma.setUsr(usr.getUsuario());	
		forma.setIdUser(usr.getIdUsuario().toString());
		
		if(request.getParameter("idProsOper") != null){
			forma.setIdProsOper((String)request.getParameter("idProsOper"));
		}else{
			session.getAttribute("idProsOper");
		}
		
		List<SQLObserv> observLista= new ArrayList<SQLObserv>();
		List<SQLObserv> observListaPendientes= new ArrayList<SQLObserv>();
		String completaObservacion ="";

		List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio in (16) order by id.idAccesorio desc ", new Long(forma.getIdProsOper()));
		for (Prospecto element : prospectoNuevoLista) {
			List<ObservacionOperaciones> observacionesLista = (List<ObservacionOperaciones>) siafaManejador.findByProperties(ObservacionOperaciones.class, "idObservacionOperacion = ? ", element.getId().getIdAccesorio());
				for (ObservacionOperaciones observacionOperaciones : observacionesLista) {
					SQLObserv observ= new SQLObserv();
					observ.setFechaObservacion(observacionOperaciones.getFechaObservacion());
					observ.setIdObservacionOperacion(observacionOperaciones.getIdObservacionOperacion());
					if(observacionOperaciones.getObservacion()!= null){
						completaObservacion = observacionOperaciones.getObservacion()+"000000000000000";
						if(completaObservacion.length() >= 15){
							String cadenaValida = completaObservacion.substring(0, 14);
							if("NOTAS_INTERNAS".equals(cadenaValida)){
								continue;
							}
						}
						if(completaObservacion.length() >= 16){
							String cadenaValida = completaObservacion.substring(0, 16);
							if("NOTAS_PENDIENTES".equals(cadenaValida)){
								continue;
							}
						}
					}
					observ.setObservacion(observacionOperaciones.getObservacion());
					observ.setUsuario(observacionOperaciones.getUsuario());
					observLista.add(observ);
				}
				
				
				for (ObservacionOperaciones observacionOperaciones : observacionesLista) {
					SQLObserv observ= new SQLObserv();
					observ.setFechaObservacion(observacionOperaciones.getFechaObservacion());
					observ.setIdObservacionOperacion(observacionOperaciones.getIdObservacionOperacion());
					if(observacionOperaciones.getObservacion()!= null){
						completaObservacion = observacionOperaciones.getObservacion()+"000000000000000";
						if(completaObservacion.length() >= 16){
							String cadenaValida = completaObservacion.substring(0, 16);
							if(!"NOTAS_PENDIENTES".equals(cadenaValida)){
								continue;
							}
						}
					}
					observ.setObservacion(observacionOperaciones.getObservacion());
					observ.setUsuario(observacionOperaciones.getUsuario());
					observListaPendientes.add(observ);
				}
			
		}
		
		if (!errores.isEmpty()) 
		{
			saveErrors(request, errores);
		}
		
		forma.setObservacionesNormalesList(observLista);
		forma.setObservacionesPendientesList(observListaPendientes);
		//request.setAttribute("lstTablaObserv", observLista); 
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}	

}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
