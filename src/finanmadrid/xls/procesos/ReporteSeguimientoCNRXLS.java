package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.Str;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.SeguimientoBIBM;
import finanmadrid.xls.GenerarExcel;

public class ReporteSeguimientoCNRXLS extends GenerarExcel {
	private List <SeguimientoBIBM> list;
	
	public ReporteSeguimientoCNRXLS(List <SeguimientoBIBM> list, boolean subirRespons, int contCol) {
		super(subirRespons, contCol);
		this.list = list;
	}
	
	private void generarEncabezadoDetalle() {
		
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("C1_ID_PRODUCTO PRODUCTO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("C2_NUM_CONTRATO"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("C3_NUM_CLIENTE"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("C4_ETAPAS"));
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("C5_REESTRUCTURA"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("C6_FECHA_ORIGEN ORIGEN CREDITO"));
		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("C7_FECHA_REG"));
		dataRow.getCell((int)7).setCellValue(new HSSFRichTextString("C8_FECHA_VTO "));
		dataRow.getCell((int)8).setCellValue(new HSSFRichTextString("C9_FECHA_VTO_REEST"));
		dataRow.getCell((int)9).setCellValue(new HSSFRichTextString("C10_EDO_CUENTA_PAPEL"));
		dataRow.getCell((int)10).setCellValue(new HSSFRichTextString("C11_PERIODOS"));
		dataRow.getCell((int)11).setCellValue(new HSSFRichTextString("C12_PLAZO_TOTAL"));
		dataRow.getCell((int)12).setCellValue(new HSSFRichTextString("C13_PLAZO_REMANENTE"));
		dataRow.getCell((int)13).setCellValue(new HSSFRichTextString("C14_IMPORTE_CREDITO"));
		dataRow.getCell((int)14).setCellValue(new HSSFRichTextString("C15_VB"));
		dataRow.getCell((int)15).setCellValue(new HSSFRichTextString("C16_TASA_INTERES"));
		dataRow.getCell((int)16).setCellValue(new HSSFRichTextString("C17_MECANISMO_PAGO"));
		dataRow.getCell((int)17).setCellValue(new HSSFRichTextString("C18_MEDIO_ADQ_CREDITO"));
		dataRow.getCell((int)18).setCellValue(new HSSFRichTextString("C19_FECHA_CORTE"));
		dataRow.getCell((int)19).setCellValue(new HSSFRichTextString("C20_SALDO_CREDITO"));
		dataRow.getCell((int)20).setCellValue(new HSSFRichTextString("C21_MONTO_EXIGIBLE"));
		dataRow.getCell((int)21).setCellValue(new HSSFRichTextString("C22_MONTO_EXIGIBLE_CAPITAL"));
		dataRow.getCell((int)22).setCellValue(new HSSFRichTextString("C23_MONTO_EXIGIBLE_INTERESES"));
		dataRow.getCell((int)23).setCellValue(new HSSFRichTextString("C24_MONTO_EXIGIBLE_COMISIONES"));
		dataRow.getCell((int)24).setCellValue(new HSSFRichTextString("C25_MONTO_EXIGIBLE_COMISIONESF"));
		dataRow.getCell((int)25).setCellValue(new HSSFRichTextString("C26_MONTO_EXIGIBLE_IVA"));
		dataRow.getCell((int)26).setCellValue(new HSSFRichTextString("C27_PAGO_REALIZADO"));
		dataRow.getCell((int)27).setCellValue(new HSSFRichTextString("C28_PAGO_REALIZADO_CAPITAL"));
		dataRow.getCell((int)28).setCellValue(new HSSFRichTextString("C29_PAGO_REALIZADO_INTERESES"));
		dataRow.getCell((int)29).setCellValue(new HSSFRichTextString("C30_PAGO_REALIZADO_COMISIONES"));
		dataRow.getCell((int)30).setCellValue(new HSSFRichTextString("C31_PAGO_REALIZADO_COMISIONESF"));
		dataRow.getCell((int)31).setCellValue(new HSSFRichTextString("C32_PAGO_REALIZADO_IVA"));
		dataRow.getCell((int)32).setCellValue(new HSSFRichTextString("C33_QCBD"));
		dataRow.getCell((int)33).setCellValue(new HSSFRichTextString("C34_REL_ACREDITADO"));
		dataRow.getCell((int)34).setCellValue(new HSSFRichTextString("C35_INDICADOR_GARANTIAS"));
		dataRow.getCell((int)35).setCellValue(new HSSFRichTextString("C36_NUMERO_GARANTIAS"));
		dataRow.getCell((int)36).setCellValue(new HSSFRichTextString("C37_PROMEDIO_PORCENTAJE_PAGO"));
		dataRow.getCell((int)37).setCellValue(new HSSFRichTextString("C_38_DIAS_ATRASO"));
		dataRow.getCell((int)38).setCellValue(new HSSFRichTextString("C39_ATR"));
		dataRow.getCell((int)39).setCellValue(new HSSFRichTextString("C40_MESES_TRANS_ATRASO"));
		dataRow.getCell((int)40).setCellValue(new HSSFRichTextString("C41_IND_CONS_BURO"));
		dataRow.getCell((int)41).setCellValue(new HSSFRichTextString("C42_NUM_MESES_SIC"));
		dataRow.getCell((int)42).setCellValue(new HSSFRichTextString("C43_SEGMENTO_RIESGO"));
		dataRow.getCell((int)43).setCellValue(new HSSFRichTextString("C44_MONTO_PAGAR_REPORTADO"));
		dataRow.getCell((int)44).setCellValue(new HSSFRichTextString("C45_COCIENTE"));
		dataRow.getCell((int)45).setCellValue(new HSSFRichTextString("C46_ANTIGUEDAD_ACREDITADO"));
		dataRow.getCell((int)46).setCellValue(new HSSFRichTextString("C47_INGRESO_MENSUAL_ACRED"));
		dataRow.getCell((int)47).setCellValue(new HSSFRichTextString("C48_MET_CALC_RESERVAS"));
		dataRow.getCell((int)48).setCellValue(new HSSFRichTextString("C49_FACTOR_AJ_GEN"));
		dataRow.getCell((int)49).setCellValue(new HSSFRichTextString("C50_CAMBIO_ETAPA"));
		dataRow.getCell((int)50).setCellValue(new HSSFRichTextString("C51_TASA_ANUAL"));
		dataRow.getCell((int)51).setCellValue(new HSSFRichTextString("C52_PI"));
		dataRow.getCell((int)52).setCellValue(new HSSFRichTextString("C53_SP"));
		dataRow.getCell((int)53).setCellValue(new HSSFRichTextString("C54_EXP_INCUMPLIMIENTO_TOTAL"));
		dataRow.getCell((int)54).setCellValue(new HSSFRichTextString("C55_RESERVAS_HORZ_12MESES"));
		dataRow.getCell((int)55).setCellValue(new HSSFRichTextString("C56_RESERVAS_VIDA_COMPLETA"));
		dataRow.getCell((int)56).setCellValue(new HSSFRichTextString("C57_MONTO_RESERVA"));
		dataRow.getCell((int)57).setCellValue(new HSSFRichTextString("C58_ETAPA_DETERIORO_INTERNA"));
		dataRow.getCell((int)58).setCellValue(new HSSFRichTextString("C59_TASA_DTO_INTERNA"));
		dataRow.getCell((int)59).setCellValue(new HSSFRichTextString("C60_TASA_INTERES_INTERNA"));
		dataRow.getCell((int)60).setCellValue(new HSSFRichTextString("C61_TASA_PREPAGO_INTERNA"));
		dataRow.getCell((int)61).setCellValue(new HSSFRichTextString("C62_PI_INTERNA"));
		dataRow.getCell((int)62).setCellValue(new HSSFRichTextString("C63_SP_INTENA"));
		dataRow.getCell((int)63).setCellValue(new HSSFRichTextString("C64_EI_INTERNA"));
		dataRow.getCell((int)64).setCellValue(new HSSFRichTextString("C65_RESERVAS_12MESES_INTERNA"));
		dataRow.getCell((int)65).setCellValue(new HSSFRichTextString("C66_RESERVAS_VIDA_COMPLETA_INTERNA"));
		dataRow.getCell((int)66).setCellValue(new HSSFRichTextString("C67_RESERVAS_TOTALES_INTERNA"));
		dataRow.getCell((int)67).setCellValue(new HSSFRichTextString("C68_PI_INTERNA_CAPITAL"));
		dataRow.getCell((int)68).setCellValue(new HSSFRichTextString("C69_SP_INTERNA_CAPITAL"));
		dataRow.getCell((int)69).setCellValue(new HSSFRichTextString("C70_EI_INTERNA_CAPITAL"));
		dataRow.getCell((int)70).setCellValue(new HSSFRichTextString("C71_REQUERIMIENTO_CAPITAL_INTERNO"));
		dataRow.getCell((int)71).setCellValue(new HSSFRichTextString("C72_RESERVAS_ADICIONALES"));
		dataRow.getCell((int)72).setCellValue(new HSSFRichTextString("C73_AFORO"));
		dataRow.getCell((int)73).setCellValue(new HSSFRichTextString("C74_ENGANCHE"));
		dataRow.getCell((int)74).setCellValue(new HSSFRichTextString("C75_VALOR_TOTAL_BIEN"));
		dataRow.getCell((int)75).setCellValue(new HSSFRichTextString("C76_CAT_CALCULADO"));
		dataRow.getCell((int)76).setCellValue(new HSSFRichTextString("C77_MONTO_EXIGIBLE_SSYC"));
		dataRow.getCell((int)77).setCellValue(new HSSFRichTextString("C78_CATALOGO_CALCULO_CAT"));
		dataRow.getCell((int)78).setCellValue(new HSSFRichTextString("C79_PRIMA_SEG_OBLIGATORIO"));
		dataRow.getCell((int)79).setCellValue(new HSSFRichTextString("C80_PRIMA_SEG_DAÑO"));		
				
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		int index=0;
		int columnas=80;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (SeguimientoBIBM registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
				
				dataRow.getCell((int)0).setCellStyle(style19);
				dataRow.getCell((int)0).setCellValue(new HSSFRichTextString((registro.getIdProducto()==null)?"":registro.getIdProducto()+""));

				dataRow.getCell((int)1).setCellStyle(style19);
				dataRow.getCell((int)1).setCellValue(new HSSFRichTextString((registro.getFolioCredito()==null)?"":registro.getFolioCredito()+""));

				dataRow.getCell((int)2).setCellStyle(style19);
				dataRow.getCell((int)2).setCellValue(new HSSFRichTextString((registro.getFolioCliente()==null)?"":registro.getFolioCliente()+""));
				
				dataRow.getCell((int)3).setCellStyle(style19);
				dataRow.getCell((int)3).setCellValue(new HSSFRichTextString((registro.getEtapas()==null)?"":registro.getEtapas()+""));

				dataRow.getCell((int)4).setCellStyle(style19);
				dataRow.getCell((int)4).setCellValue(new HSSFRichTextString((registro.getReestructura()==null)?"":registro.getReestructura()+""));

				dataRow.getCell((int)5).setCellStyle(style19);
				dataRow.getCell((int)5).setCellValue(new HSSFRichTextString((registro.getFechaInicioCredito()==null)?"":registro.getFechaInicioCredito()+""));

				dataRow.getCell((int)6).setCellStyle(style19);
				dataRow.getCell((int)6).setCellValue(new HSSFRichTextString((registro.getFechaRegistro()==null)?"":registro.getFechaRegistro()+""));

				dataRow.getCell((int)7).setCellStyle(style19);
				dataRow.getCell((int)7).setCellValue(new HSSFRichTextString((registro.getFechaTVencimiento()==null)?"":registro.getFechaTVencimiento()+""));

				dataRow.getCell((int)8).setCellStyle(style19);
				dataRow.getCell((int)8).setCellValue(new HSSFRichTextString((registro.getFechaVencimientoRees()==null)?"":registro.getFechaVencimientoRees()+""));
				
				dataRow.getCell((int)9).setCellStyle(style19);
				dataRow.getCell((int)9).setCellValue(new HSSFRichTextString((registro.getEdoCuentaPapel()==null)?"":registro.getEdoCuentaPapel()+""));

				dataRow.getCell((int)10).setCellStyle(style19);
				dataRow.getCell((int)10).setCellValue(new HSSFRichTextString((registro.getEscalaPeriodos()==null)?"":registro.getEscalaPeriodos()+""));

				dataRow.getCell((int)11).setCellStyle(style19);
				dataRow.getCell((int)11).setCellValue(new HSSFRichTextString((registro.getPlazoTotal()==null)?"":registro.getPlazoTotal()+""));
				
				dataRow.getCell((int)12).setCellStyle(style19);
				dataRow.getCell((int)12).setCellValue(new HSSFRichTextString((registro.getPlazoRemanente()==null)?"":registro.getPlazoRemanente()+""));

				dataRow.getCell((int)13).setCellStyle(style19);
				dataRow.getCell((int)13).setCellValue(new HSSFRichTextString((registro.getImporteOriginalCredito()==null)?"":registro.getImporteOriginalCredito()+""));

				dataRow.getCell((int)14).setCellStyle(style19);
				dataRow.getCell((int)14).setCellValue(new HSSFRichTextString((registro.getValorOriginalBien()==null)?"":registro.getValorOriginalBien()+""));
				
				dataRow.getCell((int)15).setCellStyle(style19);
				dataRow.getCell((int)15).setCellValue(new HSSFRichTextString((registro.getTasaInteres()==null)?"":registro.getTasaInteres()+""));

				dataRow.getCell((int)16).setCellStyle(style19);
				dataRow.getCell((int)16).setCellValue(new HSSFRichTextString((registro.getMecanismoPago()==null)?"":registro.getMecanismoPago()+""));

				dataRow.getCell((int)17).setCellStyle(style19);
				dataRow.getCell((int)17).setCellValue(new HSSFRichTextString((registro.getMedioAdqCredito()==null)?"":registro.getMedioAdqCredito()+""));

				dataRow.getCell((int)18).setCellStyle(style19);
				dataRow.getCell((int)18).setCellValue(new HSSFRichTextString((registro.getFechaCorte()==null)?"":registro.getFechaCorte()+""));

				dataRow.getCell((int)19).setCellStyle(style19);
				dataRow.getCell((int)19).setCellValue(new HSSFRichTextString((registro.getSaldoCredito()==null)?"":registro.getSaldoCredito()+""));	
				
				dataRow.getCell((int)20).setCellStyle(style19);
				dataRow.getCell((int)20).setCellValue(new HSSFRichTextString((registro.getMontoExigible()==null)?"":registro.getMontoExigible()+""));

				dataRow.getCell((int)21).setCellStyle(style19);
				dataRow.getCell((int)21).setCellValue(new HSSFRichTextString((registro.getMontoExigibleCapital()==null)?"":registro.getMontoExigibleCapital()+""));

				dataRow.getCell((int)22).setCellStyle(style19);
				dataRow.getCell((int)22).setCellValue(new HSSFRichTextString((registro.getMontoExigibleInteres()==null)?"":registro.getMontoExigibleInteres()+""));
				
				dataRow.getCell((int)23).setCellStyle(style19);
				dataRow.getCell((int)23).setCellValue(new HSSFRichTextString((registro.getMontoExigibleComisiones()==null)?"":registro.getMontoExigibleComisiones()+""));

				dataRow.getCell((int)24).setCellStyle(style19);
				dataRow.getCell((int)24).setCellValue(new HSSFRichTextString((registro.getMontoExigibleComisionesSf()==null)?"":registro.getMontoExigibleComisionesSf()+""));

				dataRow.getCell((int)25).setCellStyle(style19);
				dataRow.getCell((int)25).setCellValue(new HSSFRichTextString((registro.getMontoExigibleIva()==null)?"":registro.getMontoExigibleIva()+""));

				dataRow.getCell((int)26).setCellStyle(style19);
				dataRow.getCell((int)26).setCellValue(new HSSFRichTextString((registro.getPagoRealizado()==null)?"":registro.getPagoRealizado()+""));

				dataRow.getCell((int)27).setCellStyle(style19);
				dataRow.getCell((int)27).setCellValue(new HSSFRichTextString((registro.getPagoRealizadoCapital()==null)?"":registro.getPagoRealizadoCapital()+""));

				dataRow.getCell((int)28).setCellStyle(style19);
				dataRow.getCell((int)28).setCellValue(new HSSFRichTextString((registro.getPagoRealizadoInteres()==null)?"":registro.getPagoRealizadoInteres()+""));
				
				dataRow.getCell((int)29).setCellStyle(style19);
				dataRow.getCell((int)29).setCellValue(new HSSFRichTextString((registro.getPagoRealizadoComisiones()==null)?"":registro.getPagoRealizadoComisiones()+""));

				dataRow.getCell((int)30).setCellStyle(style19);
				dataRow.getCell((int)30).setCellValue(new HSSFRichTextString((registro.getPagoRealizadoComisionesSf()==null)?"":registro.getPagoRealizadoComisionesSf()+""));

				dataRow.getCell((int)31).setCellStyle(style19);
				dataRow.getCell((int)31).setCellValue(new HSSFRichTextString((registro.getPagoRealizadoIva()==null)?"":registro.getPagoRealizadoIva()+""));
				
				dataRow.getCell((int)32).setCellStyle(style19);
				dataRow.getCell((int)32).setCellValue(new HSSFRichTextString((registro.getQcbd()==null)?"":registro.getQcbd()+""));

				dataRow.getCell((int)33).setCellStyle(style19);
				dataRow.getCell((int)33).setCellValue(new HSSFRichTextString((registro.getRelAcreditado()==null)?"":registro.getRelAcreditado()+""));

				dataRow.getCell((int)34).setCellStyle(style19);
				dataRow.getCell((int)34).setCellValue(new HSSFRichTextString((registro.getIndicadorGarantias()==null)?"":registro.getIndicadorGarantias()+""));
				
				dataRow.getCell((int)35).setCellStyle(style19);
				dataRow.getCell((int)35).setCellValue(new HSSFRichTextString((registro.getNumeroGarantias()==null)?"":registro.getNumeroGarantias()+""));

				dataRow.getCell((int)36).setCellStyle(style19);
				dataRow.getCell((int)36).setCellValue(new HSSFRichTextString((registro.getPromedioPorcentajePR()==null)?"":registro.getPromedioPorcentajePR()+""));

				dataRow.getCell((int)37).setCellStyle(style19);
				dataRow.getCell((int)37).setCellValue(new HSSFRichTextString((registro.getDiasAtraso()==null)?"":registro.getDiasAtraso()+""));

				dataRow.getCell((int)38).setCellStyle(style19);
				dataRow.getCell((int)38).setCellValue(new HSSFRichTextString((registro.getNumeroAtrasos()==null)?"":registro.getNumeroAtrasos()+""));

				dataRow.getCell((int)39).setCellStyle(style19);
				dataRow.getCell((int)39).setCellValue(new HSSFRichTextString((registro.getMesesTransAtrasos()==null)?"":registro.getMesesTransAtrasos()+""));
				
				dataRow.getCell((int)40).setCellStyle(style19);
				dataRow.getCell((int)40).setCellValue(new HSSFRichTextString((registro.getIndConsBuro()==null)?"":registro.getIndConsBuro()+""));

				dataRow.getCell((int)41).setCellStyle(style19);
				dataRow.getCell((int)41).setCellValue(new HSSFRichTextString((registro.getNumeroMesesSics()==null)?"":registro.getNumeroMesesSics()+""));

				dataRow.getCell((int)42).setCellStyle(style19);
				dataRow.getCell((int)42).setCellValue(new HSSFRichTextString((registro.getSegmentoRiesgo()==null)?"":registro.getSegmentoRiesgo()+""));
				
				dataRow.getCell((int)43).setCellStyle(style19);
				dataRow.getCell((int)43).setCellValue(new HSSFRichTextString((registro.getMontoPagarReportado()==null)?"":registro.getMontoPagarReportado()+""));

				dataRow.getCell((int)44).setCellStyle(style19);
				dataRow.getCell((int)44).setCellValue(new HSSFRichTextString((registro.getCociente()==null)?"":registro.getCociente()+""));

				dataRow.getCell((int)45).setCellStyle(style19);
				dataRow.getCell((int)45).setCellValue(new HSSFRichTextString((registro.getAntiguedadACreditado()==null)?"":registro.getAntiguedadACreditado()+""));
				
				dataRow.getCell((int)46).setCellStyle(style19);
				dataRow.getCell((int)46).setCellValue(new HSSFRichTextString((registro.getIngresoMensualAcreditado()==null)?"":registro.getIngresoMensualAcreditado()+""));				

				dataRow.getCell((int)47).setCellStyle(style19);
				dataRow.getCell((int)47).setCellValue(new HSSFRichTextString((registro.getMetCalcReservas()==null)?"":registro.getMetCalcReservas()+""));

				dataRow.getCell((int)48).setCellStyle(style19);
				dataRow.getCell((int)48).setCellValue(new HSSFRichTextString((registro.getFactorAiGen()==null)?"":registro.getFactorAiGen()+""));

				dataRow.getCell((int)49).setCellStyle(style19);
				dataRow.getCell((int)49).setCellValue(new HSSFRichTextString((registro.getCambioEtapa()==null)?"":registro.getCambioEtapa()+""));
				
				dataRow.getCell((int)50).setCellStyle(style19);
				dataRow.getCell((int)50).setCellValue(new HSSFRichTextString((registro.getTasaAnual()==null)?"":registro.getTasaAnual()+""));

				dataRow.getCell((int)51).setCellStyle(style19);
				dataRow.getCell((int)51).setCellValue(new HSSFRichTextString((registro.getPi()==null)?"":registro.getPi()+""));

				dataRow.getCell((int)52).setCellStyle(style19);
				dataRow.getCell((int)52).setCellValue(new HSSFRichTextString((registro.getSp()==null)?"":registro.getSp()+""));
				
				dataRow.getCell((int)53).setCellStyle(style19);
				dataRow.getCell((int)53).setCellValue(new HSSFRichTextString((registro.getExpIncumplimientoTotal()==null)?"":registro.getExpIncumplimientoTotal()+""));

				dataRow.getCell((int)54).setCellStyle(style19);
				dataRow.getCell((int)54).setCellValue(new HSSFRichTextString((registro.getReservasHorz12Meses()==null)?"":registro.getReservasHorz12Meses()+""));

				dataRow.getCell((int)55).setCellStyle(style19);
				dataRow.getCell((int)55).setCellValue(new HSSFRichTextString((registro.getReservasVidaCompleta()==null)?"":registro.getReservasVidaCompleta()+""));
				
				dataRow.getCell((int)56).setCellStyle(style19);
				dataRow.getCell((int)56).setCellValue(new HSSFRichTextString((registro.getMontoReserva()==null)?"":registro.getMontoReserva()+""));

				dataRow.getCell((int)57).setCellStyle(style19);
				dataRow.getCell((int)57).setCellValue(new HSSFRichTextString((registro.getEtapaDeterioroInterna()==null)?"":registro.getEtapaDeterioroInterna()+""));

				dataRow.getCell((int)58).setCellStyle(style19);
				dataRow.getCell((int)58).setCellValue(new HSSFRichTextString((registro.getTasaDeterioroInterna()==null)?"":registro.getTasaDeterioroInterna()+""));

				dataRow.getCell((int)59).setCellStyle(style19);
				dataRow.getCell((int)59).setCellValue(new HSSFRichTextString((registro.getTasaInteresesInterna()==null)?"":registro.getTasaInteresesInterna()+""));

				dataRow.getCell((int)60).setCellStyle(style19);
				dataRow.getCell((int)60).setCellValue(new HSSFRichTextString((registro.getTasaPrepagoInterna()==null)?"":registro.getTasaPrepagoInterna()+""));
				
				dataRow.getCell((int)61).setCellStyle(style19);
				dataRow.getCell((int)61).setCellValue(new HSSFRichTextString((registro.getPiInterna()==null)?"":registro.getPiInterna()+""));

				dataRow.getCell((int)62).setCellStyle(style19);
				dataRow.getCell((int)62).setCellValue(new HSSFRichTextString((registro.getSpInterna()==null)?"":registro.getSpInterna()+""));

				dataRow.getCell((int)63).setCellStyle(style19);
				dataRow.getCell((int)63).setCellValue(new HSSFRichTextString((registro.getEiInterna()==null)?"":registro.getEiInterna()+""));
				
				dataRow.getCell((int)64).setCellStyle(style19);
				dataRow.getCell((int)64).setCellValue(new HSSFRichTextString((registro.getReservas12MesesInterna()==null)?"":registro.getReservas12MesesInterna()+""));

				dataRow.getCell((int)65).setCellStyle(style19);
				dataRow.getCell((int)65).setCellValue(new HSSFRichTextString((registro.getReservasVidaCompletaInterna()==null)?"":registro.getReservasVidaCompletaInterna()+""));

				dataRow.getCell((int)66).setCellStyle(style19);
				dataRow.getCell((int)66).setCellValue(new HSSFRichTextString((registro.getReservasTotalesInterna()==null)?"":registro.getReservasTotalesInterna()+""));

				dataRow.getCell((int)67).setCellStyle(style19);
				dataRow.getCell((int)67).setCellValue(new HSSFRichTextString((registro.getPiInternaCapital()==null)?"":registro.getPiInternaCapital()+""));

				dataRow.getCell((int)68).setCellStyle(style19);
				dataRow.getCell((int)68).setCellValue(new HSSFRichTextString((registro.getSpInternaCapital()==null)?"":registro.getSpInternaCapital()+""));

				dataRow.getCell((int)69).setCellStyle(style19);
				dataRow.getCell((int)69).setCellValue(new HSSFRichTextString((registro.getEiInternaCapital()==null)?"":registro.getEiInternaCapital()+""));
				
				dataRow.getCell((int)70).setCellStyle(style19);
				dataRow.getCell((int)70).setCellValue(new HSSFRichTextString((registro.getRequerimientoCapitalInterno()==null)?"":registro.getRequerimientoCapitalInterno()+""));

				dataRow.getCell((int)71).setCellStyle(style19);
				dataRow.getCell((int)71).setCellValue(new HSSFRichTextString((registro.getReservasAdicionales()==null)?"":registro.getReservasAdicionales()+""));

				dataRow.getCell((int)72).setCellStyle(style19);
				dataRow.getCell((int)72).setCellValue(new HSSFRichTextString((registro.getAforo()==null)?"":registro.getAforo()+""));
				
				dataRow.getCell((int)73).setCellStyle(style19);
				dataRow.getCell((int)73).setCellValue(new HSSFRichTextString((registro.getEnganche()==null)?"":registro.getEnganche()+""));

				dataRow.getCell((int)74).setCellStyle(style19);
				dataRow.getCell((int)74).setCellValue(new HSSFRichTextString((registro.getValorTotalBien()==null)?"":registro.getValorTotalBien()+""));

				dataRow.getCell((int)75).setCellStyle(style19);
				dataRow.getCell((int)75).setCellValue(new HSSFRichTextString((registro.getCatCalculado()==null)?"":registro.getCatCalculado()+""));
				
				dataRow.getCell((int)76).setCellStyle(style19);
				dataRow.getCell((int)76).setCellValue(new HSSFRichTextString((registro.getMontoExigibleSsyc()==null)?"":registro.getMontoExigibleSsyc()+""));

				dataRow.getCell((int)77).setCellStyle(style19);
				dataRow.getCell((int)77).setCellValue(new HSSFRichTextString((registro.getCatalogoCalculoCat()==null)?"":registro.getCatalogoCalculoCat()+""));

				dataRow.getCell((int)78).setCellStyle(style19);
				dataRow.getCell((int)78).setCellValue(new HSSFRichTextString((registro.getPrimaSeguroObligatorio()==null)?"":registro.getPrimaSeguroObligatorio()+""));

				dataRow.getCell((int)79).setCellStyle(style19);
				dataRow.getCell((int)79).setCellValue(new HSSFRichTextString((registro.getPrimaSeguroDanios()==null)?"":registro.getPrimaSeguroDanios()+""));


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
		sheet.autoSizeColumn((int)34);
		sheet.autoSizeColumn((int)35);
		sheet.autoSizeColumn((int)36);
		sheet.autoSizeColumn((int)37);
		sheet.autoSizeColumn((int)38);
		sheet.autoSizeColumn((int)39);
		sheet.autoSizeColumn((int)40);
		sheet.autoSizeColumn((int)41);
		sheet.autoSizeColumn((int)42);
		sheet.autoSizeColumn((int)43);
		sheet.autoSizeColumn((int)44);
		sheet.autoSizeColumn((int)45);
		sheet.autoSizeColumn((int)46);
		sheet.autoSizeColumn((int)47);
		sheet.autoSizeColumn((int)48);
		sheet.autoSizeColumn((int)49);
		sheet.autoSizeColumn((int)50);
		sheet.autoSizeColumn((int)51);
		sheet.autoSizeColumn((int)52);
		sheet.autoSizeColumn((int)53);
		sheet.autoSizeColumn((int)54);
		sheet.autoSizeColumn((int)55);
		sheet.autoSizeColumn((int)56);
		sheet.autoSizeColumn((int)57);
		sheet.autoSizeColumn((int)58);
		sheet.autoSizeColumn((int)59);
		sheet.autoSizeColumn((int)60);
		sheet.autoSizeColumn((int)61);
		sheet.autoSizeColumn((int)62);
		sheet.autoSizeColumn((int)63);
		sheet.autoSizeColumn((int)64);
		sheet.autoSizeColumn((int)65);
		sheet.autoSizeColumn((int)66);
		sheet.autoSizeColumn((int)67);
		sheet.autoSizeColumn((int)68);
		sheet.autoSizeColumn((int)69);
		sheet.autoSizeColumn((int)70);
		sheet.autoSizeColumn((int)71);
		sheet.autoSizeColumn((int)72);
		sheet.autoSizeColumn((int)73);
		sheet.autoSizeColumn((int)74);
		sheet.autoSizeColumn((int)75);
		sheet.autoSizeColumn((int)76);
		sheet.autoSizeColumn((int)77);
		sheet.autoSizeColumn((int)78);
		sheet.autoSizeColumn((int)79);		
					
		}
}
