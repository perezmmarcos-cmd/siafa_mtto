package finanmadrid.dominio.telefonos;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.comun.telefonos.TelefonosSqlFilter;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.SqlVisitados;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author jesusechn
 * @author amarroqu - mantenimiento
 */
public class TelefonosManejador extends SiafaManejador implements TelefonosService {
	private static Log log = LogFactory.getLog(TelefonosManejador.class);
	
	private ProspectoService prospectoManejador;
	private FilterService filterService;


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.TelefonosService#consultarTelefonos(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long)
	 */
	@Override
	public List<Telefonos> consultarTelefonos(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Long idRol) throws FinanMadridException {
		log.debug("Consultando los telefonos del la persona "+idPersona+" de la solicitud "+idProsOper+"...");
		try {
			List<Telefonos> telfonosList = new ArrayList<Telefonos>();
			Prospecto prospecto = ProspectoExtDAO.construirProspecto(idProsOper, idPersona, tipoPersona.getId(), null, TipoAccesorio.TELEFONO.getIdLong(), idRol, null);
			List<Prospecto> prospectosList = (List<Prospecto>) prospectoManejador.findByEntity(prospecto);
			for (Prospecto prospectos : prospectosList) {
				telfonosList.add((Telefonos) findById(prospectos.getId().getIdAccesorio(), Telefonos.class));
			}
			return telfonosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al consultar los telefonos del la persona "+idPersona+" de la solicitud "+idProsOper);
		}
	}



	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.telefonos.TelefonosService#consultarTelefono(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, finanmadrid.constantes.AperturaConstantes.Rol, finanmadrid.constantes.AperturaConstantes.TipoTelefono)
	 */
	@Override
	public SqlTelefonos consultarTelefono(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona,final Rol rol, final TipoTelefono tipoTelefono) throws FinanMadridException{
		log.debug("Consultando telefono....");
		try {
			TelefonosSqlFilter telfonoFilter = new TelefonosSqlFilter(idProsOper, idPersona, tipoPersona, rol, tipoTelefono);
			SqlTelefonos telefono = null;
			@SuppressWarnings("unchecked")
			List <SqlTelefonos> telefonoList = (List <SqlTelefonos>) filterService.findBySqlFilter(telfonoFilter);
			if(!telefonoList.isEmpty()) {
				for (SqlTelefonos element : telefonoList) {
					if(element != null) {
							telefono = element;
					}
				}
			}
			
			return telefono;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al consultar telefono");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.TelefonosService#guardarTelefono(finanmadrid.VO.datosGenerales.TelefonoVO)
	 */
	@Override
	public Telefonos guardarTelefono(final SqlTelefonos telefonoBean) throws FinanMadridException {
		log.debug("Guardando telefono...");
		try {
			Telefonos telefono = null;
			
			if (Str.tieneValor(telefonoBean.getTelefono()) && telefonoBean.getCveTipoTelefono() != null) {
				telefono = new Telefonos();
				
				if (telefonoBean.getIdTelefono() != null) {
					telefono = (Telefonos) findById(telefonoBean.getIdTelefono(), Telefonos.class);
				}  else {
					Long id = getMaxID(Telefonos.class, "idTelefono");
					telefono.setIdTelefono(id);	
				}
				
				telefono.setCatTipoTelefonos(new CatTipoTelefonos(telefonoBean.getCveTipoTelefono()));
				telefono.setExtension(telefonoBean.getExtension());
				telefono.setLada(telefonoBean.getLada());
				telefono.setTelefono(telefonoBean.getTelefono());
				guardar(telefono);
			} 
			return telefono;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," al guardar telefono");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.telefonos.TelefonosService#eliminarTelefono(java.lang.Long)
	 */
	@Override
	public void eliminarTelefono(final Long idTelefono) throws FinanMadridException {
		log.debug("Eliminando telefono "+idTelefono+"...");
		try {
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," al eliminar telefono");
		}
	}
	
	
	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
