package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.beans.procesos.cobros.DomiciliadoBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.xls.GenerarExcel;

public class CargaCobroXLS extends GenerarExcel {
		private static final long serialVersionUID = 1L;

		List<DomiciliadoBean> cobrosDom;			
		
		public CargaCobroXLS(List<DomiciliadoBean> cobrosDom) {
			super();
			this.cobrosDom = cobrosDom;
			this.setContCol(9);
			this.setSubirRespons(true);
		}
	 

		private void generarEncabezadoDetalle(){
			dataRow = sheet.createRow(0);
			crearCeldas(getContCol(),1);
			dataRow.getCell(0).setCellValue(new HSSFRichTextString("FECHA LIQUIDACION"));
			dataRow.getCell(1).setCellValue(new HSSFRichTextString("REFERENCIA"));
			dataRow.getCell(2).setCellValue(new HSSFRichTextString("CLIENTE"));
			dataRow.getCell(3).setCellValue(new HSSFRichTextString("IMPORTE"));
			dataRow.getCell(4).setCellValue(new HSSFRichTextString("CAUSA DEVOLUCION"));
			dataRow.getCell(5).setCellValue(new HSSFRichTextString("DESCRIPCION DEVOLUCION"));
			dataRow.getCell(6).setCellValue(new HSSFRichTextString("TIPO CUENTA"));			
			dataRow.getCell(7).setCellValue(new HSSFRichTextString("BANCO"));
			dataRow.getCell(8).setCellValue(new HSSFRichTextString("CLABE")); 
			
		}

		@Override
		public void generarGrid() throws FinanMadridException {
			int columnas = 9;
			
			try {
				generarEncabezadoDetalle();
				if(cobrosDom.size() > 0){
					int index = 1;								
					for (DomiciliadoBean cobroDom : cobrosDom) {
						dataRow = sheet.createRow(index);
						crearCeldas(columnas,3);												
						dataRow.getCell(0).setCellValue(new HSSFRichTextString(cobroDom.getFechaLiquidacion().toString()));
						dataRow.getCell(1).setCellValue(new HSSFRichTextString(cobroDom.getReferenciaUnica()));						
						dataRow.getCell(2).setCellValue(new HSSFRichTextString(cobroDom.getNombre()   ));											
						dataRow.getCell(3).setCellStyle(styleFloatDouble);
						Double d = new Double(cobroDom.getImporte());													
						dataRow.getCell(3).setCellValue(d/100);
						dataRow.getCell(4).setCellValue(new HSSFRichTextString(cobroDom.getCveDevolucion()));						
						dataRow.getCell(5).setCellValue(new HSSFRichTextString(cobroDom.getDescDevolucion()));
						dataRow.getCell(6).setCellValue(new HSSFRichTextString(cobroDom.getCveTipoCta()));
						dataRow.getCell(7).setCellValue(new HSSFRichTextString(cobroDom.getIdBanco()));
						dataRow.getCell(8).setCellValue(new HSSFRichTextString(cobroDom.getNumCuenta()));		 					 											
						index++;
					}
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
				
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("Error al generar formato Excel.");
			}
		}

}
