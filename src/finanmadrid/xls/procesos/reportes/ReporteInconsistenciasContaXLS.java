package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteInconsistenciasConta;
import finanmadrid.xls.GenerarExcel;

public class ReporteInconsistenciasContaXLS extends GenerarExcel {
	private List <ReporteInconsistenciasConta> list;
	
	public ReporteInconsistenciasContaXLS(List <ReporteInconsistenciasConta> list){
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("ID PROPIETARIO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("ID OPER"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("NUMERO RECIBO"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("FECHA EXIGIBILIDAD"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("INTERES"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("PROV INTERES"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("COBRO INTERES"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("COBRO IVA"));
	}
	
	@Override
	public void generarGrid() throws FinanMadridException{
		int index=0;
		int columnas=10;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReporteInconsistenciasConta registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
			
				dataRow.getCell(0).setCellStyle(style19);
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getPropietario()==null)?"":registro.getPropietario()+""));

				dataRow.getCell(1).setCellStyle(styleIntegers);
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getContrato()==null)?"":registro.getContrato()));

				dataRow.getCell(2).setCellStyle(styleIntegers);
				dataRow.getCell(2).setCellValue((registro.getId().getIdOper()==null)?0:registro.getId().getIdOper());
				
				dataRow.getCell(3).setCellStyle(style19);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getEstatus()==null)?"":registro.getEstatus()));
				
				dataRow.getCell(4).setCellStyle(styleIntegers);
				dataRow.getCell(4).setCellValue((registro.getId().getNumeroRecibo()==null)?0:registro.getId().getNumeroRecibo());
				
				dataRow.getCell(5).setCellStyle(style19);
				dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getFechaExigibilidad()==null)?"":registro.getFechaExigibilidad()));
				
				dataRow.getCell(6).setCellStyle(styleFloatDouble);
				dataRow.getCell(6).setCellValue((registro.getInteres()==null)?0.0:registro.getInteres());
				
				dataRow.getCell(7).setCellStyle(styleFloatDouble);
				dataRow.getCell(7).setCellValue((registro.getProvIntereses()==null)?0.0:registro.getProvIntereses());
			
				dataRow.getCell(8).setCellStyle(styleFloatDouble);
				dataRow.getCell(8).setCellValue((registro.getCobroInteres()==null)?0.0:registro.getCobroInteres());
				
				dataRow.getCell(9).setCellStyle(styleFloatDouble);
				dataRow.getCell(9).setCellValue((registro.getCobroIva()!=null)?(registro.getCobroIva()):0.0);
				
			}
					
			sheet.autoSizeColumn((short)0);
			sheet.autoSizeColumn((short)1);
			sheet.autoSizeColumn((short)2);
			sheet.autoSizeColumn((short)3);
			sheet.autoSizeColumn((short)4);
			sheet.autoSizeColumn((short)5);
			sheet.autoSizeColumn((short)6);
			sheet.autoSizeColumn((short)7);
			sheet.autoSizeColumn((short)8);
			sheet.autoSizeColumn((short)9);
		}
	
}
