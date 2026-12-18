package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.RptLiquidadosMes;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @version 20140114 Mantenimiento estandarizacion
 * @author AMARROQUIN
 *
 */
public class ReporteLiquidadosMesXLS extends GenerarExcel {

	private List<RptLiquidadosMes> detalles;

	public ReporteLiquidadosMesXLS(List<RptLiquidadosMes> detalles) {
		super(true, 5);
		this.detalles = detalles;
	}


	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(), 1);
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("STATUS DEL CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA DE LIQUIDACION"));

	}

	
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!detalles.isEmpty()) {
				int index = 1;	
				for (RptLiquidadosMes registro : detalles) {						
			
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol());
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getVwClientesProspecto().getRfc()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getVwClientesProspecto().getNombreCompletop()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDescripcion()));
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getFechaLiquidacion());
					
					index++;
				}
			
				for (int i = 0; i < getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte XLS liquidados mes");
		}

	}

}
