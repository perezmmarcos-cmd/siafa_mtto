package finanmadrid.xls.cobranza;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReporteCobranzaMultiva;
import finanmadrid.xls.GenerarExcel;
public class ReporteCobranzaMultivaXLS extends GenerarExcel {

	private List<SqlReporteCobranzaMultiva> reporteCobranzaMultivaList;

	public ReporteCobranzaMultivaXLS(List<SqlReporteCobranzaMultiva> reporteCobranzaMultivaList) {
		this.reporteCobranzaMultivaList = reporteCobranzaMultivaList;
		this.setContCol(37);
		this.setSubirRespons(true);
	}

	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteCobranzaMultiva");
		}
		
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("NO_CREDITO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("TASA_DE_INTERES"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("CAPITAL_VIGENTE")); 
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("INTERES_VIGENTE"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("IVA_VIGENTE"));
		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("CAPITAL_VENCIDO"));
		dataRow.getCell((int)7).setCellValue(new HSSFRichTextString("INTERES_VENCIDO"));
		dataRow.getCell((int)8).setCellValue(new HSSFRichTextString("IVA_VENCIDO"));
		dataRow.getCell((int)9).setCellValue(new HSSFRichTextString("MORATORIOS"));
		dataRow.getCell((int)10).setCellValue(new HSSFRichTextString("IVA_MORATORIO"));
		dataRow.getCell((int)11).setCellValue(new HSSFRichTextString("capital_1_30"));
		dataRow.getCell((int)12).setCellValue(new HSSFRichTextString("interes_1_30"));
		dataRow.getCell((int)13).setCellValue(new HSSFRichTextString("iva_1_30"));
		dataRow.getCell((int)14).setCellValue(new HSSFRichTextString("capital_31_60"));
		dataRow.getCell((int)15).setCellValue(new HSSFRichTextString("interes_31_60"));
		dataRow.getCell((int)16).setCellValue(new HSSFRichTextString("iva_31_60"));
		dataRow.getCell((int)17).setCellValue(new HSSFRichTextString("capital_61_90"));
		dataRow.getCell((int)18).setCellValue(new HSSFRichTextString("interes_61_90"));
		dataRow.getCell((int)19).setCellValue(new HSSFRichTextString("iva_61_90"));
		dataRow.getCell((int)20).setCellValue(new HSSFRichTextString("capital_91_120"));
		dataRow.getCell((int)21).setCellValue(new HSSFRichTextString("interes_91_120"));
		dataRow.getCell((int)22).setCellValue(new HSSFRichTextString("iva_91_120"));
		dataRow.getCell((int)23).setCellValue(new HSSFRichTextString("capital_121_150"));
		dataRow.getCell((int)24).setCellValue(new HSSFRichTextString("interes_121_150"));
		dataRow.getCell((int)25).setCellValue(new HSSFRichTextString("iva_121_150"));
		dataRow.getCell((int)26).setCellValue(new HSSFRichTextString("capital_151_180"));
		dataRow.getCell((int)27).setCellValue(new HSSFRichTextString("interes_151_180"));
		dataRow.getCell((int)28).setCellValue(new HSSFRichTextString("iva_151_180"));
		dataRow.getCell((int)29).setCellValue(new HSSFRichTextString("capital_181_210"));
		dataRow.getCell((int)30).setCellValue(new HSSFRichTextString("interes_181_210"));
		dataRow.getCell((int)31).setCellValue(new HSSFRichTextString("iva_181_210"));
		dataRow.getCell((int)32).setCellValue(new HSSFRichTextString("capital_221"));
		dataRow.getCell((int)33).setCellValue(new HSSFRichTextString("interes_221"));
		dataRow.getCell((int)34).setCellValue(new HSSFRichTextString("iva_221"));
		dataRow.getCell((int)35).setCellValue(new HSSFRichTextString("TOTAL"));
		dataRow.getCell((int)36).setCellValue(new HSSFRichTextString("PROPIETARIO"));

	}

	private int reporte(){
			int temp=0;
			int columnas = 37;
			
				int index = 1;				
				for (int j=1;j<=reporteCobranzaMultivaList.size();j++) {
					SqlReporteCobranzaMultiva registro = reporteCobranzaMultivaList.get(j-1);
					if(j==1){
						dataRow = sheet.createRow(index);
						crearCeldas(columnas,1);
						generarEncabezado();
					}
					dataRow = sheet.createRow(j);
					crearCeldas(columnas,3);
					

					
					if(registro.getNO_CREDITO() != null){
						dataRow.getCell((int)0).setCellStyle(styleGeneral);
						dataRow.getCell((int)0).setCellValue(registro.getNO_CREDITO());
					}
					
					if(registro.getESTATUS() != null){
						dataRow.getCell((int)1).setCellStyle(styleGeneral);
						dataRow.getCell((int)1).setCellValue(registro.getESTATUS());
					}
					
					if(registro.getTASA_DE_INTERES() != null){
						dataRow.getCell((int)2).setCellStyle(stylePercentDouble);
						dataRow.getCell((int)2).setCellValue(registro.getTASA_DE_INTERES());
					}
					
					if(registro.getCAPITAL_VIGENTE() != null){
						dataRow.getCell((int)3).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)3).setCellValue(registro.getCAPITAL_VIGENTE());
					}
					
					if(registro.getINTERES_VIGENTE() != null){
						dataRow.getCell((int)4).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)4).setCellValue(registro.getINTERES_VIGENTE());
					}
					
					if(registro.getIVA_VIGENTE() != null){
						dataRow.getCell((int)5).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)5).setCellValue(registro.getIVA_VIGENTE());
					}
					
					if(registro.getCAPITAL_VENCIDO() != null){
						dataRow.getCell((int)6).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)6).setCellValue(registro.getCAPITAL_VENCIDO());
					}
					
					if(registro.getINTERES_VENCIDO() != null){
						dataRow.getCell((int)7).setCellStyle(styleGeneral);
						dataRow.getCell((int)7).setCellValue(registro.getINTERES_VENCIDO());
					}
					
					if(registro.getIVA_VENCIDO() != null){
						dataRow.getCell((int)8).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)8).setCellValue(registro.getIVA_VENCIDO());
					}
					
					if(registro.getMORATORIOS_1() != null){
						dataRow.getCell((int)9).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)9).setCellValue(registro.getMORATORIOS_1());
					}
					
					if(registro.getIVA_MORATORIO() != null){
						dataRow.getCell((int)10).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)10).setCellValue(registro.getIVA_MORATORIO());
					}
					
					if(registro.getCapital_1_30() != null){
						dataRow.getCell((int)11).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)11).setCellValue(registro.getCapital_1_30());
					}
					
					if(registro.getInteres_1_30() != null){
						dataRow.getCell((int)12).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)12).setCellValue(registro.getInteres_1_30());
					}
					
					if(registro.getIva_1_30() != null){
						dataRow.getCell((int)13).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)13).setCellValue(registro.getIva_1_30());
					}
					
					if(registro.getCapital_31_60() != null){
						dataRow.getCell((int)14).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)14).setCellValue(registro.getCapital_31_60());
					}
					
					if(registro.getInteres_31_60() != null){
						dataRow.getCell((int)15).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)15).setCellValue(registro.getInteres_31_60());
					}
					
					if(registro.getIva_31_60() != null){
						dataRow.getCell((int)16).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)16).setCellValue(registro.getIva_31_60());
					}
					
					if(registro.getCapital_61_90() != null){
						dataRow.getCell((int)17).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)17).setCellValue(registro.getCapital_61_90());
					}
					
					if(registro.getInteres_61_90() != null){
						dataRow.getCell((int)18).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)18).setCellValue(registro.getInteres_61_90());
					}
					
					if(registro.getIva_61_90() != null){
						dataRow.getCell((int)19).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)19).setCellValue(registro.getIva_61_90());
					}
					
					if(registro.getCapital_91_120() != null){
						dataRow.getCell((int)20).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)20).setCellValue(registro.getCapital_91_120());
					}
					
					if(registro.getInteres_91_120() != null){
						dataRow.getCell((int)21).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)21).setCellValue(registro.getInteres_91_120());
					}
					
					if(registro.getIva_91_120() != null){
						dataRow.getCell((int)22).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)22).setCellValue(registro.getIva_91_120());
					}
					
					if(registro.getCapital_121_150() != null){
						dataRow.getCell((int)23).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)23).setCellValue(registro.getCapital_121_150());
					}
					
					if(registro.getInteres_121_150() != null){
						dataRow.getCell((int)24).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)24).setCellValue(registro.getInteres_121_150());
					}
					
					if(registro.getIva_121_150() != null){
						dataRow.getCell((int)25).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)25).setCellValue(registro.getIva_121_150());
					}
					
					if(registro.getCapital_151_180() != null){
						dataRow.getCell((int)26).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)26).setCellValue(registro.getCapital_151_180());
					}
					
					if(registro.getInteres_151_180()!= null){
						dataRow.getCell((int)27).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)27).setCellValue(registro.getInteres_151_180());
					}
					
					if(registro.getIva_151_180() != null){
						dataRow.getCell((int)28).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)28).setCellValue(registro.getIva_151_180());
					}
					
					if(registro.getCapital_181_210() != null){
						dataRow.getCell((int)29).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)29).setCellValue(registro.getCapital_181_210());
					}
					
					if(registro.getInteres_181_210() != null){
						dataRow.getCell((int)30).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)30).setCellValue(registro.getInteres_181_210());
					}
					
					if(registro.getIva_181_210() != null){
						dataRow.getCell((int)31).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)31).setCellValue(registro.getIva_181_210());
					}
					
					if(registro.getCapital_221() != null){
						dataRow.getCell((int)32).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)32).setCellValue(registro.getCapital_221());
					}
					
					if(registro.getInteres_221() != null){
						dataRow.getCell((int)33).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)33).setCellValue(registro.getInteres_221());
					}
					
					if(registro.getIva_221() != null){
						dataRow.getCell((int)34).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)34).setCellValue(registro.getIva_221());
					}
					
					if(registro.getTOTAL() != null){
						dataRow.getCell((int)35).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)35).setCellValue(registro.getTOTAL());
					}
					
					if(registro.getPropietario() != null){
						dataRow.getCell((int)36).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)36).setCellValue(registro.getPropietario());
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
				sheet.autoSizeColumn((int)16);
				sheet.autoSizeColumn((int)17);
				sheet.autoSizeColumn((int)18);
				sheet.autoSizeColumn((int)19);
				sheet.autoSizeColumn((int)20);
				sheet.autoSizeColumn((int)21);
				sheet.autoSizeColumn((int)22);
				sheet.autoSizeColumn((int)23);
				sheet.autoSizeColumn((int)24);
				sheet.autoSizeColumn((int)25);
				sheet.autoSizeColumn((int)26);
				sheet.autoSizeColumn((int)27);
				sheet.autoSizeColumn((int)28);
				sheet.autoSizeColumn((int)29);
				sheet.autoSizeColumn((int)30);
				sheet.autoSizeColumn((int)31);
				sheet.autoSizeColumn((int)32);
				sheet.autoSizeColumn((int)33);
				sheet.autoSizeColumn((int)34);
				sheet.autoSizeColumn((int)35);
				sheet.autoSizeColumn((int)36);
				return temp;
				
			
	}

}
