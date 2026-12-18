package finanmadrid.xls.procesos.comisiones.cedida;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.beans.comision.ConsultaComisionBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.xls.GenerarExcel;

public class ConsultaComisionistasXLS  extends GenerarExcel{
	
	private List <ConsultaComisionBean> listConsultaComi;

	public ConsultaComisionistasXLS(List<ConsultaComisionBean> listConsultaComi) {
		this.listConsultaComi = listConsultaComi;
	}
	
	private void generarEncabezadoRpt(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("CLIENTE"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("PRESCRIPTOR"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("ASESOR"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("TARIFA"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("TASA"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("COMISION PRESCRIPTOR"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("PLAZO FINAL"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("MONTO FINANCIADO"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("COMISION CEDIDA"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("AUTO"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("SEGURO DE VIDA"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("SEGURO DE AUTO"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("COMISION APERTURA"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("GARANTIA EXTENDIDA"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("ACCESORIOS"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("COMISIONISTA"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("FECHA PAGO"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("IMPORTE PAGADO"));
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("PORCENTAJE"));
		
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			int columnas=22;
			
			for(int j=1;j<=listConsultaComi.size();j++){
				ConsultaComisionBean registro= listConsultaComi.get(j-1);
				if(j==1){
					dataRow = sheet.createRow(j-1);
					crearCeldas(columnas,1);
					generarEncabezadoRpt();
				}
				dataRow = sheet.createRow(j);
				crearCeldas(columnas,3);
				//HSSFCell cellTemp;
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getNumeroContrato()==null)?"":registro.getNumeroContrato()+""));
				dataRow.getCell(1).setCellStyle(styleFloatDouble);
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getFechaActi()==null)?"":registro.getFechaActi()));
				
				dataRow.getCell(2).setCellStyle(styleDates);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getCliente()==null)?"":registro.getCliente()));
				dataRow.getCell(3).setCellStyle(styleDates);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getPrescriptor()==null)?"":registro.getPrescriptor()));
				dataRow.getCell(4).setCellStyle(styleDates);
				dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getAsesor()==null)?"":registro.getAsesor()));
				dataRow.getCell(5).setCellStyle(styleDates);
				dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getOficina()==null)?"":registro.getOficina()));
				dataRow.getCell(6).setCellStyle(styleDates);
				dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getTarifa()==null)?"":registro.getTarifa()));
				dataRow.getCell(7).setCellStyle(styleFloatDouble);
				dataRow.getCell(7).setCellValue((registro.getTasa()==null)?0.0:registro.getTasa());
				dataRow.getCell(8).setCellStyle(styleFloatDouble);
				dataRow.getCell(8).setCellValue((registro.getComisionPrescriptor()==null)?0.0:registro.getComisionPrescriptor());
				dataRow.getCell(9).setCellStyle(styleIntegers);
				dataRow.getCell(9).setCellValue((registro.getPlazoFinal()==null)?0.0:registro.getPlazoFinal());
				dataRow.getCell(10).setCellStyle(styleFloatDouble);
				dataRow.getCell(10).setCellValue((registro.getMontoFinanciado()==null)?0.0:registro.getMontoFinanciado());
				dataRow.getCell(11).setCellStyle(styleFloatDouble);
				dataRow.getCell(11).setCellValue((registro.getComisionCedida()==null)?0.0:registro.getComisionCedida());
				dataRow.getCell(12).setCellStyle(styleFloatDouble);
				dataRow.getCell(12).setCellValue((registro.getMontoAuto()==null)?0.0:registro.getMontoAuto());
				dataRow.getCell(13).setCellStyle(styleFloatDouble);
				dataRow.getCell(13).setCellValue((registro.getMontoSegVida()==null)?0.0:registro.getMontoSegVida());
				dataRow.getCell(14).setCellStyle(styleFloatDouble);
				dataRow.getCell(14).setCellValue((registro.getMontoSegAuto()==null)?0.0:registro.getMontoSegAuto());
				dataRow.getCell(15).setCellStyle(styleFloatDouble);
				dataRow.getCell(15).setCellValue((registro.getMontoComiApe()==null)?0.0:registro.getMontoComiApe());
				dataRow.getCell(16).setCellStyle(styleFloatDouble);
				dataRow.getCell(16).setCellValue((registro.getMontoGaraExt()==null)?0.0:registro.getMontoGaraExt());
				dataRow.getCell(17).setCellStyle(styleFloatDouble);
				dataRow.getCell(17).setCellValue((registro.getMontoAccesorios()==null)?0.0:registro.getMontoAccesorios());
				dataRow.getCell(18).setCellStyle(styleDates);
				dataRow.getCell(18).setCellValue(new HSSFRichTextString((registro.getComisionista()==null)?"":registro.getComisionista()));
				dataRow.getCell(19).setCellStyle(styleFloatDouble);
				dataRow.getCell(19).setCellValue(new HSSFRichTextString((registro.getFechaPagoFt()==null)?"":registro.getFechaPagoFt()));
				dataRow.getCell(20).setCellStyle(styleFloatDouble);
				dataRow.getCell(20).setCellValue((registro.getImportePago()==null)?0.0:registro.getImportePago());
				dataRow.getCell(21).setCellStyle(styleFloatDouble);
				dataRow.getCell(21).setCellValue((registro.getPorcentaje()==null)?0.0:registro.getPorcentaje());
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
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ConsultaComisionistasXLS");
		}
		
		
	}
	

}
