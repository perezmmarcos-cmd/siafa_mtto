package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.autorizaciones.consultas.ConsultaSolicitudesPorCriterioAction;
import finanmadrid.beans.apertura.pfisicas.datosGenerales.ProspectoFisicoBean;
import finanmadrid.beans.autorizaciones.AccionistaBean;
import finanmadrid.beans.solicitud.fisica.ConyugeBean;
import finanmadrid.beans.solicitud.fisica.FisicaBean;
import finanmadrid.beans.solicitud.moral.InfCapacidadPagoBean;
import finanmadrid.beans.solicitud.moral.InfEconomicaMoralBean;
import finanmadrid.beans.solicitud.moral.InfJuridicaBean;
import finanmadrid.beans.solicitud.moral.MoralBean;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.dominio.solicitud.solicitante.fisico.DatosConyugeService;
import finanmadrid.dominio.solicitud.solicitante.fisico.DatosLaboralesService;
import finanmadrid.dominio.solicitud.solicitante.fisico.InformacionEconomicaService;
import finanmadrid.dominio.solicitud.solicitante.fisico.RefPersonalesService;
import finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SolicitantesForm;
import finanmadrid.persistencia.filters.autorizaciones.IneConsultaSqlFilter;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatOrigenRecursos;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RefBancarias;
import finanmadrid.persistencia.pojo.SqlConsultaIne;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatSegVidaEdad;

/**
 * 
 * @author cchora
 * @author apelaez
 * @author amarroqu
 */
public class SolicitantesAction extends DetalleSolicitudAction {
	private static Log log = LogFactory.getLog(SolicitantesAction.class);
	
	public static final String FORWARD_SOLICITANTE_FISICO = "solicitantes";
	public static final String FORWARD_SOLICITANTE_MORAL = "solicitantesMora";
	public static final String FORWARD_SOLICITANTE_ACCIONISTA = "accionistas";
	public static final String ACTION_SOLICITANTES = "solicitantes";
	
	private SolicitantePFService solicitantePFManejador;
	private DatosLaboralesService datosLaboralesManejador;
	private InformacionEconomicaService informacionEconomicaManejador;
	private DatosConyugeService datosConyugeManejador;
	private DatosGeneralesMoralesService datosGeneralesMoralesManejador;
	private ProspectoService prospectoManejador;
	private DomiciliosService domicilioManejador;
	private TelefonosService telefonosManejador;
	private RefPersonalesService refPersonalesManejador;  
	
	@SuppressWarnings("unchecked")
	public void preOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		try {
			SolicitantesForm solicitantesForm = (SolicitantesForm) autorizacionBaseForm;
			if(solicitantesForm.getSolicitud().getCliente().getIdProsOper() == null){
				obtenerSolicitud(solicitantesForm);
			}
			loadDetalle(solicitantesForm, session, request, response);

			solicitantesForm.setListaDocumentos((catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.desc("descripcion"), true, "id.catTipoDocumentos.tipoDocumento",3L)));
			CatDocumentos catDocumentos= null;
			List<Prospecto> catDoc = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 10 and id.prospectoOperaciones.idProsOper = ? ",solicitantesForm.getSolicitud().getIdProsOper());
			for (Prospecto element : catDoc) {
					catDocumentos = (CatDocumentos) siafaManejador.findUniqueByProperties(CatDocumentos.class, "id.idDocumento = ? and id.catTipoDocumentos.tipoDocumento = 3 ", element.getId().getIdAccesorio());
					if(catDocumentos!= null){
						solicitantesForm.setComboDocumentos(catDocumentos.getId().getIdDocumento());
					}
			}
			
			ProspectosFisicos prospectosFisicos = null;
			List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in(4) and id.prospectoOperaciones.idProsOper = ? ",solicitantesForm.getSolicitud().getIdProsOper());
			if(!prospectoLista.isEmpty()){
				for (Prospecto element : prospectoLista) {
					prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
					solicitantesForm.setNumeroIdentificacionF(prospectosFisicos.getNumeroIdentificacion()); 
				}
			}
			
