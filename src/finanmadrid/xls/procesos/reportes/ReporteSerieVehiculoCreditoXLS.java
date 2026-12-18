package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReporteSerieVehiculoCredito;
import finanmadrid.xls.GenerarExcel;

public class ReporteSerieVehiculoCreditoXLS extends GenerarExcel {

	private List<SqlReporteSerieVehiculoCredito> lista;

	public ReporteSerieVehiculoCreditoXLS(List<SqlReporteSerieVehiculoCredito> lista) {
		super(true, 5);
		this.lista = lista;
	}


	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(), 1);
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SOLICITUD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SERIE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA INICIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA FIN"));

	}

	
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!lista.isEmpty()) {
				int index = 1;	
				for (SqlReporteSerieVehiculoCredito registro : lista) {						
			
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol());
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIdProsOper().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getSerie()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFechaInicioContrato()));
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getFechaFinContrato());
					
					index++;
				}
			
				for (int i = 0; i < getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte XLS ReporteSerieVehiculoCreditoXLS");
		}

	}

}
