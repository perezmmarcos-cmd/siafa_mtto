package finanmadrid.xls.procesos.facturas;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlPrevioFacturacion;
import finanmadrid.xls.GenerarExcel;

public class PrevioFacturacionXLS extends GenerarExcel {

	private List<SqlPrevioFacturacion> list;
	
	public PrevioFacturacionXLS (List<SqlPrevioFacturacion> list) {
		this.list = list;
		this.setContCol(11);
		this.setSubirRespons(true);
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ID FACTURA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO FACTURA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FOLIO FACTURA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA EXIGIBILIDAD")); 
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NUMERO CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NUMERO RECIBO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONCEPTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IMPORTE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("STATUS"));

		
	}	
	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			int columnas = 11;
			//sheet.setColumnWidth( (short)1, (short)2500000);
			generarEncabezado();
			
			if(!list.isEmpty()){
				int index = 1;				
				HSSFCellStyle estilo ;
				for (SqlPrevioFacturacion registro : list) {
					dataRow = sheet.createRow(index);
					crearCeldas(columnas,3);
					int col = 0;
					//ID FACTURA
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(registro.getId().getIdFactura());
					
					//TIPO FACTURA
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoFactura()));
					
					//FOLIO FACTURA
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					if(registro.getFolioFactura() != null){
						dataRow.getCell(col++).setCellValue(registro.getFolioFactura());						
					}
					else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					
					//FECHA EXIGIBILIDAD
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFechaExigibilidad()));
					
					//NUMERO CONTRATO
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(registro.getId().getNumeroContrato());
					
					//NUMERO RECIBO
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getId().getNumeroRecibo() != null){
						dataRow.getCell(col++).setCellValue(registro.getId().getNumeroRecibo());
					}
					else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));						
					}
					
					
					//CONCEPTO
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getId().getConcepto()));//String
					
					//IMPORTE
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getImporte());//double
					
					//IVA
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIva());//double
					
					//NOMBRE
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombre()));//String
						
					//STATUS
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getStatus()));//String
					
					index++;
				}
				for (int i = 0; i < columnas; i++) {				
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar XLS Previo Facturación");
		}
		
	}

}
