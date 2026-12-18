package finanmadrid.xls.contables;

import hildebrando.framework.util.FechaUtil;

import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.EstilosExcel;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstilo;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstiloEncabezado;
import org.fmm.archivos.excel.GeneradorExcelHoja;

import finanmadrid.comun.dominio.Str;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlRptGravadosExentos;

/**
 * 
 * @author amarroqu
 * 
 */
public class RptGravadosExentosXLS extends GeneradorExcelHoja {
	
	private static final int COLUMNAS_FIJAS_INICIO = 5;
	private static final int COLUMNAS_FIJAS_FIN = 3;
	private static final int COLUMNAS_X_MES = 3;
	private Date periodo;
	private int meses = 0;
	
	
	public RptGravadosExentosXLS(Date periodo,Integer meses)  throws FinanMadridException  {
		this.periodo = periodo;
		this.meses = meses;
	}
	
	@Override
	protected void generarHoja(String titulo, List<?> contenidoList,String encabezado, String contenido,Integer numColumnas,Integer filasEncabezados, Long idPlantilla, HSSFWorkbook wb) throws ArchivoException {
		HSSFSheet hoja = wb.createSheet(titulo);
		generarEncabezado(encabezado, idPlantilla, hoja, wb);
		generarContenido(contenidoList, contenido,filasEncabezados, idPlantilla, hoja, wb);
		super.ajustarColumna(hoja, 0,COLUMNAS_FIJAS_INICIO+(meses*COLUMNAS_X_MES)+COLUMNAS_FIJAS_FIN);
	}
	
