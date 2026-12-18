package finanmadrid.xls.pld;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlConsultaPld;
import finanmadrid.xls.GenerarExcel;

public class ConsultaPldXLS extends GenerarExcel {

	private List<SqlConsultaPld> listaConsultaPld;
	
	public ConsultaPldXLS(List<SqlConsultaPld> listaConsultaPld) {
			super();
			this.listaConsultaPld = listaConsultaPld;
		}

	private void generarEncabezadoRpt1(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("SOLICITUD"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("FECHA"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("CLIENTE"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("TIPO"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("RFC"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("IMPORTE FINANCIADO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("ESTATUS SOLICITUD"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("BENEFICIARIO"));
		
	}

	
	private int  reporte1(){

	int temp=0;
	int columnas=8;
	
	
		for(int j=1;j<=listaConsultaPld.size();j++){
			SqlConsultaPld registro= listaConsultaPld.get(j-1);
			if(j==1){
				dataRow = sheet.createRow(j-1);
				crearCeldas(columnas,1);
				generarEncabezadoRpt1();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas,3);
			//HSSFCell cellTemp;
			dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getId().getIdProsOper()==null)?"":registro.getId().getIdProsOper()+""));
			dataRow.getCell(1).setCellStyle(styleDates);
			dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getFechaEntrada()==null)?"":Parser.shDate(registro.getFechaEntrada())+""));
			dataRow.getCell(2).setCellStyle(styleDates);
			dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getNombreCompleto()==null)?"":registro.getNombreCompleto()));
			dataRow.getCell(3).setCellStyle(styleDates);
			dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getTipoPersona()==null)?"":registro.getTipoPersona()));
			dataRow.getCell(4).setCellStyle(styleDates);
			dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getRfc()==null)?"":registro.getRfc()));
			dataRow.getCell(5).setCellStyle(styleFloatDouble);
			dataRow.getCell(5).setCellValue((registro.getMonto()==null)?0.0:registro.getMonto());
			dataRow.getCell(6).setCellStyle(styleDates);
			dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getEstatus()==null)?"":registro.getEstatus()));
			dataRow.getCell(7).setCellStyle(styleDates);
			dataRow.getCell(7).setCellValue(new HSSFRichTextString((registro.getBeneficiario()==null)?"":registro.getBeneficiario()));
			
			
			temp=j+1;
		}
		sheet.autoSizeColumn((short)0);
		sheet.autoSizeColumn((short)1);
		sheet.autoSizeColumn((short)2);
		sheet.autoSizeColumn((short)3);
		sheet.autoSizeColumn((short)4);
		sheet.autoSizeColumn((short)5);
		sheet.autoSizeColumn((short)6);
		sheet.autoSizeColumn((short)7);
		
		
		return temp;
	}



	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte1();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte Consulta PLD XLS ");
		}

		
		
	}

}
