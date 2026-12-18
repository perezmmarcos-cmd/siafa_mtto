package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteDetalleConta;
import finanmadrid.xls.GenerarExcel;

public class ReporteDetalleContaXLS extends GenerarExcel {
	private List <ReporteDetalleConta> list;
	
	public ReporteDetalleContaXLS(List <ReporteDetalleConta> list){
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("NUMERO DE RECIBO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("VENCIMIENTO"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("INTERES"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("c_51400000"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("PERIODO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("FECHA CONTABLE"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("PROCESO"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("REVERSO"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("c_14010309"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("c_13120200"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("c_13120100"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("c_13533200"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("c_13530300"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("c_13190800"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("c_13190500"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("c_13720200"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("c_13720100"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("c_14030002"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("c_14030100"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("c_14040200"));
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("c_14030200"));
		
		dataRow.getCell(22).setCellValue(new HSSFRichTextString("c_13720600"));
		dataRow.getCell(23).setCellValue(new HSSFRichTextString("c_13720500"));
		dataRow.getCell(24).setCellValue(new HSSFRichTextString("c_14080205"));
		dataRow.getCell(25).setCellValue(new HSSFRichTextString("c_14080206"));
		
		dataRow.getCell(26).setCellValue(new HSSFRichTextString("c_13720800"));
		dataRow.getCell(27).setCellValue(new HSSFRichTextString("c_13720700"));
		dataRow.getCell(28).setCellValue(new HSSFRichTextString("c_14080207"));
		dataRow.getCell(29).setCellValue(new HSSFRichTextString("c_14080208"));
		
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException{
		int index=0;
		int columnas=30;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReporteDetalleConta registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
			
				dataRow.getCell(0).setCellStyle(style19);
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getId().getContrato()==null)?"":registro.getId().getContrato()+""));

				dataRow.getCell(1).setCellStyle(styleIntegers);
				dataRow.getCell(1).setCellValue((registro.getId().getNumeroRecibo()==null)?0:registro.getId().getNumeroRecibo());

				dataRow.getCell(2).setCellStyle(style19);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getId().getVencimiento()==null)?"":registro.getId().getVencimiento()));
				
				dataRow.getCell(3).setCellStyle(styleFloatDouble);
				dataRow.getCell(3).setCellValue((registro.getId().getInteres()==null)?0.0:registro.getId().getInteres());
				
				dataRow.getCell(4).setCellStyle(styleFloatDouble);
				dataRow.getCell(4).setCellValue((registro.getC_51400000()==null)?0.0:registro.getC_51400000());
				
				dataRow.getCell(5).setCellStyle(styleIntegers);
				dataRow.getCell(5).setCellValue((registro.getId().getIdPeriodo()==null)?0:registro.getId().getIdPeriodo());
				
				dataRow.getCell(6).setCellStyle(style19);
				dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getId().getFechaContable()==null)?"":registro.getId().getFechaContable()+""));
				
				dataRow.getCell(7).setCellStyle(styleIntegers);
				dataRow.getCell(7).setCellValue((registro.getId().getIdProceso()==null)?0:registro.getId().getIdProceso());
			
				dataRow.getCell(8).setCellStyle(styleIntegers);
				dataRow.getCell(8).setCellValue((registro.getId().getReverso()==null)?0:registro.getId().getReverso());
				
				dataRow.getCell(9).setCellStyle(styleFloatDouble);
				dataRow.getCell(9).setCellValue((registro.getC_14010309()!=null)?(registro.getC_14010309()):0.0);
				
				dataRow.getCell(10).setCellStyle(styleFloatDouble);
				dataRow.getCell(10).setCellValue((registro.getC_13120200()!=null)?(registro.getC_13120200()):0.0);
				
				dataRow.getCell(11).setCellStyle(styleFloatDouble);
				dataRow.getCell(11).setCellValue((registro.getC_13120100()!=null)?(registro.getC_13120100()):0.0);
				
				dataRow.getCell(12).setCellStyle(styleFloatDouble);
				dataRow.getCell(12).setCellValue((registro.getC_13533200()==null)?0.0:registro.getC_13533200());
				
				dataRow.getCell(13).setCellStyle(styleFloatDouble);
				dataRow.getCell(13).setCellValue((registro.getC_13530300()==null)?0.0:registro.getC_13530300());
				
				dataRow.getCell(14).setCellStyle(styleFloatDouble);
				dataRow.getCell(14).setCellValue((registro.getC_13190800()==null)?0.0:registro.getC_13190800());
				
				dataRow.getCell(15).setCellStyle(styleFloatDouble);
				dataRow.getCell(15).setCellValue((registro.getC_13190500()==null)?0.0:registro.getC_13190500());
				
				dataRow.getCell(16).setCellStyle(styleFloatDouble);
				dataRow.getCell(16).setCellValue((registro.getC_13720200()==null)?0.0:registro.getC_13720200());
				
				dataRow.getCell(17).setCellStyle(styleFloatDouble);
				dataRow.getCell(17).setCellValue((registro.getC_13720100()==null)?0.0:registro.getC_13720100());
				
				dataRow.getCell(18).setCellStyle(styleFloatDouble);
				dataRow.getCell(18).setCellValue((registro.getC_14030002()==null)?0.0:registro.getC_14030002());
				
				dataRow.getCell(19).setCellStyle(styleFloatDouble);
				dataRow.getCell(19).setCellValue((registro.getC_14030100()==null)?0.0:registro.getC_14030100());
				
				dataRow.getCell(20).setCellStyle(styleFloatDouble);
				dataRow.getCell(20).setCellValue((registro.getC_14040200()==null)?0.0:registro.getC_14040200());
				
				dataRow.getCell(21).setCellStyle(styleFloatDouble);
				dataRow.getCell(21).setCellValue((registro.getC_14030200()==null)?0.0:registro.getC_14030200());
				
				dataRow.getCell(22).setCellStyle(styleFloatDouble);
				dataRow.getCell(22).setCellValue((registro.getC_13720600()==null)?0.0:registro.getC_13720600());
				dataRow.getCell(23).setCellStyle(styleFloatDouble);
				dataRow.getCell(23).setCellValue((registro.getC_13720500()==null)?0.0:registro.getC_13720500());
				dataRow.getCell(24).setCellStyle(styleFloatDouble);
				dataRow.getCell(24).setCellValue((registro.getC_14080205()==null)?0.0:registro.getC_14080205());
				dataRow.getCell(25).setCellStyle(styleFloatDouble);
				dataRow.getCell(25).setCellValue((registro.getC_14080206()==null)?0.0:registro.getC_14080206());
				
				dataRow.getCell(26).setCellStyle(styleFloatDouble);
				dataRow.getCell(26).setCellValue((registro.getC_13720800()==null)?0.0:registro.getC_13720800());
				dataRow.getCell(27).setCellStyle(styleFloatDouble);
				dataRow.getCell(27).setCellValue((registro.getC_13720700()==null)?0.0:registro.getC_13720700());
				dataRow.getCell(28).setCellStyle(styleFloatDouble);
				dataRow.getCell(28).setCellValue((registro.getC_14080207()==null)?0.0:registro.getC_14080207());
				dataRow.getCell(29).setCellStyle(styleFloatDouble);
				dataRow.getCell(29).setCellValue((registro.getC_14080208()==null)?0.0:registro.getC_14080208());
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
			
			
			sheet.autoSizeColumn((short)22);
			sheet.autoSizeColumn((short)23);
			sheet.autoSizeColumn((short)24);
			sheet.autoSizeColumn((short)25);
			
			sheet.autoSizeColumn((short)26);
			sheet.autoSizeColumn((short)27);
			sheet.autoSizeColumn((short)28);
			sheet.autoSizeColumn((short)29);
			
			
			
		}
	
}
