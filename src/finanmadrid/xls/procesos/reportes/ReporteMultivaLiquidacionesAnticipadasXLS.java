package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteMultivaPagos;
import finanmadrid.xls.GenerarExcel;

public class ReporteMultivaLiquidacionesAnticipadasXLS extends GenerarExcel {

	private List <ReporteMultivaPagos> list;

	public ReporteMultivaLiquidacionesAnticipadasXLS (List <ReporteMultivaPagos> list){
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CREDITO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("FECHA_PAGO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("MONTO_PAGO"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("CUENTA"));
	
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		int index = 0;
		int columnas = 4;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReporteMultivaPagos registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
			
//				dataRow.getCell(0).setCellStyle(style19);
//				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getIdCredito()==null)?"":registro.getIdCredito()));
//				
//				dataRow.getCell(1).setCellStyle(style19);
//				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getFechaPago()==null)?"":registro.getFechaPago()));
//				
//				dataRow.getCell(2).setCellStyle(style19);
//				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getMontoPago()==null)?"":registro.getMontoPago()));
//				
//				dataRow.getCell(3).setCellStyle(style19);
//				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getCuenta()==null)?"":registro.getCuenta()));
				
			}
					
			sheet.autoSizeColumn(0);
			sheet.autoSizeColumn(1);
			sheet.autoSizeColumn(2);
			sheet.autoSizeColumn(3);
		
	}

}
