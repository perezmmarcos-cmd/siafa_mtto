package finanmadrid.actions.pld;

import java.util.Collections;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoPersonaSolicitud;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCadenasRegimenMoral;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.pld.DictamenPldForm;
import finanmadrid.persistencia.filters.pld.ConsultaAccionistasPldSqlFilter;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatProfesiones;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatTiposBanxico;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitPld;
import finanmadrid.persistencia.pojo.FmatfTProveedorRecursos;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.SqlAccionistasPld;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class DictamenPldAction extends SiafaAction{
	private static Log log = LogFactory.getLog(DictamenPldAction.class);
	
	
	
	
	public ActionForward cambioEstatus(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		DictamenPldForm forma=(DictamenPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Estatus..");
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_DICTAMEN_PLD","CONSULTAR");
			
			  ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", forma.getSolicitud());
			  prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion());
			  prospectoOperaciones.getCatStatusOperacion().setCveStatus(forma.getEstatus());
			  getSiafaManejador().guardar(prospectoOperaciones);
			
			tiempo.detener();
			tiempo.imprimir();
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla DictamenPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	
	
	/**
	 *Realiza la carga de los metodos encargados de pintar la informacion desde la consulta hasta la forma 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		DictamenPldForm forma=(DictamenPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Consulta Dictamen PLD..");
			if(forma.getIdProsOper().equals("")){
				convierteContratoEnSolicitud(forma);
			}
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_DICTAMEN_PLD","CONSULTAR");
			tiempo.start();
			cargarInformacionTitular(forma);
			cargarInformacionAval(forma);
			cargarActividadEconomicaTitular(forma);
			cargarActividadEconomicaAval(forma);
			tiempo.detener();
			tiempo.imprimir();
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla DictamenPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	/**
	 * pinta la informacion economica del aval
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public void cargarActividadEconomicaAval(DictamenPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				List<Prospecto> prospectoEmpleo = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));

				  if(!prospectoEmpleo.isEmpty()){
					  boolean numeroAval = false;
					  Long tipoAccesorio = 0L;
					  Long idAccesorio = 0L;
					  for (Prospecto elemento : prospectoEmpleo) {
						  if(numeroAval == false){
						  Empleos empleos =(Empleos)getSiafaManejador().findUniqueByProperties(Empleos.class, "idEmpleo = ?", elemento.getId().getIdAccesorio());
						 
						Prospecto prosF = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());
						Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());

						if(prosF != null){
							tipoAccesorio = prosF.getId().getCatAccesorios().getTipoAccesorio();
							idAccesorio = prosF.getId().getIdAccesorio();
						}else if (prosM != null){
							tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
							idAccesorio = prosM.getId().getIdAccesorio();
											
						}
						  
						  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(tipoAccesorio)){
							  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", idAccesorio);
						  if(prospectosFisicos.getCatProfesiones()!=null){
							  CatProfesiones catProfesiones = (CatProfesiones) getSiafaManejador().findUniqueByProperties(CatProfesiones.class, "cveProfesion = ? ", prospectosFisicos.getCatProfesiones().getCveProfesion());
							  forma.setProfesionAval(catProfesiones.getDescripcion());
						  }else{
							  forma.setProfesionAval("");
						  }
								forma.setPuestoAval(empleos.getPuesto());
								forma.setTipoContratoAval(empleos.getCatTiposContrato().getDescripcion());
								forma.setEmpresaAval(empleos.getNombre());
								forma.setGiroAval(empleos.getCatActividades().getDescripcion());
								forma.setActividadAval(empleos.getGiro());
								
						  }else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
//								forma.setProfesionAval(empleos.getPuesto());
//								forma.setPuestoAval(empleos.getGiro());
//								forma.setTipoContratoAval(empleos.getCatTiposContrato().getDescripcion());
//								forma.setEmpresaAval(empleos.getNombre());
//								forma.setGiroAval(empleos.getCatActividades().getDescripcion());
//								forma.setActividadTitular("");
						  }
						  numeroAval = true;
						  continue;
					  }else if(numeroAval == true){
							  
							  Empleos empleos2 =(Empleos)getSiafaManejador().findUniqueByProperties(Empleos.class, "idEmpleo = ?", elemento.getId().getIdAccesorio());

								Prospecto prosF = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());
								Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());

								if(prosF != null){
									tipoAccesorio = prosF.getId().getCatAccesorios().getTipoAccesorio();
									idAccesorio = prosF.getId().getIdAccesorio();
								}else if (prosM != null){
									tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
									idAccesorio = prosM.getId().getIdAccesorio();
													
								}
							  
							  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(tipoAccesorio)){
								  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", idAccesorio);
								  if(prospectosFisicos.getCatProfesiones() != null){
									  CatProfesiones catProfesiones = (CatProfesiones) getSiafaManejador().findUniqueByProperties(CatProfesiones.class, "cveProfesion = ? ", prospectosFisicos.getCatProfesiones().getCveProfesion());
										forma.setProfesionAval2((catProfesiones.getDescripcion()==null)?"":catProfesiones.getDescripcion());
								  }else{
										forma.setProfesionAval2("");
								  }
									forma.setPuestoAval2(empleos2.getPuesto());
									forma.setTipoContratoAval2(empleos2.getCatTiposContrato().getDescripcion());
									forma.setEmpresaAval2(empleos2.getNombre());
									forma.setGiroAval2(empleos2.getCatActividades().getDescripcion());
									forma.setActividadAval2(empleos2.getGiro());
									
							  }else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
//									forma.setProfesionAval2(empleos2.getPuesto());
//									forma.setPuestoAval2(empleos2.getGiro());
//									forma.setTipoContratoAval2(empleos2.getCatTiposContrato().getDescripcion());
//									forma.setEmpresaAval2(empleos2.getNombre());
//									forma.setGiroAval2(empleos2.getCatActividades().getDescripcion());
//									forma.setActividadTitular("");
							  }
							  
						  }
					}
			}
				  
				  
				  List<Prospecto> prospectoEmpleo2 = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 15 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
				  
				  if(!prospectoEmpleo2.isEmpty()){
					  boolean numeroAval = false;
					  Long tipoAccesorio = 0L;
					  for (Prospecto elemento2 : prospectoEmpleo2) {
						  if(numeroAval == false){
						 
						Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento2.getId().getIdPersona());

						if (prosM != null){
							tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
						}
						
						 if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
							  InfEconomicaMoral infEconomicaMoral2 = (InfEconomicaMoral) getSiafaManejador().findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", elemento2.getId().getIdAccesorio());
							  CatClavesBanxico claveBanxico2 = (CatClavesBanxico) getSiafaManejador().findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ? ", infEconomicaMoral2.getCatClavesBanxico().getCveClaveBanxico());
							  CatTiposBanxico tiposBanxico2 = (CatTiposBanxico) getSiafaManejador().findUniqueByProperties(CatTiposBanxico.class, "cveTipoBanxico = ? ", claveBanxico2.getCatTiposBanxico().getCveTipoBanxico());
							  Morales morales2 =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", prosM.getId().getIdPersona());
							  forma.setEmpresaAval(morales2.getRazonSocial());
							  forma.setGiroAval(claveBanxico2.getNombreBanxico());
							  forma.setActividadAval(tiposBanxico2.getTipoBanxico());
							  
						  }
						  numeroAval = true;
						  continue;
					  }else if(numeroAval == true){
							  
								Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento2.getId().getIdPersona());

								if (prosM != null){
									tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
								}
							  
								if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
									  InfEconomicaMoral infEconomicaMoral3 = (InfEconomicaMoral) getSiafaManejador().findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", elemento2.getId().getIdAccesorio());
									  CatClavesBanxico claveBanxico3 = (CatClavesBanxico) getSiafaManejador().findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ? ", infEconomicaMoral3.getCatClavesBanxico().getCveClaveBanxico());
									  CatTiposBanxico tiposBanxico3 = (CatTiposBanxico) getSiafaManejador().findUniqueByProperties(CatTiposBanxico.class, "cveTipoBanxico = ? ", claveBanxico3.getCatTiposBanxico().getCveTipoBanxico());
									  Morales morales3 =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", prosM.getId().getIdPersona());
									  forma.setEmpresaAval2(morales3.getRazonSocial());
									  forma.setGiroAval2(claveBanxico3.getNombreBanxico());
									  forma.setActividadAval2(tiposBanxico3.getTipoBanxico());
							   }
							  
						  }
					}
			}
				  
				  
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar cargarActividadEconomicaAval.");
		}
	}
	
	/**
	 * pinta informacion economica del titular
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void cargarActividadEconomicaTitular(DictamenPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in(4,9) and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
				  Prospecto prospectoEmpleo = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
				 
				  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
					  Empleos empleos =(Empleos)getSiafaManejador().findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospectoEmpleo.getId().getIdAccesorio());
					  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					  CatProfesiones catProfesiones = (CatProfesiones) getSiafaManejador().findUniqueByProperties(CatProfesiones.class, "cveProfesion = ? ", prospectosFisicos.getCatProfesiones().getCveProfesion());
						forma.setProfesionTitular(catProfesiones.getDescripcion());
						forma.setPuestoTitular(empleos.getPuesto());
						forma.setTipoContratoTitular(empleos.getCatTiposContrato().getDescripcion());
						forma.setEmpresaTitular(empleos.getNombre());
						forma.setGiroTitular(empleos.getCatActividades().getDescripcion());
						forma.setActividadTitular(empleos.getGiro());
						
				  }else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
					  Prospecto idAccesorio = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 15 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
					  Prospecto idPersonaMoral = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
					  Morales razonSocial = (Morales) getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", idPersonaMoral.getId().getIdPersona());

					        forma.setProfesionTitular("");
							forma.setPuestoTitular("");
							forma.setTipoContratoTitular("");
							forma.setEmpresaTitular(razonSocial.getRazonSocial());
						  if(idAccesorio!= null){
							  InfEconomicaMoral infEconomicaMoral = (InfEconomicaMoral) getSiafaManejador().findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", idAccesorio.getId().getIdAccesorio());
							  CatClavesBanxico claveBanxico = (CatClavesBanxico) getSiafaManejador().findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ? ", infEconomicaMoral.getCatClavesBanxico().getCveClaveBanxico());
							  CatTiposBanxico tiposBanxico = (CatTiposBanxico) getSiafaManejador().findUniqueByProperties(CatTiposBanxico.class, "cveTipoBanxico = ? ", claveBanxico.getCatTiposBanxico().getCveTipoBanxico());
								forma.setGiroTitular(claveBanxico.getNombreBanxico());
								forma.setActividadTitular(tiposBanxico.getTipoBanxico());
		
						  }else{
								forma.setGiroTitular("");
								forma.setActividadTitular("");
						  }
				  }
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar cargarActividadEconomicaTitular.");
		}
	}
	
	/**
	 * pinta la informacion de los avales, cuando se ha obtenido el dictamen de pld
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public void cargarInformacionAval(DictamenPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				  List<Prospecto> prospecto = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
				  if(!prospecto.isEmpty()){
					  
				boolean numeroAval = false;	  
				for (Prospecto elemento : prospecto) {
					
					if(numeroAval == false){
						FmatfTpldValidacion pldTipoAval1 = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 2 and idTipoPerPld = 2 ", new Long(forma.getIdProsOper()));
						  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())){
								Fisicas fisicas =(Fisicas)getSiafaManejador().findUniqueByProperties(Fisicas.class, "idPersona = ? ", elemento.getId().getIdPersona());
								forma.setNombreAvalCompleto(fisicas.getNombreCompletoN());
						  }else if (new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())) {
								Morales morales =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", elemento.getId().getIdPersona());
								forma.setNombreAvalCompleto(morales.getRazonSocial());
						  }
								CatRoles catRoles =(CatRoles)getSiafaManejador().findUniqueByProperties(CatRoles.class, "idRol = ? ", TipoPersonaSolicitud.AVAL.getId());
								forma.setRolAval(catRoles.getDescripcion());
								if(pldTipoAval1 != null){
								FmatfTpldValidacion fmatfTpld = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 2 and idTipoPerPld = 2 ", new Long(forma.getIdProsOper()));
								    if(fmatfTpld != null){
								    	if(fmatfTpld.getFmatfTcatCoincidenciasRegi()!=null){
											forma.setEstatusRestringidasA(fmatfTpld.getFmatfTcatCoincidenciasRegi().getDescripcion());
									    	}
									    	if(fmatfTpld.getFmatfTcatValidacionIdentif()!=null){
											forma.setEstatusValidacionA(fmatfTpld.getFmatfTcatValidacionIdentif().getDescripcion());
									    	}
								    }
								} 
							numeroAval = true;
							continue;
					}
					if(numeroAval == true){		
							
								  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())){
										Fisicas fisicas =(Fisicas)getSiafaManejador().findUniqueByProperties(Fisicas.class, "idPersona = ? ", elemento.getId().getIdPersona());
										forma.setNombreAvalCompleto2(fisicas.getNombreCompletoN());
								  }else if (new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())) {
										Morales morales =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", elemento.getId().getIdPersona());
										forma.setNombreAvalCompleto2(morales.getRazonSocial());
								  }
										CatRoles catRoles2 =(CatRoles)getSiafaManejador().findUniqueByProperties(CatRoles.class, "idRol = ? ", TipoPersonaSolicitud.AVAL.getId());
										forma.setRolAval2(catRoles2.getDescripcion());
										
										FmatfTpldValidacion fmatfTpld = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 2 and idTipoPerPld = 2 ", new Long(forma.getIdProsOper()));
										   if(fmatfTpld != null){
											   if(fmatfTpld.getFmatfTcatCoincidenciasRegi()!=null){
													  forma.setEstatusRestringidasA2(fmatfTpld.getFmatfTcatCoincidenciasRegi().getDescripcion());
													}
												   if(fmatfTpld.getFmatfTcatValidacionIdentif()!=null){
													  forma.setEstatusValidacionA2(fmatfTpld.getFmatfTcatValidacionIdentif().getDescripcion());
												   }
										   }
					}
				}//for
				
		        }
				}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargarInformacionAval.");
		}
	}
	
	/**
	 * pinta la informacion del titular en la validacion del dictamen pld
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public void cargarInformacionTitular(DictamenPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				
				List<FmatfTBitPld> fmatfTBitPldLista = (List<FmatfTBitPld>) getSiafaManejador().findByProperties(FmatfTBitPld.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
				Collections.reverse(fmatfTBitPldLista);
				forma.setListaBitacora(fmatfTBitPldLista);
				
				VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
				forma.setNombreTitularCompleto(vwClientesProspecto.getNombreCompletoN());
				
				//CatRoles catRoles =(CatRoles)getSiafaManejador().findUniqueByProperties(CatRoles.class, "idRol = ? ", TipoPersonaSolicitud.TITULAR.getId());
				//forma.setRolTitular(catRoles.getDescripcion());
				
				FmatfTpldValidacion fmatfTpld = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 1 and idTipoPerPld = 1 ", new Long(forma.getIdProsOper()));
				if(fmatfTpld != null){
					//forma.setEstatusRestringidasT(fmatfTpld.getFmatfTcatCoincidenciasRegi().getDescripcion());
					//forma.setEstatusValidacionT(fmatfTpld.getFmatfTcatValidacionIdentif().getDescripcion());
					forma.setClasificacion(fmatfTpld.getFmatfTcatClasificacionRies().getDescripcion());
					forma.setDictamen(fmatfTpld.getDictamen());
				}
				
				
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", new Long(forma.getIdProsOper()));
				CatStatusOperacion catStatusOperacion = (CatStatusOperacion) getSiafaManejador().findUniqueByProperties(CatStatusOperacion.class, "cveStatus = ?", prospectoOperaciones.getCatStatusOperacion().getCveStatus());
				forma.setEstatusGeneral("Estatus: "+catStatusOperacion.getDescripcion());
				
				
				String proveedorRecursos = "";
				  List<FmatfTProveedorRecursos> fmatfTProveedorRecursosLista = (List<FmatfTProveedorRecursos>) getSiafaManejador().findByProperties(FmatfTProveedorRecursos.class, 
						  "id.prospectoOperaciones.idProsOper = ? " +
						  " ", new Long(forma.getIdProsOper()));
				  if(!fmatfTProveedorRecursosLista.isEmpty()){
					  for (FmatfTProveedorRecursos element : fmatfTProveedorRecursosLista) {
						  proveedorRecursos = "PROPIETARIO REAL DE LOS RECURSOS >>>>>>>> Nombre: ( "+(element.getNombre()==null?"":element.getNombre())+"    " +
						  		""+(element.getPaterno()==null?"":element.getPaterno())+" "+(element.getMaterno()==null?"":element.getMaterno())+"  )     "+
						  		"RFC: ( "+(element.getRfc()==null?"":element.getRfc())+" )      "+""+
						  		"Relacion con Titular: ( "+(element.getFmatfTCatParientesConPep()==null?"":element.getFmatfTCatParientesConPep().getDescripcion())+" ) ";
					}
				  } 
				forma.setProveedorRecursos(proveedorRecursos);
				
				ConsultaAccionistasPldSqlFilter consultaAccionistasPldSqlFilter =new ConsultaAccionistasPldSqlFilter(new Long(forma.getIdProsOper()),TipoCadenasRegimenMoral.FULL_LOTE.getDescripcion());
				List <SqlAccionistasPld> listaAccionistas = (List <SqlAccionistasPld>) getFilterService().findBySqlFilter(consultaAccionistasPldSqlFilter);
				if(!listaAccionistas.isEmpty()){
					forma.setListaAccionistas(listaAccionistas);
				}
				
				

			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargarInformacionTitular.");
		}
	}
	
	/**
	 * convierte un contrato en solicitud
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void convierteContratoEnSolicitud(DictamenPldForm forma)throws FinanMadridException{
		try {
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", forma.getNumeroContrato());
			  if(operaciones != null){
				  forma.setIdProsOper(operaciones.getProspectoOperaciones().getIdProsOper().toString());
			  }
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en convierteContratoEnSolicitud.");
		}
	}

}
