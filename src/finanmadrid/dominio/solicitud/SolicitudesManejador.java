/**
 * 
 */
package finanmadrid.dominio.solicitud;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.seguros.ConstantesSeguros.OrigenSeguro;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitante.pf.SolicitanteMismaSolicitudSqlFilter;
import finanmadrid.persistencia.filters.solicitante.pf.SolicitanteOtraSolicitudSqlFilter;
import finanmadrid.persistencia.filters.solicitud.estadisticas.SolicitudConteoAccesoriosSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesAccionistasSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisica;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoral;
import finanmadrid.persistencia.pojo.VwMenuAperFisica;
import finanmadrid.persistencia.pojo.VwMenuAperMoral;
import finanmadrid.persistencia.pojo.VwMenuAperOpera;
import finanmadrid.persistencia.pojo.VwProsDeposDom;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class SolicitudesManejador extends SiafaManejador implements SolicitudesService {
	private static Log log =  LogFactory.getLog(SolicitudesManejador.class);
	
	private FilterService filterService;
	private BitacoraSolicitudesService bitacoraSolicitudesManejador;
	private SolicitantePFService solicitantePFManejador;
	private SolicitudValidacionesService solicitudValidacionesManejador;
	private CotizacionesService cotizacionesManejador;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#consultarPerfilesRestructuranImpresos(java.lang.Long)
	 */
	public boolean consultarPerfilesRestructuranImpresos(final Long idProsOper) throws FinanMadridException {
		boolean impreso = false;
		try {
			log.debug("consultarPerfilesRestructuranImpresos solicitud "+idProsOper+"...");
			ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class , "idProsOper = ? ", idProsOper);
			if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
				return true;
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultarPerfilesRestructuranImpresos");
		}
		return impreso;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.solicitud.SolicitudesService#guardarSolicitud(java.lang.Long, java.lang.Long, finanmadrid.VO.estructuraVentas.PrescriptorVO, finanmadrid.VO.pFisicas.PersonaFisicaVO, finanmadrid.VO.pFisicas.ProspectoFisicoVO, finanmadrid.VO.datosGenerales.DomicilioVO, finanmadrid.VO.datosGenerales.DomicilioVO, finanmadrid.VO.datosGenerales.TelefonoVO, finanmadrid.VO.datosGenerales.TelefonoVO, finanmadrid.VO.datosGenerales.TelefonoVO)
	 */
	@Override
	public Long guardarSolicitud(final Long idProsOper, PersonaVentasBean personaVentasBean, ClienteBean clienteBean, SqlProspectosFisicos prospectoFisicoVO, SqlDomicilios domicilioVO, SqlDomicilios domicilioAntVO, SqlTelefonos telefonoCasaVO, SqlTelefonos telefonoOtroVO, SqlTelefonos telefonoFaxVO
			,Long Anios_residencia,
			Date Fecha_vencimi_forma_mig, 
			Date Fecha_vencimi_pasap,
			Long Id_documento_migratorio, 
			Long Id_tipo_residencia,
			String Numero_docum_migratorio, 
			String Num_ident_fiscal,
			String Num_pasaporte, 
			Long IdProsOper, 
			Long Pais_que_asigna,
			String Residencia_en_pais
			,String EstadoExtranjero
			,Long idUsuario
			,String isActividadEmpresarial
			,Long claveBanxico
	) throws ValidationException, FinanMadridException {
			log.debug("Guardando solicitud "+idProsOper+"...");
		try {
			Boolean validacionCP = solicitudValidacionesManejador.validarCambioDeCodigoEnSolicitudConSeguroDanos(idProsOper, domicilioVO.getCp());
			
			ProspectoOperaciones solicitud = guardarSolicitud(idProsOper, personaVentasBean.getIdPersona(), clienteBean.getRfc(),idUsuario);
			solicitantePFManejador.guardarSolicitantePF(
					Anios_residencia,
					Fecha_vencimi_forma_mig, 
					Fecha_vencimi_pasap,
					Id_documento_migratorio, 
					Id_tipo_residencia,
					Numero_docum_migratorio, 
					Num_ident_fiscal,
					Num_pasaporte, 
					IdProsOper, 
					Pais_que_asigna,
					Residencia_en_pais,
					EstadoExtranjero,
					
					solicitud.getIdProsOper(), Rol.TITULAR, clienteBean, prospectoFisicoVO, domicilioVO, domicilioAntVO, telefonoCasaVO, telefonoOtroVO, telefonoFaxVO, idUsuario,isActividadEmpresarial,claveBanxico );
			
			if (validacionCP) {
				cotizacionesManejador.eliminarSeguroDanosCotizado(idProsOper);
				solicitud.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.PARCIAL.getClave()));
				guardar(solicitud);
			
			}
			
			
			
	
			
			
			
			return solicitud.getIdProsOper();
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al actualizar los datos generales");
		}
	}
	
	
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.solicitud.SolicitudesService#guardarSolicitud(java.lang.Long, finanmadrid.VO.estructuraVentas.PrescriptorVO, java.lang.String)
	 */
	@Override
	public ProspectoOperaciones guardarSolicitud( Long idProsOper, Long idPersonaVentas, String rfcCliente,Long idUsuario) throws FinanMadridException {
		log.debug("Guardando solicitud...");
		try {
			ProspectoOperaciones solicitud = new ProspectoOperaciones();			
			List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = null;
			FmatFtExpedienteCibanco fmatFtExpedienteCibanco = null;
			CatParametros catParametros  = (CatParametros)  findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);

			if (idProsOper != null) {
				solicitud = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
			} else {
				idProsOper = getMaxID(ProspectoOperaciones.class, "idProsOper");
				solicitud.setIdProsOper(idProsOper);
				solicitud.setFechaEntrada(new Date());
				solicitud.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.PARCIAL.getClave()));
				solicitud.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_SA));
				
				if("ACTIVO".equals(catParametros.getValor())){
					fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					if(!fmatFtExpedienteCibancoLista.isEmpty()) {
						for (FmatFtExpedienteCibanco element : fmatFtExpedienteCibancoLista) {
							element.setCatUsuarios(new CatUsuarios(idUsuario));
							element.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
							element.setFecha(new Date());
						}
					}else {
						fmatFtExpedienteCibanco = new FmatFtExpedienteCibanco();
						fmatFtExpedienteCibanco.setCatUsuarios(new CatUsuarios(idUsuario));
						fmatFtExpedienteCibanco.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						fmatFtExpedienteCibanco.setFecha(new Date());
					}
				}
				
				
			}
			
			solicitud.setDatosPerNiveles(new DatosPerNiveles(idPersonaVentas));
			solicitud.setRfc(rfcCliente);

			guardar(solicitud);
			
			if("ACTIVO".equals(catParametros.getValor())){
				if(fmatFtExpedienteCibanco != null) {
					guardar(fmatFtExpedienteCibanco);
				}
			}
			
			
			return solicitud;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al guardar solicitud.");
		}
	}

	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#guardarCambioEstatusIngresada(java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long)
	 */
	@Override
	public void guardarCambioEstatusIngresada(Long idProsOper, final TipoPersona tipoPersona, final Long idUsuario) throws FinanMadridException {
		log.debug("Verificando los accesorios minimos de la solicitud...");
		try {
			ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
			CatStatusOperacion catStatusOperacion = (CatStatusOperacion) findById(prospectoOperacion.getCatStatusOperacion().getCveStatus(), CatStatusOperacion.class);
			String estatusAnterior = catStatusOperacion.getDescripcion();
			VwProsDeposDom vpdd = (VwProsDeposDom) findById(prospectoOperacion.getIdProsOper(),VwProsDeposDom.class);
			if (vpdd != null) {
				boolean completa = false;
				if (TipoPersona.FISICA.equals(tipoPersona)) {
					completa = verificaInfTitularFisica(prospectoOperacion.getIdProsOper()) && verificaDatosOperacion(prospectoOperacion.getIdProsOper());
				} else if (TipoPersona.MORAL.equals(tipoPersona)) {
					completa = verificaInfTitularMoral(prospectoOperacion.getIdProsOper()) && verificaDatosOperacion(prospectoOperacion.getIdProsOper()) && verificaInfAccionistas(prospectoOperacion.getIdProsOper());
				}
				if (completa) {
					Long nextSt = OperaStsParams.RECONSIDERADA;
					if (prospectoOperacion.getCatStatusOperacion().getCveStatus().equals(OperaStsParams.PARCIAL) || prospectoOperacion.getCatStatusOperacion().getCveStatus().equals(OperaStsParams.INGRESADA) || prospectoOperacion.getCatStatusOperacion().getCveStatus().equals(OperaStsParams.ASIGNADA)) {
						nextSt = OperaStsParams.INGRESADA;
					}
					prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(nextSt));
				} else {
					prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(OperaStsParams.PARCIAL));
				}
			}
			guardar(prospectoOperacion);
			CatStatusOperacion catStatusOperacionNuevo = (CatStatusOperacion) findById(prospectoOperacion.getCatStatusOperacion().getCveStatus(), CatStatusOperacion.class);
			String estatusNuevo = catStatusOperacionNuevo.getDescripcion();
			if (!estatusAnterior.equals(estatusNuevo)){
				bitacoraSolicitudesManejador.guardarBitacoraCambioEstatusSolicitud(idUsuario, idProsOper, estatusAnterior, estatusNuevo);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al verificar el estatus de la solicitud.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#verificaInfTitularFisica(java.lang.Long)
	 */
	@Override
	public boolean verificaInfTitularFisica(final Long idProsOper) throws FinanMadridException {
		log.debug("Verificando accesorios minimos del titular fisico...");
		try {
			VwMenuAperFisica accesorio = (VwMenuAperFisica)findUniqueByProperty("id.idProsOper", idProsOper, VwMenuAperFisica.class);
			boolean valido = false;
			if (accesorio != null) {
				valido = (accesorio.getId().getEmp() >= AperturaConstantes.MIN_EMPLEOS && accesorio.getId().getIfeco() >= AperturaConstantes.MIN_INF_ECONOMICA && AperturaConstantes.MAX_REF_PERSONALES.equals(accesorio.getId().getRper()));
			}
			return valido;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al verificar accesorios minimos del titular fisico.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#verificaInfTitularMoral(java.lang.Long)
	 */
	@Override
	public boolean verificaInfTitularMoral(final Long idProsOper) throws FinanMadridException {
		log.debug("Verificando accesorios minimos del titular moral...");
		try {
			VwMenuAperMoral accesorio = (VwMenuAperMoral)findUniqueByProperty("id.idProsOper", idProsOper, VwMenuAperMoral.class);
			
			boolean verificacion = false;
			if (accesorio != null) {
				verificacion = (accesorio.getId().getImeco() >= AperturaConstantes.MIN_INF_ECONOMICA && accesorio.getId().getRcom().equals(AperturaConstantes.MAX_REF_COMERCIALES));
			}
			return verificacion;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al verificar accesorios minimos del titular moral.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#verificaDatosOperacion(java.lang.Long)
	 */
	@Override
	public boolean verificaDatosOperacion(Long idProsOper) throws FinanMadridException{
		log.debug("Verificando accesorios minimos de la solicitud...");
		try {

			SolicitudConteoAccesoriosSqlFilter sqlFilter = new SolicitudConteoAccesoriosSqlFilter(idProsOper);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			VwMenuAperOpera conteoAccesorios = (VwMenuAperOpera) filterService.getUniqueResultBySqlFilter(sqlFilter);
			
			boolean verificacion = false;
			if (conteoAccesorios != null) {
				verificacion = (conteoAccesorios.getId().getVehi() >= AperturaConstantes.MIN_VEHICULOS && conteoAccesorios.getId().getCoti() >= AperturaConstantes.MIN_CONTIZACIONES);
			}
			return verificacion;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al verificar accesorios minimos de la solicitud.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#verificaInfAccionistas(java.lang.Long)
	 */
	@Override
	public boolean verificaInfAccionistas(Long idProsOper) throws FinanMadridException {
		log.debug("Verificando si existen accionistas...");
		try {
			SolicitantesAccionistasSqlFilter sqlFilter = new SolicitantesAccionistasSqlFilter(idProsOper);
			sqlFilter.setUniqueOperation(UniqueOperation.count());
			BigDecimal cantidadAccionistars = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			
			boolean verificacion = false;
			if (cantidadAccionistars != null) {
				verificacion =  cantidadAccionistars.longValue() > 0;
			}
			return verificacion;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al verificar si existen accionistas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#verificaFiadorAvalista(java.lang.Long)
	 */
	@Override
	public boolean verificaFiadorAvalista(final Long idProsOper) throws FinanMadridException {
		log.debug("Verificando si existen avales...");
		try {
			List<VwConsultaAvales> avalesList = (List<VwConsultaAvales>) findByProperty("id.idProsOper", idProsOper, VwConsultaAvales.class);
			
			for (VwConsultaAvales aval : avalesList) {
				if (TipoPersona.FISICA.getId().toString().equals(aval.getId().getTipoPersona())) {
					
					VwMenuAperAvalFisica avalFisica = (VwMenuAperAvalFisica) findUniqueByProperties(VwMenuAperAvalFisica.class, "id.idProsOper = ? and id.idPersona = ? ", idProsOper,aval.getId().getIdPersona());
					if (avalFisica != null) {
						return (avalFisica.getId().getEmp() >= AperturaConstantes.MIN_EMPLEOS && avalFisica.getId().getIfeco() >= AperturaConstantes.MIN_INF_ECONOMICA);
					}
				} else if (TipoPersona.MORAL.getId().toString().equals(aval.getId().getTipoPersona())) {
					
					VwMenuAperAvalMoral avalMoral = (VwMenuAperAvalMoral) findUniqueByProperties(VwMenuAperAvalMoral.class, "id.idProsOper = ? and id.idPersona = ? ", idProsOper,aval.getId().getIdPersona());
					if (avalMoral != null) {
						return (avalMoral.getId().getIfecm() >= AperturaConstantes.MIN_INF_ECONOMICA);
					}
				}
			}
			return false;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al verificar si existen avales");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#existeEnLaMismaOperacion(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@Override
	public  boolean existeEnLaMismaOperacion(Long idProsOper, Long idPersona, Long tipoPersona,String rfc) throws FinanMadridException {
		log.debug("Validando si rfc "+rfc+" ya existe en la misma solicitud");
		try {
			SqlFilter sqlFilter = new SolicitanteMismaSolicitudSqlFilter(idProsOper, idPersona, tipoPersona, rfc);
			List<?> rfcList = (List<?>)filterService.findBySqlFilter(sqlFilter);
			return !rfcList.isEmpty(); 
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al validar si rfc "+rfc+" ya existe en la misma solicitud");			
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#existeEnOtraOperacion(java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@Override
	public  boolean existeEnOtraOperacion(Long idProsOper, Long tipoPersona, String rfc) throws FinanMadridException {
		log.debug("Validando si rfc "+rfc+" ya existe en otra solicitud");
		try {
			SqlFilter sqlFilter = new SolicitanteOtraSolicitudSqlFilter(idProsOper, tipoPersona, rfc);
			List<BigDecimal> rfcList = (List<BigDecimal>)filterService.findBySqlFilter(sqlFilter);
			return !rfcList.isEmpty(); 
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al validar si rfc "+rfc+" ya existe en otra solicitud");			
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#guardarViculoCotizacionSeguroCotizaciones(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarViculoCotizacionSeguroCotizaciones(Long idCotizacionSeguro, Long idProsOper)  {
		log.debug("Guardando vincuo entre cotizacion seguro y accesorios Financiados...");
		try {
			VwProsVehiculoCotizacion prosVehiculoCotizacion = (VwProsVehiculoCotizacion) findById(idProsOper, VwProsVehiculoCotizacion.class);
			FmatfTCotizacionSeguro cotizacionSeguroNuevo = (FmatfTCotizacionSeguro) findById(idCotizacionSeguro, FmatfTCotizacionSeguro.class);
			
			Long idOpcionAccesorio = null;
			if (TipoSeguro.AUTO.getId().equals(cotizacionSeguroNuevo.getFmatfTCatTipoSeguro().getIdTipoSeguro()) && OrigenSeguro.INTERNO.getId().equals(cotizacionSeguroNuevo.getFmatfTCatOrigenSeguro().getIdOrigenSeguro())) {
				idOpcionAccesorio = AccesoriosFinanciados.SEGURO_AUTO.getIdAcc();
			} else if (TipoSeguro.AUTO.getId().equals(cotizacionSeguroNuevo.getFmatfTCatTipoSeguro().getIdTipoSeguro()) && OrigenSeguro.EXTERNO.getId().equals(cotizacionSeguroNuevo.getFmatfTCatOrigenSeguro().getIdOrigenSeguro())) {
				idOpcionAccesorio = AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc();
			} else if (TipoSeguro.VIDA.getId().equals(cotizacionSeguroNuevo.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
				idOpcionAccesorio = AccesoriosFinanciados.SEGURO_VIDA.getIdAcc();
			}
			
//			FmatfTRelAfinanCseguros relAfinanCseguros = new FmatfTRelAfinanCseguros(cotizacionSeguroNuevo.getIdCotizacionSeguro(), prosVehiculoCotizacion.getCotizaciones().getIdCotizacion(), idOpcionAccesorio);
//			guardar(relAfinanCseguros);	
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException("Error al vincular cotizacion seguro con solicitud");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#guardarVinculoCotizacionSeguroSolicitud(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarVinculoCotizacionSeguroSolicitud(final Long idCotizacionSeguro, final Long idProsOper)  {
		log.debug("Vinculando cotizacion seguro con solicitud...");
		try {
			FmatfTCotizacionSeguro cotizacionSeguro = (FmatfTCotizacionSeguro) findById(idCotizacionSeguro, FmatfTCotizacionSeguro.class);
			
			Long tipoSeguro = cotizacionSeguro.getFmatfTCatTipoSeguro().getIdTipoSeguro();
			
			Long tipoAccesorio = TipoAccesorio.COTIZACION_SEGURO_AUTO.getIdLong();			
			if (TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
				tipoAccesorio = TipoAccesorio.COTIZACION_SEGURO_VIDA.getIdLong();
			}
			
			Prospecto prospectoActual = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", idProsOper, tipoAccesorio, SiafaConstantes.ACTIVO);
			if (prospectoActual != null) {
				prospectoActual.setStatusActivo(SiafaConstantes.NO_ACTIVO);
				guardar(prospectoActual);
			}
					
			Prospecto proVehiculo = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", idProsOper, TipoAccesorio.VEHICULO.getIdLong(), SiafaConstantes.ACTIVO);
			
			Prospecto prospecto = new Prospecto(idProsOper, proVehiculo.getId().getIdAccesorio(), proVehiculo.getId().getCatPersonas().getTipoPersona(), idCotizacionSeguro, tipoAccesorio, Rol.VEHICULO.getIdLong(), SiafaConstantes.ACTIVO);
			guardar(prospecto);
			
			
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException("Error al vincular cotizacion seguro con solicitud");
		}
	}
	
	
	
	
	public void setBitacoraSolicitudesManejador(BitacoraSolicitudesService bitacoraSolicitudesManejador) {
		this.bitacoraSolicitudesManejador = bitacoraSolicitudesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setSolicitantePFManejador(SolicitantePFService solicitantePFManejador) {
		this.solicitantePFManejador = solicitantePFManejador;
	}

	public void setSolicitudValidacionesManejador(SolicitudValidacionesService solicitudValidacionesManejador) {
		this.solicitudValidacionesManejador = solicitudValidacionesManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	

}
