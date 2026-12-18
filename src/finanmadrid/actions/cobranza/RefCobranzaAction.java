package finanmadrid.actions.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.consultas.ActualizarDomicilioManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.RefCobranzaForm;
import finanmadrid.persistencia.filters.cobranza.ReferenciasPersonalesSqlFilter;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.SqlReferenciasPersonalesDato;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class RefCobranzaAction extends SiafaBaseAction{
	private   FilterService filterService;
	private   ActualizarDomicilioManejador actualizarDomicilioManejador; 

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		ActionMessages messages = new ActionMessages();
		RefCobranzaForm iform = (RefCobranzaForm) form;
		if(!Parser.isCad(iform.getIdProsOper()))
			iform.setIdProsOper(request.getParameter("idProsOper"));
		RegistroTiempos tiempo = new RegistroTiempos("COBRANZA_REFERENCIAS_PERSONALEs","CONSULTAR");
		tiempo.start();
		tiempo.detener();
		tiempo.imprimir();
		if(Parser.isCad(iform.getOp())){
			Logger.log(Logger.INFO, RefCobranzaAction.class.getName() + " op: " + iform.getOp());
			if(iform.getOp().equals("guardar")){
				
				RegistroTiempos tiempoS = new RegistroTiempos("COBRANZA_REFERENCIAS_PERSONALES","GUARDAR");
				tiempoS.start();
				
					if(iform.getId_accesorio()==null){
						
						Long idRefPersonales = siafaManejador.getMaxID(RefPersonales.class, "idRefPersonales");
						VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", new Long(iform.getIdProsOper()));
						RefPersonales refPersonalesNuevo = new RefPersonales();
						refPersonalesNuevo.setIdRefPersonales(idRefPersonales);
						refPersonalesNuevo.setMaterno(iform.getTxtMaterno());
						refPersonalesNuevo.setNombre(iform.getTxtNombre());
						refPersonalesNuevo.setPaterno(iform.getTxtPaterno());
						refPersonalesNuevo.setCatParentescos(new CatParentescos(5L));
						siafaManejador.guardar(refPersonalesNuevo);
						Prospecto prospectoNuevo = new Prospecto();
						prospectoNuevo.setId(new ProspectoId());
						prospectoNuevo.getId().setCatAccesorios(new CatAccesorios(22L));
						prospectoNuevo.getId().setCatPersonas(new CatPersonas(1L));
						prospectoNuevo.getId().setCatRoles(new CatRoles(1L));
						prospectoNuevo.getId().setIdAccesorio(idRefPersonales);
						prospectoNuevo.getId().setIdPersona(vwClientesProspecto.getIdPersona());
						prospectoNuevo.getId().setProspectoOperaciones(new ProspectoOperaciones(new Long(iform.getIdProsOper())));
						prospectoNuevo.setStatusActivo("S");
						siafaManejador.guardar(prospectoNuevo);
						
						
						Long idTelefono = siafaManejador.getMaxID(Telefonos.class, "idTelefono");
						Telefonos telefonosNuevo = new Telefonos();
						telefonosNuevo.setExtension(iform.getTxtExt());
						telefonosNuevo.setLada(iform.getTxtLada());
						telefonosNuevo.setTelefono(iform.getTxtTelefono());
						telefonosNuevo.setCatTipoTelefonos(new CatTipoTelefonos(new Long(iform.getCboTipoTel1())));
						telefonosNuevo.setIdTelefono(idTelefono);
						siafaManejador.guardar(telefonosNuevo);
						Prospecto prospectoNuevoTele = new Prospecto();
						prospectoNuevoTele.setId(new ProspectoId());
						prospectoNuevoTele.getId().setCatAccesorios(new CatAccesorios(2L));
						prospectoNuevoTele.getId().setCatPersonas(new CatPersonas(1L));
						prospectoNuevoTele.getId().setCatRoles(new CatRoles(10L));
						prospectoNuevoTele.getId().setIdAccesorio(idTelefono);
						prospectoNuevoTele.getId().setIdPersona(idRefPersonales);
						prospectoNuevoTele.getId().setProspectoOperaciones(new ProspectoOperaciones(new Long(iform.getIdProsOper())));
						prospectoNuevoTele.setStatusActivo("S");
						siafaManejador.guardar(prospectoNuevoTele);
						
						
						Long idDomicilio = siafaManejador.getMaxID(Domicilios.class, "idDomicilio");
						Domicilios domicilioNuevo = new Domicilios();
						domicilioNuevo.setCalle(iform.getTxtDir_mod());
						domicilioNuevo.setCp(iform.getTxtCp_mod());
						domicilioNuevo.setNumeroExt(iform.getTxtExt_mod());
						domicilioNuevo.setNumeroInt(iform.getTxtInt_mod());
						domicilioNuevo.setCp(iform.getTxtCp_mod());
						domicilioNuevo.setCatTiposCalle(new CatTiposCalle(new Long(iform.getCboCalle())));
						domicilioNuevo.setCatCiudades(new CatCiudades(new Long(iform.getCiudadPuente())));
						domicilioNuevo.setColonia((iform.getCboColonia()));
						domicilioNuevo.setCatEstados(new CatEstados(new Long(iform.getEstadoPuente())));
						domicilioNuevo.setIdDomicilio(idDomicilio);
						siafaManejador.guardar(domicilioNuevo);
						Prospecto prospectoNuevoDomi = new Prospecto();
						prospectoNuevoDomi.setId(new ProspectoId());
						prospectoNuevoDomi.getId().setCatAccesorios(new CatAccesorios(1L));
						prospectoNuevoDomi.getId().setCatPersonas(new CatPersonas(1L));
						prospectoNuevoDomi.getId().setCatRoles(new CatRoles(10L));
						prospectoNuevoDomi.getId().setIdAccesorio(idDomicilio);
						prospectoNuevoDomi.getId().setIdPersona(idRefPersonales);
						prospectoNuevoDomi.getId().setProspectoOperaciones(new ProspectoOperaciones(new Long(iform.getIdProsOper())));
						prospectoNuevoDomi.setStatusActivo("S");
						siafaManejador.guardar(prospectoNuevoDomi);
							
						
					}else{
 						RefPersonales refPersonalesExiste = (RefPersonales) siafaManejador.findUniqueByProperties(RefPersonales.class, "idRefPersonales = ?  ", iform.getId_accesorio());
						refPersonalesExiste.setMaterno(iform.getTxtMaterno());
						refPersonalesExiste.setNombre(iform.getTxtNombre());
						refPersonalesExiste.setPaterno(iform.getTxtPaterno());
						siafaManejador.guardar(refPersonalesExiste);
						
						List<Prospecto> prospectoList2 = (List<Prospecto>) siafaManejador.findByProperties
						(Prospecto.class, "id.idPersona = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 10 and id.catAccesorios.tipoAccesorio = 2 ", 
								iform.getId_accesorio(),new Long(iform.getIdProsOper()));
						
						if(!prospectoList2.isEmpty()){
							for (Prospecto elemento : prospectoList2) {
								Telefonos telefonos = (Telefonos) siafaManejador.findUniqueByProperties(Telefonos.class, "idTelefono = ?  ", elemento.getId().getIdAccesorio());
								telefonos.setExtension(iform.getTxtExt());
								telefonos.setLada(iform.getTxtLada());
								telefonos.setTelefono(iform.getTxtTelefono());
								telefonos.setCatTipoTelefonos(new CatTipoTelefonos(new Long(iform.getCboTipoTel1())));
								siafaManejador.guardar(telefonos);
							}					
						}
						
						List<Prospecto> prospectoList3 = (List<Prospecto>) siafaManejador.findByProperties
						(Prospecto.class, "id.idPersona = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 10 and id.catAccesorios.tipoAccesorio = 1 ", 
								iform.getId_accesorio(),new Long(iform.getIdProsOper()));
						
						if(!prospectoList3.isEmpty()){
							for (Prospecto elemento : prospectoList3) {
								Domicilios domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", elemento.getId().getIdAccesorio());
								domicilios.setCalle(iform.getTxtDir_mod());
								domicilios.setCp(iform.getTxtCp_mod());
								domicilios.setNumeroExt(iform.getTxtExt_mod());
								domicilios.setNumeroInt(iform.getTxtInt_mod());
								domicilios.setCatTiposCalle(new CatTiposCalle(new Long(iform.getCboCalle())));
								domicilios.setCatCiudades(new CatCiudades(new Long(iform.getCiudadPuente())));
								domicilios.setColonia(iform.getCboColonia());
								domicilios.setCatEstados(new CatEstados(new Long(iform.getEstadoPuente())));
								siafaManejador.guardar(domicilios);
							}					
						}
						
					}
				iform.setId_accesorio(null);
				tiempoS.detener();
				tiempoS.imprimir();
				
			} else if(iform.getOp().equals("llenar")){
				//RegistroTiempos tiempoD = new RegistroTiempos("COBRANZA_REFERENCIAS","CONSULTAR");
				//tiempoD.start();
				
				List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties
				(Prospecto.class, "id.idAccesorio = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 22 ", 
						iform.getId_accesorio(),new Long(iform.getIdProsOper()));
				if(!prospectoList.isEmpty()){
					for (Prospecto elemento : prospectoList) {
						RefPersonales refPerson = (RefPersonales) siafaManejador.findUniqueByProperties(RefPersonales.class, "idRefPersonales = ?  ", elemento.getId().getIdAccesorio());
						iform.setTxtMaterno(refPerson.getMaterno());
						iform.setTxtPaterno(refPerson.getPaterno());
						iform.setTxtNombre(refPerson.getNombre());
					}					
				}
				
				List<Prospecto> prospectoList2 = (List<Prospecto>) siafaManejador.findByProperties
				(Prospecto.class, "id.idPersona = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 10 and id.catAccesorios.tipoAccesorio = 2 ", 
						iform.getId_accesorio(),new Long(iform.getIdProsOper()));
				
				if(!prospectoList2.isEmpty()){
					for (Prospecto elemento : prospectoList2) {
						Telefonos telefonos = (Telefonos) siafaManejador.findUniqueByProperties(Telefonos.class, "idTelefono = ?  ", elemento.getId().getIdAccesorio());
						iform.setTxtExt(telefonos.getExtension());
						iform.setTxtLada(telefonos.getLada());
						iform.setTxtTelefono(telefonos.getTelefono());
						iform.setCboTipoTel((telefonos.getCatTipoTelefonos().getCveTipoTelefono()==null?"":telefonos.getCatTipoTelefonos().getCveTipoTelefono().toString()));
					}					
				}
				
				List<Prospecto> prospectoList3 = (List<Prospecto>) siafaManejador.findByProperties
				(Prospecto.class, "id.idPersona = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 10 and id.catAccesorios.tipoAccesorio = 1 ", 
						iform.getId_accesorio(),new Long(iform.getIdProsOper()));
				
				if(!prospectoList3.isEmpty()){
					for (Prospecto elemento : prospectoList3) {
						Domicilios domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", elemento.getId().getIdAccesorio());
						iform.setTxtDir_mod(domicilios.getCalle());
						iform.setTxtCp_mod(domicilios.getCp());
						iform.setTxtExt_mod(domicilios.getNumeroExt());
						iform.setTxtInt_mod(domicilios.getNumeroInt());
						iform.setCboCalle(domicilios.getCatTiposCalle().getCveTipoCalle().toString());
						iform.setCboCiu(domicilios.getCatCiudades().getCveCiudad().toString());
						iform.setCboColonia(domicilios.getColDesc());
						iform.setCboEdo(domicilios.getCatEstados().getCveEstado().toString());
					}					
				}
				//tiempoD.detener();
				//tiempoD.imprimir();
			}else if(iform.getOp().equals("eliminar")){
				
				if(iform.getId_accesorio()!=null){
					RegistroTiempos tiempoD = new RegistroTiempos("COBRANZA_REFERENCIAS","ELIMINAR");
					tiempoD.start();
					
					List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties
					(Prospecto.class, "id.idAccesorio = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 22 ", 
							iform.getId_accesorio(),new Long(iform.getIdProsOper()));
					if(!prospectoList.isEmpty()){
						for (Prospecto elemento : prospectoList) {
							RefPersonales refPerson = (RefPersonales) siafaManejador.findUniqueByProperties(RefPersonales.class, "idRefPersonales = ?  ", elemento.getId().getIdAccesorio());
							siafaManejador.eliminar(refPerson);
							siafaManejador.eliminar(elemento);
						}					
					}
					
					
					List<Prospecto> prospectoList2 = (List<Prospecto>) siafaManejador.findByProperties
					(Prospecto.class, "id.idPersona = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 10 and id.catAccesorios.tipoAccesorio = 2 ", 
							iform.getId_accesorio(),new Long(iform.getIdProsOper()));
					
					if(!prospectoList2.isEmpty()){
						for (Prospecto elemento : prospectoList2) {
							Telefonos telefonos = (Telefonos) siafaManejador.findUniqueByProperties(Telefonos.class, "idTelefono = ?  ", elemento.getId().getIdAccesorio());
							siafaManejador.eliminar(telefonos);
							siafaManejador.eliminar(elemento);
						}					
					}
					
					List<Prospecto> prospectoList3 = (List<Prospecto>) siafaManejador.findByProperties
					(Prospecto.class, "id.idPersona = ? and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catRoles.idRol = 10 and id.catAccesorios.tipoAccesorio = 1 ", 
							iform.getId_accesorio(),new Long(iform.getIdProsOper()));
					
					if(!prospectoList3.isEmpty()){
						for (Prospecto elemento : prospectoList3) {
							Domicilios domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", elemento.getId().getIdAccesorio());
							siafaManejador.eliminar(domicilios);
							siafaManejador.eliminar(elemento);
						}					
					}
					tiempoD.detener();
					tiempoD.imprimir();					
				}
				
			}
		}
			
//		if (!errores.isEmpty())
//		{
//			saveErrors(request, errores);
//		}
//		if (!messages.isEmpty())
//		{
//			saveMessages(request, messages);
//		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setActualizarDomicilioManejador(
			ActualizarDomicilioManejador actualizarDomicilioManejador) {
		this.actualizarDomicilioManejador = actualizarDomicilioManejador;
	}


	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		RefCobranzaForm form = (RefCobranzaForm) baseForm;

		ReferenciasPersonalesSqlFilter filter = new ReferenciasPersonalesSqlFilter(new Long(form.getIdProsOper()),"PERSONALES");
		List<SqlReferenciasPersonalesDato> datosConsultaLista = (List<SqlReferenciasPersonalesDato>) filterService.findBySqlFilter(filter);
		request.setAttribute("listaPersonales", datosConsultaLista);

		ReferenciasPersonalesSqlFilter filter2 = new ReferenciasPersonalesSqlFilter(new Long(form.getIdProsOper()),"COBRANZA");
		List<SqlReferenciasPersonalesDato> datosConsultaLista2 = (List<SqlReferenciasPersonalesDato>) filterService.findBySqlFilter(filter2);
		request.setAttribute("listaCobranza", datosConsultaLista2);

		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		RefCobranzaForm form = (RefCobranzaForm) baseForm;
		if(Parser.isCad(form.getTxtCp_mod())) 
		{			
			List<NombreValor> list[] = actualizarDomicilioManejador.mkListCp(form.getTxtCp_mod()); // 0 Cd	1 Col	2 Edo
			form.setListCiu(list[0]);
			form.setListCol(list[1]);
			form.setListEdo(list[2]);
			if (list[0].size()==0) 
			{
				session.setAttribute("msgCP", "0");
				form.setTxtCp_mod("");
			}else 
				session.setAttribute("msgCP", "1");
		}
		actualizarDomicilioManejador.cargaCombosRefCobranza(form);
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", new Long(form.getIdProsOper()));
		Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?  ", new Long(form.getIdProsOper()));
		form.setCliente(vwClientesProspecto.getNombreCompletoN());
		form.setContrato(operaciones.getNumeroContrato());
	}
	

}