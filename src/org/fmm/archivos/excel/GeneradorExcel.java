/**
 * 
 * 
 * @file
 * @author jesusechn
 * 
 */

package org.fmm.archivos.excel;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.GeneradorArchivo;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Reflex;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 * @version 17/07/2015 - version inicial
 */
public abstract class GeneradorExcel extends GeneradorArchivo {
	private static final Log log = LogFactory.getLog(GeneradorExcel.class);
	
	protected List<ArchivoXlsHoja> hojasList;
	protected ProcesosActivosService procesosActivosManejador;
	protected FilterService filterService;

	protected GeneradorExcel(FilterService filterService, ProcesosActivosService procesosActivosManejador, List<ArchivoXlsHoja> hojasList) throws ArchivoException {
		super();
		this.hojasList = hojasList;
		this.procesosActivosManejador = procesosActivosManejador;
		this.filterService = filterService;
	}
	

	public static GeneradorExcel getInstance(FilterService filterService, ProcesosActivosService procesosActivosManejador, List<ArchivoXlsHoja> hojasList) throws ArchivoException {
		if (hojasList == null || hojasList.isEmpty()) {
			log.warn("Elementos de configuracion no existen...");
		}
		return new GeneradorExcel(filterService, procesosActivosManejador,hojasList) {};
	}
	
	
	public void generarArchivo(Long idUsuario, Archivos archivo, HttpServletResponse response, Filter filter, Object... params) throws ArchivoException  {
		try {
			
//			ProcesosActivos procesoActivo = procesosActivosManejador.consultarProcesoActivo(ProcesoNegocio.GENERACION_ARCHIVO_EXCEL.getId(), idUsuario);
//			if (procesoActivo != null) {
//				throw new ArchivoException("El usuario "+ procesoActivo.getCatUsuarios().getUsuario()+" inició la ejecución del proceso a las "+procesoActivo.getInicio()+", intentelo mas tarde.");
//			}
//			
//			procesoActivo = procesosActivosManejador.guardarInicioProceso(ProcesoNegocio.GENERACION_ARCHIVO_EXCEL.getId(), archivo.getNombreArchivo(), idUsuario);
//			{
				List<?> contenidoList = (List<?>) filterService.findByFilter(filter);
				generarArchivo(archivo, response, contenidoList, params);
//			}
//			procesosActivosManejador.guardarFinalizarProceso(procesoActivo.getId());	
			
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	public void generarArchivo(Long idUsuario, Archivos archivo, HttpServletResponse response, Map<String,Filter> contenidoMap, Object... params) throws ArchivoException  {
		try {
			
//			ProcesosActivos procesoActivo = procesosActivosManejador.consultarProcesoActivo(ProcesoNegocio.GENERACION_ARCHIVO_EXCEL.getId(), idUsuario);
//			if (procesoActivo != null) {
//				throw new ArchivoException("El usuario "+ procesoActivo.getCatUsuarios().getUsuario()+" inició la ejecución del proceso a las "+procesoActivo.getInicio()+", intentelo mas tarde.");
//			}
//			
//			procesoActivo = procesosActivosManejador.guardarInicioProceso(ProcesoNegocio.GENERACION_ARCHIVO_EXCEL.getId(), archivo.getNombreArchivo(), idUsuario);
//			{
				Map<String,List<?>> detalleMap = new HashMap<String,List<?>>();
				for (String key: contenidoMap.keySet()) {
					Filter filter = contenidoMap.get(key);
					detalleMap.put(key, (List<?>) filterService.findByFilter(filter));
				}
				
				if (detalleMap == null || detalleMap.isEmpty()) {
					throw new ArchivoException("No se encontró información para generar el reporte");
				}
				
				generarArchivo(archivo, response, detalleMap, params);
//			}
//			procesosActivosManejador.guardarFinalizarProceso(procesoActivo.getId());			
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	
	public void generarArchivo(Archivos archivo, HttpServletResponse response, List<?> contenidoList, Object... params) throws ArchivoException  {
		try {
			String nombreArchivo = construirNombreArchivo(archivo.getNombreArchivo());
			generarArchivo(archivo, nombreArchivo, response, contenidoList, params);
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	public void generarArchivoCsv(String encabezado,Archivos archivo, HttpServletResponse response, List<?> contenidoList, Object... params) throws ArchivoException  {
		try {
			String nombreArchivo = construirNombreArchivo(archivo.getNombreArchivo());
			generarArchivoCsv( encabezado,archivo, nombreArchivo, response, contenidoList, params);
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	
	public void generarArchivo(Archivos archivo, String nombreAchivo, HttpServletResponse response, List<?> contenidoList, Object... params) throws ArchivoException  {
		try {
			ServletOutputStream outStream = null;
			ByteArrayOutputStream outByteStream = null;
			try {

				String extension = obtenerExtension(archivo);
				
				HSSFWorkbook wb =  new HSSFWorkbook();
				crearHojas(wb,archivo, contenidoList, params);
				
				outByteStream = new ByteArrayOutputStream();
	            wb.write(outByteStream);
	            byte[] outArray = outByteStream.toByteArray();
	            
				response.setContentType("application/octet-stream");
				response.setContentLength(outArray.length);
				response.setHeader("Content-disposition", "attachment;filename=\"" + nombreAchivo + "."+extension+"\"");
				response.setHeader("Expires:", "0"); // eliminates browser caching
				response.addHeader("Content-description", "Event Attendees");
				response.setBufferSize(8192 * 16);
				
				outStream = response.getOutputStream();
	            outStream.write(outArray);
	            outStream.flush();
				
			} finally {
				if (outStream != null) {
					outStream.close();
				}
				if (outByteStream != null) {
					outByteStream.close();
				}
			}
			
		} catch (Exception e) {
			if (e.toString().contains("ClientAbortException")) {
				log.info("El reporte fue cancelado.");
			} else {
				throw new ArchivoException(e,"Error al construir el reporte en Excel.");
			}
			
		}
	}
	public void generarArchivoCsv(String encabezado,Archivos archivo, String nombreAchivo, HttpServletResponse response, List<?> contenidoList, Object... params) throws ArchivoException  {
		try {
			ServletOutputStream outStream = null;
			ByteArrayOutputStream outByteStream = null;
			try {
	            response.setHeader("Content-Disposition", "attachment; filename=" + nombreAchivo+".csv");
				response.setContentType("text/plain");//application/CSV
				response.setHeader("Expires:", "0"); // eliminates browser caching
				PrintWriter out = response.getWriter();
				out.println(encabezado);
				for (Object registro : contenidoList) {
						out.println(registro.toString());
				}
				out.close();
				
			} finally {
				if (outStream != null) {
					outStream.close();
				}
				if (outByteStream != null) {
					outByteStream.close();
				}
			}
			
		} catch (Exception e) {
			if (e.toString().contains("ClientAbortException")) {
				log.info("El reporte fue cancelado.");
			} else {
				throw new ArchivoException(e,"Error al construir el reporte en Excel.");
			}
			
		}
	}
	
	public void generarArchivo(Archivos archivo, HttpServletResponse response, Map<String,List<?>> contenidoMap, Object... params) throws ArchivoException  {
		try {
			String nombreArchivo = construirNombreArchivo(archivo.getNombreArchivo());
			generarArchivo(archivo,nombreArchivo, response, contenidoMap, params);
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	public void generarArchivo(Archivos archivo, String nombreArchivo, HttpServletResponse response, Map<String,List<?>> contenidoMap, Object... params) throws ArchivoException  {
		try {
			ServletOutputStream stream = null;
			try {
				
				String extension = obtenerExtension(archivo);
				
				HSSFWorkbook wb =  new HSSFWorkbook();
				crearHojas(wb,archivo, contenidoMap, params);
				
				response.setContentType("application/octet-stream");
				response.setHeader("Content-disposition", "attachment;filename=\"" + nombreArchivo + "."+extension+"\"");	
				response.setHeader("Expires:", "0");
				response.addHeader("Content-description", "Event Attendees");
				response.setBufferSize(8192 * 16);
				
				stream = response.getOutputStream();
				wb.write(stream);
				stream.flush();
		
			} catch (Exception e) {
				if (e.toString().contains("ClientAbortException")) {
					log.info("El reporte fue cancelado.");
				} else {
					throw e;
				}
			} finally {
				if (stream != null) {
					stream.close();
				}
			}
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	
	public void generarArchivo(Archivos archivo, String ruta, List<?> contenidoList, Object... params) throws ArchivoException {
		try {
			FileOutputStream fileOut = null;
			try {
				HSSFWorkbook wb =  new HSSFWorkbook();
				crearHojas(wb,archivo,contenidoList, params);
				String extension = obtenerExtension(archivo);
				fileOut = new FileOutputStream(ruta + construirNombreArchivo(archivo.getNombreArchivo()) + "."+extension);
				wb.write(fileOut);
				fileOut.flush();
			} catch (Exception e) {
				if (e.toString().contains("ClientAbortException")) {
					log.info("El reporte fue cancelado.");
				} else {
					throw e;
				}
			} finally {
				if (fileOut != null) {
					fileOut.close();
				}
			}
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	
	public void generarArchivo(Archivos archivo, String ruta, Map<String,List<?>> contenidoMap, Object... params) throws ArchivoException {
		try {
			FileOutputStream fileOut = null;
			try {

				HSSFWorkbook wb =  new HSSFWorkbook();
				crearHojas(wb,archivo,contenidoMap, params);
				String extension = obtenerExtension(archivo);
				fileOut = new FileOutputStream(ruta + construirNombreArchivo(archivo.getNombreArchivo()) + "."+extension);
				wb.write(fileOut);
				fileOut.flush();
				
			} catch (Exception e) {
				if (e.toString().contains("ClientAbortException")) {
					log.info("El reporte fue cancelado.");
				} else {
					throw e;
				}
			} finally {
				if (fileOut != null) {
					fileOut.close();
				}
			}
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	public void generarArchivoSinFecha(Archivos archivo, String ruta, List<?> contenidoList, Object... params) throws ArchivoException {
		try {
			FileOutputStream fileOut = null;
			try {
				HSSFWorkbook wb =  new HSSFWorkbook();
				crearHojas(wb,archivo,contenidoList, params);
				String extension = obtenerExtension(archivo);
				fileOut = new FileOutputStream(ruta + archivo.getNombreArchivo() + "."+extension);
				wb.write(fileOut);
				fileOut.flush();
			} catch (Exception e) {
				if (e.toString().contains("ClientAbortException")) {
					log.info("El reporte fue cancelado.");
				} else {
					throw e;
				}
			} finally {
				if (fileOut != null) {
					fileOut.close();
				}
			}
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}
	}
	
	
	
	@SuppressWarnings("finally")
	public HSSFWorkbook generarArchivo(Archivos archivo, List<?> contenidoList, Object... params) throws ArchivoException  {
		HSSFWorkbook wb =  new HSSFWorkbook();
		try {
			try {
				crearHojas(wb,archivo, contenidoList, params);
			} catch (Exception e) {				
				if (e.toString().contains("ClientAbortException")) {
					log.info("El reporte fue cancelado.");
				} else {
					throw e;
				}
			}
		} catch (ArchivoException e) {
			throw e;	
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al construir el reporte en Excel.");
		}finally{
			return wb;
		}
	}
	
	protected void crearHojas(HSSFWorkbook wb , Archivos archivo,  List<?> contenidoList, Object... params) throws ArchivoException {
		log.debug("Generando contenido de archivo excel...");
		try {
			List<ArchivoXlsHoja> hojasList = obtenerReporte(archivo);
			for (ArchivoXlsHoja reporteXlsHoja : hojasList) {
				crearHojas(wb, reporteXlsHoja, contenidoList, params);
			}
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"error al crear hojas del reporte Excel.");
		}
	}
	
	
	protected void crearHojas(HSSFWorkbook wb, Archivos archivo,  Map<String,List<?>> contenidoMap, Object... params) throws ArchivoException {
		log.debug("Generando contenido de archivo excel...");
		try {
			List<ArchivoXlsHoja> hojasList = obtenerReporte(archivo);
			for (ArchivoXlsHoja reporteXlsHoja : hojasList) {
				if (contenidoMap.get(reporteXlsHoja.getTitulo()) != null) {
					crearHojas(wb, reporteXlsHoja, contenidoMap.get(reporteXlsHoja.getTitulo()), params);
				}
			}
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"error al crear hojas del reporte Excel.");
		}
	}
	
	protected void crearHojas(HSSFWorkbook wb, ArchivoXlsHoja reporteXlsHoja, List<?> contenidoList, Object... params) throws ArchivoException {
		log.debug("Generando contenido de archivo excel...");
		try {
			if (reporteXlsHoja == null) {
				throw new ArchivoException("El reporte no se ha dado de alta en la configuración");
			}
			GeneradorExcelHoja excelHojaArchivo = new GeneradorExcelHoja();			
			if (Str.tieneValor(reporteXlsHoja.getClase())) {
				if (params != null && params.length > 0) {
					excelHojaArchivo = (GeneradorExcelHoja) Reflex.instanciarObjeto(reporteXlsHoja.getClase(),params);
				} else {
					excelHojaArchivo = (GeneradorExcelHoja) Reflex.instanciarObjeto(reporteXlsHoja.getClase());
				}
			}
			excelHojaArchivo.generarHoja(reporteXlsHoja.getTitulo(), contenidoList, reporteXlsHoja.getEncabezado(), reporteXlsHoja.getContenido(), reporteXlsHoja.getColumnas().intValue(), reporteXlsHoja.getNumFilasEncabezado().intValue(),reporteXlsHoja.getArchivoXlsPlantilla().getIdPlantilla(), wb);
		
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al crear hojas del reporte Excel.");
		}
	}

	private List<ArchivoXlsHoja> obtenerReporte(Archivos archivo) throws ArchivoException {
		return obtenerReporte(archivo, this.hojasList);
	}
	private List<ArchivoXlsHoja> obtenerReporte(Archivos archivo, List<ArchivoXlsHoja> hojasList) throws ArchivoException {
		log.debug("Generando contenido de repote " + archivo.name() + "...");
				
		try {
			List<ArchivoXlsHoja> reporteList = new ArrayList<ArchivoXlsHoja>();
			for (ArchivoXlsHoja item : hojasList) {
				if (archivo.getNombreArchivo().equals(item.getNombreArchivo())) {
					reporteList.add(item);
				}
			}
			return reporteList;	
			
		} catch (Exception e) {
			throw new ArchivoException(e, "Error al configurar el reporte "+archivo.name());
		}
		
	}
	
	private String obtenerExtension(Archivos archivo) throws ArchivoException {
		log.debug("Generando contenido de repote " + archivo.name() + "...");
				
		try {
			String extension = "";
			for (ArchivoXlsHoja item : this.hojasList) {
				if (archivo.getNombreArchivo().equals(item.getNombreArchivo())) {
					extension = item.getTipoArchivo().getExtension();
					break;
				}
			}
			return extension;	
			
		} catch (Exception e) {
			throw new ArchivoException(e, "Error al configurar el reporte "+archivo.name());
		}
		
	}

}
