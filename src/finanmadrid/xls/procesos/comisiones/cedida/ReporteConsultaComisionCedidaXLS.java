package finanmadrid.xls.procesos.comisiones.cedida;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlComisionesOperacion;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author amarroqu
 * 
 */
public class ReporteConsultaComisionCedidaXLS extends GenerarExcel {
	private List<SqlComisionesOperacion> comisiones;
	private static int COLUMNAS = 9;

	public ReporteConsultaComisionCedidaXLS(List<SqlComisionesOperacion> comisiones) {
		super(true, COLUMNAS);
		this.comisiones = comisiones;
	}

	public void generarGrid() throws FinanMadridException {
		try {
			if (comisiones.size() == 0) {
				dataRow = sheet.createRow(0);
				crearCeldas(COLUMNAS, 1);
				generarEncabezadoDetalle();
			}

			int index = 0;
			dataRow = sheet.createRow(index);
			crearCeldas(COLUMNAS, 1);
			generarEncabezadoDetalle();
			for (SqlComisionesOperacion cedida : comisiones) {

				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(COLUMNAS, 3);

				// CONTENIDO
				cell = dataRow.createCell( 0);
				if (!Str.esVacio(cedida.getNumeroContrato())){
					cell.setCellValue(new HSSFRichTextString(cedida.getNumeroContrato()));	
				} else {
					cell.setCellValue(new HSSFRichTextString(""));
				}
				
				
				cell = dataRow.createCell( 1);
				if (cedida.getFechaActivacion() != null){
					cell.setCellValue(new HSSFRichTextString(Decora.getFullName(cedida.getCliente())));	
				} else {
					cell.setCellValue(new HSSFRichTextString(""));
				}
				
				
				cell = dataRow.createCell( 2);
				if (cedida.getCliente() != null){
					cell.setCellValue(new HSSFRichTextString(Decora.getFullName(cedida.getAsesor())));
				} else {
					cell.setCellValue(new HSSFRichTextString(""));
				}
				
				
				cell = dataRow.createCell( 3);
				if (cedida.getAsesor() != null){
					cell.setCellValue(new HSSFRichTextString(Decora.getFullName(cedida.getPrescriptor())));
					
				} else {
					cell.setCellValue(new HSSFRichTextString(""));
				}
				

				cell = dataRow.createCell( 4);
				if (cedida.getPrescriptor() != null){
					cell.setCellValue(new HSSFRichTextString(Parser.shDate(cedida.getFechaActivacion())));
						
				} else {
					cell.setCellValue(new HSSFRichTextString(""));
				}
				

				cell = dataRow.createCell( 5);
				if (cedida.getImporteFinanciado() != null){
					cell.setCellValue(cedida.getImporteFinanciado());	
				} else {
					cell.setCellValue(0.0);
				}

				
				cell = dataRow.createCell( 6);
				cell.setCellStyle(styleFloatDouble);
				if (cedida.getComisionInicial() != null){
					cell.setCellValue(cedida.getComisionInicial());	
				} else {
					cell.setCellValue(0.0);
				}

				
				cell = dataRow.createCell( 7);
				cell.setCellStyle(styleFloatDouble);
				if (cedida.getComisionActual() != null){
					cell.setCellValue(cedida.getComisionActual());	
				} else {
					cell.setCellValue(0.0);
				}
				
				
				cell = dataRow.createCell( 8);
				cell.setCellStyle(styleFloatDouble);
				if (cedida.getImportePagado() != null){
					cell.setCellValue(cedida.getComisionActual());	
				} else {
					cell.setCellValue(0.0);
				}
				
			}

			sheet.autoSizeColumn((short) 0);
			sheet.autoSizeColumn((short) 1);
			sheet.autoSizeColumn((short) 2);
			sheet.autoSizeColumn((short) 3);
			sheet.autoSizeColumn((short) 4);
			sheet.autoSizeColumn((short) 5);
			sheet.autoSizeColumn((short) 6);
			sheet.autoSizeColumn((short) 7);
			sheet.autoSizeColumn((short) 8);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar reporte XLS consulta comisión cedida");
		}
	}

	private void generarEncabezadoDetalle() {
		dataRow.getCell( 0).setCellValue(new HSSFRichTextString("Contrato"));
		dataRow.getCell( 1).setCellValue(new HSSFRichTextString("Nombre de Cliente"));
		dataRow.getCell( 2).setCellValue(new HSSFRichTextString("Asesor"));
		dataRow.getCell( 3).setCellValue(new HSSFRichTextString("Prescriptor"));
		dataRow.getCell( 4).setCellValue(new HSSFRichTextString("Fecha Activacion"));
		dataRow.getCell( 5).setCellValue(new HSSFRichTextString("Importe Financiado"));
		dataRow.getCell( 6).setCellValue(new HSSFRichTextString("Comisión Inicial"));
		dataRow.getCell( 7).setCellValue(new HSSFRichTextString("Comision Actual"));
		dataRow.getCell( 8).setCellValue(new HSSFRichTextString("Importe Pagado"));
	}


}
