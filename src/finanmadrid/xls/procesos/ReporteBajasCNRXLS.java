package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;
import finanmadrid.xls.GenerarExcel;

public class ReporteBajasCNRXLS extends GenerarExcel {
	private List <BajasBIBM> list;
	
	public ReporteBajasCNRXLS(List <BajasBIBM> list, boolean subirRespons, int contCol){
		super(subirRespons, contCol);
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("FOLIO DEL CONTRATO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("TIPO DE CREDITO"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("FECHA BAJA"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("TIPO BAJA DE CREDITO"));
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("MONTO DE QUITAS Y CONDONACIONES"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("MONTO DE BONIFICACIONES Y DESCUENTOS"));		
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
		for (BajasBIBM registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
				
				dataRow.getCell((int)0).setCellStyle(style19);
				dataRow.getCell((int)0).setCellValue(new HSSFRichTextString((registro.getFolioContrato()==null)?"":registro.getFolioContrato()+""));

				dataRow.getCell((int)1).setCellStyle(style19);
				dataRow.getCell((int)1).setCellValue(new HSSFRichTextString((registro.getTipoCredito()==null)?"":registro.getTipoCredito()+""));

				dataRow.getCell((int)2).setCellStyle(style19);
				dataRow.getCell((int)2).setCellValue(new HSSFRichTextString((registro.getFechaBaja()==null)?"":registro.getFechaBaja()));
				
				dataRow.getCell((int)3).setCellStyle(style19);
				dataRow.getCell((int)3).setCellValue(new HSSFRichTextString((registro.getTipoBajaCredito()==null)?"":registro.getTipoBajaCredito()+""));
				
				dataRow.getCell((int)4).setCellStyle(style19);
				dataRow.getCell((int)4).setCellValue(new HSSFRichTextString((registro.getMontoCqc()==null)?"":registro.getMontoCqc()+""));
				
				dataRow.getCell((int)5).setCellStyle(style19);
				dataRow.getCell((int)5).setCellValue(new HSSFRichTextString((registro.getMontoBd()==null)?"":registro.getMontoBd()+""));				
				
			}
		
					
			sheet.autoSizeColumn((int)0);
			sheet.autoSizeColumn((int)1);
			sheet.autoSizeColumn((int)2);
			sheet.autoSizeColumn((int)3);
			sheet.autoSizeColumn((int)4);
			sheet.autoSizeColumn((int)5);
			
		}
	
}
