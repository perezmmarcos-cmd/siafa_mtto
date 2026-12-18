package finanmadrid.xls.catalogos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.xls.GenerarExcel;

public class CatalogoComisionPagosXLS extends GenerarExcel {

	List<String> cargaArchivoErroresList;

	public CatalogoComisionPagosXLS(List<String> cargaArchivoErroresList) {
		super();
		this.cargaArchivoErroresList = cargaArchivoErroresList;
	}

	private void generarEncabezadoDetalle(){
		dataRow = sheet.createRow(0);
		crearCeldas(1,1);
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("DESCRIPCION DE ERROR"));
	}
	
	
	@Override
	public void generarGrid() throws FinanMadridException {
		int columnas = 1;
		
		try {
			generarEncabezadoDetalle();
			if(cargaArchivoErroresList.size() > 0){
				int index = 1;	
				
				for (String registro : cargaArchivoErroresList) {
					
					dataRow = sheet.createRow(index);
					crearCeldas(columnas,1);
					dataRow.getCell((int)0).setCellStyle(style);
					dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro));
					index++;
				}
				
			}
			sheet.autoSizeColumn((short)0);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar formato Excel en ComisionPagosXLS.");
		}
	}
	
	
}
