package finanmadrid.xls.consultas;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.beans.consulta.ConsultaTasaActualBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.xls.GenerarExcel;

public class PromedioTasaPonderadaXLS extends GenerarExcel {

	private List<ConsultaTasaActualBean> list;
	private Double tasaActual;
	
	public PromedioTasaPonderadaXLS(List<ConsultaTasaActualBean> list, Double tasaActual){
		this.list = list;
		this.tasaActual = tasaActual;
		this.setContCol(3);
		this.setSubirRespons(true);
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NUMERO CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
	
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			int columnas = 3;
			generarEncabezado();
			
			if(!list.isEmpty()){
				int index = 1;				
				HSSFCellStyle estilo ;
				for (ConsultaTasaActualBean registro : list) {
					dataRow = sheet.createRow(index);
					crearCeldas(columnas,3);
					int col = 0;
					//NUMERO CONTRATO
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNoContrato()));
					
					//TASA
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(registro.getTasaActual());

					//DESCRIPCION
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDescripcion()));
					
					index++;
				}
				for (int i = 0; i < columnas; i++) {				
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar XLS Promedio Tasa Ponderada");
		}
		
	}

}