			solicitantesForm.setBanderaColorCoincidenciasIdenti(false);

			if(solicitantesForm.getSolicitud() != null){
				if(solicitantesForm.getSolicitud().getIdProsOper() != null){
					if(solicitantesForm.getNumeroIdentificacionF() != null){
						
						IneConsultaSqlFilter filter = new IneConsultaSqlFilter(solicitantesForm.getNumeroIdentificacionF(),solicitantesForm.getSolicitud().getIdProsOper(),"CONSULTA");
						List<SqlConsultaIne> lista = (List<SqlConsultaIne>) filterService.findBySqlFilter(filter);
						solicitantesForm.setListaIne(lista);			
						
						if(!lista.isEmpty()){
							solicitantesForm.setBanderaColorCoincidenciasIdenti(true);
						}else{
							solicitantesForm.setBanderaColorCoincidenciasIdenti(false);
						}		
					}
				}
			}
			
			
			solicitantesForm.setAlertaEdadFacultada("");
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EDAD_SEGURO_VIDA);
			if("ACTIVO".equals(catParametros.getValor())) {
				if(solicitantesForm != null) {
					if(solicitantesForm.getSolicitud() != null) {
						if(solicitantesForm.getSolicitud().getCliente() != null) {
							if(solicitantesForm.getSolicitud().getCliente().getIdPersona() != null) {
								if(TipoPersona.FISICA.getId().equals(solicitantesForm.getSolicitud().getCliente().getTp())) {
									
									Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", solicitantesForm.getSolicitud().getCliente().getIdPersona());
									Long edadMeses = Parser.getMeses(fisicas.getFechaNacimiento());
									
									FmatFtCatSegVidaEdad fmatFtCatSegVidaEdad12 = (FmatFtCatSegVidaEdad) siafaManejador.findUniqueByProperties(FmatFtCatSegVidaEdad.class, "plazoMax = ? ", 12L);
									Long meses80AniosMeses = ((fmatFtCatSegVidaEdad12.getEdadMaxRenov()*12L)); //960L meses;
									if(edadMeses >= meses80AniosMeses) {
										solicitantesForm.setAlertaEdadFacultada("Solicitud Facultada");
									}else {
										solicitantesForm.setAlertaEdadFacultada("");
									}
								}
							}
						}
					}
				}
			}
			
			solicitantesForm.setAction(ACTION_SOLICITANTES);				
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error a cargar información del detalle de la solicitud.");
		}
	}

	private void obtenerSolicitud(SolicitantesForm solicitantesForm)throws FinanMadridException{
		try {
			solicitantesForm.getSolicitud().getCliente().setIdProsOper(solicitantesForm.getIdProsOper());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error en obtenerSolicitud.");
		}
	}
	
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		
		SolicitantesForm solicitantesForm = (SolicitantesForm) autorizacionBaseForm;
		preOperacion(autorizacionBaseForm, session, request, response);
		Fisicas fisica = null;
		switch (AutorizacionOperaciones.getIdByDescription(solicitantesForm.getOp())) {
			
			case REDIRECCIONAR:
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Consultar...");
				solicitantesForm.setOp("");
				solicitantesForm.setAction(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
				solicitantesForm.setForward(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
			break;
			case GUARDAR:
				ProspectoOperaciones prospectoOperaciones2 = (ProspectoOperaciones) siafaManejador.findById(solicitantesForm.getSolicitud().getCliente().getIdProsOper(),ProspectoOperaciones.class);
				solicitantesForm.setMoralBean(consultarDatosGeneralesMorales(prospectoOperaciones2, solicitantesForm.getSolicitante().getId().getRfc(), Rol.valueOf(solicitantesForm.getSolicitante().getId().getTipoSolicitante()),autorizacionBaseForm.getUser()));
				solicitantesForm.setForward(FORWARD_SOLICITANTE_MORAL);
				
				solicitantesForm.getMoralBean().setCapacidaPago(
						calcularCapPago(solicitantesForm.getMoralBean().getReferenciasBancarias(),solicitantesForm.getSolicitud().getIdProsOper() )
						);
				
				solicitantesForm.setCapacidadPago(solicitantesForm.getMoralBean().getCapacidaPago().getValorCapacidadPago());
				solicitantesForm.setAttrColorCP(informacionEconomicaManejador.generaAtributoColorCP(solicitantesForm.getCapacidadPago()));
				
				
				InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
				infEconomicaMoral = (InfEconomicaMoral)siafaManejador.findById(solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().getIdIem(),InfEconomicaMoral.class);
				infEconomicaMoral.setValorCapacidadPago(solicitantesForm.getMoralBean().getCapacidaPago().getValorCapacidadPago());
				siafaManejador.guardar(infEconomicaMoral);	
				
			break;
			default:
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findById(solicitantesForm.getSolicitud().getCliente().getIdProsOper(),ProspectoOperaciones.class);
				String rol = solicitantesForm.getSolicitante().getId().getTipoSolicitante();
				if (StringUtils.isEmpty(rol)){
					solicitantesForm.setSolicitante(solicitantesForm.getCliente());
					rol = Rol.TITULAR.name();
				}
				switch (Rol.valueOf(rol)){
				case TITULAR:
					if (TipoPersona.FISICA.getId().equals(solicitantesForm.getSolicitante().getTipoPersona())) {
						log.info(autorizacionBaseForm.getUser().getUsuario()+": Consultando información del titular Físico "+solicitantesForm.getSolicitante().getIdPersona()+" de la solicitud "+solicitantesForm.getSolicitud().getCliente().getIdProsOper()+"...");						
						fisica = (Fisicas) siafaManejador.findById(solicitantesForm.getSolicitante().getIdPersona(), Fisicas.class);
						solicitantesForm.setPersonaFisica(consultarDatosPersonaFisica(prospectoOperaciones, fisica, Rol.valueOf(solicitantesForm.getSolicitante().getId().getTipoSolicitante())));
						solicitantesForm.getPersonaFisica().setConyugeBean(consultarDatosConyugue(fisica, prospectoOperaciones));
						
						FmatfTCatOrigenRecursos catalogo = new FmatfTCatOrigenRecursos();						
						if(solicitantesForm.getPersonaFisica().getInfEconomicaFisica().getIdOrigenRecursos()!= null){
							catalogo=(FmatfTCatOrigenRecursos)	catalogosService.findUniqueFromCatalog(FmatfTCatOrigenRecursos.class, 
									solicitantesForm.getPersonaFisica().getInfEconomicaFisica().getIdOrigenRecursos());
							solicitantesForm.getPersonaFisica().getInfEconomicaFisica().setDescripcionOrigenRecursos(catalogo.getDescripcion());

						}else{
							solicitantesForm.getPersonaFisica().getInfEconomicaFisica().setDescripcionOrigenRecursos("");
						}
						
						solicitantesForm.setForward(FORWARD_SOLICITANTE_FISICO);
					}
					else  {
						log.info("Usuario:"+autorizacionBaseForm.getUser().getUsuario()+" - Consultando información titular Moral "+solicitantesForm.getSolicitante().getIdPersona()+" de la solicitud "+solicitantesForm.getSolicitud().getCliente().getIdProsOper()+"...");						
						solicitantesForm.setMoralBean(consultarDatosGeneralesMorales(prospectoOperaciones, solicitantesForm.getSolicitante().getId().getRfc(), Rol.valueOf(solicitantesForm.getSolicitante().getId().getTipoSolicitante()),autorizacionBaseForm.getUser()));
						solicitantesForm.setForward(FORWARD_SOLICITANTE_MORAL);
						
						solicitantesForm.getMoralBean().setCapacidaPago(
								calcularCapPago(solicitantesForm.getMoralBean().getReferenciasBancarias(),solicitantesForm.getSolicitud().getIdProsOper() )
								);
						
						solicitantesForm.setCapacidadPago(solicitantesForm.getMoralBean().getCapacidaPago().getValorCapacidadPago());
						solicitantesForm.setAttrColorCP(informacionEconomicaManejador.generaAtributoColorCP(solicitantesForm.getCapacidadPago()));
						
						solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().setIdOrigenRecursos(null); 
						
						FmatfTCatOrigenRecursos catalogo = new FmatfTCatOrigenRecursos();
						if(solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().getIdOrigenRecursos()!= null){
							catalogo=(FmatfTCatOrigenRecursos)	catalogosService.findUniqueFromCatalog(FmatfTCatOrigenRecursos.class, 
									solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().getIdOrigenRecursos());
							solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().setDescripcionOrigenRecursos(catalogo.getDescripcion());
						}else{
							solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().setDescripcionOrigenRecursos("");;
						}
					}
					
					break;
				case AVAL:
					if (TipoPersona.FISICA.getId().equals(solicitantesForm.getSolicitante().getTipoPersona())) {
						log.info(autorizacionBaseForm.getUser().getUsuario()+": Consultando información del aval Físico "+solicitantesForm.getSolicitante().getIdPersona()+" de la solicitud "+solicitantesForm.getSolicitud().getCliente().getIdProsOper()+"...");						
						fisica = (Fisicas) siafaManejador.findById(solicitantesForm.getSolicitante().getIdPersona(), Fisicas.class);
						solicitantesForm.setPersonaFisica(consultarDatosPersonaFisica(prospectoOperaciones, fisica, Rol.valueOf(solicitantesForm.getSolicitante().getId().getTipoSolicitante())));
						
						FmatfTCatOrigenRecursos catalogo = new FmatfTCatOrigenRecursos();						
						if(solicitantesForm.getPersonaFisica().getInfEconomicaFisica().getIdOrigenRecursos()!= null){
							catalogo=(FmatfTCatOrigenRecursos)	catalogosService.findUniqueFromCatalog(FmatfTCatOrigenRecursos.class, 
									solicitantesForm.getPersonaFisica().getInfEconomicaFisica().getIdOrigenRecursos());
							solicitantesForm.getPersonaFisica().getInfEconomicaFisica().setDescripcionOrigenRecursos(catalogo.getDescripcion());

						}else{
							solicitantesForm.getPersonaFisica().getInfEconomicaFisica().setDescripcionOrigenRecursos("");
						}
						
						solicitantesForm.setForward(FORWARD_SOLICITANTE_FISICO);
					}
					else  {						
						log.info(autorizacionBaseForm.getUser().getUsuario()+": Consultando información del aval Moral "+solicitantesForm.getSolicitante().getIdPersona()+" de la solicitud "+solicitantesForm.getSolicitud().getCliente().getIdProsOper()+"...");						
						solicitantesForm.setMoralBean(consultarDatosGeneralesMorales(prospectoOperaciones, solicitantesForm.getSolicitante().getId().getRfc(), Rol.valueOf(solicitantesForm.getSolicitante().getId().getTipoSolicitante()),autorizacionBaseForm.getUser()));
						
						solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().setIdOrigenRecursos(null);
						solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().setDescripcionOrigenRecursos("");
						
						solicitantesForm.setForward(FORWARD_SOLICITANTE_MORAL);
					}
					break;
				case ACCIONISTA://IDROL = 11, TIPOACCESORIO=23
					log.info(autorizacionBaseForm.getUser().getUsuario()+": Accionista...");
					solicitantesForm.setAccionista(consultarDatosAccionista(prospectoOperaciones, solicitantesForm.getSolicitante().getIdPersona(),autorizacionBaseForm.getUser()));
					
					solicitantesForm.getPersonaFisica().getInfEconomicaFisica().setIdOrigenRecursos(null);
					solicitantesForm.getPersonaFisica().getInfEconomicaFisica().setDescripcionOrigenRecursos("");
					
					solicitantesForm.setForward(FORWARD_SOLICITANTE_ACCIONISTA);
					break;
				}
				break;
		}
		
	}

	
	private InfCapacidadPagoBean calcularCapPago(List<RefBancarias> referenciasBancarias, Long idProsOper ) {
		InfCapacidadPagoBean capacidadPago = new InfCapacidadPagoBean();
		
		Double mensualidad = informacionEconomicaManejador.consultarMensualidad(idProsOper);
//		if(solicitantesForm.getMoralBean().getReferenciasBancarias().size() >1) {
			
//			System.out.println(solicitantesForm.getMoralBean().getCapacidaPago());
			
			Double promedioDepo=
					referenciasBancarias.get(0).getDepositoAntMes()+
					referenciasBancarias.get(0).getDepositoPenMes()+
					referenciasBancarias.get(0).getDepositoUltMes();
					promedioDepo= promedioDepo/3;
					
					capacidadPago.setPromDepositos(promedioDepo);
				
					Double promedioRetiros= 
						referenciasBancarias.get(0).getRetiroAntMes()+
						referenciasBancarias.get(0).getRetiroPenMes()+					
						referenciasBancarias.get(0).getRetiroUltMes();
					promedioRetiros= promedioRetiros/3;
					capacidadPago.setPromRetiros(promedioRetiros);
					
					Double promedioSaldos =
							referenciasBancarias.get(0).getPromedioAntMes()+
							referenciasBancarias.get(0).getPromedioPenMes()+
							referenciasBancarias.get(0).getPromedioUltMes();
					promedioSaldos = promedioSaldos/3;
					capacidadPago.setPromSaldoProm(promedioSaldos);
					
					
					Double ventaAnual1= promedioDepo*12;
					
			
					Double promedioDepo2=
							referenciasBancarias.get(1).getDepositoAntMes()+
							referenciasBancarias.get(1).getDepositoPenMes()+
							referenciasBancarias.get(1).getDepositoUltMes();
					promedioDepo2= promedioDepo2/3;
					capacidadPago.setPromDepositos2(promedioDepo2);
						
					Double promedioRetiros2= 
								referenciasBancarias.get(1).getRetiroAntMes()+
								referenciasBancarias.get(1).getRetiroPenMes()+					
								referenciasBancarias.get(1).getRetiroUltMes();
					promedioRetiros2= promedioRetiros2/3;
					capacidadPago.setPromRetiros2(promedioRetiros2);
							
					Double promedioSaldos2 =
							referenciasBancarias.get(1).getPromedioAntMes()+
							referenciasBancarias.get(1).getPromedioPenMes()+
							referenciasBancarias.get(1).getPromedioUltMes();
					promedioSaldos2 = promedioSaldos2/3;
					capacidadPago.setPromSaldoProm2(promedioSaldos2);
					
					Double ventaAnual2= promedioDepo2*12;//ventaAnual1+ventaAnual2
			
					capacidadPago.setVentasAnuales(ventaAnual1+ ventaAnual2);
					
					capacidadPago.setTotalSaldoPromedio(promedioSaldos+promedioSaldos2);
					
					capacidadPago.setMensualidad((mensualidad==null?0.0:mensualidad));
					
					Double valorCapacidadPago = 0.0;
					if(mensualidad!=null) {
						valorCapacidadPago =capacidadPago.getTotalSaldoPromedio()/mensualidad;
						capacidadPago.setValorCapacidadPago(valorCapacidadPago);
//						solicitantesForm.setAttrColorCP(informacionEconomicaManejador.generaAtributoColorCP(capacidadPago));
					}else {
						capacidadPago.setValorCapacidadPago(0.0);	
//						solicitantesForm.setAttrColorCP(informacionEconomicaManejador.generaAtributoColorCP(capacidadPago));
					}
					return capacidadPago;
//					solicitantesForm.setCapacidadPago(capacidadPago);
					
//					if(solicitantesForm.getMoralBean().getInfEconMora()!=null) {
//						if(solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().getValorCapacidadPago()==0.0) {
//							InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
//							infEconomicaMoral = (InfEconomicaMoral)siafaManejador.findById(solicitantesForm.getMoralBean().getInfEconMora().getInfEconimicaMoral().getIdIem(),InfEconomicaMoral.class);
//							infEconomicaMoral.setValorCapacidadPago(capacidadPago);
//		//					siafaManejador.guardar(infEconomicaMoral);
//							
//							
//						}
//					}
//			}
	}
	
	
	/**
	 * 
	 * @param prospectoOperaciones
	 * @param fisica
	 * @return
	 * @throws FinanMadridException 
	 */
	private FisicaBean consultarDatosPersonaFisica(ProspectoOperaciones prospectoOperaciones, Fisicas fisica, Rol rol) throws FinanMadridException {
		try {
			FisicaBean fisicaBean = new FisicaBean();
			fisicaBean.setFisica(fisica);

			ProspectoFisicoBean prospectoFisicoBean = new ProspectoFisicoBean();
			prospectoFisicoBean.setPFisica(solicitantePFManejador.consultarProspectosFisico(prospectoOperaciones, fisica.getIdPersona(), rol.getIdLong()));
			fisicaBean.setProspectoFisicoBean(prospectoFisicoBean);

			fisicaBean.setTelefonos(telefonosManejador.consultarTelefonos(prospectoOperaciones.getIdProsOper(), fisica.getIdPersona(), TipoPersona.FISICA, rol.getIdLong()));
			fisicaBean.setDomicilios(domicilioManejador.consultarDomiciliosColonia(prospectoOperaciones.getIdProsOper(), rol.getIdLong(), fisica.getIdPersona(), TipoPersona.FISICA));

			fisicaBean.setReferenciasPersonales(refPersonalesManejador.consultaRefPersonales(prospectoOperaciones.getIdProsOper()));
			fisicaBean.setReferenciasBancarias(solicitantePFManejador.consultarRefBancarias(prospectoOperaciones, fisica.getIdPersona(), TipoPersona.FISICA, rol));
			fisicaBean.setEmpleos(datosLaboralesManejador.getEmpleo(prospectoOperaciones, fisica.getIdPersona(), TipoPersona.FISICA, rol.getIdLong()));			
			fisicaBean.setInfEconomicaFisica(informacionEconomicaManejador.consultarInfomacionEconomica(prospectoOperaciones, fisica.getIdPersona(), rol.getIdLong()));
			return fisicaBean;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al consultar los datos generales del solicitante.");
		}
		
	}

	/**
	 * 
	 * @param fisica
	 * @param prospectoOperaciones
	 * @return
	 * @throws FinanMadridException
	 */
	private ConyugeBean consultarDatosConyugue(Fisicas fisica, ProspectoOperaciones prospectoOperaciones) throws FinanMadridException {
		ConyugeBean conyugeBean = datosConyugeManejador.carga(prospectoOperaciones, fisica.getIdPersona());
		return conyugeBean;
	}

	private AccionistaBean consultarDatosAccionista(ProspectoOperaciones prospectoOperacion, Long idPersona, CatUsuarios usuario) throws FinanMadridException{
		log.info("Usuario:"+usuario.getUsuario()+" - Consultando información del accionista "+idPersona+"...");
		AccionistaBean accionistaBean = new AccionistaBean();
		try {
			accionistaBean.setPersonaFisica((Fisicas) siafaManejador.findById( idPersona, Fisicas.class));		
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.FISICA.getId(), null, TipoAccesorio.ACCIONISTA.getIdLong(), Rol.ACCIONISTA.getIdLong(), SiafaConstantes.ACTIVO);
			prospecto = prospectoManejador.findUniqueByEntity(prospecto);
			accionistaBean.setAccionista((FmatfTProspectosAccionistas) siafaManejador.findById( prospecto.getId().getIdAccesorio(), FmatfTProspectosAccionistas.class));
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("error.general","Error al consultar información del Accionista "+idPersona);
		}
		return accionistaBean;
	}
	/**
	 * 
	 * @param solicitantesForm
	 * @param request
	 * @throws FinanMadridException
	 */
	private MoralBean consultarDatosGeneralesMorales(ProspectoOperaciones  prospectoOperacion, String rfc, Rol rol, CatUsuarios usuario) throws FinanMadridException {
		log.info("Usuario:"+usuario.getUsuario()+" - Consultando información del "+rol.name()+" moral "+rfc+"...");
		MoralBean moralBean = new MoralBean();
		try {

			Morales moral = datosGeneralesMoralesManejador.getMoralByRfc(rfc);
			if (moral != null) {
						
				moralBean.setMoral(moral);
	
				moralBean.setTelefonos(datosGeneralesMoralesManejador.consultarTelefonos(prospectoOperacion, moral.getIdPersona(), TipoPersona.MORAL, rol.getIdLong()));
				moralBean.setDomicilios(domicilioManejador.consultarDomiciliosColonia(prospectoOperacion.getIdProsOper(), rol.getIdLong(), moral.getIdPersona(), TipoPersona.MORAL));
				InfEconomicaMoralBean infoEcono = new InfEconomicaMoralBean();
				infoEcono.setInfEconimicaMoral(informacionEconomicaManejador.consultarInfomacionEconomicaMoral(prospectoOperacion, moral.getIdPersona(), rol.getIdLong()));
				moralBean.setInfEconMora(infoEcono);
				moralBean.setReferenciasComerciales(datosGeneralesMoralesManejador.consultarRefComerciales(prospectoOperacion.getIdProsOper()));
				moralBean.setReferenciasBancarias(solicitantePFManejador.consultarRefBancarias(prospectoOperacion, moral.getIdPersona(), TipoPersona.MORAL, rol));
				InfJuridica infJuridica = datosGeneralesMoralesManejador.getInfJuridica(prospectoOperacion, moral.getIdPersona(), rol.getIdLong());
				InfJuridicaBean infJuridicaBean = new InfJuridicaBean();
				infJuridicaBean.setInfJuridica(infJuridica);
				moralBean.setInfJuridica(infJuridicaBean);
				moralBean.setAccionistasList(datosGeneralesMoralesManejador.consultarAccionistas(prospectoOperacion.getIdProsOper()));
			} else {
				throw new FinanMadridException("error.general", "No se ha registrado en el sistema una persona moral con RFC: " + rfc);
			}

		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("error.general", "Error al obtener los datos generales de la persona moral" + e.getMessage());
		}
		return moralBean;
	}

	public void setSolicitantePFManejador(SolicitantePFService solicitantePFManejador) {
		this.solicitantePFManejador = solicitantePFManejador;
	}

	public void setDatosLaboralesManejador(DatosLaboralesService datosLaboralesManejador) {
		this.datosLaboralesManejador = datosLaboralesManejador;
	}

	public void setInformacionEconomicaManejador(InformacionEconomicaService informacionEconomicaManejador) {
		this.informacionEconomicaManejador = informacionEconomicaManejador;
	}

	public void setDatosConyugeManejador(DatosConyugeService datosConyugeManejador) {
		this.datosConyugeManejador = datosConyugeManejador;
	}

	public void setDatosGeneralesMoralesManejador(DatosGeneralesMoralesService datosGeneralesMoralesManejador) {
		this.datosGeneralesMoralesManejador = datosGeneralesMoralesManejador;
	}

	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}
	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}
	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}

	public void setRefPersonalesManejador(RefPersonalesService refPersonalesManejador) {
		this.refPersonalesManejador = refPersonalesManejador;
	}

}
