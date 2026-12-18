/**
 * 
 */
package finanmadrid.dominio.reportes.finanzas;

import hildebrando.framework.util.FechaUtil;

import java.io.InputStream;
import java.util.List;

import org.fmm.archivos.ArchivoUtil;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.sc.ftp.FtpSClient;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.soporte.ParametrosSistemaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.contabilidad.FahCifrasControlSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.FahTransaccionesSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.FahTransaccionesTxtSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.reportes.transacciones.SqlFah;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class FahManejador extends SiafaManejador implements FahService {
	private static Log log = LogFactory.getInstance(FahManejador.class);
	
	private final static String DEFAULT_INPUT_PATH = "C:\\ArchivoSIAFA\\FAH\\";
//	private final static String DEFAULT_REMOTE_INPUT_PATH = "/CIBanco/Procesos/FAH/Legados/SIAFA/";
	private final static String DEFAULT_REMOTE_INPUT_PATH = "/CIBanco/Procesos/FAH/Legados/SIAFA";
	
	
	
	private FilterService filterService;
	private ServerClientLocator serverClientLocator;
	private ParametrosSistemaService parametrosSistemaManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.FahService#enviarArchivoTransaccional(java.lang.Long)
	 */
	@Override
	public String enviarArchivoTransaccional(final Long idPeriodo, final Long idProceso, final Long idTransaccion, final String numContrato) throws FinanMadridException, ValidationException {
		log.debug("Enviando a FAH archivo transacciones periodo " + idPeriodo + " proceso " + idProceso + "...");
		try {
			
//			CatProcesos proceso = (CatProcesos) findById(idProceso, CatProcesos.class);
//			String nombreArchivo = construirNombreArchivo("Siafa"+proceso.getNomArchivo());
			CatPeriodosContables proceso = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
			String nombreArchivo = construirNombreArchivo("Siafa"+proceso.getPeriodo());
			
			
			StringBuilder cuerpoArchivo = construirArchivoTransaccional(idPeriodo, idProceso,idTransaccion,numContrato,nombreArchivo);
			
			ArchivoUtil.generarArchivoTxt(DEFAULT_INPUT_PATH, nombreArchivo, cuerpoArchivo);
			
			nombreArchivo = nombreArchivo+".txt";
		    InputStream input = ArchivoUtil.obtenerInputStream(DEFAULT_INPUT_PATH, nombreArchivo);
			 
			 enviarArchivoAFAH(DEFAULT_REMOTE_INPUT_PATH, nombreArchivo, input);
			 return nombreArchivo;
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al construir poliza");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.finanzas.FahService#consultarArchivoTransaccional(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlFah> consultarArchivoTransaccional(final Long idPeriodo, final Long idProceso, final Long idTransaccion, final String numContrato) throws FinanMadridException {
		log.debug("Consultando archivo transacciones formato FAH periodo " + idPeriodo + " proceso " + idProceso + "...");
		try {

			String usuarioFAH = parametrosSistemaManejador.obtenerValorParametro("FAH_USUARIO");
			String ledgerNameGL = parametrosSistemaManejador.obtenerValorParametro("FAH_LEDGER_NAME");
			
			String empresa = parametrosSistemaManejador.obtenerValorParametro("FAH_EMPRESA");
			String source = parametrosSistemaManejador.obtenerValorParametro("FAH_SOURCE");
			
			String centroCostos = parametrosSistemaManejador.obtenerValorParametro("FAH_CENTRO_COSTOS");
			String proyecto = parametrosSistemaManejador.obtenerValorParametro("FAH_PROYECTO"); 
			String intercompania = parametrosSistemaManejador.obtenerValorParametro("FAH_INTERCOMPANIA");
			
			
			
			SqlFilter sqlFilter = new FahTransaccionesSqlFilter(usuarioFAH, ledgerNameGL, empresa, source, centroCostos, proyecto, intercompania, idPeriodo, idProceso, idTransaccion, numContrato);
			List<SqlFah> contenidoList = (List<SqlFah>) filterService.findBySqlFilter(sqlFilter);
			 return contenidoList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar archivo transacciones formato FAH");
		}
	}

	
	/**
	 * 
	 * @param idProceso
	 * @return
	 * @throws FinanMadridException
	 */
	private StringBuilder construirArchivoTransaccional(final Long idPeriodo, final Long idProceso, final Long idTransaccion, final String numContrato, final String nombreArchivo) throws FinanMadridException, ValidationException {
		log.debug("Construyendo archivo transaccional...");
		try {
			
			String usuarioFAH = parametrosSistemaManejador.obtenerValorParametro("FAH_USUARIO");
			String ledgerNameGL = parametrosSistemaManejador.obtenerValorParametro("FAH_LEDGER_NAME");
			
			String empresa = parametrosSistemaManejador.obtenerValorParametro("FAH_EMPRESA");
			String source = parametrosSistemaManejador.obtenerValorParametro("FAH_SOURCE");
			
			String centroCostos = parametrosSistemaManejador.obtenerValorParametro("FAH_CENTRO_COSTOS");
			String proyecto = parametrosSistemaManejador.obtenerValorParametro("FAH_PROYECTO"); 
			String intercompania = parametrosSistemaManejador.obtenerValorParametro("FAH_INTERCOMPANIA");
			
			SqlFilter sqlFilter = new FahTransaccionesTxtSqlFilter(usuarioFAH,ledgerNameGL,empresa,source, centroCostos, proyecto, intercompania, idPeriodo,idProceso,idTransaccion,numContrato);
			List<String> lineasList = (List<String>) filterService.findBySqlFilter(sqlFilter);		 
			 
			if (lineasList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			SqlFilter sqlFilterCC = new FahCifrasControlSqlFilter(usuarioFAH, ledgerNameGL, idPeriodo,idProceso,idTransaccion,numContrato,nombreArchivo+".txt");
			List<String> cifrasControlList = (List<String>) filterService.findBySqlFilter(sqlFilterCC);

			lineasList.addAll(cifrasControlList);
			 StringBuilder cuerpoArchivo = new StringBuilder();
			for (String linea : lineasList) {
				cuerpoArchivo.append(linea+"\r\n");
			}
			
			return cuerpoArchivo;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al construir poliza");
		}
		
	}

	/**
	 * 
	 * @param path
	 * @param nombreArchivo
	 * @param is
	 * @throws FinanMadridException
	 */
	private void enviarArchivoAFAH(final String path, final String nombreArchivo, InputStream is) throws FinanMadridException {
		log.debug("Enviando archivo a FAH...");
		try {
			
			FtpSClient serviceClient = (FtpSClient) serverClientLocator.getService(Servicios.TRANSACCIONES, TipoServicio.SFTP, ProveedorServicio.CIBANCO);
			serviceClient.enviarArchivo(path, nombreArchivo, is);

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al enviar archivo al FAH");
		}
	}

	private String construirNombreArchivo(String titulo) {
		log.debug("Constuyendo nombre de archivo...");
		StringBuilder nombre = new StringBuilder();
		
		nombre.append(titulo.trim());
		nombre.append("_");
		nombre.append(FechaUtil.getFechaFormateada("yyMMddHHmm"));
		
		return nombre.toString();
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setParametrosSistemaManejador(ParametrosSistemaService parametrosSistemaManejador) {
		this.parametrosSistemaManejador = parametrosSistemaManejador;
	}

}
