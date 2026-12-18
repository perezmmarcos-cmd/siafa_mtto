package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReestructuraBIBM;
import finanmadrid.xls.GenerarExcel;

public class ReporteReestructurasCNRXLS extends GenerarExcel {
	private List <ReestructuraBIBM> list;
	
	public ReporteReestructurasCNRXLS(List <ReestructuraBIBM> list,boolean subirRespons, int contCol){
		super(subirRespons, contCol);
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("FOLIO DEL CREDITO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("FECHA DE REESTRUCTURA DEL CREDITO"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("TIPO REESTRUCTURA"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("MONTO QUITAS, CONDONACIONES"));
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("MONTO BONIFICACIONES Y DESCUENTOS"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("MONTO REESTRUCTURA"));
		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("FOLIO NUEVO CREDITO"));
	}
	
	@Override
	public void generarGrid() throws FinanMadridException{
		int index=0;
		int columnas=7;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReestructuraBIBM registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
				
				dataRow.getCell((int)0).setCellStyle(style19);
				dataRow.getCell((int)0).setCellValue(new HSSFRichTextString((registro.getFolioCredito()==null)?"":registro.getFolioCredito()+""));

				dataRow.getCell((int)1).setCellStyle(style19);
				dataRow.getCell((int)1).setCellValue(new HSSFRichTextString((registro.getFechaReestructura()==null)?"":registro.getFechaReestructura()+""));

				dataRow.getCell((int)2).setCellStyle(style19);
				dataRow.getCell((int)2).setCellValue(new HSSFRichTextString((registro.getTipoReestructura()==null)?"":registro.getTipoReestructura()+""));
				
				dataRow.getCell((int)3).setCellStyle(style19);
				dataRow.getCell((int)3).setCellValue(new HSSFRichTextString((registro.getMontoCqc()==null)?"":registro.getMontoCqc()+""));
				
				dataRow.getCell((int)4).setCellStyle(style19);
				dataRow.getCell((int)4).setCellValue(new HSSFRichTextString((registro.getMontoBd()==null)?"":registro.getMontoBd()+""));
				
				dataRow.getCell((int)5).setCellStyle(style19);
				dataRow.getCell((int)5).setCellValue(new HSSFRichTextString((registro.getMontoReestructura()==null)?"":registro.getMontoReestructura()+""));
				
				dataRow.getCell((int)6).setCellStyle(style19);
				dataRow.getCell((int)6).setCellValue(new HSSFRichTextString((registro.getNuevoFolio()==null)?"":registro.getNuevoFolio()+""));				
			}
					
			sheet.autoSizeColumn((int)0);
			sheet.autoSizeColumn((int)1);
			sheet.autoSizeColumn((int)2);
			sheet.autoSizeColumn((int)3);
			sheet.autoSizeColumn((int)4);
			sheet.autoSizeColumn((int)5);
			sheet.autoSizeColumn((int)6);
			
			
		}
	
}
