package finanmadrid.xls.contables;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.NaturalezaContable;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.xls.GenerarExcel;
/**
 * 
 * @author amarroqu
 *
 */
public class GeneraContablesXLS extends GenerarExcel {
	private static final long serialVersionUID = 1L;

	List<VwLayoutContables> vwLayoutContables;
	
	
	
	public GeneraContablesXLS(List<VwLayoutContables> vwLayoutContables) {
		super();
		this.vwLayoutContables = vwLayoutContables;
		this.setContCol(13);
		this.setSubirRespons(true);
	}

	private void generarEncabezadoDetalle(){
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CUENTA"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("PERIODO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("FECHA"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("IMPORTE"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("NATURALEZA"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("TIPO_ASIENTO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("REFERENCIA"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("DESCRIPCION"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("NUM_CONTRATO"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("CENTRO_COSTOS"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("AGENTE"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("PROVEEDOR"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("SUBIDENTIFICADOR"));
		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		int columnas = 13;
		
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
					if (NaturalezaContable.CREDITO.getAbv().equals(registro.getNaturaleza())){
						importe *= -1;						
					}
					dataRow.getCell(3).setCellStyle(styleFloatDouble);
					dataRow.getCell(3).setCellValue(importe);
					dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getNaturaleza()));
					
					dataRow.getCell(5).setCellValue(new HSSFRichTextString(registro.getTipoAsiento()));
					dataRow.getCell(6).setCellValue(new HSSFRichTextString(Parser.rpad(registro.getReferencia().toString(), '0', 15)));
					dataRow.getCell(7).setCellValue(new HSSFRichTextString(registro.getDescripcion()));
					dataRow.getCell(8).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					dataRow.getCell(9).setCellValue(new HSSFRichTextString(registro.getCentroCostos()));
					dataRow.getCell(10).setCellValue(new HSSFRichTextString(registro.getAgente()));
					dataRow.getCell(11).setCellValue(new HSSFRichTextString(registro.getProveedores()));
					dataRow.getCell(12).setCellValue(new HSSFRichTextString(registro.getSubidentificador()));
					
					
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
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar formato Excel.");
		}
	}
}
