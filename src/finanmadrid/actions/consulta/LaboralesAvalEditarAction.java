package finanmadrid.actions.consulta;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.LaboralesEditarForm;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.FmatFtEmpleoInegi;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatSectorEmpresa;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.Fechas;

public class LaboralesAvalEditarAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(LaboralesEditarAction.class);
	@SuppressWarnings("unused")
	private FilterService filterService;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		LaboralesEditarForm forma =  (LaboralesEditarForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Edicion de datos laborales Titular Fisicas para AVAL...");		
		
		  ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties
		    (ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
			
		    if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
		    	

		    		VwConsultaAvales vwConsultaAvales = (VwConsultaAvales) siafaManejador.findUniqueByProperties
				    (VwConsultaAvales.class, "id.idProsOper = ?  and id.statusActivo = 'S'  ", new Long(forma.getIdProsOper()));
		    		
		    		if(vwConsultaAvales ==null){
		    			
		    			
		    			forma.setMensajeLaborales("El contrato no tiene aval...");
		    			
		    		}else{
		    			
		    			
					  	if(TipoPersona.FISICA.getDescripcion().equals(vwConsultaAvales.getId().getTipo())){
					  		
					  		
					  		if (forma.getOp() != null){
								if("ActualizarBrutos".equals(forma.getOp())){
									forma.setOp("");
								    Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 6 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
								    InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) siafaManejador.findUniqueByProperties(InfEconomicaFisica.class, "idIef = ? ", prospecto.getId().getIdAccesorio());
								    infEconomicaFisica.setIngresoBruto(forma.getBrutosTxt());
								    infEconomicaFisica.setIngresoFijo(forma.getNetoTxt());
								    infEconomicaFisica.setIngresoBienRaiz(forma.getVariableTxt());
								    infEconomicaFisica.setOtroIngreso(forma.getOtrosIngresosTxt());
								    infEconomicaFisica.setIngresoBienRaizConcepto(forma.getIngresoBienRaizOtroConceptoTxt());
								    infEconomicaFisica.setIngresoOtroConcepto(forma.getIngresoOtroConceptoTxt());
								    siafaManejador.guardar(infEconomicaFisica);
								}else if("ActualizarLaboral".equals(forma.getOp())){
									
								    Prospecto prospectoFisico = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 2 " +
								    		"and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' " +
								    		"and id.prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));

								    ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? " +
								    		" ", prospectoFisico.getId().getIdAccesorio());
										
								    prospectosFisicos.getCatProfesiones().setCveProfesion(new Long(forma.getCboProfesion()));
								    prospectosFisicos.setInicioLaboral(Parser.mkDate(forma.getTxtInicioLaboral()));
								    prospectosFisicos.setContratoActual(Parser.mkDate(forma.getTxtContratoActual()));
									siafaManejador.guardar(prospectosFisicos);
									
									
									Prospecto prospectoEmpleo = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 2 " +
								    		"and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' " +
								    		"and id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? ", new Long(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()));

								    Empleos empleos = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, "idEmpleo = ? " +
								    		" ", prospectoEmpleo.getId().getIdAccesorio());

								    if(forma.getCboEmpleoInegi() != null){
								    	empleos.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(forma.getCboEmpleoInegi()));
								    }else{
								    	empleos.getFmatFtEmpleoInegi().setIdEmpleoInegi(forma.getCboEmpleoInegi());
								    }
								    if(forma.getCboActividadCnbv() != null){
								    	empleos.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(forma.getCboActividadCnbv()));
								    }else{
								       	empleos.getFmatfTCatActividadEcoCnbv().setIdActividadEcoCnbv(forma.getCboActividadCnbv());
								    }
								    
									if(forma.getCboTipoContrato() != null){
										empleos.getCatTiposContrato().setCveContrato(new Long(forma.getCboTipoContrato()));
									}
									empleos.setNombre(forma.getTxtEmpresa());
									empleos.setPuesto(forma.getTxtPuesto());
									empleos.getCatActividades().setCveActividad(new Long(forma.getCboGiroEmpresa()));
									empleos.setGiro(forma.getTxtActEmpresa());
									if(forma.getTxtAntigLaboral()!=null){
										empleos.setMesesLaborados(new Long(forma.getTxtAntigLaboral()));
									}
									empleos.setNombreJefeInmediato(forma.getNombreJefeInmediato());
									empleos.setAniosLaborados(new Long(forma.getTxtAntigLaboralAnio()));
									empleos.setPaginaWeb(forma.getTxtWeb());
									empleos.setEmail(forma.getTxtEmail());
									if(empleos.getFmatfTCatSectorEmpresa() != null){
										empleos.getFmatfTCatSectorEmpresa().setIdCatSectorEmpresa(forma.getCboSectorEmpresa());
									} else{
										empleos.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(forma.getCboSectorEmpresa()));
									}
									
									if(forma.getCboClienteEmpleado() != null){
										empleos.getFmatfTCatClienteEmpleado().setIdClienteEmpleado(forma.getCboClienteEmpleado());
									}
									
									
									siafaManejador.guardar(empleos);

									Domicilios domiEmpleo = null;
									@SuppressWarnings("unused")
									Prospecto  prospectoDomiEmpleo = null;
									List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catPersonas.tipoPersona = 2  " +
											"and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 " +
											"and id.catAccesorios.tipoAccesorio in (1) and statusActivo = 'S' and id.idPersona = ?   ", new Long(forma.getIdProsOper()),prospectoEmpleo.getId().getIdAccesorio());
									if(!prospectoNuevoLista.isEmpty()){ 
										for (Prospecto element : prospectoNuevoLista) {
											prospectoDomiEmpleo = element;
											List<Domicilios> domiLista = (List<Domicilios>) siafaManejador.findByProperties(Domicilios.class, "idDomicilio = ? ",
													element.getId().getIdAccesorio());
											if(!domiLista.isEmpty()){ 
												for (Domicilios elemento : domiLista) {
													domiEmpleo = elemento;
												}
											}
										}
									}
								
									if(domiEmpleo != null) {
										domiEmpleo.setCalle(forma.getTxtCalle());
										if(domiEmpleo.getCatTiposCalle()==null){
											domiEmpleo.setCatTiposCalle(new CatTiposCalle());
											domiEmpleo.getCatTiposCalle().setCveTipoCalle(new Long(forma.getCboCalle()));
										}else{
											domiEmpleo.getCatTiposCalle().setCveTipoCalle(new Long(forma.getCboCalle()));
										}
										domiEmpleo.setColonia(forma.getCboColonia());
										domiEmpleo.setCp(forma.getTxtCP());
										domiEmpleo.getCatCiudades().setCveCiudad(new Long(forma.getCboCiudad()));
										domiEmpleo.getCatEstados().setCveEstado(new Long(forma.getCboEstado()));
										domiEmpleo.setNumeroExt(forma.getTxtNoExt());
										domiEmpleo.setNumeroInt(forma.getTxtNoInt());
										//domiEmpleo.setMesesResidencia(0L);
										//domiEmpleo.setAniosResidencia(0L);
										//domiEmpleo.setIdPucDomi(new Integer(0));
										siafaManejador.guardar(domiEmpleo);
									}	
									
									Telefonos telefonoEmpleo = null;
									@SuppressWarnings("unused")
									Prospecto  prospectoTeleEmpleo = null;
									List<Prospecto> prospectoNuevoLista2 = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, 
											"id.catPersonas.tipoPersona = 2  and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 " +
											"and id.catAccesorios.tipoAccesorio in (2) and statusActivo = 'S' and id.idPersona = ?  ", new Long(forma.getIdProsOper()),prospectoEmpleo.getId().getIdAccesorio());
									if(!prospectoNuevoLista2.isEmpty()){ 
										for (Prospecto element : prospectoNuevoLista2) {
											prospectoTeleEmpleo = element;
											List<Telefonos> teleLista = (List<Telefonos>) siafaManejador.findByProperties(Telefonos.class, "idTelefono = ? and " +
													"catTipoTelefonos.cveTipoTelefono = 2 ",element.getId().getIdAccesorio());
											if(!teleLista.isEmpty()){ 
												for (Telefonos elemento : teleLista) {
													telefonoEmpleo = elemento;
												}
											}
										}
									}

									if( telefonoEmpleo != null) {
										telefonoEmpleo.setTelefono(forma.getTxtTelefono1());
										telefonoEmpleo.setExtension(forma.getTxtExtension1());
										telefonoEmpleo.setLada(forma.getTxtLada1());
										siafaManejador.guardar(telefonoEmpleo);
									}	
									
								}
							}
					  		
					  	}else{
							throw new ValidationException(""+ " El contrato debe ser Titular Fisico");

					  	}
		    			
		    		}
		    		

		    	
		    	
		    }else{
				throw new ValidationException(""+ " El contrato debe estar en estatus Impreso");

		    }
		
	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		LaboralesEditarForm forma =  (LaboralesEditarForm)baseForm;
		
		if(forma.getIdProsOper()!= null){
			VwConsultaAvales vwConsultaAvales = (VwConsultaAvales) siafaManejador.findUniqueByProperties(VwConsultaAvales.class, "id.idProsOper = ? and id.statusActivo = 'S' ",new Long(forma.getIdProsOper()));
			if(vwConsultaAvales != null){
				forma.setIdPersona(vwConsultaAvales.getId().getIdPersona().toString());

			}else{
				forma.setMensajeLaborales("El contrato no tiene aval...");
				
			}
		}
		//llenarCatalogos(session, forma);

	
	}
	
	

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		LaboralesEditarForm forma =  (LaboralesEditarForm)baseForm;
		
		  ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties
		    (ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));

	    if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
	
	    	VwConsultaAvales vwConsultaAvales = (VwConsultaAvales) siafaManejador.findUniqueByProperties
			    (VwConsultaAvales.class, "id.idProsOper = ?  and id.statusActivo = 'S'  ", new Long(forma.getIdProsOper()));
	    	
	    		if(vwConsultaAvales == null){
	    			forma.setMensajeLaborales("El contrato no tiene aval..");
	    		}else{
	    			
				  	if(TipoPersona.FISICA.getDescripcion().equals(vwConsultaAvales.getId().getTipo())){
						seteoCamposLaborales(forma);

				  	}else {
				  		forma.setMensajeLaborales("El contrato debe ser Titular Fisico");
				  	}	    			
	    			
	    		}
	    			  	
		    	
	    }else{
	  		forma.setMensajeLaborales("El contrato debe estar en estatus Impreso");
	    }
	    llenarCatalogos(session, forma);
	}
	

	public void llenarCatalogos(HttpSession session, LaboralesEditarForm forma) throws Exception {
		CatalogosManejador cat= new CatalogosManejador(); 
		forma.setListaStudy(cat.mkProfe());
		forma.setListaCalles(cat.mkCalles());
		forma.setListaCallesAnt(cat.mkCalles());
		forma.setListaContra(cat.mkContras());
		forma.setListaActs(cat.mkActivs());
		forma.setListaSectorEmpresa(cat.obtenerCatalogoSectorEmpresa());
		
		forma.setListaCallesFiscal(cat.mkCalles());
		
		if(forma.getTxtCP() != null && !forma.getTxtCP().equals("")) {
			List<NombreValor> list[] = cat.mkListCp(forma.getTxtCP());
			forma.setListCd(list[0]);
			forma.setListCol(list[1]);
			forma.setListEdo(list[2]);
		}
	
		forma.setListaClienteEmpleado(cat.mkListClienteFinan());
		forma.setListaEmpleoInegi(cat.mkListEmpleoInegi());
		forma.setListaActividadCnbv(cat.mkListActividadCnbv());

	}

	
	@SuppressWarnings("unchecked")
	protected void seteoCamposLaborales(LaboralesEditarForm forma) throws NumberFormatException, FinanMadridException {
		
	    Prospecto prospectoFisico = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 2 " +
	    		"and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' " +
	    		"and id.prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));

	    ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? " +
	    		" ", prospectoFisico.getId().getIdAccesorio());
		
	    forma.setCboProfesion(prospectosFisicos.getCatProfesiones().getCveProfesion().toString());
		forma.setTxtInicioLaboral(Fechas.strFormateaFecha(prospectosFisicos.getInicioLaboral(), "dd/MM/yyyy", false));
		forma.setTxtContratoActual(Fechas.strFormateaFecha(prospectosFisicos.getContratoActual(), "dd/MM/yyyy", false));
	    
	    Prospecto prospectoEmpleo = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 2 " +
	    		"and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' " +
	    		"and id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? ", new Long(forma.getIdProsOper()),Parser.mkLong(forma.getIdPersona()));

	    Empleos empleos = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, "idEmpleo = ? " +
	    		" ", prospectoEmpleo.getId().getIdAccesorio());

		if(empleos != null){
		    forma.setCboEmpleoInegi((empleos.getFmatFtEmpleoInegi()==null?0:empleos.getFmatFtEmpleoInegi().getIdEmpleoInegi()));
		    forma.setCboActividadCnbv((empleos.getFmatfTCatActividadEcoCnbv()==null?0:empleos.getFmatfTCatActividadEcoCnbv().getIdActividadEcoCnbv()));
			forma.setCboSectorEmpresa((empleos.getFmatfTCatSectorEmpresa()==null?0:empleos.getFmatfTCatSectorEmpresa().getIdCatSectorEmpresa()));

			if(empleos.getCatTiposContrato() != null){
				forma.setCboTipoContrato(empleos.getCatTiposContrato().getCveContrato().toString());
			}
			forma.setTxtEmpresa(empleos.getNombre());
			forma.setTxtPuesto(empleos.getPuesto());
			forma.setCboGiroEmpresa(empleos.getCatActividades().getCveActividad().toString());
			forma.setTxtActEmpresa(empleos.getGiro());
			if(empleos.getMesesLaborados()!=null){
				forma.setTxtAntigLaboral(empleos.getMesesLaborados().toString());
			}
			forma.setNombreJefeInmediato((empleos.getNombreJefeInmediato()==null)?"":empleos.getNombreJefeInmediato());
			forma.setTxtAntigLaboralAnio(empleos.getAniosLaborados().toString());
			forma.setTxtWeb(empleos.getPaginaWeb());
			forma.setTxtEmail(empleos.getEmail());
			
			forma.setCboClienteEmpleado((empleos.getFmatfTCatClienteEmpleado()==null?1L:empleos.getFmatfTCatClienteEmpleado().getIdClienteEmpleado()));
			
		}

		List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 " +
				"and id.catAccesorios.tipoAccesorio in (6) and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
		if(prospectoNuevoLista!=null){
			for (Prospecto element : prospectoNuevoLista) {
				if(!prospectoNuevoLista.isEmpty()){
					InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) siafaManejador.findUniqueByProperties(InfEconomicaFisica.class, "idIef = ? ", element.getId().getIdAccesorio());
					forma.setBrutosTxt(infEconomicaFisica.getIngresoBruto());
					forma.setNetoTxt(infEconomicaFisica.getIngresoFijo());
					forma.setVariableTxt(infEconomicaFisica.getIngresoBienRaiz());
					forma.setOtrosIngresosTxt(infEconomicaFisica.getOtroIngreso());
					forma.setIngresoBienRaizOtroConceptoTxt(infEconomicaFisica.getIngresoBienRaizConcepto());
					forma.setIngresoOtroConceptoTxt(infEconomicaFisica.getIngresoOtroConcepto());
				}
			}
		}
		
		Telefonos telefonoEmpleo = null;
		@SuppressWarnings("unused")
		Prospecto  prospectoTeleEmpleo = null;
		List<Prospecto> prospectoTelefono = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catPersonas.tipoPersona = 2  and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio in (2) and statusActivo = 'S' and id.idPersona = ?   ", new Long(forma.getIdProsOper()),prospectoEmpleo.getId().getIdAccesorio());
		if(!prospectoTelefono.isEmpty()){ 
			for (Prospecto element : prospectoTelefono) {
				prospectoTeleEmpleo = element;
				List<Telefonos> teleLista = (List<Telefonos>) siafaManejador.findByProperties(Telefonos.class, "idTelefono = ? and catTipoTelefonos.cveTipoTelefono = 2 ",element.getId().getIdAccesorio());
				if(!teleLista.isEmpty()){ 
					for (Telefonos elemento : teleLista) {
						telefonoEmpleo = elemento;
					}
				}
			}
		}
		
		if (telefonoEmpleo!= null) {
			forma.setTxtLada1(telefonoEmpleo.getLada());
			forma.setTxtTelefono1(telefonoEmpleo.getTelefono());
			forma.setTxtExtension1(telefonoEmpleo.getExtension());
		}
		
		
		Domicilios domiEmpleo = null;
		@SuppressWarnings("unused")
		Prospecto  prospectoDomiEmpleo = null;
		List<Prospecto> prospectoDomicilio = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catPersonas.tipoPersona = 2  and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio in (1) and statusActivo = 'S' and id.idPersona = ?  ", new Long(forma.getIdProsOper()),prospectoEmpleo.getId().getIdAccesorio());
		if(!prospectoDomicilio.isEmpty()){ 
			for (Prospecto element : prospectoDomicilio) {
				prospectoDomiEmpleo = element;
				List<Domicilios> domiLista = (List<Domicilios>) siafaManejador.findByProperties(Domicilios.class, "idDomicilio = ? ",element.getId().getIdAccesorio());
				if(!domiLista.isEmpty()){ 
					for (Domicilios elemento : domiLista) {
						domiEmpleo = elemento;
					}
				}
			}
		}
		
		domiEmpleo.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(SiafaConstantes.UNO_LONG));
		domiEmpleo.setMesesResidencia(SiafaConstantes.CERO_LONG);
		domiEmpleo.setAniosResidencia(SiafaConstantes.CERO_LONG);
		domiEmpleo.setIdPucDomi(new Integer(0));
		
		if( domiEmpleo != null) {
			forma.setTxtCalle(domiEmpleo.getCalle());
			forma.setCboCalle(domiEmpleo.getCatTiposCalle().getCveTipoCalle().toString());
			forma.setCboColonia(domiEmpleo.getColonia());
			forma.setTxtCP(domiEmpleo.getCp());		
			forma.setCboCiudad(domiEmpleo.getCatCiudades().getCveCiudad().toString());
			forma.setCboEstado(domiEmpleo.getCatEstados().getCveEstado().toString());
			forma.setTxtNoExt(domiEmpleo.getNumeroExt());
			forma.setTxtNoInt(domiEmpleo.getNumeroInt());	
		}	
		
	  }
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
