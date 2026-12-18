package finanmadrid.xls.cartera;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlCarteraContable;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author amarroqu
 * 
 */
public class ReporteCarteraXLS extends GenerarExcel {
	
	private List<SqlCarteraContable> cuantasContratoList;

	public ReporteCarteraXLS(List<SqlCarteraContable> eprcList) {
		super(true, 21);
		this.cuantasContratoList = eprcList;
	}

	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CARTERA"));	
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA FIRMA"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO PERSONA"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS")); 
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA ANUAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS RIA"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VIGENTE NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VENCIDO NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VENCIDO EXIGIBLE"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VIGENTE NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VENCIDO NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VENCIDO EXIGIBLE"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VIGENTE NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VENCIDO NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VENCIDO EXIGIBLE"));
		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!cuantasContratoList.isEmpty()) {
				int index = 1;								
				
				for (SqlCarteraContable registro : cuantasContratoList) {
					
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol());
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCartera()));
					
					dataRow.getCell(col).setCellStyle(styleDates);
					dataRow.getCell(col++).setCellValue(registro.getFechaFirma());

					dataRow.getCell(col).setCellStyle(styleDates);
					dataRow.getCell(col++).setCellValue(registro.getFechaActivacion());
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoPersona()));
					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatus()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					if (registro.getPlazo() != null){
						dataRow.getCell(col++).setCellValue(registro.getPlazo());	
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
	
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if (registro.getPlazo() != null){
						dataRow.getCell(col++).setCellValue(registro.getTasaAnual());	
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatusRIA()));
					
					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getCapVigNoEx().doubleValue());

					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getCapVigEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getCapVenNoEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getCapVenEx().doubleValue());
					
					

					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIntVigNoEx().doubleValue());

					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIntVigEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIntVenNoEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIntVenEx().doubleValue());
					
					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIvaVigNoEx().doubleValue());

					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIvaVigEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIvaVenNoEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIvaVenEx().doubleValue());
					
					index++;
				}
				for (int i = 0; i < getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				} 
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar Reporte Cartera");
		}
	}

}
