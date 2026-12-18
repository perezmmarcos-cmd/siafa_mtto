package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlCalificacionCarteraBase;
import finanmadrid.xls.GenerarExcel;

public class CalificacionCarteraBaseXLS extends GenerarExcel {

	private List<SqlCalificacionCarteraBase> eprcList;

	public CalificacionCarteraBaseXLS(List<SqlCalificacionCarteraBase> eprcList) {
		this.eprcList = eprcList;
		this.setContCol(16);
		this.setSubirRespons(true);
	}

	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar CalificacionCarteraBase");
		}
		
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
//		int col = 0;
		
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("FECHA REGISTRO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("FECHA VENCIMIENTO"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("NOMBRE_CLIENTE")); 
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("SALDO CAPITAL AL CIERRE"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("INTERESES DEVENGADOS AL CIERRE"));
		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("RESERVA"));
		dataRow.getCell((int)7).setCellValue(new HSSFRichTextString("IMPORTE FINANCIADO"));
		dataRow.getCell((int)8).setCellValue(new HSSFRichTextString("TASA ANUAL"));		
		dataRow.getCell((int)9).setCellValue(new HSSFRichTextString("MENSUALIDAD"));
		dataRow.getCell((int)10).setCellValue(new HSSFRichTextString("ACTIVIDAD"));		
//		dataRow.getCell((int)11).setCellValue(new HSSFRichTextString("CLAVE BANXICO"));
		dataRow.getCell((int)11).setCellValue(new HSSFRichTextString("CLAVE CIUDAD"));
		dataRow.getCell((int)12).setCellValue(new HSSFRichTextString("LOCALIDAD"));
		dataRow.getCell((int)13).setCellValue(new HSSFRichTextString("CODIGO POSTAL"));
		dataRow.getCell((int)14).setCellValue(new HSSFRichTextString("CIUDAD"));
		dataRow.getCell((int)15).setCellValue(new HSSFRichTextString("ESTADO"));
		
	}

	private int reporte(){
			int temp=0;
			int columnas = 16;
			
				int index = 1;				
				for (int j=1;j<=eprcList.size();j++) {
					SqlCalificacionCarteraBase registro = eprcList.get(j-1);
					if(j==1){
						dataRow = sheet.createRow(index);
						crearCeldas(columnas,1);
						generarEncabezado();
					}
					dataRow = sheet.createRow(j);
					crearCeldas(columnas,3);
					
					if(registro.getFechaReg() != null){
					dataRow.getCell((int)0).setCellStyle(styleGeneral);
					dataRow.getCell((int)0).setCellValue(new HSSFRichTextString(Parser.shDate(registro.getFechaReg())));
					}
					if(registro.getFechaVto() != null){
					dataRow.getCell((int)1).setCellStyle(styleGeneral);
					dataRow.getCell((int)1).setCellValue(new HSSFRichTextString(Parser.shDate(registro.getFechaVto())));
					}
					if(registro.getContrato() != null){
					dataRow.getCell((int)2).setCellStyle(styleGeneral);
					dataRow.getCell((int)2).setCellValue(Parser.mkLong(registro.getContrato()));
					}
					if(registro.getNombreCliente() != null){
					dataRow.getCell((int)3).setCellStyle(styleGeneral2);
					dataRow.getCell((int)3).setCellValue(new HSSFRichTextString(registro.getNombreCliente()));
					}
					if(registro.getSaldoCapitalCierre() != null){
					dataRow.getCell((int)4).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)4).setCellValue(registro.getSaldoCapitalCierre());
					}
					if(registro.getInteresesDevengadosCierre() != null){
					dataRow.getCell((int)5).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)5).setCellValue(registro.getInteresesDevengadosCierre());
					}
					if(registro.getReserva() != null){
					dataRow.getCell((int)6).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)6).setCellValue(registro.getReserva());
					}
					if(registro.getImporteFinanciado() != null){
					dataRow.getCell((int)7).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)7).setCellValue(registro.getImporteFinanciado()); 
					}
					if(registro.getTasaAnual() != null){
					dataRow.getCell((int)8).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)8).setCellValue(registro.getTasaAnual());
					}
					if(registro.getMensualidad() != null){
					dataRow.getCell((int)9).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)9).setCellValue(registro.getMensualidad()); 
					}
					if(registro.getActividad() != null){
					dataRow.getCell((int)10).setCellStyle(styleGeneral);
					if (!"Dato migrado AbonaAuto".equalsIgnoreCase(registro.getActividad()))
						dataRow.getCell((int)10).setCellValue(registro.getActividad()); 
					} else {
						dataRow.getCell((int)10).setCellValue("");
					}
					
//					if(registro.getClaveBanxico() != null){
//					dataRow.getCell((int)11).setCellStyle(styleGeneral);
//					dataRow.getCell((int)11).setCellValue(registro.getClaveBanxico()); 
//					}
					if(registro.getCveCiudad() != null){
					dataRow.getCell((int)11).setCellStyle(styleGeneral);
					dataRow.getCell((int)11).setCellValue(registro.getCveCiudad()); 
					}
					if(registro.getLocalidad() != null){
					dataRow.getCell((int)12).setCellStyle(styleGeneral);
					dataRow.getCell((int)12).setCellValue(registro.getLocalidad()); 
					}
					if(registro.getCodigoPostal() != null){
					dataRow.getCell((int)13).setCellStyle(styleGeneral2);
					dataRow.getCell((int)13).setCellValue(registro.getCodigoPostal()); 
					}
					if(registro.getCiudad() != null){
					dataRow.getCell((int)14).setCellStyle(styleGeneral);
					dataRow.getCell((int)14).setCellValue(registro.getCiudad()); 
					}
					if(registro.getEstado() != null){
					dataRow.getCell((int)15).setCellStyle(styleGeneral);
					dataRow.getCell((int)15).setCellValue(registro.getEstado()); 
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
				sheet.autoSizeColumn((int)9);
				sheet.autoSizeColumn((int)10);
				sheet.autoSizeColumn((int)11);					
				sheet.autoSizeColumn((int)12);
				sheet.autoSizeColumn((int)13);
				sheet.autoSizeColumn((int)14);
				sheet.autoSizeColumn((int)15);
//				sheet.autoSizeColumn((int)16);
				return temp;
				
			
	}

}
