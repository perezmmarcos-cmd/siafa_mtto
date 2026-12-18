/**
 * 
 * 
 * @file
 * @author jesusechn
 * 
 */

package org.fmm.archivos.excel;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.EstilosExcel.EFPlantillas;

import sun.misc.FloatingDecimal;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Reflex;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 * @version 16/07/2015 - version inicial
 *
 */
public class GeneradorExcelHoja {
	private static final Log log = LogFactory.getLog(GeneradorExcelHoja.class);
	
	private Map<Class<?>,HSSFCellStyle> estilosMap = new HashMap<Class<?>, HSSFCellStyle>();
	
	/**
	 * 
	 * @param reporteXlsHoja
	 * @param wb
	 * @throws FinanMadridException
	 */
	protected void generarHoja(String titulo, List<?> contenidoList,String encabezado, String contenido,Integer numColumnas, Integer filasEncabezado, Long idPlantilla, HSSFWorkbook wb) throws ArchivoException {
		HSSFSheet hoja = wb.createSheet(titulo);
		generarEncabezado(encabezado, idPlantilla, hoja, wb);
		generarContenido(contenidoList, contenido, filasEncabezado,idPlantilla, hoja, wb);
		ajustarColumna(hoja, 0, numColumnas);
	}

	/**
	 * 
	 * @param reporte
	 * @param hoja
	 * @param wb
	 */
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {
		generarEncabezado(encabezado, idPlantilla, hoja, wb, 0);
	}
	
	
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb, int fila) throws ArchivoException {
		log.debug("Generando encabezado de reporte...");
		try {
			HSSFRow dataRow = hoja.createRow(fila);
			HSSFCell celda = null;
			String[] encabezadoArray = encabezado.split("\\|"); 			
			HSSFCellStyle estiloEncabezado = EstilosExcel.getEstiloEncabezado(wb,EFPlantillas.getById(idPlantilla).getEstiloEncabezado());
			for (int col = 0; col < encabezadoArray.length; col++) {
				celda = crearCelda(estiloEncabezado, dataRow,col);
				celda.setCellValue(new HSSFRichTextString(encabezadoArray[col]));
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar encabezado de reporte Excel");
		}
	}
	
	/**
	 * 
	 * @param reporte
	 * @param hoja
	 * @param wb
	 * @throws FinanMadridException
	 */
	protected void generarContenido(List<?> contenidoList,String contenido, Integer filasEncabezado, Long idPlantilla,HSSFSheet hoja,HSSFWorkbook wb) throws ArchivoException {
		log.debug("Generando contenido de reporte...");
		HSSFRow fila = null;
		HSSFCell celda = null;
		try {
			if (contenidoList!= null && !contenidoList.isEmpty()) {
//				obtenerEstilosColumnas(contenidoList, contenido, idPlantilla, wb);
				int index = filasEncabezado;								
				for (Object registro : contenidoList) {		
					if (registro != null) {
						fila = hoja.createRow(index);									
						Integer col = 0;				
						String[] lista = contenido.split("\\|");
						for (String atributo : lista) {		
							if (!Str.esVacio(atributo)) {
								
								Object valorCelda =  Reflex.getRMth(registro, atributo);
								if (valorCelda != null) {
	//								celda = crearCelda(estilosMap.get(valorCelda.getClass()),fila,col);							
									celda = crearCelda(obtenerEstilo(valorCelda, idPlantilla, wb),fila,col);
									if (valorCelda instanceof String) {
										celda.setCellValue(new HSSFRichTextString((String) valorCelda));
									} else if (valorCelda instanceof Double) { 
										celda.setCellValue((Double) valorCelda);
									} else if (valorCelda instanceof Integer) {
										celda.setCellValue((Integer) valorCelda);
									} else if (valorCelda instanceof Long) {
										celda.setCellValue((Long) valorCelda);
									} else if (valorCelda instanceof Date) {
										celda.setCellValue((Date) valorCelda);
									} else if (valorCelda instanceof Float) {
										Float valorFloat = (Float) valorCelda;
										Double valorDouble = new FloatingDecimal(valorFloat).doubleValue();
										celda.setCellValue((Double) valorDouble);
									} else {
										celda.setCellValue(new HSSFRichTextString((String) valorCelda.toString()));
									}
								}
							}
							col++;
						}
						index++;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar contenido de reporte Excel");
		}
		
	}
	
	
	
	private HSSFCellStyle obtenerEstilo(Object valorCelda, Long idPlantilla,HSSFWorkbook wb) throws ArchivoException {		
		try {	
			HSSFCellStyle estilo = null;
			if (valorCelda != null) {
				estilo = estilosMap.get(valorCelda.getClass());
				if (estilo == null) {
					estilo = EstilosExcel.getEstiloContenido(wb,EFPlantillas.getById(idPlantilla).getEstiloContenido(), valorCelda);
					estilosMap.put(valorCelda.getClass(),estilo);
				}
			}
			return estilo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar estilos de contenido");
		}
	}
	/**
	 * 
	 * @param hSSFCellStyle
	 * @param fila
	 * @param indice
	 * @return
	 */
	protected HSSFCell crearCelda(HSSFCellStyle hSSFCellStyle,HSSFRow fila,int indice){
		HSSFCell cell = fila.createCell(indice);
		cell.setCellStyle(hSSFCellStyle);
		return cell;
	}

	/**
	 * 
	 * @param hSSFCellStyle
	 * @param fila
	 * @param numCols
	 */
	protected void crearCeldas(HSSFCellStyle hSSFCellStyle, HSSFRow fila,int numCols){
		for (int i = 0; i < numCols; i++) {
			HSSFCell cell = fila.createCell(i);
			cell.setCellStyle(hSSFCellStyle);
		}
	}

	
	/**
	 * Crea un conjunto de celdas, partiendo des de la columna indicada en el parametro indice
	 * 
	 * @param eFTipoEstilo
	 * @param fila
	 * @param numCols
	 * @param indice
	 */
	protected void crearCeldas(HSSFCellStyle hSSFCellStyle, HSSFRow fila, int indice,int numCols){
		for (int i = indice; i < indice + numCols; i++) {
			HSSFCell cell = fila.createCell(i);
			cell.setCellStyle(hSSFCellStyle);
		}
	}
	
	/**
	 * 
	 * @param hoja
	 * @param indice
	 */
	protected void ajustarColumna(HSSFSheet hoja, int indice){
		hoja.autoSizeColumn(indice);
	}
	
	/**
	 * 
	 * @param hoja
	 * @param indice
	 * @param numCols
	 */
	protected void ajustarColumna(HSSFSheet hoja, int indice,int numCols){
		for (int i = indice; i < numCols; i++) {
			hoja.autoSizeColumn(i,true);
		}
	}
}
