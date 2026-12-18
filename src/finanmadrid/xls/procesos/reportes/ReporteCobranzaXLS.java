package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;
import finanmadrid.xls.GenerarExcel;

public class ReporteCobranzaXLS extends GenerarExcel {
	private List <ReporteCobranza> list;
	
	public ReporteCobranzaXLS(List <ReporteCobranza> list){
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("#"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("NUMERO DE CONTRATO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("NOMBRE CLIENTE"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("CLAVE CLIENTE"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("SALDO CAPITAL AL INCIO DEL PERIODO"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("COBRO TOTAL PINCIPAL"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("COBRO CAPITAL"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("COBRO COMISION"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("SALDO CAPITAL AL CIERRE DEL PERIODO"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("SALDO DE INTERES AL INICIO DEL PERIODO"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("INTERESES DEVENGADOS"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("INTERESES COBRADOS"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("AJUSTE DE INTERESES"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("TOTAL INTERESES DEVENGADOS NO COBRADOS"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("CIERRE CARTERA"));
	}
	
	
	
	@Override
	public void generarGrid() throws FinanMadridException{
		int index=0;
		int columnas=15;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}
		
		int num = 1;
		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReporteCobranza registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
			
				dataRow.getCell(0).setCellStyle(style19);
				dataRow.getCell(0).setCellValue(num++);
				
				dataRow.getCell(1).setCellStyle(style19);
				dataRow.getCell(1).setCellValue((registro.getNumeroContrato()==null)?0.0:registro.getNumeroContrato());

				dataRow.getCell(2).setCellStyle(style19);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getNombreCliente()==null)?"":registro.getNombreCliente()));

				dataRow.getCell(3).setCellStyle(style19);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getClaveCliente()==null)?"":registro.getClaveCliente()));
				
				dataRow.getCell(4).setCellStyle(styleFloatDouble);
				dataRow.getCell(4).setCellValue((registro.getSdoCapitalIniPeriodo()==null)?0.0:registro.getSdoCapitalIniPeriodo());
				
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(5).setCellValue((registro.getCobroTotalPrincipal()==null)?0:registro.getCobroTotalPrincipal());
				
				dataRow.getCell(6).setCellStyle(styleFloatDouble);
				dataRow.getCell(6).setCellValue((registro.getCobroCapital()==null)?0.0:registro.getCobroCapital());
				
				dataRow.getCell(7).setCellStyle(styleFloatDouble);
				dataRow.getCell(7).setCellValue((registro.getCobroComision()==null)?0.0:registro.getCobroComision());
				
				dataRow.getCell(8).setCellStyle(styleFloatDouble);
				dataRow.getCell(8).setCellValue((registro.getSaldoCapitalCierrePer()==null)?0.0:registro.getSaldoCapitalCierrePer());
				
				dataRow.getCell(9).setCellStyle(styleFloatDouble);
				dataRow.getCell(9).setCellValue((registro.getSdoInteresIniPeriodo()==null)?0.0:registro.getSdoInteresIniPeriodo());
				
				dataRow.getCell(10).setCellStyle(styleFloatDouble);
				dataRow.getCell(10).setCellValue((registro.getInteresesDevengados()==null)?0.0:registro.getInteresesDevengados());
				
				dataRow.getCell(11).setCellStyle(styleFloatDouble);
				dataRow.getCell(11).setCellValue((registro.getInteresCobrados()==null)?0.0:registro.getInteresCobrados());
				
				dataRow.getCell(12).setCellStyle(styleFloatDouble);
				dataRow.getCell(12).setCellValue((registro.getAjusteIntereses()==null)?0.0:registro.getAjusteIntereses());
				
				dataRow.getCell(13).setCellStyle(styleFloatDouble);
				dataRow.getCell(13).setCellValue((registro.getTotalInteresesDevNocCob()==null)?0.0:registro.getTotalInteresesDevNocCob());
				
				dataRow.getCell(14).setCellStyle(styleFloatDouble);
				dataRow.getCell(14).setCellValue((registro.getCierreCartera()==null)?0.0:registro.getCierreCartera());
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
			sheet.autoSizeColumn((short)10);
			sheet.autoSizeColumn((short)11);
			sheet.autoSizeColumn((short)12);
			sheet.autoSizeColumn((short)13);
			sheet.autoSizeColumn((short)14);
		}
	
}
