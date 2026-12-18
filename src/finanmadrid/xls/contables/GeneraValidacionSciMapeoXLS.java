package finanmadrid.xls.contables;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlConsultaMapeoFallido;
import finanmadrid.xls.GenerarExcel;


public class GeneraValidacionSciMapeoXLS extends GenerarExcel {

	List<SqlConsultaMapeoFallido> vwLayoutContables;
	
	public GeneraValidacionSciMapeoXLS(
			List<SqlConsultaMapeoFallido> vwLayoutContables) {
		this.vwLayoutContables = vwLayoutContables;
		this.setContCol(24);
		this.setSubirRespons(true);

	}

	private void generarEncabezadoDetalle(){
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CAPITAL"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("CAPITAL_CUENTA_SCI"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("INTERES"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("INTERES_CUENTA_SCI"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("IVA"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("IVA_CUENTA_SCI"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("EPRC_PROVISION"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("EPRC_PROVISION_CUENTA_SCI"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES_CUENTA_SCI"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("COMISION_POR_APERTURA"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("COMISION_POR_APERTURA_CUENTA_SCI"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("IVA_POR_APERTURA"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("IVA_POR_APERTURA_CUENTA_SCI"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("ACREEDORES_COMISION_POR_APERTURA"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("ACREEDORES_COMISION_POR_APERTURA_CUENTA_SCI"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("ACREEDORES_IVA_COMISION_POR_APERTURA"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("ACREEDORES_IVA_COMISION_POR_APERTURA_CUENTA_SCI"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_CUENTA_SCI"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("PASO_A_EPRC_PROVISION"));
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("PASO_A_EPRC_PROVISION_CUENTA_SCI"));
		
//		dataRow.getCell(22).setCellValue(new HSSFRichTextString("PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO"));
//		dataRow.getCell(23).setCellValue(new HSSFRichTextString("PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_CUENTA_SCI"));
//		dataRow.getCell(24).setCellValue(new HSSFRichTextString("PASO_B_EPRC_PROVISION"));
//		dataRow.getCell(25).setCellValue(new HSSFRichTextString("PASO_B_EPRC_PROVISION_CUENTA_SCI"));
		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		int columnas = 24;
		//int temp=0;
		try {
			generarEncabezadoDetalle();
			if(vwLayoutContables.size() > 0){
				int index = 1;	
				for (SqlConsultaMapeoFallido registro : vwLayoutContables) {
					
					
					dataRow = sheet.createRow(index);
					crearCeldas(columnas,3);
					
					dataRow.getCell(0).setCellStyle(styleFloatDouble);
					dataRow.getCell(0).setCellValue(registro.getCapital());
					dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCapitalClabe()));
					
					dataRow.getCell(2).setCellStyle(styleFloatDouble);
					dataRow.getCell(2).setCellValue(registro.getInteres());
					dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getInteresClabe()));
				
					dataRow.getCell(4).setCellStyle(styleFloatDouble);
					dataRow.getCell(4).setCellValue(registro.getIva());
					dataRow.getCell(5).setCellValue(new HSSFRichTextString(registro.getIvaClabe()));

					dataRow.getCell(6).setCellStyle(styleFloatDouble);
					dataRow.getCell(6).setCellValue(registro.getEprcProvision());
					dataRow.getCell(7).setCellValue(new HSSFRichTextString(registro.getEprcProvisionClabe()));
					
					dataRow.getCell(8).setCellStyle(styleFloatDouble);
					dataRow.getCell(8).setCellValue(registro.getOtrosGastosDeTrabajoNoDeducibles());
					dataRow.getCell(9).setCellValue(new HSSFRichTextString(registro.getOtrosGastosDeTrabajoNoDeduciblesClabe()));
					
					dataRow.getCell(10).setCellStyle(styleFloatDouble);
					dataRow.getCell(10).setCellValue(registro.getComisionPorApertura());
					dataRow.getCell(11).setCellValue(new HSSFRichTextString(registro.getComisionPorAperturaClabe()));
					
					dataRow.getCell(12).setCellStyle(styleFloatDouble);
					dataRow.getCell(12).setCellValue(registro.getIvaPorApertura());
					dataRow.getCell(13).setCellValue(new HSSFRichTextString(registro.getIvaPorAperturaClabe()));
					
					dataRow.getCell(14).setCellStyle(styleFloatDouble);
					dataRow.getCell(14).setCellValue(registro.getAcreedoresComisionPorApertura());
					dataRow.getCell(15).setCellValue(new HSSFRichTextString(registro.getAcreedoresComisionPorAperturaClabe()));
					
					dataRow.getCell(16).setCellStyle(styleFloatDouble);
					dataRow.getCell(16).setCellValue(registro.getAcreedoresIvaComisionPorApertura());
					dataRow.getCell(17).setCellValue(new HSSFRichTextString(registro.getAcreedoresIvaComisionPorAperturaClabe()));
					
					dataRow.getCell(18).setCellStyle(styleFloatDouble);
					dataRow.getCell(18).setCellValue(registro.getPasoAcarteraDeCreditoConRiesgoDeCredito());
					dataRow.getCell(19).setCellValue(new HSSFRichTextString(registro.getPasoAcarteraDeCreditoConRiesgoDeCreditoClabe()));
					
					dataRow.getCell(20).setCellStyle(styleFloatDouble);
					dataRow.getCell(20).setCellValue(registro.getPasoAeprcProvision());
					dataRow.getCell(21).setCellValue(new HSSFRichTextString(registro.getPasoAeprcProvisionClabe()));
					
//					dataRow.getCell(22).setCellStyle(styleFloatDouble);
//					dataRow.getCell(22).setCellValue(registro.getPasoBcarteraDeCreditoConRiesgoDeCredito());
//					dataRow.getCell(23).setCellValue(new HSSFRichTextString(registro.getPasoBcarteraDeCreditoConRiesgoDeCreditoClabe()));
//					
//					dataRow.getCell(24).setCellStyle(styleFloatDouble);
//					dataRow.getCell(24).setCellValue(registro.getPasoBeprcProvision());
//					dataRow.getCell(25).setCellValue(new HSSFRichTextString(registro.getPasoBeprcProvisionClabe()));
					
					
					
					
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
			sheet.autoSizeColumn((short)9);
			sheet.autoSizeColumn((short)10);
			sheet.autoSizeColumn((short)11);
			sheet.autoSizeColumn((short)12);
			sheet.autoSizeColumn((short)13);
			sheet.autoSizeColumn((short)14);
			sheet.autoSizeColumn((short)15);
			sheet.autoSizeColumn((short)16);
			sheet.autoSizeColumn((short)17);
			sheet.autoSizeColumn((short)18);
			sheet.autoSizeColumn((short)19);
			sheet.autoSizeColumn((short)20);
			sheet.autoSizeColumn((short)21);
//			sheet.autoSizeColumn((short)22);
//			sheet.autoSizeColumn((short)23);
//			sheet.autoSizeColumn((short)24);
//			sheet.autoSizeColumn((short)25);
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar formato Excel en GeneraValidacionSciMapeoXLS.");
		}
	}


}
