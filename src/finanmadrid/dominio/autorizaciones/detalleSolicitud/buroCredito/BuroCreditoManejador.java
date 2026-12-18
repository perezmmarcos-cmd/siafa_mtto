package finanmadrid.dominio.autorizaciones.detalleSolicitud.buroCredito;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.autorizaciones.temp.BuroSolicitudesAnteriores;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.comun.dominio.buroCredito.autenticacion.util.AutenticaBuroUtil;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesBuroSqlFilter;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatEstatusAutenticacion;
import finanmadrid.persistencia.pojo.CatFormaAutenticacion;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;
import finanmadrid.persistencia.servicios.FilterService;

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
	
	private ProspectoService prospectoManejador;
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.buroCredito.BuroCreditoService#buscarAutenticacion(java.lang.Long, finanmadrid.persistencia.pojo.SqlSolicitantes)
	 */
	@Override
	public BurosAutenticados buscarAutenticacion(Long idProsOper, SqlSolicitantes solicitante) throws FinanMadridException {
		try {
			Prospecto prospecto = new Prospecto(idProsOper, Long.valueOf(solicitante.getIdPersona()), solicitante.getTipoPersona(), null, TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), Rol.valueOf(solicitante.getId().getTipoSolicitante()).getIdLong(), SiafaConstantes.ACTIVO);
			List<Prospecto> autenticaciones = (List<Prospecto>) prospectoManejador.findByEntity(prospecto);
	
			for (Prospecto autenticacion : autenticaciones) {
				BurosAutenticados burosAutenticados = (BurosAutenticados) findById(autenticacion.getId().getIdAccesorio(), BurosAutenticados.class);
				// Valida estatus de autenticacion (1 autenticado)
				if (burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion().equals(1L)) {
					return burosAutenticados;
				}
			}
			return personaNoAutenticada();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al buscar autenticacion a buro");
		}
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
	public List<BuroSolicitudesAnteriores> getBuroSolicitudesAnteriores(Long idPersona) throws FinanMadridException {
		log.debug("Consultando lista de solicitudes anteriores auteticadas");
		try {
			
			List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores = new ArrayList<BuroSolicitudesAnteriores>();
	
			SolicitantesBuroSqlFilter solicitantesBuroSqlFilter = new SolicitantesBuroSqlFilter(idPersona);
			List<VwSolicitanteFisico> buros = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesBuroSqlFilter);
	
			for (VwSolicitanteFisico prospectoAutenticacion : buros) {
				BuroSolicitudesAnteriores solicitud = new BuroSolicitudesAnteriores();
				solicitud.setIdConsulta(Long.toString(prospectoAutenticacion.getBurosAutenticados().getIdAutenticacion()));
				solicitud.setSolicitud(prospectoAutenticacion.getProspectoOperacion().getIdProsOper());
				solicitud.setTipo(prospectoAutenticacion.getId().getRol().getDescripcion());
				solicitud.setRfc(prospectoAutenticacion.getId().getFisica().getRfc());
				solicitud.setFechaConsulta(prospectoAutenticacion.getBurosAutenticados().getCatEstatusAutenticacion().getDescripcion());
				solicitud.setUsuario(prospectoAutenticacion.getBurosAutenticados().getUsuario());
				buroSolicitudesAnteriores.add(solicitud);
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
	public void guardarConsultaBuro(final String idUsuario, final Prospecto prospecto, final ConsultaBuro consultaBuro) throws FinanMadridException {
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
	
	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
