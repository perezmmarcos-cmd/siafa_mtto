package finanmadrid.xls.cartera;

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
import finanmadrid.persistencia.pojo.reportes.SqlRptSaldosCartera;

/**
 * 
 * @author amarroqu
 * 
 */
public class RptSaldosCarteraXLS extends GeneradorExcelHoja {
	

	@Override
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {
		
		HSSFCellStyle estiloEncabezado = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_SIN_FONDO_1);
		HSSFCellStyle estiloGris = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_GRIS_1);
		
		int indiceFila = 0;
		HSSFRow fila = hoja.createRow(indiceFila);
		fila.setHeight(Integer.valueOf(250).shortValue());
		
		int col = 0;		
		crearCeldas(estiloEncabezado, fila, col, 3);
		fila.getCell(col++).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE"));
		
		HSSFCell celda = null;
		
		celda = crearCelda(estiloEncabezado, fila, col);
		celda.setCellValue(new HSSFRichTextString("SALDOS AL DIA DEL REPORTE"));		
		hoja.addMergedRegion(new CellRangeAddress(0,0,col,col+4));
		col += 5;

		celda = crearCelda(estiloEncabezado, fila, col);
		celda.setCellValue(new HSSFRichTextString("IMPORTE EXIGIBLES DEL SIGUIENTE MES"));		
		hoja.addMergedRegion(new CellRangeAddress(0,0,col,col+2));
		col += 3;

		crearCeldas(estiloEncabezado, fila, col, 7);
		fila.getCell(col++).setCellValue(new HSSFRichTextString("FECHA LIQUIDACION"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("IMPAGADO MAS ANTIGUO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("RECIBOS IMPAGADOS"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("MESES ATRASO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("PLAZO REMANENTE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("ULTIMO EXIGIBLE"));

		
		indiceFila = 1;
		fila = hoja.createRow(indiceFila);
		fila.setHeight(Integer.valueOf(300).shortValue());
		
		col = 0;
		crearCeldas(estiloEncabezado, fila, col, 3);		
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));

		
		crearCeldas(estiloGris, fila, col, 5);									
		fila.getCell(col++).setCellValue(new HSSFRichTextString("SALDO CAPITAL"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("APERTURA PENDIENTE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("IVA APERTURA PENDIENTE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("INTERES DEVENGADO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("IVA"));
		
		crearCeldas(estiloEncabezado, fila, col, 3);
		fila.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("INTERESES EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("IVA EXIGIBLE"));
		
		crearCeldas(estiloEncabezado, fila, col, 7);
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));
		hoja.addMergedRegion(new CellRangeAddress(0,indiceFila,col,col++));

	}

	@SuppressWarnings("unchecked")
	@Override
	protected void generarContenido(List<?> contenidoList,String contenido, Integer filasEncabezados, Long idPlantilla,HSSFSheet hoja,HSSFWorkbook wb) throws ArchivoException {
		
		HSSFCellStyle estiloGeneral = EstilosExcel.getEstilo(wb, EFTipoEstilo.GENERAL);
		HSSFCellStyle estiloTexto = EstilosExcel.getEstilo(wb, EFTipoEstilo.TEXTO);
		HSSFCellStyle estiloFlotanteC = EstilosExcel.getEstilo(wb, EFTipoEstilo.FLOTANTE_C);
		HSSFCellStyle fechaCorta = EstilosExcel.getEstilo(wb, EFTipoEstilo.FECHA_CORTA);
		
		try {
			HSSFRow fila = null;
			HSSFCell celda = null;
			int indiceFila = 2;
			for (SqlRptSaldosCartera registro : (List<SqlRptSaldosCartera>) contenidoList) {
				fila = hoja.createRow(indiceFila);

				Integer col = 0;

				celda = crearCelda(estiloGeneral, fila, col++);
				if (Str.tieneValor(registro.getPropietario())) {
					celda.setCellValue(new HSSFRichTextString(registro.getPropietario()));
				}

				celda = crearCelda(estiloGeneral, fila, col++);
				if (registro.getNumeroContrato() != null) {
					celda.setCellValue(registro.getNumeroContrato());
				}

				celda = crearCelda(estiloTexto, fila, col++);
				if (Str.tieneValor(registro.getNombreCliente())) {
					celda.setCellValue(new HSSFRichTextString(registro.getNombreCliente()));
				}

				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getSaldoCapital() != null) {
					celda.setCellValue(registro.getSaldoCapital());
				}
				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getComPendiente() != null) {
					celda.setCellValue(registro.getComPendiente());
				}
				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getComPendienteIva() != null) {
					celda.setCellValue(registro.getComPendienteIva());
				}
				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getInteresImpagado() != null) {
					celda.setCellValue(registro.getInteresImpagado());
				}
				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getIvaImpagado() != null) {
					celda.setCellValue(registro.getIvaImpagado());
				}

				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getExCapitalAnticipado() != null) {
					celda.setCellValue(registro.getExCapitalAnticipado());
				}
				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getExInteresAnticipado() != null) {
					celda.setCellValue(registro.getExInteresAnticipado());
				}
				celda = crearCelda(estiloFlotanteC, fila, col++);
				if (registro.getExIvaAnticipado() != null) {
					celda.setCellValue(registro.getExIvaAnticipado());
				}

				celda = crearCelda(fechaCorta, fila, col++);
				if (registro.getFechaLiquidacion() != null) {
					celda.setCellValue(registro.getFechaLiquidacion());
				}
				celda = crearCelda(estiloGeneral, fila, col++);
				if (registro.getEstatusOperativo() != null) {
					celda.setCellValue(registro.getEstatusOperativo());
				}
				celda = crearCelda(fechaCorta, fila, col++);
				if (registro.getFechaVencimientoRia() != null) {
					celda.setCellValue(registro.getFechaVencimientoRia());
				}
				celda = crearCelda(estiloGeneral, fila, col++);
				if (registro.getRecibosImpagados() != null) {
					celda.setCellValue(registro.getRecibosImpagados());
				}
				celda = crearCelda(estiloGeneral, fila, col++);
				if (registro.getMesesAtraso() != null) {
					celda.setCellValue(registro.getMesesAtraso());
				}
				celda = crearCelda(estiloGeneral, fila, col++);
				if (registro.getPlazoRemanente() != null) {
					celda.setCellValue(registro.getPlazoRemanente());
				}
				celda = crearCelda(fechaCorta, fila, col++);
				if (registro.getUltimoExigiblef() != null) {
					celda.setCellValue(registro.getUltimoExigiblef());
				}

				indiceFila++;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar XLS Saldos cartera");
		}
	}
	
	
}
