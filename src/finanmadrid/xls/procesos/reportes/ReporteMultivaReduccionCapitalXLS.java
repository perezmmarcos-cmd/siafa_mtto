package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteMultivaPagosCuota;
import finanmadrid.xls.GenerarExcel;

public class ReporteMultivaReduccionCapitalXLS extends GenerarExcel {

	
	private List <ReporteMultivaPagosCuota> list;

	public ReporteMultivaReduccionCapitalXLS (List <ReporteMultivaPagosCuota> list){
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CREDITO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("FECHA_PAGO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("MONTO_PAGO"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("CUENTA"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("CUOTA"));
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		int index = 0;
		int columnas = 5;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReporteMultivaPagosCuota registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
			
				dataRow.getCell(0).setCellStyle(style19);
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getIdCredito()==null)?"":registro.getIdCredito()));
				
				dataRow.getCell(1).setCellStyle(style19);
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getFechaPago()==null)?"":registro.getFechaPago()));
				
				dataRow.getCell(2).setCellStyle(style19);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getMontoPago()==null)?"":registro.getMontoPago()));
				
				dataRow.getCell(3).setCellStyle(style19);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getCuenta()==null)?"":registro.getCuenta()));
				
				dataRow.getCell(4).setCellStyle(style19);
				dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getCuota()==null)?"":registro.getCuota()));
				
			}
					
			sheet.autoSizeColumn(0);
			sheet.autoSizeColumn(1);
			sheet.autoSizeColumn(2);
			sheet.autoSizeColumn(3);
			sheet.autoSizeColumn(4);
		
	}

}
