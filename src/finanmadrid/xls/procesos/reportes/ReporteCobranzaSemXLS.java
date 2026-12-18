package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranzaSem;
import finanmadrid.xls.GenerarExcel;

public class ReporteCobranzaSemXLS extends GenerarExcel {
	private List <ReporteCobranzaSem> list;
	
	public ReporteCobranzaSemXLS(List <ReporteCobranzaSem> list){
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("NUMERO DE CONTRATO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("NOMBRE"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("EXIGIBLE"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("COBROS"));
	}
	
	@Override
	public void generarGrid() throws FinanMadridException{
		int index=0;
		int columnas=6;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReporteCobranzaSem registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
			
				dataRow.getCell(0).setCellStyle(style19);
				dataRow.getCell(0).setCellValue((registro.getId().getContrato()==null)?0:registro.getId().getContrato());

				dataRow.getCell(1).setCellStyle(style19);
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getId().getNombre()==null)?"":registro.getId().getNombre()));

				dataRow.getCell(2).setCellStyle(style19);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getId().getDescripcion()==null)?"":registro.getId().getDescripcion()));
				
				dataRow.getCell(3).setCellStyle(styleIntegers);
				dataRow.getCell(3).setCellValue((registro.getId().getPropietario()==null)?0:registro.getId().getPropietario());
				
				dataRow.getCell(4).setCellStyle(styleFloatDouble);
				dataRow.getCell(4).setCellValue((registro.getExigible()==null)?0:registro.getExigible());
				
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(5).setCellValue((registro.getCobros()==null)?0.0:registro.getCobros());
			}
					
			sheet.autoSizeColumn((short)0);
			sheet.autoSizeColumn((short)1);
			sheet.autoSizeColumn((short)2);
			sheet.autoSizeColumn((short)3);
			sheet.autoSizeColumn((short)4);
			sheet.autoSizeColumn((short)5);
		}
	
}
