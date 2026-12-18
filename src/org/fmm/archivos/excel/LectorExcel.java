package org.fmm.archivos.excel;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.validation.ValidationException;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.fmm.archivos.ArchivoConstantes;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.carga.Validador;
import org.fmm.utilerias.Reflex;

import finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;



/**
 * 
 * 
 * @author AMARROQUIN
 * @version 24/07/2015 - version inicial
 * 
 */
public class LectorExcel<T extends Object> {
	
	private static Log log = LogFactory.getLog(LectorExcel.class);
		
	private final List<ArchivoXlsHoja> hojasList;
	private final ArchivosService archivosManejador;
	private final String SEPARADOR = "|";
	
	
	public LectorExcel(List<ArchivoXlsHoja> hojasList, ArchivosService archivosManejador) {
		super();
		this.hojasList = hojasList;
		this.archivosManejador = archivosManejador;
	}
	
	
	public  List<T> leerExcel(ArchivosExcelHoja archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario) throws ArchivoException {		
		return leerExcel(archivo,nombreArchivo, file, tipoClase, idUsuario, null,null);
	}

	public  List<T> leerExcel(ArchivosExcelHoja archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario,Validador<T> validador) throws ArchivoException {		
		return leerExcel(archivo,nombreArchivo, file, tipoClase, idUsuario, null,null);
	}
	
	public  List<T> leerExcel(ArchivosExcelHoja archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora) throws ArchivoException {		
		return leerExcel(archivo,nombreArchivo, file, tipoClase, idUsuario, bitacora,null);
	}
	
	@SuppressWarnings("unchecked")
	public  List<T> leerExcel(ArchivosExcelHoja archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora, Validador<T> validador) throws ArchivoException {
		log.debug("Leyendo archivo excel...");
		
		try {

			String extension = ArchivoUtil.obtenerExtension(nombreArchivo);
			
			if(!"xls".equals(extension)){
				throw new ArchivoException("Tipo de archivo "+extension+" invalido.");
			}
			
			ArchivoXlsHoja conf = obtenerConfiguracion(archivo);
			
			boolean bit = false;
			if (bitacora == null) {
				bit = true;
				bitacora = new BitacoraCargaArchivo();
			}
			
			
			List<ArchivoCargado> archivosList = (List<ArchivoCargado>) archivosManejador.findByProperty("nombreArchivo", nombreArchivo, ArchivoCargado.class);
			if (!archivosList.isEmpty()) {
				throw new ArchivoException("El archivo "+nombreArchivo+" ya ha sido cargado en sistema.");
			}
			
			ArchivoCargado cargaArchivo = archivosManejador.guardarCargaArchivo(nombreArchivo, 0L, 0L, conf.getIdArchivo(), idUsuario);
			
			HSSFWorkbook workbook = new HSSFWorkbook(file);
			HSSFSheet sheet = workbook.getSheet(conf.getTitulo());
			if (sheet == null) {
			   sheet = workbook.getSheetAt(0);
			}
			Iterator<Row> rows = sheet.rowIterator();			 
			String[] lista = conf.getContenido().split(ArchivoConstantes.SEPARADOR_LAYOUT);
			List<T> contenidoList = new ArrayList<T>();

			int contFilas = 1;
			while (rows.hasNext()) {
				try {
					HSSFRow row = (HSSFRow) rows.next();
					//Validar plantilla, a traves de los titulos de sus columnas
					if (contFilas == conf.getNumFilasEncabezado()) {	
						validarPlantilla(conf,row);
					} else if (contFilas-1 >= conf.getNumFilasEncabezado()) { //Lectura de celdas
						T pojo = leerFila(contFilas, row,workbook.getCreationHelper().createFormulaEvaluator(), lista, contenidoList, tipoClase, validador);
						contenidoList.add(pojo);
						bitacora.sumarExito();
					}
					
				} catch (ArchivoException e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} catch (ValidationException e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} catch (Exception e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} finally {
					contFilas++;
				}
			}	
			
			if (bit) {
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			}
			
			return contenidoList;
			
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al leer archivo excel.");
		}
	}	
	
	public  List<T> leerExcel(String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora, ArchivosExcelHoja... archivos) throws ArchivoException {
		return leerExcel(nombreArchivo, file, tipoClase, idUsuario, bitacora, null, archivos);
	}
	
