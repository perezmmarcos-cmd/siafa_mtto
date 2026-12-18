package finanmadrid.actions.apertura.pfisicas;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.fisicas.InfLaboralManejador;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.InfLaboralForm;
import finanmadrid.persistencia.DAO.DomiciliosDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import hildebrando.framework.util.Fechas;


public class InfLaboralTitularAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(InfLaboralTitularAction.class);
	protected InfLaboralManejador manejador = new InfLaboralManejador();
	private ProcesosService asignacionSolicitudesManejador;
	private ObservacionesService observacionesManejador;
	private ConsultasAutorizacionesManejador consultasAutorizacionesManejador;


	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de las diferentes operaciones
	 *  
	 * @param session
	 * @param infLaboralForm
	 * @throws Exception
	 */
	private void obtenerParametrosDelContexto(HttpSession session, InfLaboralForm infLaboralForm) throws Exception{
		log.debug("\t[INICIANDO] Obtener parametros del contexto...");
		infLaboralForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		infLaboralForm.setIdPersona((String) session.getAttribute("idPersona"));
		if (infLaboralForm.getIdProsOper() == null || infLaboralForm.getIdPersona() == null) {
			log.error("\tIdProsOper o IdPersona es igual a null");
			infLaboralForm.setForward("FALLA");
			throw new Exception();
		}
		log.debug("\tObtener parametros del contexto [TERMINADO]");
	}
	
	/**
	 * Asigna valores a atributos de session y request
	 * 
	 * @param session
	 * @param request
	 * @param forma
	 */
	private void asignarParametrosAlContexto(HttpSession session, HttpServletRequest request, InfLaboralForm forma) {

		log.debug("\t[INICIANDO] Asignación de parametros del contexto...");
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();		
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(new Long(forma.getIdProsOper()), 
				new Long(forma.getIdPersona()),"infLaboral", request.getContextPath(),(String) session
				.getAttribute("TipoPersona")));		
		session.setAttribute("subMenu", menuManejador.subMenuFisica(new Long(forma.getIdProsOper()), 
				new Long(forma.getIdPersona()), request.getContextPath(), "infLaboral"));
		log.debug("\tAsignación de parametros del contexto [TERMINADO]");
		
		
		if("PARTICULAR".equals(forma.getParticularActual())){
			seteoDomiclioParticular(forma);	
			forma.setMensajeAutoSeteoDomicilios("favor de Guardar Datos");
		}else if("ACTUAL_FISCAL".equals(forma.getParticularActual())){
			seteoDomiclioActualFiscal(forma);
			forma.setMensajeAutoSeteoDomicilios("favor de Guardar Datos");
		}else if("ACTUAL_PARTICULAR".equals(forma.getParticularActual())){
			seteoDomiclioParticularFiscal(forma);
			forma.setMensajeAutoSeteoDomicilios("favor de Guardar Datos");
		}
	}
	
	
	private void asignarFechaAutorizaciones(Long idProsOper, Long estatusAnterior, Long estatusActual)  throws FinanMadridException{
		try {
					if(EstatusOperacion.INGRESADA.getClave().equals(estatusActual) || EstatusOperacion.RECONCIDERAR.getClave().equals(estatusActual)  ) {
							CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_ASIGNACION_INDIVIDUAL);
							if("ACTIVO".equals(catParametros.getValor())) {
								asignacionSolicitudesManejador.guardarAsignacionDeSolicitudesProcessDetalle(idProsOper);	
							}
					}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error setearNumeroCuentaAgencia");
		}
	}
	
	
	
	
	
	///////////////////////traslado
	
	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "user"
	 * 
	 * @param session
	 * @throws Exception
	 */
	protected void obtenerUsuario(InfLaboralForm datosGeneralesForm, HttpSession session) throws UserException {
		datosGeneralesForm.setUsr((CatUsuarios) session.getAttribute("ctUsr"));
		if (datosGeneralesForm.getUsr() == null){
			throw new UserException("error.user.noses","Caduco la sesión del usuario");	
		} 
	}
	
	/**
	 * Ejecuta la operacion que corresponda al atributo op de la forma
	 * 
	 * @param session
	 * @param request
	 * @param forma
	 * @throws Exception
	 */
	protected void ejecutarOperacion(HttpSession session, HttpServletRequest request, InfLaboralForm forma) throws ValidationException, FinanMadridException, Exception{
		StatusOperManejador stManage = new StatusOperManejador();
		if (forma.getOp() != null) {
			switch (AperturaOperaciones.getIdByDescription(forma.getOp())) {
			
				case ALTA:
					
					log.info("Agregando información laboral...");
					manejador.insertInfLaboral(forma);
					if(forma.getIdRol() != null){
						if("1".equals(forma.getIdRol())){
							
							CatParametros catParametrosAprobacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
							if("ACTIVO".equals(catParametrosAprobacion.getValor())) {
								if(forma.getIdProsOper() != null) {
									if(!"".equals(forma.getIdProsOper())) {
										VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
										if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
											ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
											if(EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())) {
												  ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(Parser.mkLong(forma.getIdProsOper()), ProspectoOperaciones.class);
											      Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
											      ObservacionOperaciones observacionOperaciones = observacionesManejador.observacionGeneral("VALIDAR CAMBIO DE DATOS LABORALES: ", forma.getUser().getIdUsuario());
											      observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
											}
										}	
									}
								}
							}
							
							if(consultasAutorizacionesManejador.validarCondicionadaTipoReconsideracion(Parser.mkLong(forma.getIdProsOper()),forma.getUser().getUsuario())) {
								throw new ValidationException("error.validacion", "Ingresar observaciones de reconsideracion");
							}
							
							stManage.verificaOperacion(Parser.mkLong(forma.getIdProsOper()),forma.getAudUsr());
						}	
					}
					log.info("Consultando Información Laboral...");
					manejador.consultaInformacionLaboral(forma);
					break;
				case RAMO_FISICA:
					//String ramoBanxico = forma.getCboRamoBanxico();
					manejador.consultaInformacionLaboral(forma);
					//forma.setCboRamoBanxico(ramoBanxico);
					break;	
					default:
						log.info("Consultando Información Laboral...");
						manejador.consultaInformacionLaboral(forma);
						break;
			}
		}else{
			log.info("Consultando Información Laboral...");
			manejador.consultaInformacionLaboral(forma);
		} 
		
	}
	
	/**
	 * Asigna valores a la forma
	 * 
	 * @param forma
	 * @throws Exception
	 */
	public void llenarForma(HttpSession session, InfLaboralForm infLaboralForm) throws Exception {
		log.debug("[INICIANDO] Actualización de valores de InfLaboralForm...");
		infLaboralForm.resetValores();
		backData(infLaboralForm);
		backTel(infLaboralForm);
		backDataLast(infLaboralForm);
		llenarCatalogos(session, infLaboralForm);
		log.debug("Actualización de valores de InfLaboralForm [TERMINADA] ");
	}
	
	/**
	 * Asigna valores de los telefonos del empleo actual a la forma
	 * 
	 * @param infLaboralForm
	 */
	protected void backTel(InfLaboralForm infLaboralForm) {
		
		Map<TipoTelefono, TelefonoBean> telefonosMap = infLaboralForm.getTelefonosMap().get(AperturaConstantes.EMPLEO_ACTUAL);
		if (telefonosMap != null){ 
			// TELEFONOS DEL EMPLEO ACTUAL
			TelefonoBean telefonoBean = telefonosMap.get(TipoTelefono.OFICINA);
			if (telefonoBean != null && telefonoBean.getTelefono() != null) {
				infLaboralForm.setTxtLada1(telefonoBean.getTelefono().getLada());
				infLaboralForm.setTxtTelefono1(telefonoBean.getTelefono().getTelefono());
				infLaboralForm.setTxtExtension1(telefonoBean.getTelefono().getExtension());
			}
			telefonoBean = telefonosMap.get(TipoTelefono.FAX);
			if (telefonoBean != null && telefonoBean.getTelefono() != null) {
				infLaboralForm.setTxtLada2(telefonoBean.getTelefono().getLada());
				infLaboralForm.setTxtTelefono2(telefonoBean.getTelefono().getTelefono());
				infLaboralForm.setTxtExtension2(telefonoBean.getTelefono().getExtension());
			}
		}
		
	}
	
	/**
	 * Asigna valores de PospectosFisicos, Empleo Actual y Domicilio del empleo actual a la forma
	 * 
	 * @param infLaboralForm
	 */
	protected void backData(InfLaboralForm infLaboralForm) {
		
		//PROSPECTO FISICO
		if(infLaboralForm.getProspectoFisicoBean().getPFisica().getCatProfesiones() != null && infLaboralForm.getProspectoFisicoBean().getPFisica().getCatProfesiones().getCveProfesion() != null){
			infLaboralForm.setCboProfesion(infLaboralForm.getProspectoFisicoBean().getPFisica().getCatProfesiones().getCveProfesion().toString());
		}
		if(infLaboralForm.getFisicaBean() != null){
			if(infLaboralForm.getFisicaBean().getEmpleoss() != null){
				if(infLaboralForm.getFisicaBean().getEmpleoss().getFmatfTCatSectorEmpresa() != null){
					infLaboralForm.setCboSectorEmpresa(infLaboralForm.getFisicaBean().getEmpleoss().getFmatfTCatSectorEmpresa().getIdCatSectorEmpresa());
				}	
			}			
		}

		infLaboralForm.setTxtInicioLaboral(Fechas.strFormateaFecha(infLaboralForm.getProspectoFisicoBean().getPFisica().getInicioLaboral(), "dd/MM/yyyy", false));
		infLaboralForm.setTxtContratoActual(Fechas.strFormateaFecha(infLaboralForm.getProspectoFisicoBean().getPFisica().getContratoActual(), "dd/MM/yyyy", false));
		infLaboralForm.setIsConsumoComercial((infLaboralForm.getProspectoFisicoBean().getPFisica().getFmatfTCatTiposCartera()==null)? "":infLaboralForm.getProspectoFisicoBean().getPFisica().getFmatfTCatTiposCartera().getIdTipoCartera().toString());
		
		//EMPLEO ACTUAL
		EmpleoBean empleoBean = (EmpleoBean) infLaboralForm.getEmpleosMap().get(AperturaConstantes.EMPLEO_ACTUAL);
		if(empleoBean != null && empleoBean.getEmpleo() != null){
			if(empleoBean.getEmpleo().getCatTiposContrato() != null){
				infLaboralForm.setCboTipoContrato(empleoBean.getEmpleo().getCatTiposContrato().getCveContrato().toString());
			}
			infLaboralForm.setTxtEmpresa(empleoBean.getEmpleo().getNombre());
			infLaboralForm.setTxtPuesto(empleoBean.getEmpleo().getPuesto());
			infLaboralForm.setCboGiroEmpresa(empleoBean.getEmpleo().getCatActividades().getCveActividad().toString());
			infLaboralForm.setTxtActEmpresa(empleoBean.getEmpleo().getGiro());
			if(empleoBean.getEmpleo().getMesesLaborados()!=null){
				infLaboralForm.setTxtAntigLaboral(empleoBean.getEmpleo().getMesesLaborados().toString());
			}
			infLaboralForm.setNombreJefeInmediato((empleoBean.getEmpleo().getNombreJefeInmediato()==null)?"":empleoBean.getEmpleo().getNombreJefeInmediato());
			infLaboralForm.setTxtAntigLaboralAnio(empleoBean.getEmpleo().getAniosLaborados().toString());
			infLaboralForm.setTxtWeb(empleoBean.getEmpleo().getPaginaWeb());
			infLaboralForm.setTxtEmail(empleoBean.getEmpleo().getEmail());
		}
		
		//DOMICILIO DEL EMPLEO ACTUAL
		Map<TipoDomicilio, DomicilioBean> domiciliosMap = infLaboralForm.getDomiciliosMap().get(AperturaConstantes.EMPLEO_ACTUAL);
		if (domiciliosMap != null){
			DomicilioBean domicilioBean = domiciliosMap.get(TipoDomicilio.ACTUAL);
			if(domicilioBean != null && domicilioBean.getDom() != null) {
				infLaboralForm.setTxtCalle(domicilioBean.getDom().getCalle());
				infLaboralForm.setCboCalle(domicilioBean.getDom().getCatTiposCalle().getCveTipoCalle().toString());
				
				if(domicilioBean.getDom() != null) {
					if(domicilioBean.getDom().getColonia() != null) {
						infLaboralForm.setCboColonia(domicilioBean.getDom().getColonia());
					}
				}
				if(domicilioBean.getDom() != null) {
					if(domicilioBean.getDom().getCp() != null) {
						infLaboralForm.setTxtCP(domicilioBean.getDom().getCp());		
					}
				}
				if(domicilioBean.getDom() != null) {
					if(domicilioBean.getDom().getCatCiudades() != null) {
						infLaboralForm.setCboCiudad(domicilioBean.getDom().getCatCiudades().getCveCiudad().toString());
					}
				}
				if(domicilioBean.getDom() != null) {
					if(domicilioBean.getDom().getCatEstados() != null) {
						infLaboralForm.setCboEstado(domicilioBean.getDom().getCatEstados().getCveEstado().toString());
					}
				}
				infLaboralForm.setTxtNoExt(domicilioBean.getDom().getNumeroExt());
				infLaboralForm.setTxtNoInt(domicilioBean.getDom().getNumeroInt());	
			}	
		}
		
		//DOMICILIO FISCAL
		
		DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
		DomiciliosDAO domiciliosDAO = new DomiciliosDAO();

		List<Domicilios> listaFiscal= domiciliosExtDAO.obtenerDomicilioFiscalInicial(Parser.mkLong(infLaboralForm.getIdProsOper()));
		if(!listaFiscal.isEmpty()){
			for (Domicilios element : listaFiscal) {
				Domicilios dato = domiciliosDAO.findById(element.getIdDomicilio());
				infLaboralForm.setTxtCalleDomiFiscal(dato.getCalle()==null?"":dato.getCalle());
				infLaboralForm.setCboCalleDomiFiscal(dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString());
				infLaboralForm.setCboColoniaDomiFiscal(dato.getColonia()==null?"":dato.getColonia());
				infLaboralForm.setTxtCPDomiFiscal(dato.getCp()==null?"":dato.getCp());
				infLaboralForm.setCboCiudadDomiFiscal(dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString());
				infLaboralForm.setCboEstadoDomiFiscal(dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString());
				infLaboralForm.setTxtNoExtDomiFiscal(dato.getNumeroExt()==null?"":dato.getNumeroExt());
				infLaboralForm.setTxtNoIntDomiFiscal(dato.getNumeroInt()==null?"":dato.getNumeroInt());
				
			}			
		}
		
		
		//DOMICILIO ACTUAL Y FISCAL SETEADO
		if("PARTICULAR".equals(infLaboralForm.getParticularActual())){
			seteoDomiclioParticular(infLaboralForm);	
			infLaboralForm.setMensajeAutoSeteoDomicilios("favor de Guardar Datos");
		}else if("ACTUAL_FISCAL".equals(infLaboralForm.getParticularActual())){
			seteoDomiclioActualFiscal(infLaboralForm);
			infLaboralForm.setMensajeAutoSeteoDomicilios("favor de Guardar Datos");
		}else if("ACTUAL_PARTICULAR".equals(infLaboralForm.getParticularActual())){
			seteoDomiclioParticularFiscal(infLaboralForm);
			infLaboralForm.setMensajeAutoSeteoDomicilios("favor de Guardar Datos");
		}
		
		
		
	  }
	
	/**
	 * Asigna valores de PospectosFisicos, Empleo anterior, Domicilio y Telefono del empleo anterior a la forma
	 * 
	 * @param infLaboralForm
	 */
	protected void backDataLast(InfLaboralForm infLaboralForm){
		
		//EMPLEO ANTERIOR
		EmpleoBean empleoBean = (EmpleoBean) infLaboralForm.getEmpleosMap().get(AperturaConstantes.EMPLEO_ANTERIOR);
		if(empleoBean != null && empleoBean.getEmpleo() != null){
			infLaboralForm.setTxtEmpresaEmpAnt(empleoBean.getEmpleo().getNombre());
			infLaboralForm.setTxtPuestoEmpAnt(empleoBean.getEmpleo().getPuesto());
			infLaboralForm.setTxtAntigLaboralEmpAnt(empleoBean.getEmpleo().getAniosLaborados().toString());	
			
		}
		
		//DOMICILIO DEL EMPLEO ANTERIOR
		Map<TipoDomicilio, DomicilioBean> domiciliosMap = infLaboralForm.getDomiciliosMap().get(AperturaConstantes.EMPLEO_ANTERIOR);
		if (domiciliosMap != null){
			DomicilioBean domicilioBean = domiciliosMap.get(TipoDomicilio.ANTERIOR);
			if(domicilioBean != null && domicilioBean.getDom() != null) {
				infLaboralForm.setTxtCalleEmpAnt(domicilioBean.getDom().getCalle());
				infLaboralForm.setCboCalleEmpAnt(domicilioBean.getDom().getCatTiposCalle().getCveTipoCalle().toString());
				infLaboralForm.setCboColoniaEmpAnt(domicilioBean.getDom().getColonia());
				infLaboralForm.setTxtCPEmpAnt(domicilioBean.getDom().getCp());		
				infLaboralForm.setCboCiudadEmpAnt(domicilioBean.getDom().getCatCiudades().getCveCiudad().toString());
				infLaboralForm.setCboEstadoEmpAnt(domicilioBean.getDom().getCatEstados().getCveEstado().toString());
				infLaboralForm.setTxtNoExtEmpAnt(domicilioBean.getDom().getNumeroExt());
				infLaboralForm.setTxtNoIntEmpAnt(domicilioBean.getDom().getNumeroInt());	
			}
		}
		//TELEFONO DEL EMPLEO ANTERIOR
		Map<TipoTelefono, TelefonoBean> telefonosMap = infLaboralForm.getTelefonosMap().get(AperturaConstantes.EMPLEO_ANTERIOR);
		if (telefonosMap != null){
			TelefonoBean telefonoBean = telefonosMap.get(TipoTelefono.OTRO);
			if (telefonoBean != null && telefonoBean.getTelefono() != null) {
				infLaboralForm.setTxtExtensionEmpAnt(telefonoBean.getTelefono().getExtension());
				infLaboralForm.setTxtLadaEmpAnt(telefonoBean.getTelefono().getLada());
				infLaboralForm.setTxtTelefonoEmpAnt(telefonoBean.getTelefono().getTelefono());	
			}
		}
		
	}
	
	/**
	 * Asigna valores a los combos de la forma
	 * 
	 * @param forma
	 * @throws Exception
	 */
	public void llenarCatalogos(HttpSession session, InfLaboralForm forma) throws Exception {
		session.setAttribute("fNac",manejador.getNacDate(forma));
		session.setAttribute("fNow",manejador.getNowDate());
		forma.setOp("");
		CatalogosManejador cat= new CatalogosManejador(); 
		
		forma.setListaRegimenFiscal(cat.mkRegimenFiscalFisica());
		forma.setListaUsoCfdi(cat.mkUsoCfdi());
		
		forma.setListaStudy(cat.mkProfe());
		forma.setListaCalles(cat.mkCalles());
		forma.setListaCallesAnt(cat.mkCalles());
		forma.setListaContra(cat.mkContras());
		forma.setListaActs(cat.mkActivs());
		forma.setListaSectorEmpresa(cat.obtenerCatalogoSectorEmpresa());
		
		forma.setListaCallesFiscal(cat.mkCalles());
		
		
		if(forma.getTxtCP() != null && !forma.getTxtCP().equals("")) {
			List list[] = cat.mkListCp(forma.getTxtCP()); // 0 Cd 1 Col 2 Edo
			forma.setListCd(list[0]);
			forma.setListCol(list[1]);
			forma.setListEdo(list[2]);
		}
		if(forma.getTxtCPEmpAnt()!= null && !forma.getTxtCPEmpAnt().equals("")) {
			List list[] = cat.mkListCp(forma.getTxtCPEmpAnt()); // 0 Cd 1 Col 2 Edo
			forma.setListCdOld(list[0]);
			forma.setListColOld(list[1]);
			forma.setListEdoOld(list[2]);
		}
		
		//if(forma.getTxtCPDomiFiscal()!= null && !forma.getTxtCPDomiFiscal().equals("")) {
			List list[] = cat.mkListCp(forma.getTxtCPDomiFiscal()); // 0 Cd 1 Col 2 Edo
			forma.setListCdFiscal(list[0]);
			forma.setListColFiscal(list[1]);
			forma.setListEdoFiscal(list[2]);
		//}
		
		
		forma.setListaClienteEmpleado(cat.mkListClienteFinan());
		forma.setListaEmpleoInegi(cat.mkListEmpleoInegi());
		forma.setListaActividadCnbv(cat.mkListActividadCnbv());
		
	}
	
	
	
	public void seteoDomiclioParticular(InfLaboralForm infLaboralForm){
		DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
		DomiciliosDAO domiciliosDAO = new DomiciliosDAO();

		List<Domicilios> listaparticular= domiciliosExtDAO.obtenerDomicilioParticular(Parser.mkLong(infLaboralForm.getIdProsOper()),Parser.mkLong(infLaboralForm.getIdPersona()));
		if(!listaparticular.isEmpty()){
			for (Domicilios element : listaparticular) {
				Domicilios dato = domiciliosDAO.findById(element.getIdDomicilio());
				infLaboralForm.setTxtCP(dato.getCp()==null?"":dato.getCp());
				infLaboralForm.setTxtCalle(dato.getCalle()==null?"":dato.getCalle());
				infLaboralForm.setCboCalle(dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString());
				infLaboralForm.setCboColonia(dato.getColonia()==null?"":dato.getColonia());
				infLaboralForm.setCboCiudad(dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString());
				infLaboralForm.setCboEstado(dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString());
				infLaboralForm.setTxtNoExt(dato.getNumeroExt()==null?"":dato.getNumeroExt());
				infLaboralForm.setTxtNoInt(dato.getNumeroInt()==null?"":dato.getNumeroInt());
			}			
		}
		
	}
	
	
	
	public void seteoDomiclioActualFiscal(InfLaboralForm infLaboralForm){
		DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
		DomiciliosDAO domiciliosDAO = new DomiciliosDAO();
			
			List<Domicilios> listaActual= domiciliosExtDAO.obtenerDomicilioActual(Parser.mkLong(infLaboralForm.getIdProsOper()));
			if(!listaActual.isEmpty()){
				for (Domicilios element : listaActual) {
					Domicilios dato = domiciliosDAO.findById(element.getIdDomicilio());
					infLaboralForm.setTxtCPDomiFiscal(dato.getCp()==null?"":dato.getCp());
					infLaboralForm.setTxtCalleDomiFiscal(dato.getCalle()==null?"":dato.getCalle());
					infLaboralForm.setCboCalleDomiFiscal(dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString());
					infLaboralForm.setCboColoniaDomiFiscal(dato.getColonia()==null?"":dato.getColonia());
					infLaboralForm.setCboCiudadDomiFiscal(dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString());
					infLaboralForm.setCboEstadoDomiFiscal(dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString());
					infLaboralForm.setTxtNoExtDomiFiscal(dato.getNumeroExt()==null?"":dato.getNumeroExt());
					infLaboralForm.setTxtNoIntDomiFiscal(dato.getNumeroInt()==null?"":dato.getNumeroInt());
				}			
			}
		
	}
	
	public void seteoDomiclioParticularFiscal(InfLaboralForm infLaboralForm){
		DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
		DomiciliosDAO domiciliosDAO = new DomiciliosDAO();
			
			List<Domicilios> listaParticular= domiciliosExtDAO.obtenerDomicilioParticular(Parser.mkLong(infLaboralForm.getIdProsOper()),Parser.mkLong(infLaboralForm.getIdPersona()));
			if(!listaParticular.isEmpty()){
				for (Domicilios element : listaParticular) {
					Domicilios dato = domiciliosDAO.findById(element.getIdDomicilio());
					infLaboralForm.setTxtCPDomiFiscal(dato.getCp()==null?"":dato.getCp());
					infLaboralForm.setTxtCalleDomiFiscal(dato.getCalle()==null?"":dato.getCalle());
					infLaboralForm.setCboCalleDomiFiscal(dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString());
					infLaboralForm.setCboColoniaDomiFiscal(dato.getColonia()==null?"":dato.getColonia());
					infLaboralForm.setCboCiudadDomiFiscal(dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString());
					infLaboralForm.setCboEstadoDomiFiscal(dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString());
					infLaboralForm.setTxtNoExtDomiFiscal(dato.getNumeroExt()==null?"":dato.getNumeroExt());
					infLaboralForm.setTxtNoIntDomiFiscal(dato.getNumeroInt()==null?"":dato.getNumeroInt());
				}			
			}
		
	}
	
	
	
	
	public void seteoDomiclioParticularParaAvales(InfLaboralForm infLaboralForm){
		DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
		DomiciliosDAO domiciliosDAO = new DomiciliosDAO();

		List<Domicilios> listaparticular = domiciliosExtDAO.obtenerDomicilioParticularAval(Parser.mkLong(infLaboralForm.getIdProsOper()),Parser.mkLong(infLaboralForm.getIdPersona()));
		if(!listaparticular.isEmpty()){
			for (Domicilios element : listaparticular) {
				Domicilios dato = domiciliosDAO.findById(element.getIdDomicilio());
				infLaboralForm.setTxtCP(dato.getCp()==null?"":dato.getCp());
				infLaboralForm.setTxtCalle(dato.getCalle()==null?"":dato.getCalle());
				infLaboralForm.setCboCalle(dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString());
				infLaboralForm.setCboColonia(dato.getColonia()==null?"":dato.getColonia());
				infLaboralForm.setCboCiudad(dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString());
				infLaboralForm.setCboEstado(dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString());
				infLaboralForm.setTxtNoExt(dato.getNumeroExt()==null?"":dato.getNumeroExt());
				infLaboralForm.setTxtNoInt(dato.getNumeroInt()==null?"":dato.getNumeroInt());
			}			
		}
		
	}

	
	
	////////////////////////////
	
	

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
	}


	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		InfLaboralForm infLaboralForm = (InfLaboralForm) baseForm;
		ActionErrors errores = new ActionErrors();
		manejador.getCatalogaError().setErrores(errores);
		//try {
			obtenerUsuario(infLaboralForm, session);
			obtenerParametrosDelContexto(session, infLaboralForm);
			infLaboralForm.setIdRol(AperturaConstantes.Rol.TITULAR.getId());
			ejecutarOperacion(session, request, infLaboralForm);
			llenarForma(session, infLaboralForm);
			asignarParametrosAlContexto(session, request, infLaboralForm);
			infLaboralForm.setMensajeAutoSeteoDomicilios("");
			
			Long estatusFinal = SiafaConstantes.CERO_LONG;
			if(infLaboralForm.getIdProsOper() != null) {
				if(!"".equals(infLaboralForm.getIdProsOper())) {
					ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", Parser.mkLong(infLaboralForm.getIdProsOper()));
					estatusFinal = prospectoOperaciones.getCatStatusOperacion().getCveStatus();
					asignarFechaAutorizaciones(Parser.mkLong(infLaboralForm.getIdProsOper()), null, estatusFinal);
				}
			}
			
			
//		} catch (UserException ue) {
//			log.error("Error en Usuario: " + ue.getMessage());
//			infLaboralForm.setForward(SiafaConstantes.NOSES);
//		} catch (Exception e) {
//			e.printStackTrace();
//			if ("EXITO".equals(infLaboralForm.getForward())) {				
//				infLaboralForm.setForward("FALLA");
//			}
//		}
	}


	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		InfLaboralForm infLaboralForm = (InfLaboralForm) baseForm;
		obtenerUsuario(infLaboralForm, session);
		manejador.consultaInformacionLaboral(infLaboralForm);
		obtenerParametrosDelContexto(session, infLaboralForm);
		infLaboralForm.setIdRol(AperturaConstantes.Rol.TITULAR.getId());
		llenarForma(session, infLaboralForm);
		asignarParametrosAlContexto(session, request, infLaboralForm);
		infLaboralForm.setMensajeAutoSeteoDomicilios("");
		
	}
	
	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}

	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}
	
	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesManejador consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}
	
}
