package finanmadrid.actions.apertura.pfisicas.aval;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.NumeracionDomicilioClienteCnbv;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AperturaMenuService;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesManejador;
import finanmadrid.dominio.clientes.ClienteFisicoService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.solicitud.solicitante.fisico.RefPersonalesService;
import finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.DatosGeneralesClienteForm;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatEstadosCivil;
import finanmadrid.persistencia.pojo.CatEstudios;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatSituacionVivienda;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisica;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DatosGeneralesAvalFAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(DatosGeneralesAvalFAction.class);

	private ClienteFisicoService clientesManejador;
	private SolicitantePFService solicitantePFManejador;
	private DomiciliosService domiciliosManejador;
	private TelefonosService telefonosManejador;
	private CatalogosService catalogosService;
	private AperturaMenuService aperturaMenuManejador; 
	private RefPersonalesService refPersonalesManejador;
	private ConsultasAutorizacionesManejador consultasAutorizacionesManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		DatosGeneralesClienteForm forma = (DatosGeneralesClienteForm) baseForm;
		obtenerParametrosDelContexto(forma, session);
		forma.setIdRol(Rol.AVAL.getId());
	}
	
	@SuppressWarnings("incomplete-switch")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		DatosGeneralesClienteForm forma = (DatosGeneralesClienteForm) baseForm;
		
		if (Str.tieneValor(forma.getOp())) {
			switch (AperturaOperaciones.getIdByDescription(forma.getOp())) {
				case GUARDAR:
					log.info(forma.getUser().getUsuario() + ": Guardando información general del aval "+forma.getCliente().getRfc()+" de la solicitud "+forma.getIdProsOper()+"...");
					forma.getCliente().setTipoPersona(TipoPersona.FISICA.getId());
					forma.getTelefonoCasa().setCveTipoTelefono(TipoTelefono.CELULAR.getIdLong());
					forma.getTelefonoFax().setCveTipoTelefono(TipoTelefono.FAX.getIdLong());

					forma.getDomicilio().setNumerarDomicilioXomni(NumeracionDomicilioClienteCnbv.DOMICILIO_PRINCIPAL.getId());
					if(forma.getDomicilioAnt() != null){
						if(forma.getDomicilioAnt().getCp() != null){
							if(!"".equals(forma.getDomicilioAnt().getCp())){
								forma.getDomicilioAnt().setNumerarDomicilioXomni(NumeracionDomicilioClienteCnbv.DOMICILIO_SECUNDARIO.getId());
							}
						}
					}	
					
					
					
					forma.setIdPersonaAval(
							solicitantePFManejador.guardarSolicitantePF(
									
									
									
									
									("".equals(forma.getAnios_residencia())?null:new Long(forma.getAnios_residencia())),
									("".equals(forma.getFecha_vencimi_forma_mig())?null:Parser.obtenerFormatoDiagonales(forma.getFecha_vencimi_forma_mig())), 
									("".equals(forma.getFecha_vencimi_pasap())?null:Parser.obtenerFormatoDiagonales(forma.getFecha_vencimi_pasap())),
									(forma.getId_documento_migratorio() ==null?null:new Long(forma.getId_documento_migratorio())), 
									(forma.getId_tipo_residencia()==null?null:new Long(forma.getId_tipo_residencia())),
									("".equals(forma.getNumero_docum_migratorio())?null:forma.getNumero_docum_migratorio()), 
									("".equals(forma.getNum_ident_fiscal())?null:forma.getNum_ident_fiscal()),
									("".equals(forma.getNum_pasaporte())?null:forma.getNum_pasaporte()), 
									new Long(forma.getIdProsOper()), 
									forma.getPais_que_asigna(),
									forma.getResidencia_en_pais(),
									("".equals(forma.getEstadoExtranjero())?null:forma.getEstadoExtranjero()),
									
									
									
									
									Parser.mkLong(forma.getIdProsOper()), Rol.AVAL, forma.getCliente()
									, forma.getProspectoFisico(), forma.getDomicilio(), forma.getDomicilioAnt()
									, forma.getTelefonoCasa(), forma.getTelefonoOtro()
									, forma.getTelefonoFax(),forma.getUser().getIdUsuario(),TipoPersonaFisica.PF.getId().toString(), null ).toString()
							
						
					
					
					);
					
//					CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
//					if("ACTIVO".equals(catParametros.getValor())) {
//					
//							if(forma.getIdProsOper() != null) {
//								if(!"".equals(forma.getIdProsOper())) {
//									@SuppressWarnings("unchecked")
//									List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
//											, "id.idProsOper = ? and id.tipoPersona = ?  order by id.idPersona asc  ",Parser.mkLong(forma.getIdProsOper()),TipoPersona.FISICA.getId().toString());
//									
//									if(!vwAvalesProspectoList.isEmpty()) {
//										for (VwConsultaAvales element : vwAvalesProspectoList) {
//											if(element != null) {
//												if(element.getId() != null) {
//													if(element.getId().getIdPersona() != null) {
//														consultasAutorizacionesManejador.guardarClienteRepetitivoFisicas(Parser.mkLong(forma.getIdProsOper()),element.getId().getIdPersona(), forma.getUser().getIdUsuario());
//													}
//												}
//											}
//										}
//									}
//								}
//							}
//					}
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
		
		if (session.getAttribute("idPersonaAval") != null) {
			datosGeneralesForm.setIdPersonaAval((String) session.getAttribute("idPersonaAval"));
		}
		if (session.getAttribute("TipoPersona") != null) {
			datosGeneralesForm.setTipoPersona((String) session.getAttribute("TipoPersona"));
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
			datosGeneralesForm.setIdPersonaAval(datosGeneralesForm.getCliente().getIdPersona().toString());
			session.setAttribute("idPersonaAval",datosGeneralesForm.getCliente().getIdPersona().toString());
		} else {
			session.setAttribute("idPersonaAval","");
		}
		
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
		
		session.setAttribute("menuPrincipal", aperturaMenuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), "datoGenerales", request.getContextPath(), forma.getTipoPersona()));
		session.setAttribute("subMenu", aperturaMenuManejador.subMenuFisicaAval(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()), request.getContextPath(), "datoGenerales"));
	}
	
	/**
	 * Asigna valores a la forma
	 * 
	 * @param forma
	 * @throws Exception
	 */
	private void llenarForma(DatosGeneralesClienteForm forma) throws Exception {
		if (Str.tieneValor(forma.getIdPersonaAval())) {
			
			
//			if(!"ConsultaCombo".equals(forma.getOp()) ) {
//				
//			     if (forma.getIdPersonaAval() != null || !"".equals(forma.getIdPersonaAval()) ) {
//					
//					Fisicas fisicas =(Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", Parser.mkLong(forma.getIdPersonaAval()));
//					if(fisicas != null) {
//						if(TipoPersonaFisica.PF.getId().equals(fisicas.getActividad())) {
//							forma.setIsActividadEmpresarial(TipoPersonaFisica.PF.getId().toString());
//						}else if(TipoPersonaFisica.PFAE.getId().equals(fisicas.getActividad())) {
//							forma.setIsActividadEmpresarial(TipoPersonaFisica.PFAE.getId().toString());
//							
//							if(fisicas.getCatClavesBanxico() != null) {
//								if(fisicas.getCatClavesBanxico().getCveClaveBanxico() != null) {
//									
//									forma.setCboDescBanxico(fisicas.getCatClavesBanxico().getCveClaveBanxico().toString());
//									
//									if(fisicas.getCatClavesBanxico().getCatTiposBanxico() != null) {
//										if(fisicas.getCatClavesBanxico().getCatTiposBanxico().getTipoBanxico() != null) {
//											forma.setCboRamoBanxico(fisicas.getCatClavesBanxico().getCatTiposBanxico().getCveTipoBanxico().toString());
//										}
//									}
//									
//
//								}
//							}
//						}
//					}
//				
//				}
//			}
			
			
			FmatfTSoliciExtranjero fmatfTSoliciExtranjero = (FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ? ", new Long(forma.getIdProsOper()),new Long(forma.getIdPersonaAval()),"TITULAR");
			if(fmatfTSoliciExtranjero!=null){
				forma.setNum_ident_fiscal(fmatfTSoliciExtranjero.getNumIdentFiscal());
				forma.setPais_que_asigna(fmatfTSoliciExtranjero.getPaisQueAsigna().getCveNacionalidad());
				forma.setNum_pasaporte(fmatfTSoliciExtranjero.getNumPasaporte());
				forma.setFecha_vencimi_pasap(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiPasap()));
				forma.setResidencia_en_pais(fmatfTSoliciExtranjero.getResidenciaEnPais());
				forma.setEstadoExtranjero(fmatfTSoliciExtranjero.getEstadoExtranjero());
				forma.setId_tipo_residencia(fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().getIdTipoResidencia());
				forma.setAnios_residencia(fmatfTSoliciExtranjero.getAniosResidencia().toString());
				forma.setId_documento_migratorio(fmatfTSoliciExtranjero.getFmatfTDocumentoMigratorio().getIdDocumentoMigratorio());
				forma.setNumero_docum_migratorio(fmatfTSoliciExtranjero.getNumeroDocumMigratorio());
				forma.setFecha_vencimi_forma_mig(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiFormaMig()));
			}
			
			forma.setCliente(solicitantePFManejador.consultarAval(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval())));
			
			forma.setProspectoFisico(clientesManejador.consultarProspectoFisico(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()), Rol.AVAL));
			
			if (forma.getProspectoFisico() != null && Str.tieneValor(forma.getProspectoFisico().getCargoPublico())) {
				forma.getProspectoFisico().setCveCargoPublico(SiafaConstantes.ACTIVO);
			}
			
			forma.getCliente().setCveParentesco(refPersonalesManejador.consultarParentesco(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval())));
			
			
			forma.setDomicilio(domiciliosManejador.consultarDomicilioVO(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()),Rol.AVAL, TipoDomicilio.ACTUAL));
			forma.setDomicilioAnt(domiciliosManejador.consultarDomicilioVO(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()),Rol.AVAL, TipoDomicilio.ANTERIOR));
			
			forma.setTelefonoCasa(telefonosManejador.consultarTelefono(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()), TipoPersona.FISICA, Rol.AVAL, TipoTelefono.CELULAR));
			forma.setTelefonoFax(telefonosManejador.consultarTelefono(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()), TipoPersona.FISICA, Rol.AVAL, TipoTelefono.FAX));
			forma.setTelefonoOtro(telefonosManejador.consultarTelefono(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()), TipoPersona.FISICA, Rol.AVAL, TipoTelefono.OTRO));
		
			VwMenuAperAvalFisica vwMenuAperFisica = (VwMenuAperAvalFisica) siafaManejador.findUniqueByProperties(VwMenuAperAvalFisica.class, "id.idProsOper = ? and id.idPersona = ? ", Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersonaAval()));
			
			if (vwMenuAperFisica != null) {
				forma.setValidaBuro((vwMenuAperFisica.getId().getRburo() > 0));
			}
		}
		
