package finanmadrid.dominio.autorizaciones.detalleSolicitud.morales;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesAccionistasSqlFilter;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.SqlRefComerciales;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class DatosGeneralesMoralesManejador extends SiafaManejador implements DatosGeneralesMoralesService {
	private static Log log = LogFactory.getLog(DatosGeneralesMoralesManejador.class);
	
	private RefComercialesService refComercialesManejador;
	private FilterService filterService;
	private ProspectoService prospectoManejador;
	private TelefonosService telefonosManejador;
	private DomiciliosService domicilioManejador;	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#getMoralByRfc(java.lang.String)
	 */
	@Override
	public Morales getMoralByRfc(final String rfc) throws FinanMadridException {
		log.debug("Consultando persona moral por su RFC");
		try {
			return (Morales) findUniqueByProperty("rfc", rfc, Morales.class);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar persona moral por su RFC");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#getMoral(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, finanmadrid.constantes.AperturaConstantes.TipoAccesorio, finanmadrid.constantes.AperturaConstantes.Rol)
	 */
	@Override
	public Morales getMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final TipoAccesorio tipoAccesorio, final Rol rol) throws FinanMadridException {
		log.debug("Consultando solcititante moral");
		try {
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.MORAL.getId(), null, tipoAccesorio.getIdLong(), rol.getIdLong(), SiafaConstantes.ACTIVO);
			List<Prospecto> prospectos = prospectoManejador.findByEntity(prospecto);
	
			Morales moral = null;
			if (prospectos != null && prospectos.size() > 0) {
				moral = (Morales) findById(prospectos.get(0).getId().getIdAccesorio(), Morales.class);
			}
			return moral;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar solicitante moral");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#getInfJuridica(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, java.lang.Long)
	 */
	@Override
	public InfJuridica getInfJuridica(ProspectoOperaciones prospectoOperacion, Long idPersona, Long idRol) throws FinanMadridException {
		log.debug("Consultando informacion juridica");
		try {
			InfJuridica infJuridica = new InfJuridica();
	
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.MORAL.getId(), null, TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong(), idRol,
					AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);
	
			infJuridica = (InfJuridica) findById(prospecto.getId().getIdAccesorio(), InfJuridica.class);
			return infJuridica;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar informacion juridica");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#consultarProspectosMoral(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, java.lang.Long)
	 */
	@Override
	public ProspectosMorales consultarProspectosMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException {
		log.debug("Consultando informacion adicional de la persona moral");
		try {
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.MORAL.getId(), null, TipoAccesorio.PROSPECTOS_MORALES.getIdLong(), idRol,
					AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);
			ProspectosMorales prospectosMoral = (ProspectosMorales) findById(prospecto.getId().getIdAccesorio(), ProspectosMorales.class);
			return prospectosMoral;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar informacion adicional de la persona moral");
		}

		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#consultarTelefonos(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long)
	 */
	@Override
	public List<Telefonos> consultarTelefonos(ProspectoOperaciones prospectoOperaciones, Long idPersona, TipoPersona tipoPersona, Long idRol) throws FinanMadridException {
		log.debug("Consultando telefono");
		try {
			return telefonosManejador.consultarTelefonos(prospectoOperaciones.getIdProsOper(), idPersona, tipoPersona, idRol);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar telefono");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#consultarDomicilios(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long)
	 */
	@Override
	public List<Domicilios> consultarDomicilios(ProspectoOperaciones prospectoOperaciones, Long idPersona, TipoPersona tipoPersona, Long idRol) throws FinanMadridException {
		log.debug("Consultando domicilio");
		try {
			return domicilioManejador.consultarDomicilios(prospectoOperaciones, idPersona, tipoPersona, idRol);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar domicilio");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#consultarRefComerciales(java.lang.Long)
	 */
	@Override
	public List<SqlRefComerciales> consultarRefComerciales(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando referncias comerciales");
		try {
			return refComercialesManejador.consultaRefComerciales(idProsOper);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar referencias comerciales");
		}

		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService#consultarAccionistas(java.lang.Long)
	 */
	@Override
	public List<SqlSolicitantes> consultarAccionistas(Long idProsOper) throws FinanMadridException {
		log.debug("Consultando accionistas");
		try {
			SolicitantesAccionistasSqlFilter sqlFilter = new SolicitantesAccionistasSqlFilter(idProsOper);
			List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(sqlFilter);
			return solicitantesList;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar accionistas");
		}

	}
	
	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setRefComercialesManejador(RefComercialesService refComercialesManejador) {
		this.refComercialesManejador = refComercialesManejador;
	}

	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}

	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}

	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}
}