	public  List<T> leerExcel(String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, Validador<T> validador, ArchivosExcelHoja... archivos) throws ArchivoException {
		return leerExcel(nombreArchivo, file, tipoClase, idUsuario, null, validador, archivos);
	}
	
	public  List<T> leerExcel(String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, ArchivosExcelHoja... archivos) throws ArchivoException {
		return leerExcel(nombreArchivo, file, tipoClase, idUsuario, null, null, archivos);
	}
	
	@SuppressWarnings("unchecked")
	public  List<T> leerExcel(String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora, Validador<T> validador, ArchivosExcelHoja... archivos) throws ArchivoException {
		log.debug("Leyendo archivo excel...");
		
		try {

			List<ArchivoCargado> archivosList = (List<ArchivoCargado>) archivosManejador.findByProperty("nombreArchivo", nombreArchivo, ArchivoCargado.class);
			if (!archivosList.isEmpty()) {
				throw new ArchivoException("El archivo "+nombreArchivo+" ya ha sido cargado en sistema.");
			}
			
			boolean bit = false;
			if (bitacora == null) {
				bit = true;
				bitacora = new BitacoraCargaArchivo();
			}
	
			ArchivoXlsHoja conf = obtenerConfiguracion(archivos[0]);
			ArchivoCargado cargaArchivo = archivosManejador.guardarCargaArchivo(nombreArchivo, 0L, 0L, conf.getIdArchivo(), idUsuario);
			
			List<T> contenidoList = new ArrayList<T>();
			HSSFWorkbook workbook = new HSSFWorkbook(file);
			for (int i = 0; i < archivos.length; i++) {
				
				if(i > 0) {
					conf = obtenerConfiguracion(archivos[i]);
				}
				
				HSSFSheet sheet = workbook.getSheet(conf.getTitulo());
				if (sheet == null) {
					throw new ArchivoException("La hoja con titulo "+conf.getTitulo()+" no fue encontrada en el archivo, verificar la plantilla.");
				}
				
				Iterator<Row> rows = sheet.rowIterator();			 
				String[] lista = conf.getContenido().split(ArchivoConstantes.SEPARADOR_LAYOUT);

				int contFilas = 1;
				while (rows.hasNext()) {
					try {
						HSSFRow row = (HSSFRow) rows.next();
						//Validar plantilla, a traves de los titulos de sus columnas
						if (contFilas == conf.getNumFilasEncabezado()) {
							validarPlantilla(conf,row);
						} else if (contFilas-1 >= conf.getNumFilasEncabezado()) { //Lectura de celdas
							T pojo = leerFila(contFilas, row, workbook.getCreationHelper().createFormulaEvaluator(),lista, contenidoList, tipoClase, validador);
							contenidoList.add(pojo);
							bitacora.sumarExito();
						}
						
					} catch (ArchivoException e) {
						bitacora.agregarMensajeError(e, "Fila " + contFilas);
					} catch (ValidationException e) {
						bitacora.agregarMensajeError(e, "Fila " + contFilas);
					} catch (Exception e) {
						e.printStackTrace();
						bitacora.agregarMensajeError(e, "Fila " + contFilas);
					} finally {
						contFilas++;
					}
				}
			}
			
			
			if (bit) {
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			}
			
			return contenidoList;
		
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al leer archivo excel.");
		}
	}
	
	private ArchivoXlsHoja obtenerConfiguracion(ArchivosExcelHoja archivo) {
		ArchivoXlsHoja conf = null;
		for (ArchivoXlsHoja item : hojasList) {
			if (archivo.getArchivo().getNombreArchivo().equals(item.getNombreArchivo()) && archivo.getTitulo().equals(item.getTitulo())) {
				conf = item;
				break;
			}
			
		}
		return conf;
	}
	
