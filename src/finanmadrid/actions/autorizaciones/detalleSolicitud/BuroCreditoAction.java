package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.autorizaciones.consultas.ConsultaSolicitudesPorCriterioAction;
import finanmadrid.beans.autorizaciones.temp.BuroCreditoSolicitante;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.BuroConstantes.EstatusAutenticacion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.BuroDeCreditoForm;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesSqlFilter;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatFormaAutenticacion;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.VwAvalesProspecto;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;

@SuppressWarnings("unchecked")
public class BuroCreditoAction extends DetalleSolicitudAction {
	private static final Log log = LogFactory.getLog(BuroCreditoAction.class);
	
	private BuroCreditoService buroCreditoManejador;
	private DomiciliosService domicilioManejador;
	private ObservacionesService observacionesManejador;

	

	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		loadDetalle(autorizacionBaseForm, session, request, response);
		BuroDeCreditoForm buroDeCreditoForm = (BuroDeCreditoForm) autorizacionBaseForm;
		autorizacionBaseForm.setAction("buroDeCredito");
		autorizacionBaseForm.setForward("EXITO");
		buroDeCreditoForm.setSelectedAutenticado(true);
		
		CatParametros catParametrosBuro = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_BURO_FORMALIZADOR);
		buroDeCreditoForm.setBuroFormalizador(catParametrosBuro.getValor());
		
		//consulta a los solicitantes incluyendo avales inactivos 
		SolicitantesSqlFilter  solicitantesSqlFilter = new SolicitantesSqlFilter(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(),true);
		List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(solicitantesSqlFilter);

		switch (AutorizacionOperaciones.getIdByDescription(buroDeCreditoForm.getOp())) {

		case AUTENTICAR_ORIGINAL://en teoria consulta buros anteriores por persona/cliente y buros de los solicitantes, habilita el boton consultar
			log.debug(autorizacionBaseForm.getUser().getUsuario() + ": Consulta de historico de Autenticaciones...");
			RegistroTiempos tiempo = new RegistroTiempos("AUTENTICAR_BURO","SOCKET");

			buroDeCreditoForm.setOp("");
			buroDeCreditoForm.setBuroSolicitudesAnteriores(buroCreditoManejador.getBuroSolicitudesAnteriores(buroDeCreditoForm.getSolicitante().getIdPersona(),null));
			buroDeCreditoForm.setSolicitantesBuroCredito(this.getSolicitanteAutenticacion(solicitantesList, buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper()));
			buroDeCreditoForm.setSelectedAutenticado(false);//se setea a falso para permitir que vuelva a ejecutar la consulta a BURO
			tiempo.imprimir();
			break;

		case CONSULTAR_BURO:
			try {
				log.debug(autorizacionBaseForm.getUser().getUsuario() + ": Consultando en Buro de Credito...");
				buroDeCreditoForm.setOp("");
				consultarBuro(buroDeCreditoForm, solicitantesList);
				CatParametros catParametros2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_HIT_BURO_CREDITO);
				if("ACTIVO".equals(catParametros2.getValor())){
					List<VwConsultaAvales> vwAvalesProspecto = (List<VwConsultaAvales>) 
					siafaManejador.findByProperties(VwConsultaAvales.class , "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper());
						consultarHitBuroCreditoTitular(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(),buroDeCreditoForm);
					if(!vwAvalesProspecto.isEmpty()){
						buroDeCreditoForm.setOcultarAval(SiafaConstantes.ACTIVO);
						consultarHitBuroCreditoAval(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(),buroDeCreditoForm);
					}
				}
				
				
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.OBSERVACIONES_APROBADO_SUBPRIME);
				if("ACTIVO".equals(catParametros.getValor())){
								
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper());
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findById(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(), ProspectoOperaciones.class);

					
								VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
									(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper());
								Cotizaciones cotizaciones = 
									(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
								CondicionesTarifa condicionesTarifa = 
									(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
								List<RelTarifaVariante> relTarifaVariante = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class, "id.cveTarifa = ? and id.catVariantes.idVariante = 4 ",condicionesTarifa.getCatTarifas().getCveTarifa());
								if(!relTarifaVariante.isEmpty()){
									ObservacionOperaciones observacionOperaciones = observacion(
											"NECESARIO PRESENTAR VISITA OCULAR E INSTALACION DE LOCALIZADOR", buroDeCreditoForm.getUser().getUsuario(), "", "", "", "", "", "");
									Prospecto prospecto = new Prospecto(prospectoOperaciones, vwClientesProspecto.getIdPersona(), vwClientesProspecto.getTp(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
											SiafaConstantes.ACTIVO);
									observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
								}
				}
				
				
			} catch (FinanMadridException fme) {
				throw fme;
			} finally {
				buroDeCreditoForm.setSolicitantesBuroCredito(this.getSolicitanteAutenticacion(solicitantesList, buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper()));
			}
			break;

		case ASIGNAR_AUTENTICACION:
			log.debug(autorizacionBaseForm.getUser().getUsuario() + ": Asignando autenticacion existente a prospecto...");
			buroDeCreditoForm.setOp("");
			asignarAutenticacion(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(), buroDeCreditoForm.getSolicitante().getIdPersona(), buroDeCreditoForm.getIdAutorizacionSelected(), Rol.valueOf(buroDeCreditoForm.getSolicitante().getId().getTipoSolicitante()).getIdLong(), solicitantesList);
			break;

		case REDIRECCIONAR:
			buroDeCreditoForm.setOp("");
			buroDeCreditoForm.setForward(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
			break;

		default:
			log.debug(autorizacionBaseForm.getUser().getUsuario() + ": Buro de credito ...");
			RegistroTiempos tiemp = new RegistroTiempos("AUTORIZACIONES_BURO","CONSULTAR");

			buroDeCreditoForm.setSolicitantesBuroCredito(this.getSolicitanteAutenticacion(solicitantesList, buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper()));
			CatParametros catParametros2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_HIT_BURO_CREDITO);
			if("ACTIVO".equals(catParametros2.getValor())){
				List<VwConsultaAvales> vwAvalesProspecto = (List<VwConsultaAvales>) 
				siafaManejador.findByProperties(VwConsultaAvales.class , "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper());
					consultarHitBuroCreditoTitular(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(),buroDeCreditoForm);
				if(!vwAvalesProspecto.isEmpty()){
					buroDeCreditoForm.setOcultarAval(SiafaConstantes.ACTIVO);
					consultarHitBuroCreditoAval(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(),buroDeCreditoForm);
				}
			}

			tiemp.imprimir();
			break;
		}
		buroDeCreditoForm.setTieneAvalesMorales(validaAvalMoral(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper()));
	}


	/**
	 * consulta de hit para titulares
	 * @param idProsOper
	 * @param form
	 */
	private void consultarHitBuroCreditoTitular(Long idProsOper, BuroDeCreditoForm form){
		List<Prospecto> prospectolist = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (11) and statusActivo = 'S' ",idProsOper);
		if(!prospectolist.isEmpty()){
			for (Prospecto element : prospectolist) {
				try {
					BurosAutenticados burosAutenticados = (BurosAutenticados) siafaManejador.findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", element.getId().getIdAccesorio());
					if(burosAutenticados != null){
						if(burosAutenticados.getNumControlBc() != null){
							if(burosAutenticados.getCadRecibida() != null){
								if(burosAutenticados.getCadRecibida().length() >= 40){
									String INTL11 = "";
									String mx = "";
									INTL11 = burosAutenticados.getCadRecibida().substring(0, 6);
									mx = burosAutenticados.getCadRecibida().substring(31, 33);
									if("INTL11".equals(INTL11)){
										if("MX".equals(mx)){
											String cadena = burosAutenticados.getCadRecibida();
											String tum = "";
											String dun = "";
											String cc = "";
											//String usoFuturo = "";
											
											tum = cadena.substring(33, 34);
											dun = cadena.substring(34, 35);
											cc = cadena.substring(35, 36);
											//usoFuturo = cadena.substring(36, 37);	
											
											String resultadoTum ="";
											String resultadoDun ="";
											String resultadoCc ="";
											//String resultadoUsoFuturo ="";
											
											if("0".equals(tum)){
												resultadoTum = "NO_HIT";
											}else if("1".equals(tum)){
												resultadoTum = "HIT";
											}else if("2".equals(tum)){
												resultadoTum = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
											}else if("3".equals(tum)){
												resultadoTum = "REPORTE_DE_CREDITO_EXTENSO";
											}
											form.setTum(resultadoTum);
											
											if("0".equals(dun)){
												resultadoDun = "NO_HIT";
											}else if("1".equals(dun)){
												resultadoDun = "HIT";
											}else if("2".equals(dun)){
												resultadoDun = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
											}else if("3".equals(dun)){
												resultadoDun = "REPORTE_DE_CREDITO_EXTENSO";
											}
											form.setDun(resultadoDun);
											
											if("0".equals(cc)){
												resultadoCc = "NO_HIT";
											}else if("1".equals(cc)){
												resultadoCc = "HIT";
											}else if("2".equals(cc)){
												resultadoCc = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
											}else if("3".equals(cc)){
												resultadoCc = "REPORTE_DE_CREDITO_EXTENSO";
											}
											form.setCc(resultadoCc);
											
//											if("0".equals(usoFuturo)){
//												resultadoUsoFuturo = "NO_HIT";
//											}else if("1".equals(usoFuturo)){
//												resultadoUsoFuturo = "HIT";
//											}else if("2".equals(usoFuturo)){
//												resultadoUsoFuturo = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
//											}else if("3".equals(usoFuturo)){
//												resultadoUsoFuturo = "REPORTE_DE_CREDITO_EXTENSO";
//											}
											
										}
									}
								}
							}	
						}
						
					}
				} catch (FinanMadridException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	/**
	 * consulta de hit para avales
	 * @param idProsOper
	 * @param form
	 */
	private void consultarHitBuroCreditoAval(Long idProsOper, BuroDeCreditoForm form){
		List<Prospecto> prospectolist = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (11) and statusActivo = 'S' ",idProsOper);
		if(!prospectolist.isEmpty()){
			for (Prospecto element : prospectolist) {
				try {
					BurosAutenticados burosAutenticados = (BurosAutenticados) siafaManejador.findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", element.getId().getIdAccesorio());
					if(burosAutenticados != null){
						if(burosAutenticados.getNumControlBc() != null){
							if(burosAutenticados.getCadRecibida() != null){
								if(burosAutenticados.getCadRecibida().length() >= 40){
									String INTL11 = "";
									String mx = "";
									INTL11 = burosAutenticados.getCadRecibida().substring(0, 6);
									mx = burosAutenticados.getCadRecibida().substring(31, 33);
									if("INTL11".equals(INTL11)){
										if("MX".equals(mx)){
											String cadena = burosAutenticados.getCadRecibida();
											String tum = "";
											String dun = "";
											String cc = "";
											//String usoFuturo = "";
											
											tum = cadena.substring(33, 34);
											dun = cadena.substring(34, 35);
											cc = cadena.substring(35, 36);
											//usoFuturo = cadena.substring(36, 37);	
											
											String resultadoTum ="";
											String resultadoDun ="";
											String resultadoCc ="";
											//String resultadoUsoFuturo ="";
											
											if("0".equals(tum)){
												resultadoTum = "NO_HIT";
											}else if("1".equals(tum)){
												resultadoTum = "HIT";
											}else if("2".equals(tum)){
												resultadoTum = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
											}else if("3".equals(tum)){
												resultadoTum = "REPORTE_DE_CREDITO_EXTENSO";
											}
											form.setTumAval(resultadoTum);
											
											if("0".equals(dun)){
												resultadoDun = "NO_HIT";
											}else if("1".equals(dun)){
												resultadoDun = "HIT";
											}else if("2".equals(dun)){
												resultadoDun = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
											}else if("3".equals(dun)){
												resultadoDun = "REPORTE_DE_CREDITO_EXTENSO";
											}
											form.setDunAval(resultadoDun);
											
											if("0".equals(cc)){
												resultadoCc = "NO_HIT";
											}else if("1".equals(cc)){
												resultadoCc = "HIT";
											}else if("2".equals(cc)){
												resultadoCc = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
											}else if("3".equals(cc)){
												resultadoCc = "REPORTE_DE_CREDITO_EXTENSO";
											}
											form.setCcAval(resultadoCc);
											
//											if("0".equals(usoFuturo)){
//												resultadoUsoFuturo = "NO_HIT";
//											}else if("1".equals(usoFuturo)){
//												resultadoUsoFuturo = "HIT";
//											}else if("2".equals(usoFuturo)){
//												resultadoUsoFuturo = "SISTEMA_NO_DISPONIBLE_EN_LA_SIC";
//											}else if("3".equals(usoFuturo)){
//												resultadoUsoFuturo = "REPORTE_DE_CREDITO_EXTENSO";
//											}
											
										}
									}
								}
							}	
						}
						
					}
				} catch (FinanMadridException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	
	
	
	
	
	
	private  boolean validaAvalMoral(Long idProsOper) {
		
		List<Prospecto> prospectolist = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (9) and statusActivo = 'S' ",idProsOper);
		if(!prospectolist.isEmpty()){
			return true;
		}else{
			return false;
		}
	}
	
	
	
	private static boolean isAutenticado(List<BuroCreditoSolicitante> solicitantesBuroCredito, Long idPersona) {
		for (BuroCreditoSolicitante autenticacion : solicitantesBuroCredito) {
			if (autenticacion.getSolicitante().getIdPersona().equals(idPersona) && autenticacion.getAutenticacion().getCatEstatusAutenticacion().getIdEstatusAutenticacion().longValue() == 1L) {
				return true;
			}
		}
		return false;
	}

	private void consultarBuro(BuroDeCreditoForm buroDeCreditoForm, List<SqlSolicitantes> solicitantesList) throws FinanMadridException {
		try {

			AutenticacionBean autenticacionBean = new AutenticacionBean();

			CatParametros usuario = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_USUARIO.getId(), CatParametros.class);
			CatParametros password = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_PASSWORD.getId(), CatParametros.class);
			CatParametros host = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_HOST.getId(), CatParametros.class);
			CatParametros puerto = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_PUERTO.getId(), CatParametros.class);
			
			autenticacionBean.setUsuarioServicioBuro(usuario.getValor());
			autenticacionBean.setPasswordServicioBuro(password.getValor());
			autenticacionBean.setHostServicioBuro(host.getValor());
			autenticacionBean.setPuertoServicioBuro(Integer.parseInt(puerto.getValor()));

			Fisicas personaFisica = (Fisicas) siafaManejador.findById(buroDeCreditoForm.getSolicitante().getIdPersona(), Fisicas.class);
			autenticacionBean.setPrimerNombre(personaFisica.getNombre());
			autenticacionBean.setApellidoPaterno(personaFisica.getPaterno());
			autenticacionBean.setApellidoMaterno(personaFisica.getMaterno());
			autenticacionBean.setRfc(personaFisica.getRfc());

			SqlConsultaDomicilios domicilio = domicilioManejador.consultarDomiciliosColonia(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(), Rol.valueOf(buroDeCreditoForm.getSolicitante().getId().getTipoSolicitante()).getIdLong(), "S", buroDeCreditoForm.getSolicitante()
					.getIdPersona(), TipoPersona.getTipoPersonaById(buroDeCreditoForm.getSolicitante().getTipoPersona()));

			autenticacionBean.setCodigoPostal(domicilio.getCp().getCp());
			autenticacionBean.setDireccion(Parser.strQuitaAcentos(domicilio.getDomicilio().getCalle()) + " " + domicilio.getDomicilio().getNumeroExt());
			autenticacionBean.setMunicipio(Parser.strQuitaAcentos(domicilio.getCp().getMunicipio()));
			autenticacionBean.setEstado(domicilio.getCp().getCatEstados().getAbreviatura());

			/** ***************************************** */
			// ENVIAR Y GUARDAR CONSULTA A BURO			

//			if (!isAutenticado(getSolicitanteAutenticacion(solicitantesList, buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper()), buroDeCreditoForm.getSolicitante().getIdPersona())) {

				// Consulta por autenticacion				
				CatParametros condicionalTimeOut = (CatParametros) siafaManejador.findById(ParametrosBD.CONDICIONAL_TIME_OUT_BURO_CREDITO.getId(), CatParametros.class);
				String condicionalTime_out = condicionalTimeOut.getValor();
				
				CatParametros timeOut = (CatParametros) siafaManejador.findById(ParametrosBD.TIME_OUT_BURO_CREDITO.getId(), CatParametros.class);
				String time_out = timeOut.getValor();
				
				ConsultaBuro consultaBuro = new ConsultaBuro();
				consultaBuro.enviarConsultaOriginal(autenticacionBean, condicionalTime_out, time_out);

				Prospecto prospecto = new Prospecto(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper(), buroDeCreditoForm.getSolicitante().getIdPersona(), buroDeCreditoForm.getSolicitante().getTipoPersona(), null, TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), Rol.valueOf(
						buroDeCreditoForm.getSolicitante().getId().getTipoSolicitante()).getIdLong(), null);

				BurosAutenticados burosAutenticados = buroCreditoManejador.guardarConsultaBuro(buroDeCreditoForm.getUser().getUsuario(), prospecto, consultaBuro);
				
				Prospecto prospectoAnt = new Prospecto();
				prospectoAnt.setId(new ProspectoId());
				prospectoAnt.getId().setCatAccesorios(new CatAccesorios());
				prospectoAnt.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.BUROS_AUTENTICADOS.getIdLong());
				prospectoAnt.getId().setCatPersonas(new CatPersonas());
				prospectoAnt.getId().getCatPersonas().setTipoPersona(buroDeCreditoForm.getSolicitante().getTipoPersona());
				prospectoAnt.getId().setCatRoles(new CatRoles());
				prospectoAnt.getId().getCatRoles().setIdRol(Rol.valueOf(buroDeCreditoForm.getSolicitante().getId().getTipoSolicitante()).getIdLong());
				prospectoAnt.getId().setProspectoOperaciones(new ProspectoOperaciones());
				prospectoAnt.getId().getProspectoOperaciones().setIdProsOper(buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper());
				prospectoAnt.getId().setIdPersona(buroDeCreditoForm.getSolicitante().getIdPersona());
				prospectoAnt.getId().setIdAccesorio(buroDeCreditoForm.getIdAutorizacionSelected());
				
				if(burosAutenticados.getIdAutenticacion()!=null)
					buroCreditoManejador.deshabilitaBuroActual(prospectoAnt, burosAutenticados.getIdAutenticacion());
				
				if (burosAutenticados != null && burosAutenticados.getCatEstatusAutenticacion() != null && !EstatusAutenticacion.AUTENTICADO.getId().equals(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion())) {
					buroDeCreditoForm.setBurosAutenticados(burosAutenticados);
					if(buroDeCreditoForm.getBurosAutenticados() !=null)
						if(buroDeCreditoForm.getBurosAutenticados().getCadEnviada() !=null)
							if(buroDeCreditoForm.getBurosAutenticados().getCadEnviada().length()> 58)
								buroDeCreditoForm.getBurosAutenticados().setCadEnviada(buroDeCreditoForm.getBurosAutenticados().getCadEnviada().substring(58));
					
					throw new FinanMadridException("error.validacion","No se logró la autenticación, Buro de Crédito regresa la cadena: "+burosAutenticados.getCadRecibida());
				}
				
//			}
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Enviando consulta (por Original) a socket de BC, " + e.getLocalizedMessage());
			throw new FinanMadridException(e, "error.general", "Consultando BC, " + e.getLocalizedMessage());
		}

	}

	private List<BuroCreditoSolicitante> getSolicitanteAutenticacion(List<SqlSolicitantes> solicitantesList, Long idProsOper) throws FinanMadridException, ValidationException {
		List<BuroCreditoSolicitante> solicitantesAutenticaciones = new ArrayList<BuroCreditoSolicitante>();

		BuroCreditoSolicitante buroCreditoSolicitante;

		for (SqlSolicitantes solicitante : solicitantesList) {

			buroCreditoSolicitante = new BuroCreditoSolicitante();
			buroCreditoSolicitante.setSolicitante(solicitante);

			// La autenticación solo aplica para personas fisicas
			if (TipoPersona.FISICA.getId().equals(solicitante.getTipoPersona())) {
				try {
					buroCreditoSolicitante.setAutenticacion(buroCreditoManejador.buscarAutenticacion(idProsOper, solicitante));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			solicitantesAutenticaciones.add(buroCreditoSolicitante);
		}
		return solicitantesAutenticaciones;
	}

	private void asignarAutenticacion(Long idProsOper, Long idPersona, Long idAutenticacion, Long rol, List<SqlSolicitantes> solicitantesList) throws FinanMadridException {
		BurosAutenticados burosAutenticados = buroCreditoManejador.getAutenticacion(idAutenticacion);
		burosAutenticados.setIdAutenticacion(null);

		// Auntenticado por ANTERIOR
		CatFormaAutenticacion catFormaAutenticacion = new CatFormaAutenticacion();
		catFormaAutenticacion.setIdFormaAutenticacion(5L);
		burosAutenticados.setCatFormaAutenticacion(catFormaAutenticacion);

		try {
			if (!isAutenticado(getSolicitanteAutenticacion(solicitantesList, idProsOper), idPersona)) {
				siafaManejador.guardar(burosAutenticados);
				Prospecto prospecto = new Prospecto(idProsOper, idPersona, TipoPersona.FISICA.getId(), burosAutenticados.getIdAutenticacion(), TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), rol, "S");
				siafaManejador.guardar(prospecto);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}	


	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}

	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}

}
