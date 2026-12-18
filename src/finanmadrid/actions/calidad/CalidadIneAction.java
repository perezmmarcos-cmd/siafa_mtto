
package finanmadrid.actions.calidad;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.calidad.CalidadIneForm;
import finanmadrid.persistencia.filters.autorizaciones.IneConsultaSqlFilter;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.SqlConsultaIne;
import finanmadrid.persistencia.servicios.FilterService;

public class CalidadIneAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CalidadIneAction.class);
	protected FilterService filterService;

	@SuppressWarnings("unchecked")
	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CalidadIneForm forma = (CalidadIneForm) form;
		log.info(forma.getUsr() +": CalidadIneAction..");
		
		RegistroTiempos tiempo = new RegistroTiempos("IneSolicitudesAction","CONSULTAR");
		tiempo.start();

		IneConsultaSqlFilter filter = new IneConsultaSqlFilter(forma.getNumeroIdentificacionF(),forma.getIdProsOper(),"RIO");
		List<SqlConsultaIne> lista = (List<SqlConsultaIne>) filterService.findBySqlFilter(filter);
		forma.setListaIne(lista);				
		request.setAttribute("ListaIne", lista);

		tiempo.detener();
		tiempo.imprimir();		log.info(forma.getUsr() +": CalidadIneAction..");
	}
	
	
	@SuppressWarnings("unchecked")
	public void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		CalidadIneForm forma = (CalidadIneForm) form;
		log.info(forma.getUsr() +": CalidadIneAction..");

			log.info("-Usuario: "+forma.getUser().getUsuario()+"- GUARDAR_INE...");
			
			List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in(4) and id.prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
			if(!prospectoLista.isEmpty()){
					for (Prospecto element : prospectoLista) {
						ProspectosFisicos prospectosFisicos = (ProspectosFisicos) 
						siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
						prospectosFisicos.setNumeroIdentificacion(forma.getNumeroIdentificacionF());
						siafaManejador.guardar(prospectosFisicos);
					}
			}
			
			List<Prospecto> prospectoDocumentosLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in(10) and id.prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
			if(!prospectoDocumentosLista.isEmpty()){
				for (Prospecto element : prospectoDocumentosLista) {
					CatDocumentos catDocumentos = (CatDocumentos) 
					siafaManejador.findUniqueByProperties(CatDocumentos.class, "id.catTipoDocumentos.tipoDocumento = 3 and id.idDocumento = ? ", element.getId().getIdAccesorio());
					if(catDocumentos != null){
						
						Long tipoPersona = element.getId().getCatPersonas().getTipoPersona();
						Long idPersona = element.getId().getIdPersona();
						
						siafaManejador.eliminar(element);
						Prospecto prospecto = new Prospecto();
						prospecto.setId(new ProspectoId());
						prospecto.getId().setIdAccesorio(forma.getComboDocumentos());
						prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
						prospecto.getId().getProspectoOperaciones().setIdProsOper(forma.getIdProsOper());
						prospecto.getId().setCatPersonas(new CatPersonas());
						prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
						prospecto.getId().setCatRoles(new CatRoles());
						prospecto.getId().getCatRoles().setIdRol(1L);
						prospecto.getId().setIdPersona(idPersona);
						prospecto.getId().setCatAccesorios(new CatAccesorios());
						prospecto.getId().getCatAccesorios().setTipoAccesorio(10L);
						prospecto.setStatusActivo("S");
						siafaManejador.guardar(prospecto);
					}
				}
			}
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","CalidadDatosAction"));
	}	
	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CalidadIneForm forma = (CalidadIneForm) form;

		forma.setListaDocumentos((catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.desc("descripcion"), true, "id.catTipoDocumentos.tipoDocumento",3L)));
		CatDocumentos catDocumentos= null;
		List<Prospecto> catDoc = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 10 and id.prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
		for (Prospecto element : catDoc) {
				catDocumentos = (CatDocumentos) siafaManejador.findUniqueByProperties(CatDocumentos.class, "id.idDocumento = ? and id.catTipoDocumentos.tipoDocumento = 3 ", element.getId().getIdAccesorio());
				if(catDocumentos!= null){
					forma.setComboDocumentos(catDocumentos.getId().getIdDocumento());
				}
		}
		
		
		ProspectosFisicos prospectosFisicos = null;
		List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in(4) and id.prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
		if(!prospectoLista.isEmpty()){
			for (Prospecto element : prospectoLista) {
				prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
				forma.setNumeroIdentificacionF(prospectosFisicos.getNumeroIdentificacion()); 
			}
		}
		
		forma.setBanderaColorCoincidenciasIdenti(false);
		
		
		if(forma.getNumeroIdentificacionF() != null){
			
			IneConsultaSqlFilter filter = new IneConsultaSqlFilter(forma.getNumeroIdentificacionF(),forma.getIdProsOper(),"CONSULTA");
			List<SqlConsultaIne> lista = (List<SqlConsultaIne>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				forma.setBanderaColorCoincidenciasIdenti(true);
			}else{
				forma.setBanderaColorCoincidenciasIdenti(false);
			}		
		}
		
		
	}


	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
	
}