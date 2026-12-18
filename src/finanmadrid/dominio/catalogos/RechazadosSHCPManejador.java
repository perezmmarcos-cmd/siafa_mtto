package finanmadrid.dominio.catalogos;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.catalogos.RechazadosSHCPCriteriaFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatStatusUsuario;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCatTipoComisionista;
import finanmadrid.persistencia.pojo.FmatfTEstatusComisionista;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 * @version 20/07/2015 - version inicial
 *
 */
@SuppressWarnings("unchecked")
public class RechazadosSHCPManejador extends SiafaManejador implements RechazadosSHCPService {
	private static Log log = LogFactory.getLog(RechazadosSHCPManejador.class);

	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.RechazadosSHCPService#guardarRechazado(java.lang.Long, java.lang.String, java.lang.String, java.lang.Long)
	 * 
	 */
	@Override
	public void guardarRechazado(Long idRechazado, String rfc, String nombre, Long idUsuario) throws FinanMadridException,ValidationException {
		log.debug("Guardando persona NO autorizada por SHCP...");
		try {
			
			RechazadosHacienda rechazado = (RechazadosHacienda)findUniqueByProperty("rfc",rfc,RechazadosHacienda.class);
			
			if (rechazado != null && rechazado.getCatStatusUsuario() != null && rechazado.getCatStatusUsuario().getCveStatusUsuario() != 1) {
				throw new ValidationException("error.validacion","no se pudo continuar con la operacion debido a que el RFC ya existe.");
			}
			
			if (idRechazado != null) {
				rechazado = (RechazadosHacienda) findUniqueByProperty("idRechazados",idRechazado,RechazadosHacienda.class);
			}
			if (rechazado == null){
				rechazado = new RechazadosHacienda();	
			}						
			rechazado.setRfc(rfc);
			rechazado.setNombre(nombre);
			rechazado.setFechaCreacion(new Date());
			rechazado.setCatUsuarios(new CatUsuarios(idUsuario));
			rechazado.setCatStatusUsuario(new CatStatusUsuario(1l));
			
			guardar(rechazado);
			
			
			List<CatComisionistas> catComisionistas = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "comRfc like ?  ", rfc.trim());
			if(!catComisionistas.isEmpty()){
				for (CatComisionistas element : catComisionistas) {
					element.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(3L));
					guardar(element);
				}
			}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar persona NO autorizada por SHCP.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.RechazadosSHCPService#guardarRechazado(java.lang.String, java.lang.String)
	 */
	@Override
	public void guardarRechazado(String rfc, String nombre, Long idUsuario) throws FinanMadridException {
		log.debug("Guardando persona NO autorizada por SHCP...");
		try {
			
			RechazadosHacienda rechazado = (RechazadosHacienda) findUniqueByProperty("rfc",rfc,RechazadosHacienda.class);
			if (rechazado == null){
				rechazado = new RechazadosHacienda();	
			}
			rechazado.setRfc(rfc);
			rechazado.setNombre(nombre);
			rechazado.setFechaCreacion(new Date());
			rechazado.setCatUsuarios(new CatUsuarios(idUsuario));
			rechazado.setCatStatusUsuario(new CatStatusUsuario(1l));
			
			guardar(rechazado);
			
			List<CatComisionistas> catComisionistas = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "comRfc like ?  ", rfc.trim());
			if(!catComisionistas.isEmpty()){
				for (CatComisionistas element : catComisionistas) {
					element.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(3L));
					guardar(element);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar persona NO autorizada por SHCP.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.RechazadosSHCPService#eliminarLoteRechazados(java.lang.Long[])
	 */
	@Override
	public void eliminarLoteRechazados(Long[] idRechazadosArray) throws FinanMadridException {
		log.debug("Eliminando lote de personas NO autorizadas por SHCP...");
		try {
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al eliminar lote de personas NO autorizadas por SHCP.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.RechazadosSHCPService#consultaLoteRechazados(java.lang.String, java.lang.String)
	 */
	@Override
	public List<RechazadosHacienda> consultaLoteRechazados(String rfc, String nombre) throws FinanMadridException {
		log.debug("Consultando personas NO autorizadas por SHCP...");
		try {
			CriteriaFilter criteriaFilter = new RechazadosSHCPCriteriaFilter(rfc,nombre);
			List<RechazadosHacienda> rechazadosList = (List<RechazadosHacienda>) filterService.findByCriteriaFilter(criteriaFilter);
			return rechazadosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al consultar personas NO autorizadas por SHCP.");
		}
	}



	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.RechazadosSHCPService#eliminarRechazado(java.lang.Long)
	 */
	@Override
	public void eliminarRechazado(Long idRechazado) throws FinanMadridException {
		log.debug("Eliminando persona NO autorizada por SHCP...");
		try {
			String Rfc = "";

			RechazadosHacienda noAutorizado = (RechazadosHacienda) findById(idRechazado,RechazadosHacienda.class);
			noAutorizado.setCatStatusUsuario(new CatStatusUsuario(2L));
			Rfc = noAutorizado.getRfc();
			guardar(noAutorizado);

			List<CatComisionistas> catComisionistas = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "comRfc like ?  ", Rfc.trim());
			if(!catComisionistas.isEmpty()){
				for (CatComisionistas element : catComisionistas) {
					element.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(1L));
					guardar(element);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al eliminar persona NO autorizada por SHCP.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.RechazadosSHCPService#eliminarRechazados()
	 */
	@Override
	public void eliminarRechazados() throws FinanMadridException {
		log.debug("Eliminando a todas las personas NO autorizadas por SHCP...");
		try {
			String Rfc = "";
			List<RechazadosHacienda> rechazadosList = (List<RechazadosHacienda>) findByProperty("catStatusUsuario.cveStatusUsuario",1L,RechazadosHacienda.class);
			for (RechazadosHacienda rechazado : rechazadosList) {
				rechazado.setCatStatusUsuario(new CatStatusUsuario(2L));
				guardar(rechazado);
			}
			
			for (RechazadosHacienda rechazado : rechazadosList) {
				Rfc = rechazado.getRfc();
				List<CatComisionistas> catComisionistas = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "comRfc like ?  ", Rfc.trim());
				if(!catComisionistas.isEmpty()){
					for (CatComisionistas element : catComisionistas) {
						element.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(1L));
						guardar(element);
					}
				}
			}
			
			

			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al eliminar a todas las personas NO autorizadas por SHCP.");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


}
