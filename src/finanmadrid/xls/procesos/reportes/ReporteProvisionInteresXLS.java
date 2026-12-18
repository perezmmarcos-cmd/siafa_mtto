package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.RptProvisionIntereses;
import finanmadrid.xls.GenerarExcel;

public class ReporteProvisionInteresXLS extends GenerarExcel{

	private List<RptProvisionIntereses> detalles;
	public void generarGrid() throws FinanMadridException {
		try {
			bodyExcel();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte XLS provision de intereses.");
		}

	}
	public ReporteProvisionInteresXLS(List<RptProvisionIntereses> detalles){
		super(true, 20);
		this.detalles = detalles;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("NUMERO CONTRATO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("NUMERO RECIBO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("IMPORTE INTERES TOTAL"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("IMPORTE DE LA PROV."));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("IVA_AMORTIZA "));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("IVA DE LA PROV. ACUMULADA "));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("IMPORTE DE LA PROV. DEL MES."));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("IVA DE LA PROV. DEL MES"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("COBRO DEL INTERES DEL MES"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("IVA DEL COBRO DEL INTERES DEL MES"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("ESTATUS DEL CONTRATO"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("CARTERA"));
		
	}
	/**
	 * 
	 */
	private void bodyExcel(){
		
		int columnas=12;
		sheet.setColumnWidth( 0, (short) (3 * 1000));
		sheet.setColumnWidth( 1, (short) (4 * 1000));
		sheet.setColumnWidth( 2, (short) (5 * 1000));
		sheet.setColumnWidth( 3, (short) (5 * 1000));
		sheet.setColumnWidth( 4, (short) (4 * 1000));
		sheet.setColumnWidth( 6, (short) (3 * 1000));
		sheet.setColumnWidth( 7, (short) (3 * 1000));
		sheet.setColumnWidth( 9, (short) (5 * 1000));
		sheet.setColumnWidth( 10, (short) (5 * 1000));
		sheet.setColumnWidth( 11, (short) (5 * 1000));

				dataRow = sheet.createRow(0);
				crearCeldas(columnas,1);
				generarEncabezadoDetalle();
			for(int j=1;j<=detalles.size();j++){
				RptProvisionIntereses registro= detalles.get(j-1);
				dataRow = sheet.createRow(j);
				crearCeldas(columnas,3);
			
				
				//cuerpo del grid
				try{					
					dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getId().getNumeroContrato()));					
					dataRow.getCell(1).setCellValue(registro.getId().getNumeroRecibo());
									
				}
				catch(Exception e ){
					e.printStackTrace();
				}
				
				if(registro.getInteresAmortiza()!=null){								
					dataRow.getCell(2).setCellValue(registro.getInteresAmortiza());
				}
				dataRow.getCell(2).setCellStyle(styleFloatDouble);
				if(registro.getInteresAcumulado()!=null){								
					dataRow.getCell(3).setCellValue(registro.getInteresAcumulado());
					dataRow.getCell(3).setCellStyle(styleFloatDouble);
				}
				if(registro.getIvaAmortiza()!=null){								
					dataRow.getCell(4).setCellValue(registro.getIvaAmortiza());
					dataRow.getCell(4).setCellStyle(styleFloatDouble);
				}
				if(registro.getIvaAcumulado()!=null){								
					dataRow.getCell(5).setCellValue(registro.getIvaAcumulado());
					dataRow.getCell(5).setCellStyle(styleFloatDouble);
				}
				
				if(registro.getInteresRpt()!=null){								
					dataRow.getCell(6).setCellValue(registro.getInteresRpt());
					dataRow.getCell(6).setCellStyle(styleFloatDouble);
				}
				if(registro.getIvaRpt()!=null){								
					dataRow.getCell(7).setCellValue(registro.getIvaRpt());
					dataRow.getCell(7).setCellStyle(styleFloatDouble);
				}
				if(registro.getCobroInteres()!=null){								
					dataRow.getCell(8).setCellValue(registro.getCobroInteres());
					dataRow.getCell(8).setCellStyle(styleFloatDouble);
				}
				if(registro.getCobroIva()!=null){								
					dataRow.getCell(9).setCellValue(registro.getCobroIva());
					dataRow.getCell(9).setCellStyle(styleFloatDouble);
				}
				dataRow.getCell(10).setCellValue(new HSSFRichTextString((registro.getDescripcion()==null)?"":registro.getDescripcion()));

				dataRow.getCell(11).setCellValue(new HSSFRichTextString((registro.getCartera().isEmpty())?"":registro.getCartera()));
				
			}
			sheet.autoSizeColumn((short)5);
			sheet.autoSizeColumn((short)8);
			sheet.autoSizeColumn((short)10);
			sheet.autoSizeColumn((short)11);
	}

}
