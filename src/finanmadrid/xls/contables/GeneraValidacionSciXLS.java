package finanmadrid.xls.contables;

import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.pojo.CatMinimo;
import finanmadrid.xls.GenerarExcel;


public class GeneraValidacionSciXLS extends GenerarExcel {

	List<VwLayoutContables> vwLayoutContables;
	List<CatMinimo> catMinimoList;
	int count1 = 0;
	int count2 = 0;
	
	public GeneraValidacionSciXLS(List<VwLayoutContables> vwLayoutContables, List<CatMinimo> catMinimoList) {
		super();
		this.vwLayoutContables = vwLayoutContables;
		this.catMinimoList = catMinimoList;
		this.setContCol(10);
		this.setSubirRespons(true);
	}

	private void generarEncabezadoDetalle(){
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CUENTA FINANMADRID"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("PERIODO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("FECHA CONTABLE"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("IMPORTE"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("NATURALEZA"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("REFERENCIA"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("DESCRIPCION"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("NUM_CONTRATO"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("FECHA DE GENERACION"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("CUENTA CIBANCO"));
		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		int columnas = 10;
		
		try {
			generarEncabezadoDetalle();
			if(vwLayoutContables.size() > 0){
				int index = 1;	
				
				for (VwLayoutContables registro : vwLayoutContables) {
					
					dataRow = sheet.createRow(index);
					crearCeldas(columnas,3);
					
					dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getIdCuenta().toString()));
					dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getPeriodo()));
					
					dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getFecha()));
					
					double importe = registro.getImporte();
					if (registro.getNaturaleza().equals("AB")){
						importe *= -1;						
					}
					
					dataRow.getCell(3).setCellStyle(styleFloatDouble);
					dataRow.getCell(3).setCellValue(importe);
					dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getNaturaleza()));
					dataRow.getCell(5).setCellValue(new HSSFRichTextString(Parser.rpad(registro.getReferencia().toString(), '0', 15)));
					dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getDescripcion()));
					dataRow.getCell(7).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					dataRow.getCell(8).setCellValue(new HSSFRichTextString(Parser.shDate(new Date())));
					count1++;
					for (CatMinimo element : catMinimoList) {
						count2++;
						try {
							dataRow.getCell(9).setCellValue(new HSSFRichTextString((element==null?"":element.getClaveCiBanco())));
						} catch (Exception e) {
							e.printStackTrace();
						}
						
						if(count1 == count2){
							count2=0;
							break;
						}
					} 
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
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar formato Excel en GeneraValidacionSciXLS.");
		}
	}


}
