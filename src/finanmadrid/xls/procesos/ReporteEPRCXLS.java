package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author amarroqu
 * 
 */
public class ReporteEPRCXLS extends GenerarExcel {

	private List<SqlEPRCBaseConsumo> eprcList;

	public ReporteEPRCXLS(List<SqlEPRCBaseConsumo> eprcList) {
		this.eprcList = eprcList;
		this.setContCol(47);
		this.setSubirRespons(true);
	}

	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha Registro"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha Activación"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha Vencimiento"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Número Contrato")); 
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Estatus"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Nombre Cliente"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Número Cliente"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Saldo Capital"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Comision Apertura"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Saldo Interes"));		

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Vencimiento Contrato"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Valor Factura"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Importe Finanaciado"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Vigencia	"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Vencimiento Periodo ACtual"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Meses Atraso RIA"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T4 Exigible"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T4 Exigible Mas Pendiente"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T4 Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T4 Voluntad Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T4 Pendiente"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T3 Exigible"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T3 Exigible Mas Pendiente"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T3 Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T3 Voluntad Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T3 Pendiente"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T2 Exigible"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T2 Exigible Mas Pendiente"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T2 Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T2 Voluntad Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T2 Pendiente"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T1 Exigible"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T1 Exigible Mas Pendiente"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T1 Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T1 Voluntad Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T1 Pendiente"));

		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T0 Exigible"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T0 Exigible Mas Pendiente"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T0 Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T0 Voluntad Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("T0 Pendiente"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PPA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("VBF"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Facturaciones Impagadas"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Covid Fecha inicio"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Covid Fecha fin"));
		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
//			int columnas = 44;
			generarEncabezado();
			
			if(!eprcList.isEmpty()) {
				int index = 1;								
				for (SqlEPRCBaseConsumo registro : eprcList) {
					dataRow = sheet.createRow(index);
					crearCeldas(this.getContCol(), 3);
					int col = 0;

					if (registro.getFechaRegistro() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getFechaRegistro());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getFechaActivacion() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getFechaActivacion());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					if (registro.getFechaVencimiento() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getFechaVencimiento());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getNumeroContrato() != null) {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(registro.getNumeroContrato());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getEstatus() != null) {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatus()));
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getNombreCliente() != null) {
						dataRow.getCell(col).setCellStyle(styleGeneral2);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombreCliente()));
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getNumeroCliente() != null) {
						dataRow.getCell(col).setCellStyle(styleGeneral2);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumeroCliente()));
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getSaldoCapital() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getSaldoCapital());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getComisionApertura() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getComisionApertura());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getFechaVencimiento() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getInteresDevengado());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getVtoContrato() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getVtoContrato());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getValorFactura() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getValorFactura());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getImporteFinanciado() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getImporteFinanciado());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					if (registro.getVigencia() != null) {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(registro.getVigencia());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getFechaPago() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getFechaPago());
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getVtoPeriodoActual() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getVtoPeriodoActual());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getMesesAtrasoRIA() != null) {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(registro.getMesesAtrasoRIA());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					if (registro.getT4Exigible() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT4Exigible());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT4ExigibleMasPendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT4ExigibleMasPendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT4Pago() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT4Pago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT4VolPago() != null) {
						dataRow.getCell(col).setCellStyle(stylePercent);
						dataRow.getCell(col++).setCellValue(registro.getT4VolPago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT4Pendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT4Pendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT3Exigible() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT3Exigible());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT3ExigibleMasPendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT3ExigibleMasPendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT3Pago() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT3Pago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT3VolPago() != null) {
						dataRow.getCell(col).setCellStyle(stylePercent);
						dataRow.getCell(col++).setCellValue(registro.getT3VolPago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT3Pendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT3Pendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT2Exigible() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT2Exigible());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT2ExigibleMasPendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT2ExigibleMasPendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT2Pago() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT2Pago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT2VolPago() != null) {
						dataRow.getCell(col).setCellStyle(stylePercent);
						dataRow.getCell(col++).setCellValue(registro.getT2VolPago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT2Pendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT2Pendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT1Exigible() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT1Exigible());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT1ExigibleMasPendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT1ExigibleMasPendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT1Pago() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT1Pago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT1VolPago() != null) {
						dataRow.getCell(col).setCellStyle(stylePercent);
						dataRow.getCell(col++).setCellValue(registro.getT1VolPago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT1Pendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT1Pendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT0Exigible() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT0Exigible());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT0ExigibleMasPendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT0ExigibleMasPendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT0Pago() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT0Pago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT0VolPago() != null) {
						dataRow.getCell(col).setCellStyle(stylePercent);
						dataRow.getCell(col++).setCellValue(registro.getT0VolPago());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getT0Pendiente() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getT0Pendiente());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getPpa() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getPpa());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getVbf() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getVbf());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					if (registro.getFacturacionesImpagadas() != null) {
						dataRow.getCell(col).setCellStyle(styleFloatDouble);
						dataRow.getCell(col++).setCellValue(registro.getFacturacionesImpagadas());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCovidFechaInicio() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getCovidFechaInicio());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					if (registro.getCovidFechaFin() != null) {
						dataRow.getCell(col).setCellStyle(styleDates);
						dataRow.getCell(col++).setCellValue(registro.getCovidFechaFin());
					} else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					index++;
				}
				
				for (int i = 0; i < this.getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				}
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar XLS EPRC");
		}
	}

}
