package finanmadrid.actions.apertura.pmorales;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoRegimenMoral;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pmorales.RegimenMoralesForm;
import finanmadrid.persistencia.pojo.FmatfTCatCargoPuestoReal;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.FmatfTRegimenAccionista;
import finanmadrid.persistencia.pojo.Prospecto;

public class RegimenMoralesAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(RegimenMoralesAction.class);

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		RegimenMoralesForm form = (RegimenMoralesForm) baseForm;	
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de RegimenMoralesAction...");		
		
		
		
		if (form.getOp() != null){ 
			if ("regimenActualiza".equals(form.getOp())){
				
				boolean validaGuardarPropietario = true;
				Long conteoAccionistas = SiafaConstantes.CERO_LONG;
				
				List<FmatfTProspectosAccionistas> listaAccionistas = new ArrayList<FmatfTProspectosAccionistas>();
				
				List<Prospecto> prospectoNuevoValidaLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11 " +
						"and id.catAccesorios.tipoAccesorio in (23) and statusActivo = 'S'", new Long(form.getIdProsOper()));
				if(!prospectoNuevoValidaLista.isEmpty()){
					for (Prospecto element : prospectoNuevoValidaLista) {
						FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas)  siafaManejador.findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", element.getId().getIdAccesorio());
						if(fmatfTProspectosAccionistas != null){
							if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista() != null){
								if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista() != null){
									if(new Long(form.getIdPersona()).equals(element.getId().getIdPersona())){
										fmatfTProspectosAccionistas.setFmatfTRegimenAccionista(new FmatfTRegimenAccionista(form.getComboRegimen()));
										listaAccionistas.add(fmatfTProspectosAccionistas);
									}else{
										listaAccionistas.add(fmatfTProspectosAccionistas);
									}
								}
							}else{
								if(new Long(form.getIdPersona()).equals(element.getId().getIdPersona())){
									FmatfTProspectosAccionistas fmatfTProspectosAccionistasNuevo = new FmatfTProspectosAccionistas();
									fmatfTProspectosAccionistasNuevo.setFmatfTRegimenAccionista(new FmatfTRegimenAccionista(form.getComboRegimen()));
									listaAccionistas.add(fmatfTProspectosAccionistasNuevo);
								}else{
									listaAccionistas.add(fmatfTProspectosAccionistas);
								}
							}
						}
					}
					
					if(!listaAccionistas.isEmpty()){
						for (FmatfTProspectosAccionistas element : listaAccionistas) {
							if(element.getFmatfTRegimenAccionista() != null){
								if(element.getFmatfTRegimenAccionista().getIdRegimenAccionista() != null){
									
									if(TipoRegimenMoral.PROPIETARIO_REAL_INDIRECTO.getClave().equals(element.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
											TipoRegimenMoral.PROPIETARIO_REAL_POR_CARGO_O_PUESTO.getClave().equals(element.getFmatfTRegimenAccionista().getIdRegimenAccionista()) || 
													TipoRegimenMoral.PROPIETARIO_REAL_SIN_CARGO_O_PUESTO.getClave().equals(element.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ){
										conteoAccionistas++;
									}
								}
							}
							
						}
					}
					
//					for (Prospecto element : prospectoNuevoValidaLista) {
//						FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas)  siafaManejador.findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", element.getId().getIdAccesorio());
//						if(fmatfTProspectosAccionistas != null){
//							if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista() != null){
//								if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista() != null){
//									
//									if(TipoRegimenMoral.PROPIETARIO_REAL_INDIRECTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
//											TipoRegimenMoral.PROPIETARIO_REAL_POR_CARGO_O_PUESTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) || 
//													TipoRegimenMoral.PROPIETARIO_REAL_SIN_CARGO_O_PUESTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ){
//										conteoAccionistas++;
//									}
//								}
//							}
//						}
//					}					
					
				}
				
				if(conteoAccionistas > SiafaConstantes.UNO_LONG){
					validaGuardarPropietario = false;
				}
			
				
				if(validaGuardarPropietario){
					List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11 " +
							"and id.catAccesorios.tipoAccesorio in (23) and statusActivo = 'S' and id.idPersona = ?  ", new Long(form.getIdProsOper()), new Long(form.getIdPersona()));
					if(!prospectoNuevoLista.isEmpty()){
						for (Prospecto element : prospectoNuevoLista) {
							FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas) 
							siafaManejador.findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", element.getId().getIdAccesorio());
							fmatfTProspectosAccionistas.setFmatfTRegimenAccionista(new FmatfTRegimenAccionista(form.getComboRegimen()));
							siafaManejador.guardar(fmatfTProspectosAccionistas);
						}
					}					
				}else{
					form.setMensajeSalida("Ya se ha guardado el regimen de propietario real PROPIETARIO_REAL_INDIRECTO/PROPIETARIO_REAL_POR_CARGO_O_PUESTO/PROPIETARIO_REAL_SIN_CARGO_O_PUESTO ");
				}

				
				
				
				
			}else if("puestoActualiza".equals(form.getOp())){
				
				List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11 " +
						"and id.catAccesorios.tipoAccesorio in (23) and statusActivo = 'S' and id.idPersona = ?  ", new Long(form.getIdProsOper()), new Long(form.getIdPersona()));
				if(!prospectoNuevoLista.isEmpty()){
					for (Prospecto element : prospectoNuevoLista) {
						FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas) 
						siafaManejador.findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", element.getId().getIdAccesorio());
						fmatfTProspectosAccionistas.setFmatfTCatCargoPuestoReal(new FmatfTCatCargoPuestoReal(form.getComboCargoPuestoReal()));
						siafaManejador.guardar(fmatfTProspectosAccionistas);
						form.setMensajeSalida("Ya se ha guardado el regimen de propietario real ");

					}
				}
				
			}
			
			
			
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		RegimenMoralesForm form = (RegimenMoralesForm) baseForm;	
		
		List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11 " +
				"and id.catAccesorios.tipoAccesorio in (23) and statusActivo = 'S' and id.idPersona = ?  ", new Long(form.getIdProsOper()), new Long(form.getIdPersona()));
		if(!prospectoNuevoLista.isEmpty()){
			for (Prospecto element : prospectoNuevoLista) {
				FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas) 
				
				siafaManejador.findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", element.getId().getIdAccesorio());
				if(fmatfTProspectosAccionistas.getFmatfTCatCargoPuestoReal() != null){
					if(fmatfTProspectosAccionistas.getFmatfTCatCargoPuestoReal().getIdCargoPuestoReal() != null){
						form.setComboCargoPuestoReal(fmatfTProspectosAccionistas.getFmatfTCatCargoPuestoReal().getIdCargoPuestoReal());
					}
				}
				if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista() != null){
					if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista() != null){
						form.setComboRegimen(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista());
					}
				}
			}
		}
		
		form.setListaRegimen(catalogosService.getCatalogoComoClaveDescripcion(FmatfTRegimenAccionista.class, "idRegimenAccionista", "descripcion"));
		form.setListaCargoPuestoReal(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatCargoPuestoReal.class, "idCargoPuestoReal", "descripcion"));
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {

	}
	
	
	
}
