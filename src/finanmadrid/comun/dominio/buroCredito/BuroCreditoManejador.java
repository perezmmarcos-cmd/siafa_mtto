package finanmadrid.comun.dominio.buroCredito;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.autorizaciones.temp.BuroSolicitudesAnteriores;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.buroCredito.autenticacion.util.AutenticaBuroUtil;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.BuroConstantes;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.autorizaciones.scoring.CompromisosBuroSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.scoring.MontoAPagarRealSqlFilter;
import finanmadrid.persistencia.filters.solicitud.buroDeCredito.ConsultaReporteBuroSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesBuroHistSqlFilter;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatEstatusAutenticacion;
import finanmadrid.persistencia.pojo.CatFormaAutenticacion;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtBurosAutentFormaliza;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RefBuro;
import finanmadrid.persistencia.pojo.SQLSolicitanteFisicoBuro;
import finanmadrid.persistencia.pojo.SqlReporteBuroAutorizaciones;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;

/**
 * @author flagunas
 * 
 * @author AMARROQUIN
 * @version 20140115 Mantenimiento estandarizacion
 *
 */
@SuppressWarnings("unchecked")
public class BuroCreditoManejador extends SiafaManejador implements BuroCreditoService {
	private static final Log log = LogFactory.getLog(BuroCreditoManejador.class);
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.buroCredito.BuroCreditoService#buscarAutenticacion(java.lang.Long, finanmadrid.persistencia.pojo.SqlSolicitantes)
	 */
	@Override
	public BurosAutenticados buscarAutenticacion(Long idProsOper, SqlSolicitantes solicitante) throws FinanMadridException {
		try {
			Rol rol = Rol.getRolByName(solicitante.getId().getTipoSolicitante());
			
			List<Prospecto> prospectoList = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.idPersona = ?"
					+ " and id.catAccesorios.tipoAccesorio = 11 and statusActivo = 'S'  order by id.idAccesorio ", idProsOper, rol.getIdLong(), solicitante.getIdPersona());
	
			for (Prospecto autenticacion : prospectoList) {
				BurosAutenticados burosAutenticados = (BurosAutenticados) findById(autenticacion.getId().getIdAccesorio(), BurosAutenticados.class);
				// Valida estatus de autenticacion (1 autenticado)
				if (Long.valueOf(1l).equals(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion())) {
					return burosAutenticados;
				}
			}
			return personaNoAutenticada();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al buscar autenticacion a buro");
		}
	}
	
	public BurosAutenticados buscarAutenticacion(Long idProsOper,Long idRol,Long idPersona) throws FinanMadridException {
		
		List<Prospecto> prospectoList = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.idPersona = ?"
				+ " and id.catAccesorios.tipoAccesorio = 11 and statusActivo = 'S'  order by id.idAccesorio ", idProsOper,idRol, idPersona);
		
		for (Prospecto autenticacion : prospectoList) {
			BurosAutenticados burosAutenticados = (BurosAutenticados) findById(autenticacion.getId().getIdAccesorio(), BurosAutenticados.class);
			// Valida estatus de autenticacion (1 autenticado)
			if (Long.valueOf(1l).equals(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion())) {
				return burosAutenticados;
			}
		}
		
		return null;
	}

	private BurosAutenticados personaNoAutenticada() {
		CatEstatusAutenticacion catEstatusAutenticacion = new CatEstatusAutenticacion();
		catEstatusAutenticacion.setIdEstatusAutenticacion(2l);
		catEstatusAutenticacion.setDescripcion("NO AUTENTICADA");

		CatFormaAutenticacion catFormaAutenticacion = new CatFormaAutenticacion();
		catFormaAutenticacion.setDescripcion("--");

		BurosAutenticados burosAutenticados = new BurosAutenticados();
		burosAutenticados.setCatEstatusAutenticacion(catEstatusAutenticacion);
		burosAutenticados.setCatFormaAutenticacion(catFormaAutenticacion);

		return burosAutenticados;

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.buroCredito.BuroCreditoService#getAutenticacion(java.lang.Long)
	 */
	@Override
	public BurosAutenticados getAutenticacion(Long idAutorizacionSelected) throws FinanMadridException {
		log.debug("Obteninendo autenticacion de buro");
		try {
			BurosAutenticados burosAutenticados = (BurosAutenticados) findById(idAutorizacionSelected, BurosAutenticados.class);
			return burosAutenticados;		
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al obtener autenticacion");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.buroCredito.BuroCreditoService#getBuroSolicitudesAnteriores(java.lang.Long)
	 */
	@Override
	public List<BuroSolicitudesAnteriores> getBuroSolicitudesAnteriores(Long idPersona, Long idProsOper) throws FinanMadridException {
		log.debug("Consultando lista de solicitudes anteriores auteticadas");
		try {
			
			List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores = new ArrayList<BuroSolicitudesAnteriores>();
			SolicitantesBuroHistSqlFilter solicitantesBuroSqlFilter = null;
			
			if(idProsOper!=null)
				solicitantesBuroSqlFilter = new SolicitantesBuroHistSqlFilter(idProsOper,idPersona);
			else
				solicitantesBuroSqlFilter = new SolicitantesBuroHistSqlFilter(idPersona);
			
			List<SQLSolicitanteFisicoBuro> buros = (List<SQLSolicitanteFisicoBuro>) filterService.findBySqlFilter(solicitantesBuroSqlFilter);
	
			for (SQLSolicitanteFisicoBuro prospectoAutenticacion : buros) {
				BuroSolicitudesAnteriores solicitud = new BuroSolicitudesAnteriores();
				solicitud.setIdConsulta(Long.toString(prospectoAutenticacion.getId().getBurosAutenticados().getIdAutenticacion()));
				solicitud.setSolicitud(prospectoAutenticacion.getProspectoOperacion().getIdProsOper());
				solicitud.setTipo(prospectoAutenticacion.getId().getRol().getDescripcion());
				solicitud.setRfc(prospectoAutenticacion.getId().getFisica().getRfc());
				if(prospectoAutenticacion.getId().getBurosAutenticados()!= null){
					solicitud.setFechaConsulta(prospectoAutenticacion.getId().getBurosAutenticados().getFechaAutenticacion().toString());
					solicitud.setUsuario(prospectoAutenticacion.getId().getBurosAutenticados().getUsuario());
					solicitud.setEstatusAutenticacion(prospectoAutenticacion.getId().getBurosAutenticados().getCatEstatusAutenticacion().getDescripcion());
					solicitud.setFormaAutenticacion(prospectoAutenticacion.getId().getBurosAutenticados().getCatFormaAutenticacion().getDescripcion());
				}
				solicitud.setActivo("S".equals(prospectoAutenticacion.getStatusActivo())?"SI":"");
				solicitud.setRol(prospectoAutenticacion.getId().getRol().getIdRol().toString());
				solicitud.setIdPersona(prospectoAutenticacion.getId().getFisica().getIdPersona().toString());
				
				if(prospectoAutenticacion.getId().getBurosAutenticados().getCatEstatusAutenticacion().getIdEstatusAutenticacion().longValue() !=2){
					solicitud.setNumControlBuro(prospectoAutenticacion.getId().getBurosAutenticados().getNumControlBc().toString());
					buroSolicitudesAnteriores.add(solicitud);
				}
				//SI NO SE PUDO CONSULTAR ESTATUS AUTENTICACION = 2 NO SE MUESTRAN EN EL LISTADO DE HISTORICOS
			}
			
			return buroSolicitudesAnteriores;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar historial en solicitudes anteriores");
		}
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.buroCredito.BuroCreditoService#guardarConsultaBuro(java.lang.String, finanmadrid.persistencia.pojo.Prospecto, finanmadrid.comun.dominio.buroCredito.ConsultaBuro)
	 */
	@Override
	public BurosAutenticados guardarConsultaBuro(final String idUsuario, final Prospecto prospecto, final ConsultaBuro consultaBuro) throws FinanMadridException {
		log.debug("Guardando el historial consultado en buro de credito...");
		try {
			BurosAutenticados burosAutenticados = new BurosAutenticados();

			CatFormaAutenticacion catFormaAutenticacion = new CatFormaAutenticacion();
			catFormaAutenticacion.setIdFormaAutenticacion(4L);
			burosAutenticados.setCatFormaAutenticacion(catFormaAutenticacion);

			long respuesta = 2L;
			if (consultaBuro.getConsultaLinea().getRespuesta().startsWith("INTL")) {
				respuesta = 1l;
			} else if (consultaBuro.getConsultaLinea().getRespuesta().equals("4")) {
				respuesta = 4l;
			}

			CatEstatusAutenticacion catEstatusAutenticacion = new CatEstatusAutenticacion();
			catEstatusAutenticacion.setIdEstatusAutenticacion(respuesta);
			burosAutenticados.setCatEstatusAutenticacion(catEstatusAutenticacion);

			burosAutenticados.setFechaAutenticacion(new Date());
			burosAutenticados.setCadEnviada(consultaBuro.getConsultaLinea().getCadenaConsulta());
			burosAutenticados.setCadRecibida(consultaBuro.getConsultaLinea().getRespuesta());
			burosAutenticados.setUsuario(idUsuario);
			burosAutenticados.setNumControlBc(AutenticaBuroUtil.numeroControl(consultaBuro.getConsultaLinea().getRespuesta()));

			String statusActivo = (catEstatusAutenticacion.getIdEstatusAutenticacion() == 1) ? "S" : "N";
			prospecto.setStatusActivo(statusActivo);
			
			burosAutenticados.setCatEstatusAutenticacion((CatEstatusAutenticacion) findById(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion(), CatEstatusAutenticacion.class));
			burosAutenticados.setCatFormaAutenticacion((CatFormaAutenticacion) findById(burosAutenticados.getCatFormaAutenticacion().getIdFormaAutenticacion(), CatFormaAutenticacion.class));
			guardar(burosAutenticados);
			
			prospecto.getId().setIdAccesorio(burosAutenticados.getIdAutenticacion());
			guardar(prospecto);
			
			return burosAutenticados;
		
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guardar el historial consultado en buro de credito.");
		}
	}

	public FmatFtBurosAutentFormaliza guardarConsultaBuroFormalizador(final String idUsuario, final Prospecto prospecto, final ConsultaBuro consultaBuro) throws FinanMadridException {
		log.debug("Guardando el historial consultado en buro de credito...");
		try {
			FmatFtBurosAutentFormaliza burosAutenticadosFormaliza = new FmatFtBurosAutentFormaliza();

			CatFormaAutenticacion catFormaAutenticacion = new CatFormaAutenticacion();
			catFormaAutenticacion.setIdFormaAutenticacion(4L);
			burosAutenticadosFormaliza.setCatFormaAutenticacion(catFormaAutenticacion);

			long respuesta = 2L;
			if (consultaBuro.getConsultaLinea().getRespuesta().startsWith("INTL")) {
				respuesta = 1l;
			} else if (consultaBuro.getConsultaLinea().getRespuesta().equals("4")) {
				respuesta = 4l;
			}

			CatEstatusAutenticacion catEstatusAutenticacion = new CatEstatusAutenticacion();
			catEstatusAutenticacion.setIdEstatusAutenticacion(respuesta);
			burosAutenticadosFormaliza.setCatEstatusAutenticacion(catEstatusAutenticacion);

			burosAutenticadosFormaliza.setFechaAutenticacion(new Date());
			burosAutenticadosFormaliza.setCadEnviada(consultaBuro.getConsultaLinea().getCadenaConsulta());
			burosAutenticadosFormaliza.setCadRecibida(consultaBuro.getConsultaLinea().getRespuesta());
			burosAutenticadosFormaliza.setUsuario(idUsuario);
			burosAutenticadosFormaliza.setNumControlBc(AutenticaBuroUtil.numeroControl(consultaBuro.getConsultaLinea().getRespuesta()));

			String statusActivo = (catEstatusAutenticacion.getIdEstatusAutenticacion() == 1) ? "S" : "N";
			prospecto.setStatusActivo(statusActivo);
			
			burosAutenticadosFormaliza.setCatEstatusAutenticacion((CatEstatusAutenticacion) findById(burosAutenticadosFormaliza.getCatEstatusAutenticacion().getIdEstatusAutenticacion(), CatEstatusAutenticacion.class));
			burosAutenticadosFormaliza.setCatFormaAutenticacion((CatFormaAutenticacion) findById(burosAutenticadosFormaliza.getCatFormaAutenticacion().getIdFormaAutenticacion(), CatFormaAutenticacion.class));
			guardar(burosAutenticadosFormaliza);
			
			prospecto.getId().setIdAccesorio(burosAutenticadosFormaliza.getIdAutentFormaliza());
			guardar(prospecto);
			
			return burosAutenticadosFormaliza;
		
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guardar el historial consultado en buro de credito.");
		}
	}
	
	public BurosAutenticados guardarConsultaBuro(final String usuario, final Prospecto prospecto, final ConsultaBuro consultaBuro,long formaAutenticacion) throws FinanMadridException {
		log.debug("Guardando el historial consultado en buro de credito...");
		try {
			BurosAutenticados burosAutenticados = new BurosAutenticados();

			CatFormaAutenticacion catFormaAutenticacion = new CatFormaAutenticacion();
			catFormaAutenticacion.setIdFormaAutenticacion(formaAutenticacion);
			burosAutenticados.setCatFormaAutenticacion(catFormaAutenticacion);

			long respuesta = 2L;
			if (consultaBuro.getConsultaLinea().getRespuesta().startsWith("INTL")) {
				respuesta = 1l;
			} else if (consultaBuro.getConsultaLinea().getRespuesta().equals("4")) {
				respuesta = 4l;
			}

			CatEstatusAutenticacion catEstatusAutenticacion = new CatEstatusAutenticacion();
			catEstatusAutenticacion.setIdEstatusAutenticacion(respuesta);
			burosAutenticados.setCatEstatusAutenticacion(catEstatusAutenticacion);

			burosAutenticados.setFechaAutenticacion(new Date());
			burosAutenticados.setCadEnviada(consultaBuro.getConsultaLinea().getCadenaConsulta());
			burosAutenticados.setCadRecibida(consultaBuro.getConsultaLinea().getRespuesta());
			burosAutenticados.setUsuario(usuario);
			burosAutenticados.setNumControlBc(AutenticaBuroUtil.numeroControl(consultaBuro.getConsultaLinea().getRespuesta()));

			String statusActivo = (catEstatusAutenticacion.getIdEstatusAutenticacion() == 1) ? "S" : "N";
			prospecto.setStatusActivo(statusActivo);
			
			burosAutenticados.setCatEstatusAutenticacion((CatEstatusAutenticacion) findById(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion(), CatEstatusAutenticacion.class));
			burosAutenticados.setCatFormaAutenticacion((CatFormaAutenticacion) findById(burosAutenticados.getCatFormaAutenticacion().getIdFormaAutenticacion(), CatFormaAutenticacion.class));
			guardar(burosAutenticados);
			
			prospecto.getId().setIdAccesorio(burosAutenticados.getIdAutenticacion());
			guardar(prospecto);
			
			return burosAutenticados;
		
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guardar el historial consultado en buro de credito.");
		}

	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.passwordBuro.PasswordBuroService#guardarPasswordBuro(finanmadrid.persistencia.pojo.CatParametros, java.lang.String)
	 */
	@Override
	public void guardarPasswordBuro(final CatParametros passwordParam, final String nuevaContrasenia) throws FinanMadridException {
		log.debug("Guardando Password de buro de credito");
		try {
			passwordParam.setValor(nuevaContrasenia);
			guardar(passwordParam);
			CatParametros passwordFechaParam = (CatParametros) findById(ParametrosBD.BURO_PASSWORD_FECHA.getId(), CatParametros.class);
			passwordFechaParam.setValor(Parser.mkSFDate(new Date(), "yyyy-MM-dd"));
			guardar(passwordFechaParam);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al guardar password de buro de credito");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.buroCredito.BuroCreditoService#consultaHistorico(java.util.Date, java.util.Date)
	 */
	@Override
	public List<SqlReporteBuroAutorizaciones> consultaHistorico(Date fechaInicial, Date fechaFinal) throws FinanMadridException {
		log.debug("Consultando historiales de buro de credito");
		try {
			List<SqlReporteBuroAutorizaciones> resultados = new ArrayList<SqlReporteBuroAutorizaciones>();
			ConsultaReporteBuroSqlFilter filter = new ConsultaReporteBuroSqlFilter(fechaInicial, fechaFinal);
			filter.setSort("fecha_autenticacion", SortDirection.ASCENDENTE);
			resultados = (List<SqlReporteBuroAutorizaciones>) filterService.findBySqlFilter(filter);
			return resultados;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar historiales de BC");
		}		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.buroCredito.BuroCreditoService#consultaTotal(java.util.Date, java.util.Date)
	 */
	@Override
	public int consultaTotal(Date fechaInicial, Date fechaFinal) throws FinanMadridException {
		log.debug("Consultando el total de historiales de Buro de Credito");
		try {
			BigDecimal total = new BigDecimal(0);
			ConsultaReporteBuroSqlFilter hqlFilter = new ConsultaReporteBuroSqlFilter(fechaInicial, fechaFinal);
			hqlFilter.setUniqueOperation(UniqueOperation.count("bu.id_autenticacion"));
			total = (BigDecimal) filterService.getUniqueResultBySqlFilter(hqlFilter);
			return total.intValue();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar el total de historiales BC");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.buroCredito.BuroCreditoService#obtenerMontoCompromisosBuro(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public Double consultarMontoCompromisosBuro(final Long idProsOper, final Long idRol, final Long idPersona) throws FinanMadridException {
		try {
			SqlFilter sqlfilter = new CompromisosBuroSqlFilter(idProsOper, idPersona, idRol);
			sqlfilter.setUniqueOperation(UniqueOperation.sum("nvl(a.pago,0) * nvl(cif.valor,1) * nvl(cfp.factor,1)"));			
			BigDecimal compromisosBuro = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlfilter);
			if (compromisosBuro != null) {
				return compromisosBuro.doubleValue();	
			} else {
				return 0.0;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtener compromisos buro");
		}
	}
	public Double consultarMontoAPagarReal(final Long idProsOper, final Long idRol, final Long idPersona, final Long idCredito) throws FinanMadridException {
		try {
			SqlFilter sqlfilter = new MontoAPagarRealSqlFilter(idProsOper, idPersona, idRol, idCredito);
			sqlfilter.setUniqueOperation(UniqueOperation.sum("nvl(a.pago,0) * nvl(cif.valor,1) * nvl(cfp.factor,1)"));			
			BigDecimal compromisosBuro = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlfilter);
			if (compromisosBuro != null) {
				return compromisosBuro.doubleValue();	
			} else {
				return 0.0;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtener compromisos buro");
		}
	}
	public void deshabilitaBuroActual(Prospecto prospectoAc, Long idAutenticacion) throws FinanMadridException {
		log.debug("Obteninendo autenticacion de buro");
		try {
			  List <Prospecto>   prospectoList = (List<Prospecto>)findByWhere("id.idPersona=" + prospectoAc.getId().getIdPersona() + " and " +
					  "id.catAccesorios.tipoAccesorio= " + prospectoAc.getId().getCatAccesorios().getTipoAccesorio() + " and " +
					  "id.catRoles.idRol=" + prospectoAc.getId().getCatRoles().getIdRol() + " and " +
					  "id.catPersonas.tipoPersona =" +  prospectoAc.getId().getCatPersonas().getTipoPersona() + " and " +
					  "id.prospectoOperaciones.idProsOper=" + prospectoAc.getId().getProspectoOperaciones().getIdProsOper()
					  , Prospecto.class);
			  for(Prospecto elem :prospectoList){
				  if(elem.getId().getIdAccesorio().longValue() != idAutenticacion.longValue()){
					  elem.setStatusActivo("N");
					  guardar(elem );  
				  }
			  }
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al obtener autenticacion");
		}

	}
	
	public RefBuro buscarReferenciasBuro(Long idProsOper, Long idPersona,Long idRol) throws Exception {

		Prospecto prospecto = new Prospecto(idProsOper,
											idPersona,
											null,
											null,
											new Long(TipoAccesorio.REFERENCIAS_BURO.getId()),
											idRol,
											null);
		RefBuro referenciaBuro =null;
		

		List<Prospecto> prospectosRefBuro = (List<Prospecto>) findByExample(prospecto); 

		// buscar en las referencias de buro
		for (Prospecto prospectoRefBuro : prospectosRefBuro) {

			 referenciaBuro =(RefBuro) findById(prospectoRefBuro.getId().getIdAccesorio(), RefBuro.class);
			 return referenciaBuro;
		}
		return referenciaBuro;
	}

	public String consultaBuroOriginal( Long idProsOper, Long idRol, Long idPersona, CatUsuarios usuario, Long idTipoPersona,
													AutenticacionBean autenticacionBean) throws Exception {
		BurosAutenticados burosAutenticados = null;
//		String usuario = "";
		String respuesta= "";
		try {
			// Consulta por autenticacion
			String condicionalTime_out = ParametrosSistema
					.obtenerValor(IndiceParametros.CONDICIONAL_TIME_OUT_BURO_CREDITO);

			String time_out = ParametrosSistema
					.obtenerValor(IndiceParametros.TIME_OUT_BURO_CREDITO);

			ConsultaBuro consultaBuro = new ConsultaBuro();
			consultaBuro.enviarConsultaOriginal(autenticacionBean, condicionalTime_out, time_out);

			// SE ASUME QUE realizo correctamente la consulta a buro
			Prospecto prospecto = new Prospecto(idProsOper, idPersona,
					new Long(1), null,
					TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), idRol, null);

			burosAutenticados = this.guardarConsultaBuro( usuario.getUsuario(), prospecto, consultaBuro, BuroConstantes.FormaAutenticacion.POR_ORIGINAL.getId());

//			cuestionarioBuroForm.setBuroAutenticado(burosAutenticados);

			// Datos para deshabilitar buro anterior
			Prospecto prospectoAnt = new Prospecto();
			prospectoAnt.setId(new ProspectoId());
			prospectoAnt.getId().setCatAccesorios(new CatAccesorios());
			prospectoAnt.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.BUROS_AUTENTICADOS.getIdLong());
			prospectoAnt.getId().setCatPersonas(new CatPersonas());
			prospectoAnt.getId().getCatPersonas().setTipoPersona(idTipoPersona);
			prospectoAnt.getId().setCatRoles(new CatRoles());
			prospectoAnt.getId().getCatRoles().setIdRol(idRol);
			prospectoAnt.getId().setProspectoOperaciones(new ProspectoOperaciones());
			prospectoAnt.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
			prospectoAnt.getId().setIdPersona(idPersona);

			if (burosAutenticados.getIdAutenticacion() != null)
				this.deshabilitaBuroActual(prospectoAnt,
						burosAutenticados.getIdAutenticacion());

		} catch (FinanMadridException fme) {
			respuesta = fme.getArgs()[0];
			log.error("Enviando consulta (en Línea) a socket de BC, " + fme.getArgs()[0]);
		} catch (Exception e) {
			Logger.log(
					Logger.ERROR,
					"Enviando consulta (en Línea) a socket de BC, "
							+ e.getMessage());
			respuesta = "Consultando BC, " + e.getMessage();
		} 
		return respuesta;
	}
	
	public String consultaBuroPorAutenticacion( Long idProsOper, Long idRol, Long idPersona, CatUsuarios usuario, Long idTipoPersona,
			AutenticacionBean autenticacionBean) throws Exception {
		BurosAutenticados burosAutenticados = null;
		String respuesta = "";
		try {
			
			String condicionalTime_out = ParametrosSistema.obtenerValor(IndiceParametros.CONDICIONAL_TIME_OUT_BURO_CREDITO);
			String time_out = ParametrosSistema.obtenerValor(IndiceParametros.TIME_OUT_BURO_CREDITO);

			ConsultaBuro consultaBuro = new ConsultaBuro();
			
			consultaBuro.enviarConsultaAutenticacion(autenticacionBean,condicionalTime_out,time_out);

			// SE ASUME QUE realizo correctamente la consulta a buro
			Prospecto prospecto = new Prospecto(idProsOper, idPersona,new Long(1), null,TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), idRol, null);

			burosAutenticados = this.guardarConsultaBuro(usuario.getUsuario(),prospecto, consultaBuro,BuroConstantes.FormaAutenticacion.EN_LINEA.getId());

			// cuestionarioBuroForm.setBuroAutenticado(burosAutenticados);

			// Datos para deshabilitar buro anterior
			Prospecto prospectoAnt = new Prospecto();
			prospectoAnt.setId(new ProspectoId());
			prospectoAnt.getId().setCatAccesorios(new CatAccesorios());
			prospectoAnt.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.BUROS_AUTENTICADOS.getIdLong());
			prospectoAnt.getId().setCatPersonas(new CatPersonas());
			prospectoAnt.getId().getCatPersonas().setTipoPersona(idTipoPersona);
			prospectoAnt.getId().setCatRoles(new CatRoles());
			prospectoAnt.getId().getCatRoles().setIdRol(idRol);
			prospectoAnt.getId().setProspectoOperaciones(new ProspectoOperaciones());
			prospectoAnt.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
			prospectoAnt.getId().setIdPersona(idPersona);

			if (burosAutenticados.getIdAutenticacion() != null)
				this.deshabilitaBuroActual(prospectoAnt,burosAutenticados.getIdAutenticacion());

		} catch (FinanMadridException fme) {
			respuesta = fme.getArgs()[0];
			log.error("Enviando consulta (en Línea) a socket de BC, "+ fme.getArgs()[0]);
		} catch (Exception e) {
			Logger.log(
					Logger.ERROR,
					"Enviando consulta (en Línea) a socket de BC, "+ e.getMessage());
			respuesta = "Consultando BC, " + e.getMessage();
		}
		return respuesta;
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	@Override
	public Fisicas getPersonaFisicaById(Long idFisca) {
		return (Fisicas)this.findById(idFisca, Fisicas.class);
	}

}
