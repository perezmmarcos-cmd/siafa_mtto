package finanmadrid.actions.apertura.pfisicas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.NumeracionDomicilioClienteCnbv;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AperturaMenuService;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.clientes.ClienteFisicoService;
import finanmadrid.dominio.comercial.EstructuraVentasService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.solicitud.SolicitudesService;
import finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.DatosGeneralesClienteForm;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.filters.estructuraVentas.PersonaVentasHF.ObjetoFiltro;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatEstadosCivil;
import finanmadrid.persistencia.pojo.CatEstudios;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatSituacionVivienda;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMenuAperFisica;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.util.CatalogosUtil;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DatosGeneralesClienteFAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(DatosGeneralesClienteFAction.class);

	private EstructuraVentasService estructuraVentasManejador;
	private ClienteFisicoService clientesManejador;
	private DomiciliosService domiciliosManejador;
	private TelefonosService telefonosManejador;
	private CatalogosService catalogosService;
	private AperturaMenuService aperturaMenuManejador; 
	private SolicitudesService solicitudesManejador;
	private SolicitantePFService solicitantePFManejador;
	private ConsultasAutorizacionesManejador consultasAutorizacionesManejador;
	private ObservacionesService observacionesManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		DatosGeneralesClienteForm forma = (DatosGeneralesClienteForm) baseForm;
		obtenerParametrosDelContexto(forma, session);
		forma.setIdRol(Rol.TITULAR.getId());
	}
	
	@SuppressWarnings("incomplete-switch")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		DatosGeneralesClienteForm forma = (DatosGeneralesClienteForm) baseForm;
		
		if(forma.getIdProsOper() != null) {
			if(!"".equals(forma.getIdProsOper())) {
				clientesManejador.guardarRecepcionSolicitudSubprime(Parser.mkLong(forma.getIdProsOper()));
			}
		}
		
		if (forma.getOp() != null) {
			switch (AperturaOperaciones.getIdByDescription(forma.getOp())) {
				case GUARDAR:
					
					log.info(forma.getUser().getUsuario() + ": Guardando información general del titular "+forma.getCliente().getRfc()+" de la solicitud "+forma.getIdProsOper()+"...");
					
					forma.getCliente().setTipoPersona(TipoPersona.FISICA.getId());
					forma.setVendedor(estructuraVentasManejador.consultarPersonaVentas( forma.getVendedor().getIdNivel1(), forma.getVendedor().getIdNivel2(), forma.getVendedor().getIdNivel3(), forma.getVendedor().getIdNivel4(), forma.getVendedor().getIdNivel5()));
					forma.getTelefonoCasa().setCveTipoTelefono(TipoTelefono.CELULAR.getIdLong());
					forma.getTelefonoFax().setCveTipoTelefono(TipoTelefono.FAX.getIdLong());
					forma.getDomicilio().setTipoDomicilio(forma.getDomicilio().getTipoDomicilio());
					forma.getDomicilioAnt().setTipoDomicilio(forma.getDomicilioAnt().getTipoDomicilio());
					
					forma.getDomicilio().setNumerarDomicilioXomni(NumeracionDomicilioClienteCnbv.DOMICILIO_PRINCIPAL.getId());

					if(forma.getDomicilioAnt() != null && forma.getDomicilioAnt().getCp() != null && !"".equals(forma.getDomicilioAnt().getCp())){
						forma.getDomicilioAnt().setNumerarDomicilioXomni(NumeracionDomicilioClienteCnbv.DOMICILIO_SECUNDARIO.getId());
					}
					
					forma.getDomicilio().setUltimaModificacionDomicilio(new Date());	

					if(forma.getProspectoFisico().getCveGradoEstudios() == null ) {
						forma.getProspectoFisico().setCveGradoEstudios(6L);
					}
					
					if(forma.getProspectoFisico().getCveVivienda() == null ) {
						forma.getProspectoFisico().setCveVivienda(5L);
					}
					
					forma.setIdProsOper(solicitudesManejador.guardarSolicitud(Parser.mkLong(forma.getIdProsOper()), 
							forma.getVendedor(), forma.getCliente(), forma.getProspectoFisico(), forma.getDomicilio(), forma.getDomicilioAnt(), forma.getTelefonoCasa(), 
							forma.getTelefonoOtro(), forma.getTelefonoFax()
							
							,(Parser.mkLong(forma.getAnios_residencia()))
									, Parser.mkDate(forma.getFecha_vencimi_forma_mig())
									, Parser.mkDate(forma.getFecha_vencimi_pasap())
									, forma.getId_documento_migratorio()
									, forma.getId_tipo_residencia()
									, forma.getNumero_docum_migratorio()
									, forma.getNum_ident_fiscal()
									, forma.getNum_pasaporte()
									, Parser.mkLong(forma.getIdProsOper())
									, forma.getPais_que_asigna()
									, forma.getResidencia_en_pais()
									, forma.getEstadoExtranjero()
									, forma.getUser().getIdUsuario()
									, TipoPersonaFisica.PF.getId().toString()
									, null
					).toString());
					
					CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
					if("ACTIVO".equals(catParametros.getValor())) {
						if(forma.getIdProsOper() != null) {
							if(!"".equals(forma.getIdProsOper())) {
								VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? and tp = ? ", Parser.mkLong(forma.getIdProsOper()),TipoPersona.FISICA.getId());
								consultasAutorizacionesManejador.guardarClienteRepetitivoFisicas(Parser.mkLong(forma.getIdProsOper()),vwClientesProspecto.getIdPersona(), forma.getUser().getIdUsuario());
							}
						}						
					}
					
					CatParametros catParametrosAprobacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
					if("ACTIVO".equals(catParametrosAprobacion.getValor())) {
						if(forma.getIdProsOper() != null) {
							if(!"".equals(forma.getIdProsOper())) {
								VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
								if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
									ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
									if(EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())) {
										  consultasAutorizacionesManejador.guardarEstatusPorCambioDeDatos(Parser.mkLong(forma.getIdProsOper()));
										  ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(Parser.mkLong(forma.getIdProsOper()), ProspectoOperaciones.class);
									      Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
									      ObservacionOperaciones observacionOperaciones = observacionesManejador.observacionGeneral("VALIDAR CAMBIO DE DATOS GENERALES: ", forma.getUser().getIdUsuario());
									      observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
									}
								}	
							}
						}
					}
					
					
					if(consultasAutorizacionesManejador.validarCondicionadaTipoReconsideracion(Parser.mkLong(forma.getIdProsOper()),forma.getUser().getUsuario())) {
						throw new ValidationException("error.validacion", "Ingresar observaciones de reconsideracion");
					}
									
					break;
					
			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		DatosGeneralesClienteForm datosGeneralesForm = (DatosGeneralesClienteForm) baseForm;
		llenarForma(datosGeneralesForm);
		obtenerCatalogos(datosGeneralesForm, session);
		asignarParametrosAlContexto(datosGeneralesForm, request, session);
		construirMenus(datosGeneralesForm, session, request);
	}
	
	/**
	 * Obtine variables de contexto que refieron a la operacion y al id del titular y son asignados a la forma 
	 * 
	 * @param form
	 */
	private void obtenerParametrosDelContexto(DatosGeneralesClienteForm datosGeneralesForm, HttpSession session){
		if (session.getAttribute("idProsOper") != null) {
			datosGeneralesForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		} 
	}
	
	/**
	 * Asigna valores a variables de la sesion de struts para que esten disponibles en futuras peticiones
	 * 
	 * @param request
	 */
	private void asignarParametrosAlContexto(DatosGeneralesClienteForm datosGeneralesForm, HttpServletRequest request, HttpSession session) throws Exception{
		log.debug( "Asignando de valores a variables de sesion...");
		if (Str.tieneValor(datosGeneralesForm.getIdProsOper())) {
			session.setAttribute("idProsOper", datosGeneralesForm.getIdProsOper());
		} else {
			session.setAttribute("idProsOper","");
		}
		if (datosGeneralesForm.getCliente() != null && datosGeneralesForm.getCliente().getIdPersona() != null) {
			datosGeneralesForm.setIdPersona(datosGeneralesForm.getCliente().getIdPersona().toString());
			session.setAttribute("idPersona",datosGeneralesForm.getCliente().getIdPersona().toString());
		} else {
			session.setAttribute("idPersona","");
		}
		session.setAttribute("TipoPersona",TipoPersona.FISICA.getId().toString());
	}
	
	/**
	 * Crea menu principal y submenu de Aperturas
	 * 
	 * @param forma
	 * @param session
	 * @param request
	 * 
	 */
	private void construirMenus(DatosGeneralesClienteForm forma, HttpSession session, HttpServletRequest request) throws FinanMadridException {
		session.setAttribute("menuPrincipal", aperturaMenuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), "datoGenerales", request.getContextPath(), TipoPersona.FISICA.getId().toString()));
		session.setAttribute("subMenu", aperturaMenuManejador.subMenuFisica(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), request.getContextPath(), "datoGenerales"));
	}
	
	/**
	 * Asigna valores a la forma
	 * 
	 * @param forma
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private void llenarForma(DatosGeneralesClienteForm forma) throws Exception {
		
		Long dato1 = null;
		Long dato2 = null;
		Long dato3 = null;
		Long dato4 = null;
		Long dato5 = null;
		
		if(forma.getVendedor() != null) {
			dato1 =  (forma.getVendedor().getIdNivel1());
			dato2 =  (forma.getVendedor().getIdNivel2());
			dato3 =  (forma.getVendedor().getIdNivel3());
			dato4 =  (forma.getVendedor().getIdNivel4());
			dato5 =  (forma.getVendedor().getIdNivel5());
		}
		forma.setUsuarioVentas(estructuraVentasManejador.consultarPersonaVentas(forma.getUser().getIdUsuario(), ObjetoFiltro.USUARIO));
		forma.setVendedor(estructuraVentasManejador.consultarPersonaVentas(forma.getUser().getIdUsuario(), ObjetoFiltro.USUARIO));
		
		
		if("ConsultaCombo".equals(forma.getOp()) ) {
			if(forma.getVendedor().getIdNivel1()== null) {
				forma.getVendedor().setIdNivel1(dato1);
			}
			if(forma.getVendedor().getIdNivel2()== null) {
				forma.getVendedor().setIdNivel2(dato2);
			}
			if(forma.getVendedor().getIdNivel3()== null) {
				forma.getVendedor().setIdNivel3(dato3);
			}
			if(forma.getVendedor().getIdNivel4()== null) {
				forma.getVendedor().setIdNivel4(dato4);
			}
			if(forma.getVendedor().getIdNivel5()== null) {
				forma.getVendedor().setIdNivel5(dato5);
			}
		}
		
		if (Str.tieneValor(forma.getIdProsOper())) {

			forma.setVendedor(estructuraVentasManejador.consultarPersonaVentas(Parser.mkLong(forma.getIdProsOper()), ObjetoFiltro.SOLICITUD));
			
			forma.setCliente(solicitantePFManejador.consultarTitular(Parser.mkLong(forma.getIdProsOper())));
			forma.setIdPersona(forma.getCliente().getIdPersona().toString());
			
			forma.setProspectoFisico(clientesManejador.consultarProspectoFisico(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), Rol.TITULAR));

			if (forma.getProspectoFisico() != null && Str.tieneValor(forma.getProspectoFisico().getCargoPublico())) {
				forma.getProspectoFisico().setCveCargoPublico(SiafaConstantes.ACTIVO);
			}
			
			forma.setDomicilio(domiciliosManejador.consultarDomicilioVO(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()),Rol.TITULAR, TipoDomicilio.ACTUAL));
			forma.setDomicilioAnt(domiciliosManejador.consultarDomicilioVO(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()),Rol.TITULAR, TipoDomicilio.ANTERIOR));
			
			forma.setTelefonoCasa(telefonosManejador.consultarTelefono(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), TipoPersona.FISICA, Rol.TITULAR, TipoTelefono.CELULAR));
			forma.setTelefonoFax(telefonosManejador.consultarTelefono(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), TipoPersona.FISICA, Rol.TITULAR, TipoTelefono.FAX));
			forma.setTelefonoOtro(telefonosManejador.consultarTelefono(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), TipoPersona.FISICA, Rol.TITULAR, TipoTelefono.OTRO));
			
			FmatfTSoliciExtranjero fmatfTSoliciExtranjero = (FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ? ", new Long(forma.getIdProsOper()),new Long(forma.getIdPersona()),"TITULAR");
			if(fmatfTSoliciExtranjero!=null){
				forma.setNum_ident_fiscal(fmatfTSoliciExtranjero.getNumIdentFiscal());
				forma.setPais_que_asigna(fmatfTSoliciExtranjero.getPaisQueAsigna().getCveNacionalidad());
				forma.setNum_pasaporte(fmatfTSoliciExtranjero.getNumPasaporte());
				forma.setFecha_vencimi_pasap(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiPasap()));
				forma.setResidencia_en_pais(fmatfTSoliciExtranjero.getResidenciaEnPais());
				forma.setId_tipo_residencia(fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().getIdTipoResidencia());
				forma.setAnios_residencia(fmatfTSoliciExtranjero.getAniosResidencia().toString());
				forma.setId_documento_migratorio(fmatfTSoliciExtranjero.getFmatfTDocumentoMigratorio().getIdDocumentoMigratorio());
				forma.setNumero_docum_migratorio(fmatfTSoliciExtranjero.getNumeroDocumMigratorio());
				forma.setFecha_vencimi_forma_mig(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiFormaMig()));
				forma.setEstadoExtranjero(fmatfTSoliciExtranjero.getEstadoExtranjero());
			}
			
			
			VwMenuAperFisica vwMenuAperFisica = (VwMenuAperFisica) siafaManejador.findUniqueByProperty("id.idProsOper", Parser.mkLong(forma.getIdProsOper()), VwMenuAperFisica.class);
			if (vwMenuAperFisica != null) {
				forma.setValidaBuro((vwMenuAperFisica.getId().getRburo() > 0));
			}
		}
		
		if(forma.getIdProsOper() != null){
			if(!"".equals(forma.getIdProsOper())){

				List<FmatfTPldApertura> fmatfTPldAperturaList = (List<FmatfTPldApertura>) siafaManejador.findByProperties(FmatfTPldApertura.class, "prospectoOperaciones.idProsOper = ? ",Parser.mkLong(forma.getIdProsOper()));
					if(!fmatfTPldAperturaList.isEmpty()){
						forma.setValidarInformacionPldApertura("LA INFOMACIÓN DE PLD EN APERTURA ESTA COMPLETA");
						for (FmatfTPldApertura element : fmatfTPldAperturaList) {
							
							if("OTROS_INSTRUMENTOS".equals(element.getEfectivoOtros()) && "".equals(element.getTipoManejoEfectivo()) ){
								forma.setValidarInformacionPldApertura("LA INFOMACIÓN NO ESTA COMPLETA; NO SE PUEDE IMPRIMIR CONTRATO SIN EL PLD DE APERTURA");
							}
							if("PROPIEDAD_DE_TERCEROS".equals(element.getPropiedadClientesTerceros()) && "".equals(element.getRecursoDestinatario()) ){
								forma.setValidarInformacionPldApertura("LA INFOMACIÓN NO ESTA COMPLETA; NO SE PUEDE IMPRIMIR CONTRATO SIN EL PLD DE APERTURA");
							}	
							if("SI".equals(element.getPolitiExpTitularSINO()) && "".equals(element.getClientePoliticamenteExpuesto()) ){
								forma.setValidarInformacionPldApertura("LA INFOMACIÓN NO ESTA COMPLETA; NO SE PUEDE IMPRIMIR CONTRATO SIN EL PLD DE APERTURA");
							}
							if("SI".equals(element.getPolitiExpSocioSINO()) && "".equals(element.getNombreRels()) ){
								forma.setValidarInformacionPldApertura("LA INFOMACIÓN NO ESTA COMPLETA; NO SE PUEDE IMPRIMIR CONTRATO SIN EL PLD DE APERTURA");
							}
							
							
							List<Prospecto> prospectoAvalesList = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' ", Parser.mkLong(forma.getIdProsOper()));
							if(!prospectoAvalesList.isEmpty()){

								if("SI".equals(element.getPolitiExpAvalSINO()) && "".equals(element.getAsociadoPoliticamenteExpuestoAval()) ){
									forma.setValidarInformacionPldApertura("LA INFOMACIÓN NO ESTA COMPLETA; NO SE PUEDE IMPRIMIR CONTRATO SIN EL PLD DE APERTURA");
								}
								if("SI".equals(element.getPolitiExpSocioAvalSINO()) && "".equals(element.getNombreAsociadoPoliticExpAval())){
									forma.setValidarInformacionPldApertura("LA INFOMACIÓN NO ESTA COMPLETA; NO SE PUEDE IMPRIMIR CONTRATO SIN EL PLD DE APERTURA");
								}					
							}
						}
					}
			}
			
		}
	}
	
	/**
	 * Carga los catalogos que seran mostrados en la pantalla
	 * 
	 * @param forma
	 * @param session
	 */
	private void obtenerCatalogos(DatosGeneralesClienteForm forma, HttpSession session) throws FinanMadridException{
		log.debug( "Cargando catalogos... ");
		try {

			forma.setListEdoCiv(catalogosService.getCatalogoComoClaveDescripcion(CatEstadosCivil.class,"cveEdoCivil","descripcion",Order.asc("descripcion")));			
			forma.setListSitViven(catalogosService.getCatalogoComoClaveDescripcion(CatSituacionVivienda.class,"cveVivienda","descripcion",Order.asc("descripcion")));
			forma.setListEdoNac(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class,"cveEstado","descripcion",Order.asc("descripcion")));			
			forma.setListaStudy(catalogosService.getCatalogoComoClaveDescripcion(CatEstudios.class,"cveGradoEstudios","descripcion",Order.asc("descripcion")));			
			forma.setListaCalles(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCalle.class,"cveTipoCalle","descripcion",Order.asc("descripcion")));
			forma.setListaTeles(catalogosService.getCatalogoComoClaveDescripcion(CatTipoTelefonos.class,"cveTipoTelefono","descripcion",Order.asc("descripcion")));
			forma.setListaTeles(catalogosService.getCatalogoComoClaveDescripcion(CatTipoTelefonos.class,"cveTipoTelefono","descripcion",Order.asc("descripcion"),true,"cveTipoTelefono",2l,1l,4l));
			forma.setListTipoDomicilio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion"));
			
			forma.setLstNivel1(obtenerCatalogosEstructuraVentas(forma.getUsuarioVentas(), NivelesVentas.OFICINA, forma.getVendedor()));
			forma.setLstNivel2(obtenerCatalogosEstructuraVentas(forma.getUsuarioVentas(), NivelesVentas.ASESOR, forma.getVendedor()));
			forma.setLstNivel3(obtenerCatalogosEstructuraVentas(forma.getUsuarioVentas(), NivelesVentas.PRESCRIPTOR, forma.getVendedor()));
			forma.setLstNivel4(obtenerCatalogosEstructuraVentas(forma.getUsuarioVentas(), NivelesVentas.AGENTE, forma.getVendedor()));
			forma.setLstNivel5(obtenerCatalogosEstructuraVentas(forma.getUsuarioVentas(), NivelesVentas.TRAMITADOR, forma.getVendedor()));
			
			
			if (forma.getUsuarioVentas().getIdNivel3() != null ){
				forma.setTxtDatos(forma.getLstNivel3().get(0).getDescripcion());
			} else if (forma.getVendedor().getIdNivel3() != null ){
				for (ClaveDescripcion prescriptor:forma.getLstNivel3()){
					if (forma.getVendedor().getIdNivel3().equals(prescriptor.getClave())){
						forma.setTxtDatos(prescriptor.getDescripcion());
						break;
					}
				}
			}

			
			if (Str.tieneValor(forma.getDomicilio().getCp())) {
				forma.setListEdo(domiciliosManejador.consultarCatalogoEstados(forma.getDomicilio().getCp()));
				forma.setListCd(domiciliosManejador.consultarCatalogoCiudades(forma.getDomicilio().getCp()));
				forma.setListCol(domiciliosManejador.consultarCatalogoColonias(forma.getDomicilio().getCp()));
			}

			if (Str.tieneValor(forma.getDomicilioAnt().getCp())) {
				forma.setListEdoOld(domiciliosManejador.consultarCatalogoEstados(forma.getDomicilioAnt().getCp()));
				forma.setListCdOld(domiciliosManejador.consultarCatalogoCiudades(forma.getDomicilioAnt().getCp()));
				forma.setListColOld(domiciliosManejador.consultarCatalogoColonias(forma.getDomicilioAnt().getCp()));
			}
			
				forma.setListNacio(catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
						
				forma.setListNacioExtranjero(catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," Al consultar catalogos");
		}
		
	}
	
	private List<ClaveDescripcion> obtenerCatalogosEstructuraVentas(PersonaVentasBean usuarioVentas,NivelesVentas nivelesVentas,PersonaVentasBean vendedor) throws FinanMadridException{
		List<ClaveDescripcion> nivelesList = new ArrayList<ClaveDescripcion>();
		switch (nivelesVentas) {
		
			case OFICINA: 
				if (usuarioVentas.getIdNivel1() == null) {
					nivelesList = CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.OFICINA));
				} else  {
					nivelesList = estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.OFICINA, vendedor.getIdNivel1());
					if (vendedor.getIdNivel1() == null ) {
						nivelesList = CatalogosUtil.agregarOpcionSeleccionar(nivelesList);
					}
				}
			break;
			case ASESOR:
				if (usuarioVentas.getIdNivel2() == null) {
					nivelesList = CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.ASESOR, vendedor.getIdNivel1()));
				} else {
					nivelesList = estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.ASESOR, vendedor.getIdNivel1(),vendedor.getIdNivel2());
					if (vendedor.getIdNivel2() == null) {
						nivelesList = CatalogosUtil.agregarOpcionSeleccionar(nivelesList);
					}
				}
			break;
			case PRESCRIPTOR:
				if (usuarioVentas.getIdNivel3() != null) {
					nivelesList = estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.PRESCRIPTOR,vendedor.getIdNivel1(),vendedor.getIdNivel2(),vendedor.getIdNivel3());
					if (usuarioVentas.getIdNivel2() == null){
						nivelesList = CatalogosUtil.agregarOpcionSeleccionar(nivelesList);
					}
				} else {
					nivelesList = CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.PRESCRIPTOR,vendedor.getIdNivel1(),vendedor.getIdNivel2()));
				}
				
			break;
			case AGENTE:
				if (usuarioVentas.getIdNivel4() != null) {
					nivelesList = estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.AGENTE,vendedor.getIdNivel1(),vendedor.getIdNivel2(),vendedor.getIdNivel3(),vendedor.getIdNivel4());
					if (usuarioVentas.getIdNivel4() == null) {
						nivelesList = CatalogosUtil.agregarOpcionSeleccionar(nivelesList);
					}
				} else {
					nivelesList = CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.AGENTE,vendedor.getIdNivel1(),vendedor.getIdNivel2(),vendedor.getIdNivel3()));
				}
				break;
			case TRAMITADOR:
				if (usuarioVentas.getIdNivel5() != null) {
					nivelesList = estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.TRAMITADOR,vendedor.getIdNivel1(),vendedor.getIdNivel2(),vendedor.getIdNivel3(),vendedor.getIdNivel4(),vendedor.getIdNivel5());
				} else {
					nivelesList = CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.TRAMITADOR,vendedor.getIdNivel1(),vendedor.getIdNivel2(),vendedor.getIdNivel3(),vendedor.getIdNivel4()));
				}
				break;
			
		}
		return nivelesList;
		
	}
	
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}

	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}

	public void setClientesManejador(ClienteFisicoService clientesManejador) {
		this.clientesManejador = clientesManejador;
	}

	public void setEstructuraVentasManejador(EstructuraVentasService estructuraVentasManejador) {
		this.estructuraVentasManejador = estructuraVentasManejador;
	}

	public void setAperturaMenuManejador(AperturaMenuService aperturaMenuManejador) {
		this.aperturaMenuManejador = aperturaMenuManejador;
	}

	public void setSolicitudesManejador(SolicitudesService solicitudesManejador) {
		this.solicitudesManejador = solicitudesManejador;
	}

	public void setSolicitantePFManejador(SolicitantePFService solicitantePFManejador) {
		this.solicitantePFManejador = solicitantePFManejador;
	}

	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesManejador consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}

	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}
	
	

}