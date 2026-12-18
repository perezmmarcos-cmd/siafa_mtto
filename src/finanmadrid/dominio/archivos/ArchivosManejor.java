package finanmadrid.dominio.archivos;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.Archivo;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.carga.CargaArchivoErrores;
import org.fmm.archivos.carga.EstatusArchivoCargado;
import org.hibernate.criterion.Order;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.archivos.CargaArchivosSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ArchivosManejor extends SiafaManejador implements ArchivosService {
	private static Log log = LogFactory.getLog(ArchivosManejor.class);
	
	private FilterService filterService;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.archivos.ArchivosService#guardarCargaArchivo(java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public ArchivoCargado guardarCargaArchivo(String nombreArchivo, Long idEstatus ,Long idArchivo, Long idUsuario) throws ArchivoException {
		log.debug("Guardando carga archivo...");
		try {
			ArchivoCargado cargaArchivo =  new ArchivoCargado();
			cargaArchivo.setFechaCreacion(new Date());
			cargaArchivo.setNombreArchivo(nombreArchivo);
			cargaArchivo.setCatUsuarios(new CatUsuarios(idUsuario));
			cargaArchivo.setEstatusArchivoCargado(new EstatusArchivoCargado(idEstatus));
			cargaArchivo.setRegistrosCorrectos(0L);
			cargaArchivo.setRegistrosIncorrectos(0L);
			cargaArchivo.setArchivo(new Archivo(idArchivo));
			guardar(cargaArchivo);
			return cargaArchivo;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al guardar carga archivo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.archivos.ArchivosService#guardarCargaArchivo(java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public ArchivoCargado guardarCargaArchivo(String nombreArchivo, Long exitos, Long errores, Long idArchivo, Long idUsuario) throws ArchivoException {
		log.debug("Guardando carga archivo...");
		try {
			ArchivoCargado cargaArchivo =  new ArchivoCargado();
			cargaArchivo.setFechaCreacion(new Date());
			cargaArchivo.setNombreArchivo(nombreArchivo);
			cargaArchivo.setCatUsuarios((CatUsuarios)findById(idUsuario, CatUsuarios.class));
			cargaArchivo.setEstatusArchivoCargado((EstatusArchivoCargado)findById(1l, EstatusArchivoCargado.class));
			cargaArchivo.setRegistrosCorrectos(exitos);
			cargaArchivo.setRegistrosIncorrectos(errores);
			cargaArchivo.setArchivo((Archivo)findById(idArchivo, Archivo.class));
			guardar(cargaArchivo);
			return cargaArchivo;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al guardar carga archivo");
		}
	}
	
	/*
	 * 
	 */
	@Override
	public void guardarErroresCargaArchivo(Long idCargaArchivo, BitacoraCargaArchivo bitacora)  {
		log.debug("Guardando errores carga archivo...");
		try {
			ArchivoCargado cargaArchivo = (ArchivoCargado) findById(idCargaArchivo, ArchivoCargado.class);
			cargaArchivo.setRegistrosCorrectos(bitacora.getContExitos());
			cargaArchivo.setRegistrosIncorrectos(bitacora.getContErrores());
//			cargaArchivo.setTipoCarga(new TipoCarga(idTipoCarga));
			guardar(cargaArchivo);
			
			String[] erroresXFilaArray = bitacora.getBitNoAplicadoXErrores().toString().split("\r\n");
			for (String filaError : erroresXFilaArray) {
				
				if (filaError.startsWith("Fila")) {
					String[] erroresFilaArray = filaError.split(":");
					String numFilaString = erroresFilaArray[0];
					numFilaString = numFilaString.replace("Fila ", "");
					Long numFila = Long.valueOf(numFilaString);
					
					String[] erroresXCampoArray = erroresFilaArray[1].split(";");
					for (String campoError : erroresXCampoArray) {
						
						if (StringUtils.isNotBlank(campoError)){
							String[] mensajeArray = campoError.split("\\|");
		
							CargaArchivoErrores error = new CargaArchivoErrores();
							error.setFila(numFila);
							error.setCampo(StringUtils.substring(mensajeArray[0].trim(), 0, 3000));
							if (mensajeArray.length > 1 && mensajeArray[1] != null){
								error.setDescripcion(StringUtils.substring(mensajeArray[1].trim(), 0, 3000));
							}
							error.setArchivoCargado(cargaArchivo);
							guardar(error);
						}
					}
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#consultarRegistroCargaArchivos(java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public List<SqlCargaArchivos> consultarCargaArchivos(Archivos archivo, String nombreArchivo, String fechaInicial, String fechaFinal)throws FinanMadridException {
		log.debug("Consultando archivos cargados del tipo "+archivo.name() +"...");
		try {
			CargaArchivosSqlFilter filter = new CargaArchivosSqlFilter(archivo,fechaInicial,fechaFinal,nombreArchivo);
			filter.setSort("ca.id_carga_archivo", SortDirection.DESCENDENTE);
			List <SqlCargaArchivos> listaConsulta = (List <SqlCargaArchivos>) filterService.findBySqlFilter(filter);
			return listaConsulta;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al consultar archivos cargados del tipo "+archivo.name());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.archivos.ArchivosService#consultarCargaArchivos(finanmadrid.constantes.SiafaConstantes.TipoCargaArchivo)
	 */
	
	@Override
	public List<SqlCargaArchivos> consultarCargaArchivos(Archivos archivo) throws FinanMadridException {
		log.debug("Consultando archivos cargados del tipo "+archivo.name() +"...");
		try {
			CargaArchivosSqlFilter filter = new CargaArchivosSqlFilter(archivo);
			filter.setSort("ca.id_carga_archivo", SortDirection.DESCENDENTE);
			List <SqlCargaArchivos> listaConsulta = (List <SqlCargaArchivos>) filterService.findBySqlFilter(filter);
			return listaConsulta;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al consultar archivos cargados del tipo "+archivo.name());
		}
	}

	public List<CargaArchivoErrores> consultarErroresArchivoSeguros(String idCargaArchivoErrores)throws FinanMadridException {
		try {
			return (List<CargaArchivoErrores>) super.findByProperty("archivoCargado.idCargaArchivo", new Long(idCargaArchivoErrores), CargaArchivoErrores.class,Order.asc("fila"));
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRenovacionesSeguros.");

		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}

