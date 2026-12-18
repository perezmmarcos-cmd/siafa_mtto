package finanmadrid.xls.cobranza;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReporteAdminCobranza;
import finanmadrid.xls.GenerarExcel;
public class ReporteAdminCobranzaXLS extends GenerarExcel {

	private List<SqlReporteAdminCobranza> reporteAdminCobranzaList;

	public ReporteAdminCobranzaXLS(List<SqlReporteAdminCobranza> reporteAdminCobranzaList) {
		this.reporteAdminCobranzaList = reporteAdminCobranzaList;
		this.setContCol(34);
		this.setSubirRespons(true);
	}

	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteAdminCobranza");
		}
		
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("NOMBRE_CLIENTE"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("NOMBRE_EJECUTIVO"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("AGENCIA")); 
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("FECHA_INICIO"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("FECHA_TERMINO"));
		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("FECHA_TIPO_PLAN"));
		dataRow.getCell((int)7).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell((int)8).setCellValue(new HSSFRichTextString("AUTO_GARANTIA"));
		dataRow.getCell((int)9).setCellValue(new HSSFRichTextString("SUB_MARCA_VERSION"));
		dataRow.getCell((int)10).setCellValue(new HSSFRichTextString("MODELO"));
		dataRow.getCell((int)11).setCellValue(new HSSFRichTextString("VALOR_GAREANTIA"));
		dataRow.getCell((int)12).setCellValue(new HSSFRichTextString("RFC_CLIENTE"));
		dataRow.getCell((int)13).setCellValue(new HSSFRichTextString("TASA_INTERES"));
		dataRow.getCell((int)14).setCellValue(new HSSFRichTextString("TOTAL_A_FINANCIAR"));
		dataRow.getCell((int)15).setCellValue(new HSSFRichTextString("COMISION_APERTURA"));
		dataRow.getCell((int)16).setCellValue(new HSSFRichTextString("SALDO_INSOLUTO"));
		dataRow.getCell((int)17).setCellValue(new HSSFRichTextString("FECHA_SIG_PAGO"));
		dataRow.getCell((int)18).setCellValue(new HSSFRichTextString("MONTO_SIG_PAGO"));
		dataRow.getCell((int)19).setCellValue(new HSSFRichTextString("TOTAL_VENCIDO"));
		dataRow.getCell((int)20).setCellValue(new HSSFRichTextString("MORATORIOS"));
		dataRow.getCell((int)21).setCellValue(new HSSFRichTextString("DIAS_DE_IMPAGO"));
		dataRow.getCell((int)22).setCellValue(new HSSFRichTextString("INTERES_DEVENGADO_MES"));
		dataRow.getCell((int)23).setCellValue(new HSSFRichTextString("SALDO_TOTAL_A_LIQUIDAR"));
		dataRow.getCell((int)24).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		dataRow.getCell((int)25).setCellValue(new HSSFRichTextString("ESTATUS_CREDITO"));
		dataRow.getCell((int)26).setCellValue(new HSSFRichTextString("FECHA_ULT_GESTION"));
		dataRow.getCell((int)27).setCellValue(new HSSFRichTextString("RESULTADO_GESTION"));
		
		dataRow.getCell((int)28).setCellValue(new HSSFRichTextString("TELEFONO_CASA"));
		dataRow.getCell((int)29).setCellValue(new HSSFRichTextString("TELEFONO_OFICINA"));
		dataRow.getCell((int)30).setCellValue(new HSSFRichTextString("TELEFONO_CELULAR"));
		dataRow.getCell((int)31).setCellValue(new HSSFRichTextString("TELEFONO_NEXTEL"));
		dataRow.getCell((int)32).setCellValue(new HSSFRichTextString("TELEFONO_OTROS"));
		dataRow.getCell((int)33).setCellValue(new HSSFRichTextString("CORREO"));
		
		
		
		
	}

	private int reporte(){
			int temp=0;
			int columnas = 34;
			
				int index = 1;				
				for (int j=1;j<=reporteAdminCobranzaList.size();j++) {
					SqlReporteAdminCobranza registro = reporteAdminCobranzaList.get(j-1);
					if(j==1){
						dataRow = sheet.createRow(index);
						crearCeldas(columnas,1);
						generarEncabezado();
					}
					dataRow = sheet.createRow(j);
					crearCeldas(columnas,3);
					
					if(registro.getNumeroContrato() != null){
					dataRow.getCell((int)0).setCellStyle(styleGeneral);
					dataRow.getCell((int)0).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					}
					if(registro.getNombreCliente() != null){
					dataRow.getCell((int)1).setCellStyle(styleGeneral);
					dataRow.getCell((int)1).setCellValue(new HSSFRichTextString(registro.getNombreCliente()));
					}
					if(registro.getNombreEjecutivo() != null){
					dataRow.getCell((int)2).setCellStyle(styleFloatDouble);
					dataRow.getCell((int)2).setCellValue(registro.getNombreEjecutivo());
					}
					if(registro.getAgencia() != null){
					dataRow.getCell((int)3).setCellStyle(styleGeneral);
					dataRow.getCell((int)3).setCellValue(registro.getAgencia());
					}
					if(registro.getFechaInicio() != null){
					dataRow.getCell((int)4).setCellStyle(styleDates);
					dataRow.getCell((int)4).setCellValue(registro.getFechaInicio());
					}
					if(registro.getFechaTermino() != null){
						dataRow.getCell((int)5).setCellStyle(styleDates);
						dataRow.getCell((int)5).setCellValue(registro.getFechaTermino());
					}
					if(registro.getTipoPlan() != null){
						dataRow.getCell((int)6).setCellStyle(styleGeneral);
						dataRow.getCell((int)6).setCellValue(registro.getTipoPlan());
					}
					if(registro.getPlazo() != null){
						dataRow.getCell((int)7).setCellStyle(styleGeneral);
						dataRow.getCell((int)7).setCellValue(registro.getPlazo());
					}
					if(registro.getAutoGarantia() != null){
						dataRow.getCell((int)8).setCellStyle(styleGeneral);
						dataRow.getCell((int)8).setCellValue(registro.getAutoGarantia());
					}
					if(registro.getSubMarcaVersion() != null){
						dataRow.getCell((int)9).setCellStyle(styleGeneral);
						dataRow.getCell((int)9).setCellValue(registro.getSubMarcaVersion());
					}
					if(registro.getModelo() != null){
						dataRow.getCell((int)10).setCellStyle(styleGeneral);
						dataRow.getCell((int)10).setCellValue(registro.getModelo());
					}
					if(registro.getValorGarantia() != null){
						dataRow.getCell((int)11).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)11).setCellValue(registro.getValorGarantia());
					}
					if(registro.getRfcCliente() != null){
						dataRow.getCell((int)12).setCellStyle(styleGeneral);
						dataRow.getCell((int)12).setCellValue(registro.getRfcCliente());
					}
					if(registro.getTasaInteres() != null){
						dataRow.getCell((int)13).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)13).setCellValue(registro.getTasaInteres());
					}
					if(registro.getTotalAfinanciar() != null){
						dataRow.getCell((int)14).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)14).setCellValue(registro.getTotalAfinanciar());
					}
					if(registro.getComisionApertura() != null){
						dataRow.getCell((int)15).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)15).setCellValue(registro.getComisionApertura());
					}
					if(registro.getSaldoInsoluto() != null){
						dataRow.getCell((int)16).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)16).setCellValue(registro.getSaldoInsoluto());
					}
					if(registro.getFechaSigPago() != null){
						dataRow.getCell((int)17).setCellStyle(styleDates);
						dataRow.getCell((int)17).setCellValue(registro.getFechaSigPago());
					}
					if(registro.getMontoSigPago() != null){
						dataRow.getCell((int)18).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)18).setCellValue(registro.getMontoSigPago());
					}
					if(registro.getTotalVencido() != null){
						dataRow.getCell((int)19).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)19).setCellValue(registro.getTotalVencido());
					}
					if(registro.getMoratorios() != null){
						dataRow.getCell((int)20).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)20).setCellValue(registro.getMoratorios());
					}
					if(registro.getDiasDeImpago() != null){
						dataRow.getCell((int)21).setCellStyle(styleGeneral);
						dataRow.getCell((int)21).setCellValue(registro.getDiasDeImpago());
					}
					if(registro.getIntDevengadoMes() != null){
						dataRow.getCell((int)22).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)22).setCellValue(registro.getIntDevengadoMes());
					}
					if(registro.getSaldoTotalAliquidar() != null){
						dataRow.getCell((int)23).setCellStyle(styleFloatDouble);
						dataRow.getCell((int)23).setCellValue(registro.getSaldoTotalAliquidar());
					}
					if(registro.getPropietario() != null){
						dataRow.getCell((int)24).setCellStyle(styleGeneral);
						dataRow.getCell((int)24).setCellValue(registro.getPropietario());
					}
					if(registro.getEstatusCredito() != null){
						dataRow.getCell((int)25).setCellStyle(styleGeneral);
						dataRow.getCell((int)25).setCellValue(registro.getEstatusCredito());
					}
					if(registro.getFechaUltGestion() != null){
						dataRow.getCell((int)26).setCellStyle(styleDates);
						dataRow.getCell((int)26).setCellValue(registro.getFechaUltGestion());
					}
					
					if(registro.getResultadoGestion()!= null){
						dataRow.getCell((int)27).setCellStyle(styleDates);
						dataRow.getCell((int)27).setCellValue(registro.getResultadoGestion());
					}
					
					if(registro.getTelefonoCasa() != null){
						dataRow.getCell((int)28).setCellStyle(styleGeneral);
						dataRow.getCell((int)28).setCellValue(registro.getTelefonoCasa());
					}
					
					if(registro.getTelefonoOficina() != null){
						dataRow.getCell((int)29).setCellStyle(styleGeneral);
						dataRow.getCell((int)29).setCellValue(registro.getTelefonoOficina());
					}
					
					if(registro.getTelefonoCelular() != null){
						dataRow.getCell((int)30).setCellStyle(styleGeneral);
						dataRow.getCell((int)30).setCellValue(registro.getTelefonoCelular());
					}
					
					if(registro.getTelefonoNextel() != null){
						dataRow.getCell((int)31).setCellStyle(styleGeneral);
						dataRow.getCell((int)31).setCellValue(registro.getTelefonoNextel());
					}
					
					if(registro.getTelefonoOtros() != null){
						dataRow.getCell((int)32).setCellStyle(styleGeneral);
						dataRow.getCell((int)32).setCellValue(registro.getTelefonoOtros());
					}
					
					if(registro.getCorreo() != null){
						dataRow.getCell((int)33).setCellStyle(styleGeneral);
						dataRow.getCell((int)33).setCellValue(registro.getCorreo());
					}
					
					temp=j+1;
				}
			
				sheet.autoSizeColumn((int)0);
				sheet.autoSizeColumn((int)1);
				sheet.autoSizeColumn((int)2);
				sheet.autoSizeColumn((int)3);
				sheet.autoSizeColumn((int)4);
				sheet.autoSizeColumn((int)5);
				sheet.autoSizeColumn((int)6);
				sheet.autoSizeColumn((int)7);
				sheet.autoSizeColumn((int)8);
				sheet.autoSizeColumn((int)9);
				sheet.autoSizeColumn((int)10);
				sheet.autoSizeColumn((int)11);
				sheet.autoSizeColumn((int)12);
				sheet.autoSizeColumn((int)13);
				sheet.autoSizeColumn((int)14);
				sheet.autoSizeColumn((int)15);
				sheet.autoSizeColumn((int)16);
				sheet.autoSizeColumn((int)17);
				sheet.autoSizeColumn((int)18);
				sheet.autoSizeColumn((int)19);
				sheet.autoSizeColumn((int)20);
				sheet.autoSizeColumn((int)21);
				sheet.autoSizeColumn((int)22);
				sheet.autoSizeColumn((int)23);
				sheet.autoSizeColumn((int)24);
				sheet.autoSizeColumn((int)25);
				sheet.autoSizeColumn((int)26);
				sheet.autoSizeColumn((int)27);
				
				sheet.autoSizeColumn((int)28);
				sheet.autoSizeColumn((int)29);
				sheet.autoSizeColumn((int)30);
				sheet.autoSizeColumn((int)31);
				sheet.autoSizeColumn((int)32);
				sheet.autoSizeColumn((int)33);
				return temp;
				
			
	}

}
