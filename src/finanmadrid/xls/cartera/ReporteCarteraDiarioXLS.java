package finanmadrid.xls.cartera;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author amarroqu
 * 
 */
public class ReporteCarteraDiarioXLS extends GenerarExcel {
	
	private List<SqlCarteraContable2> cuantasContratoList;

	public ReporteCarteraDiarioXLS(List<SqlCarteraContable2> eprcList) {
		super(true, 38);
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
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO CARTERA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS CARTERA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA VENCIMIENTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA VENCIMIENTO_ACT"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA IVA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RFC"));
		//dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO PERSONA"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS CONTRATO")); 
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA ANUAL"));
//		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS RIA"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION APERTURA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA COMISION APERTURA"));
		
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
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ULTIMO PAGO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RECIBOS IMPAGADOS"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION INTERES DIFERIDO VIGENTE NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION INTERES DIFERIDO VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION INTERES DIFERIDO VENCIDO NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION INTERES DIFERIDO VENCIDO EXIGIBLE"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION IVA DIFERIDO VIGENTE NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION IVA DIFERIDO VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION IVA DIFERIDO VENCIDO NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION IVA DIFERIDO VENCIDO EXIGIBLE"));
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!cuantasContratoList.isEmpty()) {
				int index = 1;								
				
				for (SqlCarteraContable2 registro : cuantasContratoList) {
					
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
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoCartera()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatusCartera()));

					if (registro.getFechaVencimiento() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);						
						dataRow.getCell(col++).setCellValue(registro.getFechaVencimiento());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));	
					}
					
					dataRow.getCell(col).setCellStyle(styleDates);
					if(registro.getFechaVencimientoAct() != null) {
						dataRow.getCell(col++).setCellValue(registro.getFechaVencimientoAct());
					}else {
						dataRow.getCell(col++).setCellValue("");
					}
					

					
					
					if (TipoCartera.COMERCIAL.name().equals(registro.getTipoCartera())){
						
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString("EXENTO"));	
					} else {
					
						if (registro.getTasaIVA() != null) {
							dataRow.getCell(col).setCellStyle(styleFloatDouble);
							dataRow.getCell(col++).setCellValue(registro.getTasaIVA());
						} else {
							dataRow.getCell(col).setCellStyle(styleGeneral);
							dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));	
						}
						
						
					}
					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTitular()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getRfcCliente()));
					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoPersona()));
					
					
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
					
//					dataRow.getCell(col).setCellStyle(styleFloatDouble);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatusRIA()));
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComAperXDev().doubleValue());

					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getIvaComAperXDev().doubleValue());
					
					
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
					
					
					dataRow.getCell(col).setCellStyle(styleDates);
					if (registro.getFechaUltImp() != null){
						dataRow.getCell(col++).setCellValue(registro.getFechaUltImp());	
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if (registro.getRecibosImp() != null){
						dataRow.getCell(col++).setCellValue(registro.getRecibosImp().intValue());	
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIntVigNoEx().doubleValue());

					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIntVigEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIntVenNoEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIntVenEx().doubleValue());
					
					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIvaVigNoEx().doubleValue());

					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIvaVigEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIvaVenNoEx().doubleValue());
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					dataRow.getCell(col++).setCellValue(registro.getComiIvaVenEx().doubleValue());
					
					
					
					index++;
				}
				for (int i = 0; i < getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				} 
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"Al generar Reporte Cartera");
		}
	}

}

