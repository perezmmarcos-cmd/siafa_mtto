package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.Str;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteCNR;
import finanmadrid.xls.GenerarExcel;

public class ReporteCNRXLS extends GenerarExcel {
	private List <ReporteCNR> list;
	
	public ReporteCNRXLS(List <ReporteCNR> list, boolean subirRespons, int contCol) {
		super(subirRespons, contCol);
		this.list = list;
	}
	
	private void generarEncabezadoDetalle() {
		dataRow.setHeightInPoints(38.25f);
		int clm = 0;
		
		sheet.setColumnWidth(clm, 3800);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("IDENTIFICADOR DEL PRODUCTO"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("FOLIO DE CRÉDITO"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("FOLIO DEL CLIENTE"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("REESTRUCTURA"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("FECHA DE INICIO DEL CRÉDITO"));
		
		sheet.setColumnWidth(clm, 5000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("FECHA DE LA ULTIMA DISPOSICIÓN"));
		
		sheet.setColumnWidth(clm, 5000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("FECHA TEÓRICA DE VENCIMIENTO DEL CRÉDITO"));
		
		sheet.setColumnWidth(clm, 5500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("ESCALA DE LOS PERIODOS DE FACTURACIÓN DEL CRÉDITO"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PLAZO TOTAL"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("IMPORTE ORIGINAL DEL CRÉDITO"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("VALOR ORIGINAL DEL BIEN"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("TASA DE INTERES"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MECANISMO DE PAGO"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("FECHA DE CORTE"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("SALDO DEL CRÉDITO"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO EXIGIBLE"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO EXIGIBLE CAPITAL"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO EXIGIBLE INTERESES"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO EXIGIBLE COMISIONES"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO EXIGIBLE IVA"));
		
		sheet.setColumnWidth(clm, 7000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO EXIGIBLE COMISIONES POR FALTA DE PAGO"));		
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PAGO REALIZADO"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PAGO REALIZADO CAPITAL"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PAGO REALIZADO INTERESES"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PAGO REALIZADO COMISIONES"));
		
		sheet.setColumnWidth(clm, 3500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PAGO REALIZADO IVA"));
		
		sheet.setColumnWidth(clm, 7000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PAGO REALIZADO COMISIONES POR FALTA DE PAGO"));		
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("CLASIFICACIÓN DEL CRÉDITO AL FIN DE MES"));
		
		sheet.setColumnWidth(clm, 5500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("QUITAS, CONDONACIONES , BONIFICACIONES Y DESCUENTOS"));
		
		sheet.setColumnWidth(clm, 5000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("RELACIÓN DEL ACREDITADO CON LA INSTITUCIÓN"));
		
		sheet.setColumnWidth(clm, 5500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("CLAVE DE CONSULTA A LA SOCIEDAD DE INFORMACIÓN CREDITICIA"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("INDICADOR DE GARANTIA"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("NÚMERO DE GARANTIAS"));		
		
		sheet.setColumnWidth(clm, 5000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PROMEDIO DE PORCENTAJE DE PAGOS REALIZADOS"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("DÍAS DE ATRASO"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("NÚMERO DE ATRASOS"));
		
		sheet.setColumnWidth(clm, 4500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MESES TRANSCURRIDOS REPORTADO"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("SEGMENTO DE RIESGO"));
		
		sheet.setColumnWidth(clm, 4500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO A PAGAR REPORTADO"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("COCIENTE"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("ANTIGÜEDAD ACREDITADO"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("INGRESO MENSUAL DEL ACREDITADO"));
		
		sheet.setColumnWidth(clm, 5000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("EXPOSICIÓN INCUMPLIMIENTO TOTAL"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO RESERVAS A CONSTITUIR"));		
		
		sheet.setColumnWidth(clm, 5000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("METODOLOGÍA UTILIZADA PARA EL CÁLCULO DE RESERVAS"));
		
		sheet.setColumnWidth(clm, 5000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PROBABILIDAD DE INCUMPLIMIENTO INTERNA"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("SEVERIDAD PERDIDA INTERNA"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("EXPOSICIÓN INCUMPLIMIENTO INTERNA"));
		
		sheet.setColumnWidth(clm, 6000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO DE RESERVAS A CONSTITUIR PARA EL CRÉDITO INTERNO"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("AFORO"));
		
		sheet.setColumnWidth(clm, 3000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("ENGANCHE"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("VALOR TOTAL DEL BIEN A CREDITO"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("CAT DE ORIGINACION"));	
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("CAT CALCULADO POR LA EMPRESA"));
		
		sheet.setColumnWidth(clm, 4500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("MONTO EXIGIBLE SIN SEGUROS Y COMISIONES"));
		
		sheet.setColumnWidth(clm, 9000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("CATALOGO DE MODALIDAD DEL CALCULO DEL CAT QUE UTILICE LA INSTITUCION PARA EL CREDITO REPORTADO"));
		
		sheet.setColumnWidth(clm, 6500);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PRIMAS DE SEGUROS OBLIGATORIOS (INCLUYENDO EL SEGURO DE DAÑOS)"));
		
		sheet.setColumnWidth(clm, 4000);
		dataRow.getCell(clm++).setCellValue(new HSSFRichTextString("PRIMA DE SEGURO DE DAÑOS"));		
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		int index=0;
		int columnas=58;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 33);
		generarEncabezadoDetalle();
		for (ReporteCNR registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 33);
				
				
				if (registro.getIdProducto() != null) {
					dataRow.getCell(0).setCellStyle(styleIntegers2);
					dataRow.getCell(0).setCellValue(registro.getIdProducto());	
				} else {
					dataRow.getCell(0).setCellStyle(styleFondoRojo);
				}
				
				
				if (Str.tieneValor(registro.getFolioCredito())) {
					dataRow.getCell(1).setCellStyle(style19);
					dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getFolioCredito()));	
				} else {
					dataRow.getCell(1).setCellStyle(styleFondoRojo);
				}
				
				if (Str.tieneValor(registro.getFolioCliente())) {
					dataRow.getCell(2).setCellStyle(style19);
					dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getFolioCliente()));	
				} else {
					dataRow.getCell(2).setCellStyle(styleFondoRojo);
				}

				if (registro.getReestructura() != null) {
					dataRow.getCell(3).setCellStyle(styleIntegers2);
					dataRow.getCell(3).setCellValue(registro.getReestructura());	
				} else {
					dataRow.getCell(3).setCellStyle(styleFondoRojo);
				}
				
				if (Str.tieneValor(registro.getFechaInicioCredito())) {
					dataRow.getCell(4).setCellStyle(style19);
					dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getFechaInicioCredito()));	
				} else {
					dataRow.getCell(4).setCellStyle(styleFondoRojo);
				}
				
				if (Str.tieneValor(registro.getFechaReestructuracion())) {
					dataRow.getCell(5).setCellStyle(style19);
					dataRow.getCell(5).setCellValue(new HSSFRichTextString(registro.getFechaReestructuracion()));	
				} else {
					dataRow.getCell(5).setCellStyle(styleFondoRojo);
				}
				
				if (Str.tieneValor(registro.getFechaTVencimiento())) {
					dataRow.getCell(6).setCellStyle(style19);
					dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getFechaTVencimiento()));	
				} else {
					dataRow.getCell(6).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getEscalaPeriodos() != null) {
					dataRow.getCell(7).setCellStyle(styleIntegers2);
					dataRow.getCell(7).setCellValue(registro.getEscalaPeriodos());	
				} else {
					dataRow.getCell(7).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPlazoTotal() != null) {
					dataRow.getCell(8).setCellStyle(styleIntegers2);
					dataRow.getCell(8).setCellValue(registro.getPlazoTotal());	
				} else {
					dataRow.getCell(8).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getImporteOriginalCredito() != null) {
					dataRow.getCell(9).setCellStyle(styleDecimal);
					dataRow.getCell(9).setCellValue(registro.getImporteOriginalCredito());	
				} else {
					dataRow.getCell(9).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getValorOriginalBien() != null) {
					dataRow.getCell(10).setCellStyle(styleDecimal);
					dataRow.getCell(10).setCellValue(registro.getValorOriginalBien());	
				} else {
					dataRow.getCell(10).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getTasaInteres() != null) {
					dataRow.getCell(11).setCellStyle(styleDecimal);
					dataRow.getCell(11).setCellValue(registro.getTasaInteres());	
				} else {
					dataRow.getCell(11).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMecanismoPago() != null) {
					dataRow.getCell(12).setCellStyle(styleIntegers2);
					dataRow.getCell(12).setCellValue(registro.getMecanismoPago());	
				} else {
					dataRow.getCell(12).setCellStyle(styleFondoRojo);
				}
				
				if (Str.tieneValor(registro.getFechaCorte())) {
					dataRow.getCell(13).setCellStyle(style19);
					dataRow.getCell(13).setCellValue(new HSSFRichTextString(registro.getFechaCorte()));	
				} else {
					dataRow.getCell(13).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getSaldoCredito() != null) {
					dataRow.getCell(14).setCellStyle(styleDecimal);
					dataRow.getCell(14).setCellValue(registro.getSaldoCredito());	
				} else {
					dataRow.getCell(14).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoExigible() != null) {
					dataRow.getCell(15).setCellStyle(styleDecimal);
					dataRow.getCell(15).setCellValue(registro.getMontoExigible());	
				} else {
					dataRow.getCell(15).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoExigibleCapital() != null) {
					dataRow.getCell(16).setCellStyle(styleDecimal);
					dataRow.getCell(16).setCellValue(registro.getMontoExigibleCapital());	
				} else {
					dataRow.getCell(16).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoExigibleInteres() != null) {
					dataRow.getCell(17).setCellStyle(styleDecimal);
					dataRow.getCell(17).setCellValue(registro.getMontoExigibleInteres());	
				} else {
					dataRow.getCell(17).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoExigibleComision() != null) {
					dataRow.getCell(18).setCellStyle(styleDecimal);
					dataRow.getCell(18).setCellValue(registro.getMontoExigibleComision());	
				} else {
					dataRow.getCell(18).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoExigibleIva() != null) {
					dataRow.getCell(19).setCellStyle(styleDecimal);
					dataRow.getCell(19).setCellValue(registro.getMontoExigibleIva());	
				} else {
					dataRow.getCell(19).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoExigibleComFP() != null) {
					dataRow.getCell(20).setCellStyle(styleDecimal);
					dataRow.getCell(20).setCellValue(registro.getMontoExigibleComFP());	
				} else {
					dataRow.getCell(20).setCellStyle(styleFondoRojo);
				}				
				
				if (registro.getPagoRealizado() != null) {
					dataRow.getCell(21).setCellStyle(styleDecimal);
					dataRow.getCell(21).setCellValue(registro.getPagoRealizado());	
				} else {
					dataRow.getCell(21).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPagoRealizadoCapital() != null) {
					dataRow.getCell(22).setCellStyle(styleDecimal);
					dataRow.getCell(22).setCellValue(registro.getPagoRealizadoCapital());	
				} else {
					dataRow.getCell(22).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPagoRealizadoInteres() != null) {
					dataRow.getCell(23).setCellStyle(styleDecimal);
					dataRow.getCell(23).setCellValue(registro.getPagoRealizadoInteres());	
				} else {
					dataRow.getCell(23).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPagoRealizadoComision() != null) {
					dataRow.getCell(24).setCellStyle(styleDecimal);
					dataRow.getCell(24).setCellValue(registro.getPagoRealizadoComision());	
				} else {
					dataRow.getCell(24).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPagoRealizadoIva() != null) {
					dataRow.getCell(25).setCellStyle(styleDecimal);
					dataRow.getCell(25).setCellValue(registro.getPagoRealizadoIva());	
				} else {
					dataRow.getCell(25).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPagoRealizadoComFP() != null) {
					dataRow.getCell(26).setCellStyle(styleDecimal);
					dataRow.getCell(26).setCellValue(registro.getPagoRealizadoComFP());	
				} else {
					dataRow.getCell(26).setCellStyle(styleFondoRojo);
				}				
				
				if (registro.getClasificacionCredito() != null && registro.getClasificacionCredito() > 0) {
					dataRow.getCell(27).setCellStyle(styleIntegers2);
					dataRow.getCell(27).setCellValue(registro.getClasificacionCredito());
				} else {
					dataRow.getCell(27).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getQcbd() != null) {
					dataRow.getCell(28).setCellStyle(styleDecimal);
					dataRow.getCell(28).setCellValue(registro.getQcbd());	
				} else {
					dataRow.getCell(28).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getRelAcreditado() != null && registro.getRelAcreditado() > 0) {
					dataRow.getCell(29).setCellStyle(styleIntegers2);
					dataRow.getCell(29).setCellValue(registro.getRelAcreditado());
				} else {
					dataRow.getCell(29).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getCveConsulta()!= null){
					dataRow.getCell(30).setCellStyle(styleIntegers2);
					dataRow.getCell(30).setCellValue(registro.getCveConsulta());
				} else {
					dataRow.getCell(30).setCellStyle(styleFondoRojo);
				}				

				if (registro.getIndicadorGarantia()!= null){
					dataRow.getCell(31).setCellStyle(styleIntegers2);
					dataRow.getCell(31).setCellValue(registro.getIndicadorGarantia());
				} else {
					dataRow.getCell(31).setCellStyle(styleFondoRojo);
				}	
				
				if (registro.getNumeroGarantias()!= null){
					dataRow.getCell(32).setCellStyle(styleIntegers2);
					dataRow.getCell(32).setCellValue(registro.getNumeroGarantias());
				} else {
					dataRow.getCell(32).setCellStyle(styleFondoRojo);
				}					
				
				if (registro.getPromedioPorcentajePR() != null) {
					dataRow.getCell(33).setCellStyle(styleDecimal);
					dataRow.getCell(33).setCellValue(registro.getPromedioPorcentajePR());	
				} else {
					dataRow.getCell(33).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getDiasAtraso() != null) {
					dataRow.getCell(34).setCellStyle(styleIntegers2);
					dataRow.getCell(34).setCellValue(registro.getDiasAtraso());	
				} else {
					dataRow.getCell(34).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getAtr() != null) {
					dataRow.getCell(35).setCellStyle(styleIntegers2);
					dataRow.getCell(35).setCellValue(registro.getAtr());	
				} else {
					dataRow.getCell(35).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMesesSics() != null) {
					dataRow.getCell(36).setCellStyle(styleIntegers2);
					dataRow.getCell(36).setCellValue(registro.getMesesSics());	
				} else {
					dataRow.getCell(36).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getSegmentoRiesgo() != null) {
					dataRow.getCell(37).setCellStyle(styleIntegers2);
					dataRow.getCell(37).setCellValue(registro.getSegmentoRiesgo());	
				} else {
					dataRow.getCell(37).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoSics() != null) {
					dataRow.getCell(38).setCellStyle(styleDecimal);
					dataRow.getCell(38).setCellValue(registro.getMontoSics());	
				} else {
					dataRow.getCell(38).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getCociente() != null) {
					dataRow.getCell(39).setCellStyle(styleDecimal);
					dataRow.getCell(39).setCellValue(registro.getCociente());	
				} else {
					dataRow.getCell(39).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getAntiguedadAcreditado() != null) {
					dataRow.getCell(40).setCellStyle(styleIntegers2);
					dataRow.getCell(40).setCellValue(registro.getAntiguedadAcreditado());	
				} else {
					dataRow.getCell(40).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getIngresoMensual() != null) {
					dataRow.getCell(41).setCellStyle(styleDecimal);
					dataRow.getCell(41).setCellValue(registro.getIngresoMensual());
				} else {
					dataRow.getCell(41).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getExpIncumplimiento() != null) {
					dataRow.getCell(42).setCellStyle(styleDecimal);
					dataRow.getCell(42).setCellValue(registro.getExpIncumplimiento());
				} else {
					dataRow.getCell(42).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoReserva() != null) {
					dataRow.getCell(43).setCellStyle(styleDecimal);
					dataRow.getCell(43).setCellValue(registro.getMontoReserva());
				} else {
					dataRow.getCell(43).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMetodologia()!= null){
					dataRow.getCell(44).setCellStyle(styleIntegers2);
					dataRow.getCell(44).setCellValue(registro.getMetodologia());
				} else {
					dataRow.getCell(45).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPiInterna()!= null){
					dataRow.getCell(45).setCellStyle(styleDecimal);
					dataRow.getCell(45).setCellValue(registro.getPiInterna());
				} 
				
				if (registro.getSeveridadPerdidaInterna()!= null){
					dataRow.getCell(46).setCellStyle(styleDecimal);
					dataRow.getCell(46).setCellValue(registro.getSeveridadPerdidaInterna());
				} 
				
				if (registro.getExpIncumpInterna()!= null){
					dataRow.getCell(47).setCellStyle(styleDecimal);
					dataRow.getCell(47).setCellValue(registro.getExpIncumpInterna());
				} 
				
				if (registro.getMontoReservasConst()!= null){
					dataRow.getCell(48).setCellStyle(styleDecimal);
					dataRow.getCell(48).setCellValue(registro.getMontoReservasConst());
				} 
				
				if (registro.getAforo()!= null){
					dataRow.getCell(49).setCellStyle(styleDecimal);
					dataRow.getCell(49).setCellValue(registro.getAforo());
				} else {
					dataRow.getCell(49).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getEnganche()!= null){
					dataRow.getCell(50).setCellStyle(styleDecimal);
					dataRow.getCell(50).setCellValue(registro.getEnganche());
				} else {
					dataRow.getCell(50).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getValorTotalBienACredito()!= null){
					dataRow.getCell(51).setCellStyle(styleDecimal);
					dataRow.getCell(51).setCellValue(registro.getValorTotalBienACredito());
				} else {
					dataRow.getCell(51).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getCat()!= null){
					dataRow.getCell(52).setCellStyle(styleDecimal);
					dataRow.getCell(52).setCellValue(registro.getCat());
				} else {
					dataRow.getCell(52).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getCatPublicidad()!= null){
					dataRow.getCell(53).setCellStyle(styleDecimal);
					dataRow.getCell(53).setCellValue(registro.getCatPublicidad());
				} else {
					dataRow.getCell(53).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getMontoExigibleSinSeguros()!= null){
					dataRow.getCell(54).setCellStyle(styleDecimal);
					dataRow.getCell(54).setCellValue(registro.getMontoExigibleSinSeguros());
				} else {
					dataRow.getCell(54).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getCatalogoModCAT()!= null){
					dataRow.getCell(55).setCellStyle(styleIntegers2);
					dataRow.getCell(55).setCellValue(registro.getCatalogoModCAT());
				} else {
					dataRow.getCell(55).setCellStyle(styleFondoRojo);
				}
				
				if (registro.getPrimaSeguroObligatorio()!= null){
					dataRow.getCell(56).setCellStyle(styleDecimal);
					dataRow.getCell(56).setCellValue(registro.getPrimaSeguroObligatorio());
				} else {
					dataRow.getCell(56).setCellStyle(styleFondoRojo);
				}
			
				if (registro.getPrimaSeguroDanios()!= null){
					dataRow.getCell(57).setCellStyle(styleDecimal);
					dataRow.getCell(57).setCellValue(registro.getPrimaSeguroDanios());
				} else {
					dataRow.getCell(57).setCellStyle(styleFondoRojo);
				}
			}
					
		}
}
