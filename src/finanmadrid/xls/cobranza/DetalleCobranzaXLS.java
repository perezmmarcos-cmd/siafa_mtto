package finanmadrid.xls.cobranza;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlHistoricoCobranza;
import finanmadrid.xls.GenerarExcel;
public class DetalleCobranzaXLS extends GenerarExcel {

	private List<SqlHistoricoCobranza> detalleCarteraList;

	public DetalleCobranzaXLS(List<SqlHistoricoCobranza> detalleCarteraList) {
		this.detalleCarteraList = detalleCarteraList;
		this.setContCol(5);
		this.setSubirRespons(true);
	}

	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar DetalleCobranzaXLS");
		}
		
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("CARTERA"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("MONTO_ENTRADA"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("NUMERO_IMPAGADOS")); 
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("PERIODO_COBRANZA"));
		
	}

	private int reporte(){
			int temp=0;
			int columnas = 5;
			
				int index = 1;				
				for (int j=1;j<=detalleCarteraList.size();j++) {
					SqlHistoricoCobranza registro = detalleCarteraList.get(j-1);
					if(j==1){
						dataRow = sheet.createRow(index);
						crearCeldas(columnas,1);
						generarEncabezado();
					}
					dataRow = sheet.createRow(j);
					crearCeldas(columnas,3);
					
					if(registro.getCartera() != null){
					dataRow.getCell((int)0).setCellStyle(styleGeneral);
					dataRow.getCell((int)0).setCellValue(new HSSFRichTextString(registro.getCartera()));
					}
					if(registro.getContrato() != null){
					dataRow.getCell((int)1).setCellStyle(styleGeneral);
					dataRow.getCell((int)1).setCellValue(new HSSFRichTextString(registro.getContrato()));
					}
					if(registro.getMontoEntrada() != null){
					dataRow.getCell((int)2).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)2).setCellValue(registro.getMontoEntrada());
					}
					if(registro.getNumeroImpagados() != null){
					dataRow.getCell((int)3).setCellStyle(styleGeneral);
					dataRow.getCell((int)3).setCellValue(registro.getNumeroImpagados());
					}
					if(registro.getPeriodoCobranza() != null){
					dataRow.getCell((int)4).setCellStyle(styleGeneral);
					dataRow.getCell((int)4).setCellValue(registro.getPeriodoCobranza());
					}
					
					temp=j+1;
				}
			
				sheet.autoSizeColumn((int)0);
				sheet.autoSizeColumn((int)1);
				sheet.autoSizeColumn((int)2);
				sheet.autoSizeColumn((int)3);
				sheet.autoSizeColumn((int)4);
				return temp;
				
			
	}

}
