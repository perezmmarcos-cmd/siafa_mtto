/**
 * 
 */
package finanmadrid.dominio.soporte;

import java.util.List;

import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.sc.Ambiente;
import org.fmm.sc.ProveedorServicio;
import org.fmm.sc.Servicio;
import org.fmm.sc.TipoServicio;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.soporte.ServiciosRemotosHqlFilter;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.security.CadenaB64;

/**
 * @author AMARROQUIN
 * 
 */
@SuppressWarnings("unchecked")
public class ServiciosRemotosManejador extends SiafaManejador implements ServiciosRemotosService {
	private static Log log = LogFactory.getInstance(ServiciosRemotosManejador.class);

	
	private FilterService filterService;
	
	/*
	 * ServiciosRemotosService(non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ServiciosRemotosService#consultarServicios(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public List<Servicio> consultarServicios(final Long idTipoServicio, final Long idAmbiente, final Long idProveedor,final String uri, final String descripcion) throws FinanMadridException {
		log.debug("Consultando datos de conexión a servicios remotos en sistema ...");
		try {
			HqlFilter hqlFilter = new ServiciosRemotosHqlFilter(idTipoServicio, idAmbiente, idProveedor, uri, descripcion);
			List<Servicio> serviciosList = (List<Servicio>) filterService.findByHqlFilter(hqlFilter);
			return serviciosList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar datos de conexión a servicios remotos");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ServiciosRemotosService#guardarServicio(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long)
	 */
	@Override
	public void guardarServicio(final Long idServicio, final Long idTipoServicio, final Long idAmbiente, final Long idProveedor,final String uri, final Integer port,  final String descripcion, final String usuario, final String password, final String keyStorePath, final Integer timeoutConexion, final String alias) throws FinanMadridException, ValidationException {
		log.debug("Guardando datos de conexión a servicio remoto en sistema "+descripcion+"...");
		try {
			
			Servicio servicio = null;
			
			if (idServicio != null &&  idTipoServicio != null && idAmbiente != null && idProveedor != null) {
				servicio = (Servicio) findUniqueByProperties(Servicio.class, "idServicio = ? and tipoServicio.idTipoServicio = ? and ambiente.idAmbiente = ? and proveedorServicio.idProveedor = ? ", idServicio, idTipoServicio, idAmbiente, idProveedor);
			}
			CadenaB64 cadena = new CadenaB64();
			String passwordCifrado= "";
			if(!"".equals(password)) {
				passwordCifrado =  cadena.cifra(password);	
			}else {
				passwordCifrado =  password;
			}
			
			if(servicio == null) {				
				Ambiente ambiente = new Ambiente(idAmbiente);
				TipoServicio tipoServicio = new TipoServicio(idTipoServicio);
				ProveedorServicio proveedorServicio = new ProveedorServicio(idProveedor);
				Long id =  1 + (Long) findUniqueByProperties(Servicio.class, UniqueOperation.max("idServicio"), "tipoServicio.idTipoServicio = ? and ambiente.idAmbiente = ? and proveedorServicio.idProveedor = ?", idTipoServicio, idAmbiente, idProveedor);
				servicio = new Servicio(id, tipoServicio, proveedorServicio, ambiente, descripcion, uri, keyStorePath, usuario, passwordCifrado, timeoutConexion, port,alias);
			}else{
				servicio.setUri(uri);
				servicio.setPort(port);
				servicio.setKeyStorePath(keyStorePath);
				servicio.setTimeoutConexion(timeoutConexion);
				servicio.setDescripcion(descripcion);
				servicio.setUsername(usuario);
				servicio.setPassword(passwordCifrado);
				servicio.setAlias(alias);
			}
			
			
			guardar(servicio);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar datos de conexión a servicio remoto");
		}
	}

	/*
	 * Consulta datos de conexión a servicios remotos del sistema(non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ServiciosRemotosService#eliminarServicio(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void eliminarServicio(final Long idServicio, final Long idTipoServicio, final Long idAmbiente, final Long idProveedor) throws FinanMadridException, ValidationException {
		log.debug("Eliminando datos de conexión a servicio remoto de sistema "+idServicio+"...");
		try {
			Servicio servicio = (Servicio) findUniqueByProperties(Servicio.class, "idServicio = ? and tipoServicio.idTipoServicio = ? and ambiente.idAmbiente = ? and proveedorServicio.idProveedor = ?", idServicio, idTipoServicio, idAmbiente, idProveedor);
			
			if(servicio == null){
				throw new ValidationException("", "");
			}
			
			eliminar(servicio);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar datos de conexión a servicio remoto");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	
}
