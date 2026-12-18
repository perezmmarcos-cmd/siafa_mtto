package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwInsolvencias;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author amarroqu
 * 
 */
public class InsolvenciasXLS extends GenerarExcel {

	private List<VwInsolvencias> insolvenciasList;

	public InsolvenciasXLS(List<VwInsolvencias> insolvenciasList) {
		this.insolvenciasList = insolvenciasList;
		this.setContCol(15);
		this.setSubirRespons(true);
	}

	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(1,1);
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("INSOLVENCIAS"));

		dataRow = sheet.createRow(1);
		crearCeldas(getContCol(),1);
		int col = 0;
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RECIBO IA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PORCENTAJE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INSOLUTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CODIGO INSOLVENCIA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("DESCRIPCION INSOLVENCIA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MONTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SALDO INSOLVENCIA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MESES VENCIMIENTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IMPAGADOS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO PERSONA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		
		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!insolvenciasList.isEmpty()){
				int index = 2;								
				for (VwInsolvencias registro : insolvenciasList) {
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol(),3);
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOperaciones().getNumeroContrato() != null ? registro.getOperaciones().getNumeroContrato() : ""));

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombrePersona()));

					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					if (registro.getUltimoPago() != null){
						dataRow.getCell(col++).setCellValue(registro.getUltimoPago());
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getPorcentaje()!= null ? registro.getPorcentaje() : 0);
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getInsoluto()!= null ?registro.getInsoluto() : 0);
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(registro.getCodigoInsolvencia()!= null ? registro.getCodigoInsolvencia(): 0);
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDescripcionInsolv()!= null ? registro.getDescripcionInsolv():""));
					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getInsolvencia());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getSaldoInsolvencia()!= null ? registro.getSaldoInsolvencia() : 0);

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getStatus()));

					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(registro.getMesesVencimiento()!= null ? registro.getMesesVencimiento() : 0);

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(registro.getImpagados() != null ? registro.getImpagados() : 0);					

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoPersona()));					

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPropietario()));
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getFechaActivacion());
					
					index++;
				}
				for (int i = 0; i < getContCol(); i++) {				
					sheet.autoSizeColumn((short) i);
				} 
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de insolvencias");
		}
	}

}
