package finanmadrid.xls;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReporteBuroOperacionesMopet;

public class ReporteMopetBXLS extends GenerarExcel {

	private List<SqlReporteBuroOperacionesMopet> lista;
	
	public ReporteMopetBXLS(List<SqlReporteBuroOperacionesMopet> lista){
		this.lista = lista;
	}
	
	/**
	 * 
	 */
	private void generarEncabezadoRpt1(){

		dataRow.getCell(0).setCellValue(new HSSFRichTextString("Solicitud"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("Mop"));
		
	}
	
	
	/**
	 * 
	 * @return
	 */
	private int  reporte1(){
	int temp=0;
	int columnas=10;
	
		for(int j=1;j<=lista.size();j++){
			SqlReporteBuroOperacionesMopet registro= lista.get(j-1);
			if(j==1){
				dataRow = sheet.createRow(j-1);
				crearCeldas(columnas,1);
				generarEncabezadoRpt1();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas,3);
			dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getIdProsOper()==null)?"":registro.getIdProsOper()+""));
			dataRow.getCell(1).setCellStyle(styleGeneral);
			dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getMop()==null)?"":registro.getMop()+""));
			
			temp=j+1;
		}
		dataRow = sheet.createRow(temp);
		sheet.autoSizeColumn((short)0);
		sheet.autoSizeColumn((short)1);
		return temp;
	}
	
	/**
	 * 
	 */
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
				reporte1();
			} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteBuroXLS");
		}
		
	}
	

}