	private void validarPlantilla(ArchivoXlsHoja hoja, HSSFRow row) throws ArchivoException {
		try {
			String encabezado = hoja.getEncabezado();
			
			if (StringUtils.isBlank(encabezado)) {
				throw new ArchivoException("La plantilla no corresponte con la original");
			}
			String[] titulos = encabezado.split(ArchivoConstantes.SEPARADOR_LAYOUT);
			for (int cn = 0; cn < hoja.getColumnas(); cn++) {				
				
				Cell celda = row.getCell(cn);
				String tituloColumna = null;
				if (HSSFCell.CELL_TYPE_STRING == celda.getCellType()) {
					tituloColumna = celda.getRichStringCellValue().getString();
				}
				if (tituloColumna == null || !titulos[cn].equals(tituloColumna)) {
					throw new ArchivoException("La plantilla no corresponte con la original");
				}
				
			}
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al validar plantilla");
		}
	}
	
	private T leerFila(int contFilas, HSSFRow row, FormulaEvaluator evaluator,String[] lista,List<T> contenidoList, Class<T> tipoClase, Validador<T> validador) throws ValidationException, ArchivoException {
		try {
			T pojo = null;
			
			//Lectura de celdas
				 pojo = tipoClase.newInstance();
				 for(int cn=0; cn < row.getLastCellNum(); cn++) {
					 Cell celda = row.getCell(cn);
					 if (celda != null) {
						 if (lista.length > cn) {
							 String atributo = lista[cn];
							 if (StringUtils.isNotBlank(atributo)) {
								 asignarValorCeldaExcel(pojo,atributo, (HSSFCell) celda,evaluator);
							 }
						 }
					 }
				 }
				
				if (validador == null) {
					validador = new Validador<T>();
				}
				
				
			    if(pojo instanceof RenovacionesSegurosBean){
			    	validador.aplicarValidacionesNegocio(pojo);
			    }else{
			    	validador.aplicarValidacionesTipoDato(pojo);
					validador.aplicarValidacionesNegocio(pojo);
			    }
				
			return pojo;
			
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al leer Fila "+contFilas);
		}
	}
	
	
	
	/**
	 * 
	 * @param pojo
	 * @param atributo
	 * @param celda
	 * @throws ArchivoException
	 */
	private void asignarValorCeldaExcel(T pojo, String atributo, HSSFCell celda, FormulaEvaluator evaluator) throws ArchivoException {
		try {
			
			 Class<?> type = Reflex.getTypeField(pojo, atributo);
			 
			 switch(celda.getCellType()) {
			 	case HSSFCell.CELL_TYPE_STRING:
			 		
			 		String valor = celda.getRichStringCellValue().getString();
					 if(String.class.equals(type)) {
						 
						 Reflex.setRMth(pojo, atributo, valor );
						 
					 } else if (StringUtils.isNumeric(valor)) {
						 
						 if(!valor.isEmpty()) {
							 asignarValorNumericoAPojo(pojo, atributo, Double.valueOf(valor));
						 }
					 }
					 break;
					 
			 	case HSSFCell.CELL_TYPE_NUMERIC: 
				
					if (HSSFDateUtil.isCellDateFormatted(celda)) {
						Reflex.setRMth(pojo,atributo, celda.getDateCellValue());
					} else {
						asignarValorNumericoAPojo(pojo, atributo, celda.getNumericCellValue());
					}
					break;
			 	case HSSFCell.CELL_TYPE_FORMULA:
			 		CellValue cellValue = evaluator.evaluate(celda);
			 		 String valorFormula = cellValue.getStringValue();
					 if(String.class.equals(type)) {
						 
						 Reflex.setRMth(pojo, atributo, valorFormula );
						 
					 } else if (StringUtils.isNumeric(valorFormula)) {
						 
						 asignarValorNumericoAPojo(pojo, atributo, Double.valueOf(valorFormula));
						 
					 }
			 		
			 		break;
			 	case HSSFCell.CELL_TYPE_BOOLEAN:
			 		
			 		Reflex.setRMth(pojo,atributo, celda.getBooleanCellValue());
			 		break;
			 					 		
			 	case HSSFCell.CELL_TYPE_ERROR:
			 		
			 		throw new ArchivoException(atributo+ SEPARADOR +"La celda contiene un error");
			 		
			}
		} catch (Exception e) {
			throw new ArchivoException(e,atributo+ SEPARADOR +"Error al asignar valor de celda");
		}
	}
	
