package finanmadrid.xls.cobranza;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReportePromesasPagoCobranza;
import finanmadrid.xls.GenerarExcel;

public class ReportePromesasCobranzaXLS extends GenerarExcel {

	private List<SqlReportePromesasPagoCobranza> reportePromesasPagoCobranzaList;

	public ReportePromesasCobranzaXLS(List<SqlReportePromesasPagoCobranza> reportePromesasPagoCobranzaList) {
		this.reportePromesasPagoCobranzaList = reportePromesasPagoCobranzaList;
		this.setContCol(9);
		this.setSubirRespons(true);
	}

	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteAdminCobranzaXLS");
		}
		
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("NOMBRE_CLIENTE"));
		
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("EMPRESA_COBRANZA"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("COBRADOR"));

		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("FECHA_COBRO"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("MONTO_COBRO"));

		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("FECHA_CAPTURA"));
		dataRow.getCell((int)7).setCellValue(new HSSFRichTextString("FECHA_PROMESA"));
		dataRow.getCell((int)8).setCellValue(new HSSFRichTextString("MONTO_PROMESA")); 
	}

	private int reporte(){
			int temp=0;
			int columnas = 9;
			
				int index = 1;				
				for (int j=1;j<=reportePromesasPagoCobranzaList.size();j++) {
					SqlReportePromesasPagoCobranza registro = reportePromesasPagoCobranzaList.get(j-1);
					if(j==1){
						dataRow = sheet.createRow(index);
						crearCeldas(columnas,1);
						generarEncabezado();
					}
					dataRow = sheet.createRow(j);
					crearCeldas(columnas,3);
					
					if(registro.getNumeroContrato() != null){
						dataRow.getCell((int)0).setCellStyle(styleGeneral);
						dataRow.getCell((int)0).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					}
					if(registro.getNombreCliente() != null){
						dataRow.getCell((int)1).setCellStyle(styleGeneral);
						dataRow.getCell((int)1).setCellValue(new HSSFRichTextString(registro.getNombreCliente()));
					}
					
					if(registro.getEmpresaCobranza() != null){
						dataRow.getCell((int)2).setCellStyle(styleGeneral);
						dataRow.getCell((int)2).setCellValue(registro.getEmpresaCobranza());
					}
					if(registro.getCobrador() != null){
						dataRow.getCell((int)3).setCellStyle(styleGeneral);
						dataRow.getCell((int)3).setCellValue(registro.getCobrador());
					}
					

					if(registro.getFechaCobro() != null){
						dataRow.getCell((int)4).setCellStyle(styleDates);
						dataRow.getCell((int)4).setCellValue(registro.getFechaCobro());
					}
					if(registro.getMontoCobro() != null){
						dataRow.getCell((int)5).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)5).setCellValue(registro.getMontoCobro());
					}	
						
					
					if(registro.getFechaCaptura() != null){
						dataRow.getCell((int)6).setCellStyle(styleDates);
						dataRow.getCell((int)6).setCellValue(registro.getFechaCaptura());
					}
					if(registro.getFechaPromesaReal() != null){
						dataRow.getCell((int)7).setCellStyle(styleDates);
						dataRow.getCell((int)7).setCellValue(registro.getFechaPromesaReal());
					}
					if(registro.getMontoPromesaReal()!= null){
						dataRow.getCell((int)8).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)8).setCellValue(registro.getMontoPromesaReal());
					}

					temp=j+1;
				}
			
				sheet.autoSizeColumn((int)0);
				sheet.autoSizeColumn((int)1);
				sheet.autoSizeColumn((int)2);
				sheet.autoSizeColumn((int)3);
				sheet.autoSizeColumn((int)4);
				sheet.autoSizeColumn((int)5);
				sheet.autoSizeColumn((int)6);
				sheet.autoSizeColumn((int)7);
				sheet.autoSizeColumn((int)8);

				return temp;
				
			
	}

}
