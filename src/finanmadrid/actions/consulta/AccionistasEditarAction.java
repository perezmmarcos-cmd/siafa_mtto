package finanmadrid.actions.consulta;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AccionistasManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.AccionistasEditarForm;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class AccionistasEditarAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(AccionistasEditarAction.class);
	@SuppressWarnings("unused")
	private FilterService filterService;
	private AccionistasManejador accionistasManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		AccionistasEditarForm forma =  (AccionistasEditarForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Edicion de datos laborales Titular Fisicas para AVAL...");		
		
		  ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties
		    (ProspectoOperaciones.class, "idProsOper = ? ",  forma.getIdProsOper());
			
		    if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
		    	
					  		if (forma.getOp() != null){
								if("editarRfcAccionistaFisica".equals(forma.getOp())){
									
									RegistroTiempos tiempo = new RegistroTiempos("ACCIONISTA_FISICO","ACTUALIZAR");
									tiempo.start();
		
									Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "rfc = ? ", forma.getRfc().trim());
									if(fisicas != null) {
										
										accionistasManejador.guardarVinculoEnProspectoExistente(forma.getIdPersona(),forma.getIdProsOper(),TipoPersona.FISICA.getId(),fisicas.getIdPersona());
										forma.setMensaje("Se registro el nuevo Rfc de accionista fisico");
									}else {
										accionistasManejador.guardarRfcAccionistaFisico(forma.getIdPersona(),forma.getRfc());
										forma.setMensaje("Se registro el nuevo Rfc de accionista fisico");
									}
									
									tiempo.detener();
									tiempo.imprimir();
											
								}else if("editarRfcAccionistaMoral".equals(forma.getOp())) {
										RegistroTiempos tiempo = new RegistroTiempos("ACCIONISTA_MORAL","ACTUALIZAR");
										tiempo.start();
										
										Morales morales = (Morales) siafaManejador.findUniqueByProperties(Morales.class, "rfc = ? ", forma.getRfc().trim());
										if(morales != null) {
											
											accionistasManejador.guardarVinculoEnProspectoExistente(forma.getIdPersona(),forma.getIdProsOper(),TipoPersona.MORAL.getId(),morales.getIdPersona());
											forma.setMensaje("Se registro el nuevo Rfc de accionista fisico");
										}else {
											accionistasManejador.guardarRfcAccionistaMoral(forma.getIdPersona(),forma.getRfc());
											forma.setMensaje("Se registro el nuevo Rfc de accionista fisico");
										}
										
										forma.setMensaje("Se registro el nuevo Rfc de accionista moral");
										tiempo.detener();
										tiempo.imprimir();
											
								}
							}
			}else {
				forma.setMensaje("no es un contrato impreso");
			}
	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}
	
	

	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		AccionistasEditarForm forma =  (AccionistasEditarForm)baseForm;
		
		List<Prospecto> prospectoAcccionistasFisicasList = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11  and id.catAccesorios.tipoAccesorio = 23 and statusActivo = 'S' and  id.catPersonas.tipoPersona = 1 ",forma.getIdProsOper());
		if(!prospectoAcccionistasFisicasList.isEmpty()){
			for (Prospecto element : prospectoAcccionistasFisicasList) {
				Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", element.getId().getIdPersona());
				forma.getListaAccionistasFisicas().add(fisicas);
			}
		}
		
		List<Prospecto> prospectoAcccionistasMoralesList = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11  and id.catAccesorios.tipoAccesorio = 23 and statusActivo = 'S' and  id.catPersonas.tipoPersona = 2 ",forma.getIdProsOper());
		if(!prospectoAcccionistasMoralesList.isEmpty()){
			for (Prospecto element : prospectoAcccionistasMoralesList) {
				Morales morales = (Morales) siafaManejador.findUniqueByProperties(Morales.class, "idPersona = ? ", element.getId().getIdPersona());
				forma.getListaAccionistasMorales().add(morales);
			}
		}
		
		List<Prospecto> prospectoAcccionistasRegimen = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11  and id.catAccesorios.tipoAccesorio = 23 and statusActivo = 'S' ",forma.getIdProsOper());
		if(!prospectoAcccionistasRegimen.isEmpty()){
			for (Prospecto element : prospectoAcccionistasRegimen) {
				
				if(element!= null) {
					if(element.getId() != null) {
						if(element.getId().getIdAccesorio() != null) {
							FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas) siafaManejador.findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ",element.getId().getIdAccesorio());
								if(fmatfTProspectosAccionistas != null) {
									if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista() != null) {
										if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista() != null) {
											fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().setIdRegimenAccionista(element.getId().getIdPersona());
											
											
											forma.getAccionistasList().add(fmatfTProspectosAccionistas);

										}
									}
								}
						}
					}	
				}
			}
		}
		
	}
	
	public void setAccionistasManejador(AccionistasManejador accionistasManejador) {
		this.accionistasManejador = accionistasManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