//		CatalogosManejador cat= new CatalogosManejador(); 
//		
//		if(Parser.isCad(forma.getCboRamoBanxico())) {
//			forma.setListRamoBanxico(cat.mkTipoBanxico());
//			forma.setListDescBanxico(cat.mkDescBanxico(Parser.mkLong(forma.getCboRamoBanxico())));
//		}else {
//			forma.setListRamoBanxico(cat.mkTipoBanxico());
//			forma.setListDescBanxico(new ArrayList());
//		}
		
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
			forma.setListaParentescos(catalogosService.getCatalogoComoClaveDescripcion(CatParentescos.class,"cveParentesco","descripcion",Order.asc("descripcion"),false,"cveParentesco",5l,6l,7l));
			forma.setListTipoDomicilio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion"));

			if (Str.tieneValor(forma.getDomicilio().getCp())) {
				forma.setListEdo(domiciliosManejador.consultarCatalogoEstados(forma.getDomicilio().getCp()));
				forma.setListCd(domiciliosManejador.consultarCatalogoCiudades(forma.getDomicilio().getCp()));
				forma.setListCol(domiciliosManejador.consultarCatalogoColonias(forma.getDomicilio().getCp()));
				forma.setListTipoDomicilio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion"));
			}

			if (Str.tieneValor(forma.getDomicilioAnt().getCp())) {
				forma.setListEdoOld(domiciliosManejador.consultarCatalogoEstados(forma.getDomicilioAnt().getCp()));
				forma.setListCdOld(domiciliosManejador.consultarCatalogoCiudades(forma.getDomicilioAnt().getCp()));
				forma.setListColOld(domiciliosManejador.consultarCatalogoColonias(forma.getDomicilioAnt().getCp()));
				forma.setListTipoDomicilioOld(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion"));
			}
			
			if (forma.getProspectoFisico() != null && forma.getProspectoFisico().getCveLugNacimiento() != null) {
				forma.setListNacio(catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
			}
				
			forma.setListNacioExtranjero(catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," Al consultar catalogos");
		}
		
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

	public void setAperturaMenuManejador(AperturaMenuService aperturaMenuManejador) {
		this.aperturaMenuManejador = aperturaMenuManejador;
	}

	public void setRefPersonalesManejador(RefPersonalesService refPersonalesManejador) {
		this.refPersonalesManejador = refPersonalesManejador;
	}

	public void setSolicitantePFManejador(SolicitantePFService solicitantePFManejador) {
		this.solicitantePFManejador = solicitantePFManejador;
	}
	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesManejador consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}
}