	@Override
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {
		HSSFCellStyle estiloEncabezado = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_SIN_FONDO_2);
		HSSFCellStyle estiloGris = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_GRIS_2);
		
		HSSFCell celda = null;
		HSSFRow dataRow = hoja.createRow(0);

		int col = 0;		
		
		for (int i = 0; i < COLUMNAS_FIJAS_INICIO; i++) {
			celda = crearCelda(estiloEncabezado, dataRow, col++);
			celda.setCellValue(new HSSFRichTextString(""));						
		}
			
		for (int i = ((meses-1)*-1); i < 1; i++) {
			celda = crearCelda(estiloEncabezado, dataRow, col);
			celda.setCellValue(new HSSFRichTextString(FechaUtil.formateaFechas(i<0?FechaUtil.sumarMeses(periodo, i):periodo, "MMM-yy")));		
			hoja.addMergedRegion(new CellRangeAddress(0,0,col,col+COLUMNAS_X_MES-1));
			col += COLUMNAS_X_MES;
		}
		
		dataRow = hoja.createRow(1);
		col = 0;
		crearCeldas(estiloEncabezado, dataRow,col, COLUMNAS_FIJAS_INICIO);
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO CARTERA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
		
		int non = 0;
		for (int i = 0; i < meses; i++) {
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString("FECHA PERIODO"));	
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString("EXENTO"));
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString("GRAVABLE"));
			non++;
		}
		
		col ++;
		celda = crearCelda(estiloEncabezado, dataRow,col++);
		celda.setCellValue(new HSSFRichTextString("TOTAL EXENTO"));
		celda = crearCelda(estiloEncabezado, dataRow,col++);
		celda.setCellValue(new HSSFRichTextString("TOTAL GRAVABLE"));

	}

	
	@SuppressWarnings("unchecked")
	@Override
	protected void generarContenido(List<?> contenidoList,String contenido, Integer filasEncabezados, Long idPlantilla,HSSFSheet hoja,HSSFWorkbook wb) throws ArchivoException {
		
		HSSFCellStyle estiloGeneral = EstilosExcel.getEstilo(wb, EFTipoEstilo.GENERAL);
		HSSFCellStyle estiloFechaCorta = EstilosExcel.getEstilo(wb, EFTipoEstilo.FECHA_CORTA);
		HSSFCellStyle estiloFlotanteC = EstilosExcel.getEstilo(wb, EFTipoEstilo.FLOTANTE_C);
		
		HSSFRow fila = null;
		HSSFCell celda = null;

		
		try {
				int index = 2;								
				for (SqlRptGravadosExentos registro : (List<SqlRptGravadosExentos>) contenidoList) {
					fila = hoja.createRow(index);					
					
					Integer col = 0;
					
					celda = crearCelda(estiloGeneral,fila,col++);
					if (Str.tieneValor(registro.getPropietario())){
						celda.setCellValue(new HSSFRichTextString(registro.getPropietario()));	
					}
		
					celda = crearCelda(estiloGeneral, fila,col++);
					if (registro.getNumeroContrato() != null) {
						celda.setCellValue(registro.getNumeroContrato());
					}
					celda = crearCelda(estiloGeneral, fila,col++);
					if (Str.tieneValor(registro.getTipoCartera())) {
						celda.setCellValue(new HSSFRichTextString(registro.getTipoCartera()));
					}
					
					celda = crearCelda(estiloFechaCorta, fila,col++);
					if (registro.getFechaActivacion() != null) {
						celda.setCellValue(registro.getFechaActivacion());
					}
					
					celda = crearCelda(estiloGeneral, fila,col++);
					if (Str.tieneValor(registro.getEstatus())) {
						celda.setCellValue(new HSSFRichTextString(registro.getEstatus()));
					}
					
					if (meses > 11) {
						renderMes(fila, col, registro.getT11Exigible(), registro.getT11Exento(), registro.getT11Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 10) {
						renderMes(fila, col, registro.getT10Exigible(), registro.getT10Exento(), registro.getT10Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 9) {
						renderMes(fila, col, registro.getT9Exigible(), registro.getT9Exento(), registro.getT9Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 8) {
						renderMes(fila, col, registro.getT8Exigible(), registro.getT8Exento(), registro.getT8Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 7) {
						renderMes(fila, col, registro.getT7Exigible(), registro.getT7Exento(), registro.getT7Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 6) {
						renderMes(fila, col, registro.getT6Exigible(), registro.getT6Exento(), registro.getT6Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 5) {
						renderMes(fila, col, registro.getT5Exigible(), registro.getT5Exento(), registro.getT5Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 4) {
						renderMes(fila, col, registro.getT4Exigible(), registro.getT4Exento(), registro.getT4Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 3) {
						renderMes(fila, col, registro.getT3Exigible(), registro.getT3Exento(), registro.getT3Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 2) {
						renderMes(fila, col, registro.getT2Exigible(), registro.getT2Exento(), registro.getT2Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 1) {
						renderMes(fila, col, registro.getT1Exigible(), registro.getT1Exento(), registro.getT1Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					if (meses > 0) {
						renderMes(fila, col, registro.getT0Exigible(), registro.getT0Exento(), registro.getT0Gravable(),estiloFechaCorta,estiloFlotanteC);
						col +=COLUMNAS_X_MES;
					}
					
					col++;
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getTotalExento() != null) {
						celda.setCellValue(registro.getTotalExento());
					} 
					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getTotalGravable() != null) {
						celda.setCellValue(registro.getTotalGravable());
					}

					index++;
				}
				
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar XLS Gravados y exentos");
		}
	}
	
	
	private void renderMes(HSSFRow fila, int col, Date exigible, Double exento, Double gravado,HSSFCellStyle estiloFechaCorta, HSSFCellStyle estiloFlotanteC){
		
		HSSFCell celda = null;
		
		celda = crearCelda(estiloFechaCorta, fila,col++);
		if (exigible != null) {
			celda.setCellValue(exigible);
		} 
		
		celda = crearCelda(estiloFlotanteC, fila,col++);
		if (exento != null) {
			celda.setCellValue(exento);
		} 
		
		celda = crearCelda(estiloFlotanteC, fila,col++);
		if (gravado != null) {
			celda.setCellValue(gravado);
		} 
		
	}


	
}