	private void asignarValorNumericoAPojo(T pojo, String atributo, Double cellValue)  throws ArchivoException {
		try {
			BigDecimal valor = new BigDecimal(cellValue);					
			Class<?> type = Reflex.getTypeField(pojo, atributo);
			
			if (type == null) {
				throw new ArchivoException(atributo+ SEPARADOR +"Error de configuracion el atributo no fue encontrato en "+pojo.getClass().getSimpleName());
			}
			
			if(Long.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.longValue() );	
			} else if(Integer.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.intValue() );
			} else if(Short.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.shortValue() );					
			} else if(Float.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.floatValue() );					
			} else if(Double.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.doubleValue() );					
			} else if(String.class.equals(type)) {
				Reflex.setRMth(pojo,atributo, valor.toString() );	
			} else {
				throw new ArchivoException(atributo+ SEPARADOR +"Tipos de datos incompatibles entre pojo y excel: "+type.getName() +" vs "+"CELL_TYPE_STRING");
			}
		} catch (Exception e) {
			throw new ArchivoException(e,atributo+ SEPARADOR +"Error al asignar valor de celda");
		}
		
	}
	
	
	
	
	
	
	/*************SE REALIZAR IMPLEMENTACION PARTICULAR PARA LECTURA DE PAGO COMISIONES POR DHERNANDEZ *******************/


	@SuppressWarnings("unchecked")
	public  List<T> leerExcelComision(ArchivosExcelHoja archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora, Validador<T> validador) throws ArchivoException {
		log.debug("Leyendo archivo excel...");
		
		try {

			ArchivoXlsHoja conf = obtenerConfiguracion(archivo);
			
			boolean bit = false;
			if (bitacora == null) {
				bit = true;
				bitacora = new BitacoraCargaArchivo();
			}
			
			
			List<ArchivoCargado> archivosList = (List<ArchivoCargado>) archivosManejador.findByProperty("nombreArchivo", nombreArchivo, ArchivoCargado.class);
			if (!archivosList.isEmpty()) {
				throw new ArchivoException("El archivo "+nombreArchivo+" ya ha sido cargado en sistema.");
			}
			
			ArchivoCargado cargaArchivo = archivosManejador.guardarCargaArchivo(nombreArchivo, 0L, 0L, conf.getIdArchivo(), idUsuario);
			
			HSSFWorkbook workbook = new HSSFWorkbook(file);
			HSSFSheet sheet = workbook.getSheet(conf.getTitulo());
			if (sheet == null) {
			   sheet = workbook.getSheetAt(0);
			}
			Iterator<Row> rows = sheet.rowIterator();			 
			String[] lista = conf.getContenido().split(ArchivoConstantes.SEPARADOR_LAYOUT);
			List<T> contenidoList = new ArrayList<T>();

			int contFilas = 1;
			while (rows.hasNext()) {
				try {
					HSSFRow row = (HSSFRow) rows.next();
					//Validar plantilla, a traves de los titulos de sus columnas
					if (contFilas == conf.getNumFilasEncabezado()) {	
						validarPlantilla(conf,row);
					} else if (contFilas-1 >= conf.getNumFilasEncabezado()) { //Lectura de celdas
						T pojo = leerFilaPagoComisionista(contFilas, row,workbook.getCreationHelper().createFormulaEvaluator(), lista, contenidoList, tipoClase, validador);
						contenidoList.add(pojo);
						bitacora.sumarExito();
					}
					
				} catch (ArchivoException e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} catch (ValidationException e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} catch (Exception e) {
					e.printStackTrace();
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
//					handlerError(cargaArchivo, contFilas, e, bitacora);
				} finally {
					contFilas++;
				}
			}	
			
			if (bit) {
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			}
			
			return contenidoList;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al leer archivo excel.");
		}
	}	
	
	
	
	
	/*************SE REALIZAR IMPLEMENTACION PARTICULAR PARA LECTURA DE COBRANZA POR DHERNANDEZ *******************/


	@SuppressWarnings("unchecked")
	public  List<T> leerExcelCobranza(ArchivosExcelHoja archivo, String nombreArchivo, InputStream file, Class<T> tipoClase, Long idUsuario, BitacoraCargaArchivo bitacora, Validador<T> validador) throws ArchivoException {
		log.debug("Leyendo archivo excel...");
		
		try {

			ArchivoXlsHoja conf = obtenerConfiguracion(archivo);
			
			boolean bit = false;
			if (bitacora == null) {
				bit = true;
				bitacora = new BitacoraCargaArchivo();
			}
			
			
			List<ArchivoCargado> archivosList = (List<ArchivoCargado>) archivosManejador.findByProperty("nombreArchivo", nombreArchivo, ArchivoCargado.class);
			if (!archivosList.isEmpty()) {
				throw new ArchivoException("El archivo "+nombreArchivo+" ya ha sido cargado en sistema.");
			}
			
			ArchivoCargado cargaArchivo = archivosManejador.guardarCargaArchivo(nombreArchivo, 0L, 0L, conf.getIdArchivo(), idUsuario);
			
			HSSFWorkbook workbook = new HSSFWorkbook(file);
			HSSFSheet sheet = workbook.getSheet(conf.getTitulo());
			if (sheet == null) {
			   sheet = workbook.getSheetAt(0);
			}
			Iterator<Row> rows = sheet.rowIterator();			 
			String[] lista = conf.getContenido().split(ArchivoConstantes.SEPARADOR_LAYOUT);
			List<T> contenidoList = new ArrayList<T>();

			int contFilas = 1;
			while (rows.hasNext()) {
				try {
					HSSFRow row = (HSSFRow) rows.next();
					//Validar plantilla, a traves de los titulos de sus columnas
					if (contFilas == conf.getNumFilasEncabezado()) {	
						validarPlantilla(conf,row);
					} else if (contFilas-1 >= conf.getNumFilasEncabezado()) { //Lectura de celdas
						T pojo = leerFilaCobranza(contFilas, row,workbook.getCreationHelper().createFormulaEvaluator(), lista, contenidoList, tipoClase, validador);
						contenidoList.add(pojo);
						bitacora.sumarExito();
					}
					
				} catch (ArchivoException e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} catch (ValidationException e) {
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
				} catch (Exception e) {
					e.printStackTrace();
					bitacora.agregarMensajeError(e, "Fila " + contFilas);
//					handlerError(cargaArchivo, contFilas, e, bitacora);
				} finally {
					contFilas++;
				}
			}	
			
			if (bit) {
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			}
			
			return contenidoList;
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al leer archivo excel.");
		}
	}	
	
	
	
	private T leerFilaPagoComisionista(int contFilas, HSSFRow row, FormulaEvaluator evaluator,String[] lista,List<T> contenidoList, Class<T> tipoClase, Validador<T> validador) throws ValidationException, ArchivoException {
		try {
			T pojo = null;
			
			//Lectura de celdas
				 pojo = tipoClase.newInstance();
				 for(int cn=0; cn < row.getLastCellNum(); cn++) {
					 Cell celda = row.getCell(cn);
					 if (celda != null) {
						 if (lista.length > cn) {
							 String atributo = lista[cn];
							 if (StringUtils.isNotBlank(atributo)) {
								 asignarValorCeldaExcel(pojo,atributo, (HSSFCell) celda,evaluator);
							 }
						 }
					 }
				 }
				
				if (validador == null) {
					validador = new Validador<T>();
				}
				validador.aplicarValidacionesTipoDato(pojo);
				validador.aplicarValidacionesNegocio(pojo);
				
			return pojo;
			
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al leer Fila "+contFilas);
		}
	}

	
	private T leerFilaCobranza(int contFilas, HSSFRow row, FormulaEvaluator evaluator,String[] lista,List<T> contenidoList, Class<T> tipoClase, Validador<T> validador) throws ValidationException, ArchivoException {
		try {
			T pojo = null;
			
			//Lectura de celdas
				 pojo = tipoClase.newInstance();
				 for(int cn=0; cn < row.getLastCellNum(); cn++) {
					 Cell celda = row.getCell(cn);
					 if (celda != null) {
						 if (lista.length > cn) {
							 String atributo = lista[cn];
							 if (StringUtils.isNotBlank(atributo)) {
								 asignarValorCeldaExcel(pojo,atributo, (HSSFCell) celda,evaluator);
							 }
						 }
					 }
				 }
				
				if (validador == null) {
					validador = new Validador<T>();
				}
				validador.aplicarValidacionesTipoDato(pojo);
				validador.aplicarValidacionesNegocio(pojo);
				
			return pojo;
			
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw e;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al leer Fila "+contFilas);
		}
	}
	
	
	
}
