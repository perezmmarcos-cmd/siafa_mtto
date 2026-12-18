package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercialRpt;
import finanmadrid.xls.GenerarExcel;

public class ReporteComercialEPRCXLS extends GenerarExcel {

	private List<SqlEPRCBaseComercialRpt> eprcList;

	public ReporteComercialEPRCXLS(List<SqlEPRCBaseComercialRpt> eprcList) {
		this.eprcList = eprcList;
		this.setContCol(55);
		this.setSubirRespons(true);
	}

	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteComercialEPRCXLS");
		}
		
	}
	
	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		
		crearCeldas(getContCol(),1);
		
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CONTRATO")); 
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("NUMERO_CLIENTE")); 
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("NOMBRE_CLIENTE"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("NUMERO_CREDITOS"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("VALOR_BIEN"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("CAPITAL"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("INTERES"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("CARTERA_TOTAL"));		
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("BK12_CLEAN"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("BK12_NUM_CRED"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("BK12_NUM_TC_ACT"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("BK12_NUM_CRED	"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("BK12_NUM_EXP_PAIDONTIME"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("BK12_PCT_PROMT"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("NKB12_PCT_PROMT"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("BK12_PCT_SAT"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("NBK12_PCT_SAT"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("BK24_PCT_60PLUS"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("NBK24_PCT_60PLUS"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("NBK12_COM_PCT_PLUS"));
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("BK12_PCT_90PLUS"));
		dataRow.getCell(22).setCellValue(new HSSFRichTextString("BK12_DPM_PROM"));
		dataRow.getCell(23).setCellValue(new HSSFRichTextString("BK12_IND_QCRA"));
		dataRow.getCell(24).setCellValue(new HSSFRichTextString("BK12_MAX_CREDIT_AMT"));
		dataRow.getCell(25).setCellValue(new HSSFRichTextString("MONTHS_ON_FILE_BANKING"));
		dataRow.getCell(26).setCellValue(new HSSFRichTextString("MONTHS_SINCE_LAST_OPEN_BANKING"));
		dataRow.getCell(27).setCellValue(new HSSFRichTextString("BK_IND_PMOR"));
		dataRow.getCell(28).setCellValue(new HSSFRichTextString("BK24_IND_EXP"));
		dataRow.getCell(29).setCellValue(new HSSFRichTextString("BK_12_INST"));
		dataRow.getCell(30).setCellValue(new HSSFRichTextString("BK_DEUDA_TOT"));
		dataRow.getCell(31).setCellValue(new HSSFRichTextString("BK_DEUDA_CP"));
		dataRow.getCell(32).setCellValue(new HSSFRichTextString("NBK_DEUDA_TOT"));
		dataRow.getCell(33).setCellValue(new HSSFRichTextString("NBK_DEUDA_CP"));
		dataRow.getCell(34).setCellValue(new HSSFRichTextString("DEUDA_TOT"));
		dataRow.getCell(35).setCellValue(new HSSFRichTextString("DEUDA_TOT_CP"));
		dataRow.getCell(36).setCellValue(new HSSFRichTextString("FECHA_EDO_FINAN"));
		dataRow.getCell(37).setCellValue(new HSSFRichTextString("AUDITADOS"));
		dataRow.getCell(38).setCellValue(new HSSFRichTextString("VENTAS_ANUALES"));
		dataRow.getCell(39).setCellValue(new HSSFRichTextString("UTILIDAD_OPERATIVA"));
		dataRow.getCell(40).setCellValue(new HSSFRichTextString("GASTOS_FINANCIEROS"));
		dataRow.getCell(41).setCellValue(new HSSFRichTextString("UTILIDAD_NETA"));
		dataRow.getCell(42).setCellValue(new HSSFRichTextString("ACTIVO_TOTAL"));
		dataRow.getCell(43).setCellValue(new HSSFRichTextString("ACTIVO_CIRCULANTE"));
		dataRow.getCell(44).setCellValue(new HSSFRichTextString("PASIVO_TOTAL"));
		dataRow.getCell(45).setCellValue(new HSSFRichTextString("PASIVO_CIRCULANTE"));
		dataRow.getCell(46).setCellValue(new HSSFRichTextString("CAPITAL_CONTABLE"));
		dataRow.getCell(47).setCellValue(new HSSFRichTextString("AGENCIAS_CALIF"));
		dataRow.getCell(48).setCellValue(new HSSFRichTextString("ESTAB_ECONOMICA"));
		dataRow.getCell(49).setCellValue(new HSSFRichTextString("CARACT_COMPETEN"));
		dataRow.getCell(50).setCellValue(new HSSFRichTextString("CONCENTR_CLIENTES"));
		dataRow.getCell(51).setCellValue(new HSSFRichTextString("CONCENTR_PROVEEDOR"));
		dataRow.getCell(52).setCellValue(new HSSFRichTextString("INDEPEND_CONDEJO_ADMN"));
		dataRow.getCell(53).setCellValue(new HSSFRichTextString("ESTRUCTURA_ORGA"));
		dataRow.getCell(54).setCellValue(new HSSFRichTextString("COMP_ACCIONARIA"));

		
	}

	
	public int reporte() throws FinanMadridException {
		int temp=0;
		int columnas = 55;
		int index = 1;		
				
				for (int j=1;j<=eprcList.size();j++) {
					SqlEPRCBaseComercialRpt registro = eprcList.get(j-1);
					if(j==1){
						dataRow = sheet.createRow(index);
						crearCeldas(columnas,1);
						generarEncabezado();
					}
					dataRow = sheet.createRow(j);
					crearCeldas(columnas,3);
					
					if (registro.getContrato() != null) {
						dataRow.getCell(0).setCellStyle(styleGeneral);
						dataRow.getCell(0).setCellValue(registro.getContrato());
					} else {
						dataRow.getCell(0).setCellStyle(styleGeneral);
						dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getNUMERO_CLIENTE() != null) {
						dataRow.getCell(1).setCellStyle(styleGeneral);
						dataRow.getCell(1).setCellValue(registro.getNUMERO_CLIENTE());
					} else {
						dataRow.getCell(1).setCellStyle(styleGeneral);
						dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
					}
					
					
					if (registro.getNOMBRE_CLIENTE() != null) {
						dataRow.getCell(2).setCellStyle(styleGeneral);
						dataRow.getCell(2).setCellValue(registro.getNOMBRE_CLIENTE());
					} else {
						dataRow.getCell(2).setCellStyle(styleGeneral);
						dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getNUM_CREDITOS() != null) {
						dataRow.getCell(3).setCellStyle(styleGeneral);
						dataRow.getCell(3).setCellValue( registro.getNUM_CREDITOS());
					} else {
						dataRow.getCell(3).setCellStyle(styleGeneral);
						dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getVALOR_BIEN() != null) {
						dataRow.getCell(4).setCellStyle(styleDecimal);
						dataRow.getCell(4).setCellValue(registro.getVALOR_BIEN());
					} else {
						dataRow.getCell(4).setCellStyle(styleGeneral);
						dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getPLAZO() != null) {
						dataRow.getCell(5).setCellStyle(styleGeneral);
						dataRow.getCell(5).setCellValue((registro.getPLAZO()));
					} else {
						dataRow.getCell(5).setCellStyle(styleGeneral);
						dataRow.getCell(5).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCAPITAL() != null) {
						dataRow.getCell(6).setCellStyle(styleDecimal);
						dataRow.getCell(6).setCellValue(registro.getCAPITAL());
					} else {
						dataRow.getCell(6).setCellStyle(styleGeneral);
						dataRow.getCell(6).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getINTERES() != null) {
						dataRow.getCell(7).setCellStyle(styleDecimal);
						dataRow.getCell(7).setCellValue(registro.getINTERES());
					} else {
						dataRow.getCell(7).setCellStyle(styleGeneral);
						dataRow.getCell(7).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCARTERA_TOTAL() != null) {
						dataRow.getCell(8).setCellStyle(styleDecimal);
						dataRow.getCell(8).setCellValue(registro.getCARTERA_TOTAL());
					} else {
						dataRow.getCell(8).setCellStyle(styleGeneral);
						dataRow.getCell(8).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getBK12_CLEAN() != null) {
						dataRow.getCell(9).setCellStyle(styleGeneral);
						dataRow.getCell(9).setCellValue(registro.getBK12_CLEAN());
					} else {
						dataRow.getCell(9).setCellStyle(styleGeneral);
						dataRow.getCell(9).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_NUM_CRED() != null) {
						dataRow.getCell(10).setCellStyle(styleGeneral);
						dataRow.getCell(10).setCellValue(registro.getBK12_NUM_CRED());
					} else {
						dataRow.getCell(10).setCellStyle(styleGeneral);
						dataRow.getCell(10).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_NUM_TC_ACT() != null) {
						dataRow.getCell(11).setCellStyle(styleGeneral);
						dataRow.getCell(11).setCellValue(registro.getBK12_NUM_TC_ACT());
					} else {
						dataRow.getCell(11).setCellStyle(styleGeneral);
						dataRow.getCell(11).setCellValue(new HSSFRichTextString("-"));
					}
					
					if (registro.getNBK12_NUM_CRED() != null) {
						dataRow.getCell(12).setCellStyle(styleGeneral);
						dataRow.getCell(12).setCellValue(registro.getNBK12_NUM_CRED());
					} else {
						dataRow.getCell(12).setCellStyle(styleGeneral);
						dataRow.getCell(12).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_NUM_EXP_PAIDONTIME() != null) {
						dataRow.getCell(13).setCellStyle(styleGeneral);
						dataRow.getCell(13).setCellValue(registro.getBK12_NUM_EXP_PAIDONTIME());
					} else {
						dataRow.getCell(13).setCellStyle(styleGeneral);
						dataRow.getCell(13).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_PCT_PROMT() != null) {
						dataRow.getCell(14).setCellStyle(styleDecimal);
						dataRow.getCell(14).setCellValue(registro.getBK12_PCT_PROMT());
					} else {
						dataRow.getCell(14).setCellStyle(styleGeneral);
						dataRow.getCell(14).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getNBK12_PCT_PROMT() != null) {
						dataRow.getCell(15).setCellStyle(styleDecimal);
						dataRow.getCell(15).setCellValue(registro.getNBK12_PCT_PROMT());
					} else {
						dataRow.getCell(15).setCellStyle(styleGeneral);
						dataRow.getCell(15).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_PCT_SAT() != null) {
						dataRow.getCell(16).setCellStyle(styleDecimal);
						dataRow.getCell(16).setCellValue(registro.getBK12_PCT_SAT());
					} else {
						dataRow.getCell(16).setCellStyle(styleGeneral);
						dataRow.getCell(16).setCellValue(new HSSFRichTextString("-"));
					}
					
					
					if (registro.getNBK12_PCT_SAT() != null) {
						dataRow.getCell(17).setCellStyle(styleDecimal);
						dataRow.getCell(17).setCellValue(registro.getNBK12_PCT_SAT());
					} else {
						dataRow.getCell(17).setCellStyle(styleGeneral);
						dataRow.getCell(17).setCellValue(new HSSFRichTextString("-"));
					}


					
					if (registro.getBK24_PCT_60PLUS() != null) {
						dataRow.getCell(18).setCellStyle(styleDecimal);
						dataRow.getCell(18).setCellValue(registro.getBK24_PCT_60PLUS());
					} else {
						dataRow.getCell(18).setCellStyle(styleGeneral);
						dataRow.getCell(18).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getNBK24_PCT_60PLUS() != null) {
						dataRow.getCell(19).setCellStyle(styleDecimal);
						dataRow.getCell(19).setCellValue(registro.getNBK24_PCT_60PLUS());
					} else {
						dataRow.getCell(19).setCellStyle(styleGeneral);
						dataRow.getCell(19).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getNBK12_COMM_PCT_PLUS() != null) {
						dataRow.getCell(20).setCellStyle(styleDecimal);
						dataRow.getCell(20).setCellValue(registro.getNBK12_COMM_PCT_PLUS());
					} else {
						dataRow.getCell(20).setCellStyle(styleGeneral);
						dataRow.getCell(20).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_PCT_90PLUS() != null) {
						dataRow.getCell(21).setCellStyle(styleDecimal);
						dataRow.getCell(21).setCellValue(registro.getBK12_PCT_90PLUS());
					} else {
						dataRow.getCell(21).setCellStyle(styleGeneral);
						dataRow.getCell(21).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_DPD_PROM() != null) {
						dataRow.getCell(22).setCellStyle(styleDecimal);
						dataRow.getCell(22).setCellValue(registro.getBK12_DPD_PROM());
					} else {
						dataRow.getCell(22).setCellStyle(styleGeneral);
						dataRow.getCell(22).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_IND_QCRA() != null) {
						dataRow.getCell(23).setCellStyle(styleDecimal);
						dataRow.getCell(23).setCellValue(registro.getBK12_IND_QCRA());
					} else {
						dataRow.getCell(23).setCellStyle(styleGeneral);
						dataRow.getCell(23).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK12_MAX_CREDIT_AMT() != null) {
						dataRow.getCell(24).setCellStyle(styleDecimal);
						dataRow.getCell(24).setCellValue(registro.getBK12_MAX_CREDIT_AMT());
					} else {
						dataRow.getCell(24).setCellStyle(styleGeneral);
						dataRow.getCell(24).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getMONTHS_ON_FILE_BANKING() != null) {
						dataRow.getCell(25).setCellStyle(styleGeneral);
						dataRow.getCell(25).setCellValue(registro.getMONTHS_ON_FILE_BANKING());
					} else {
						dataRow.getCell(25).setCellStyle(styleGeneral);
						dataRow.getCell(25).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getMONTHS_SINCE_LAST_OPEN_BANKING() != null) {
						dataRow.getCell(26).setCellStyle(styleGeneral);
						dataRow.getCell(26).setCellValue(registro.getMONTHS_SINCE_LAST_OPEN_BANKING());
					} else {
						dataRow.getCell(26).setCellStyle(styleGeneral);
						dataRow.getCell(26).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK_IND_PMOR() != null) {
						dataRow.getCell(27).setCellStyle(styleDecimal);
						dataRow.getCell(27).setCellValue(registro.getBK_IND_PMOR());
					} else {
						dataRow.getCell(27).setCellStyle(styleGeneral);
						dataRow.getCell(27).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK24_IND_EXP() != null) {
						dataRow.getCell(28).setCellStyle(styleDecimal);
						dataRow.getCell(28).setCellValue(registro.getBK24_IND_EXP());
					} else {
						dataRow.getCell(28).setCellStyle(styleGeneral);
						dataRow.getCell(28).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK_12_INST() != null) {
						dataRow.getCell(29).setCellStyle(styleGeneral);
						dataRow.getCell(29).setCellValue(registro.getBK_12_INST());
					} else {
						dataRow.getCell(29).setCellStyle(styleGeneral);
						dataRow.getCell(29).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK_DEUDA_TOT() != null) {
						dataRow.getCell(30).setCellStyle(styleDecimal);
						dataRow.getCell(30).setCellValue(registro.getBK_DEUDA_TOT());
					} else {
						dataRow.getCell(30).setCellStyle(styleGeneral);
						dataRow.getCell(30).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getBK_DEUDA_CP() != null) {
						dataRow.getCell(31).setCellStyle(styleDecimal);
						dataRow.getCell(31).setCellValue(registro.getBK_DEUDA_CP());
					} else {
						dataRow.getCell(31).setCellStyle(styleGeneral);
						dataRow.getCell(31).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getNBK_DEUDA_TOT() != null) {
						dataRow.getCell(32).setCellStyle(styleDecimal);
						dataRow.getCell(32).setCellValue(registro.getNBK_DEUDA_TOT());
					} else {
						dataRow.getCell(32).setCellStyle(styleGeneral);
						dataRow.getCell(32).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getNBK_DEUDA_CP() != null) {
						dataRow.getCell(33).setCellStyle(styleDecimal);
						dataRow.getCell(33).setCellValue(registro.getNBK_DEUDA_CP());
					} else {
						dataRow.getCell(33).setCellStyle(styleGeneral);
						dataRow.getCell(33).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getDEUDA_TOT() != null) {
						dataRow.getCell(34).setCellStyle(styleDecimal);
						dataRow.getCell(34).setCellValue(registro.getDEUDA_TOT());
					} else {
						dataRow.getCell(34).setCellStyle(styleGeneral);
						dataRow.getCell(34).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getDEUDA_TOT_CP() != null) {
						dataRow.getCell(35).setCellStyle(styleDecimal);
						dataRow.getCell(35).setCellValue(registro.getDEUDA_TOT_CP());
					} else {
						dataRow.getCell(35).setCellStyle(styleGeneral);
						dataRow.getCell(35).setCellValue(new HSSFRichTextString("-"));
					}

					if (registro.getFECHA_EDO_FINAN() != null) {
						dataRow.getCell(36).setCellStyle(styleGeneral);
						dataRow.getCell(36).setCellValue(new HSSFRichTextString(Parser.shDate(registro.getFECHA_EDO_FINAN())));
					} else {
						dataRow.getCell(36).setCellStyle(styleGeneral);
						dataRow.getCell(36).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getAUDITADOS() != null) {
						dataRow.getCell(37).setCellStyle(styleGeneral);
						dataRow.getCell(37).setCellValue(registro.getAUDITADOS());
					} else {
						dataRow.getCell(37).setCellStyle(styleGeneral);
						dataRow.getCell(37).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getVENTAS_ANUALES() != null) {
						dataRow.getCell(38).setCellStyle(styleDecimal);
						dataRow.getCell(38).setCellValue(registro.getVENTAS_ANUALES());
					} else {
						dataRow.getCell(38).setCellStyle(styleGeneral);
						dataRow.getCell(38).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getUTILIDAD_OPERATIVA() != null) {
						dataRow.getCell(39).setCellStyle(styleDecimal);
						dataRow.getCell(39).setCellValue(registro.getUTILIDAD_OPERATIVA());
					} else {
						dataRow.getCell(39).setCellStyle(styleGeneral);
						dataRow.getCell(39).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getGASTOS_FINANCIEROS() != null) {
						dataRow.getCell(40).setCellStyle(styleDecimal);
						dataRow.getCell(40).setCellValue(registro.getGASTOS_FINANCIEROS());
					} else {
						dataRow.getCell(40).setCellStyle(styleGeneral);
						dataRow.getCell(40).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getUTILIDAD_NETA() != null) {
						dataRow.getCell(41).setCellStyle(styleDecimal);
						dataRow.getCell(41).setCellValue(registro.getUTILIDAD_NETA());
					} else {
						dataRow.getCell(41).setCellStyle(styleGeneral);
						dataRow.getCell(41).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getACTIVO_TOTAL() != null) {
						dataRow.getCell(42).setCellStyle(styleDecimal);
						dataRow.getCell(42).setCellValue(registro.getACTIVO_TOTAL());
					} else {
						dataRow.getCell(42).setCellStyle(styleGeneral);
						dataRow.getCell(42).setCellValue(new HSSFRichTextString(""));
					}
					
					if (registro.getACTIVO_CIRCULANTE() != null) {
						dataRow.getCell(43).setCellStyle(styleDecimal);
						dataRow.getCell(43).setCellValue(registro.getACTIVO_CIRCULANTE());
					} else {
						dataRow.getCell(43).setCellStyle(styleGeneral);
						dataRow.getCell(43).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getPASIVO_TOTAL() != null) {
						dataRow.getCell(44).setCellStyle(styleDecimal);
						dataRow.getCell(44).setCellValue(registro.getPASIVO_TOTAL());
					} else {
						dataRow.getCell(44).setCellStyle(styleGeneral);
						dataRow.getCell(44).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getPASIVO_CIRCULANTE() != null) {
						dataRow.getCell(45).setCellStyle(styleDecimal);
						dataRow.getCell(45).setCellValue(registro.getPASIVO_CIRCULANTE());
					} else {
						dataRow.getCell(45).setCellStyle(styleGeneral);
						dataRow.getCell(45).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCAPITAL_CONTABLE() != null) {
						dataRow.getCell(46).setCellStyle(styleDecimal);
						dataRow.getCell(46).setCellValue(registro.getCAPITAL_CONTABLE());
					} else {
						dataRow.getCell(46).setCellStyle(styleGeneral);
						dataRow.getCell(46).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getAGENCIAS_CALIF() != null) {
						dataRow.getCell(47).setCellStyle(styleGeneral);
						dataRow.getCell(47).setCellValue(registro.getAGENCIAS_CALIF());
					} else {
						dataRow.getCell(47).setCellStyle(styleGeneral);
						dataRow.getCell(47).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getESTAB_ECONOMICA() != null) {
						dataRow.getCell(48).setCellStyle(styleGeneral);
						dataRow.getCell(48).setCellValue(registro.getESTAB_ECONOMICA());
					} else {
						dataRow.getCell(48).setCellStyle(styleGeneral);
						dataRow.getCell(48).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCARACT_COMPETEN() != null) {
						dataRow.getCell(49).setCellStyle(styleGeneral);
						dataRow.getCell(49).setCellValue(registro.getCARACT_COMPETEN());
					} else {
						dataRow.getCell(49).setCellStyle(styleGeneral);
						dataRow.getCell(49).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCONCENTR_CLIENTES() != null) {
						dataRow.getCell(50).setCellStyle(styleGeneral);
						dataRow.getCell(50).setCellValue(registro.getCONCENTR_CLIENTES());
					} else {
						dataRow.getCell(50).setCellStyle(styleGeneral);
						dataRow.getCell(50).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCONCENTR_PROVEEDOR() != null) {
						dataRow.getCell(51).setCellStyle(styleGeneral);
						dataRow.getCell(51).setCellValue(registro.getCONCENTR_PROVEEDOR());
					} else {
						dataRow.getCell(51).setCellStyle(styleGeneral);
						dataRow.getCell(51).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getINDEPEND_CONSEJO_ADMN() != null) {
						dataRow.getCell(52).setCellStyle(styleGeneral);
						dataRow.getCell(52).setCellValue(registro.getINDEPEND_CONSEJO_ADMN());
					} else {
						dataRow.getCell(52).setCellStyle(styleGeneral);
						dataRow.getCell(52).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getESTRUCTURA_ORGA() != null) {
						dataRow.getCell(53).setCellStyle(styleGeneral);
						dataRow.getCell(53).setCellValue(registro.getESTRUCTURA_ORGA());
					} else {
						dataRow.getCell(53).setCellStyle(styleGeneral);
						dataRow.getCell(53).setCellValue(new HSSFRichTextString(""));
					}

					if (registro.getCOMP_ACCIONARIA() != null) {
						dataRow.getCell(54).setCellStyle(styleGeneral);
						dataRow.getCell(54).setCellValue(registro.getCOMP_ACCIONARIA());
					} else {
						dataRow.getCell(54).setCellStyle(styleGeneral);
						dataRow.getCell(54).setCellValue(new HSSFRichTextString(""));
					}
					
					index++;
				}
				sheet.autoSizeColumn(0);
				sheet.autoSizeColumn(1);
				sheet.autoSizeColumn(2);
				sheet.autoSizeColumn(3);
				sheet.autoSizeColumn(4);
				sheet.autoSizeColumn(5);
				sheet.autoSizeColumn(6);
				sheet.autoSizeColumn(7);
				sheet.autoSizeColumn(8);
				sheet.autoSizeColumn(9);
				sheet.autoSizeColumn(10);
				sheet.autoSizeColumn(11);					
				sheet.autoSizeColumn(12);
				sheet.autoSizeColumn(13);
				sheet.autoSizeColumn(14);
				sheet.autoSizeColumn(15);
				sheet.autoSizeColumn(16);
				sheet.autoSizeColumn(17);
				sheet.autoSizeColumn(18);
				sheet.autoSizeColumn(19);
				sheet.autoSizeColumn(20);
				sheet.autoSizeColumn(21);
				sheet.autoSizeColumn(22);
				sheet.autoSizeColumn(23);
				sheet.autoSizeColumn(24);
				sheet.autoSizeColumn(25);
				sheet.autoSizeColumn(26);
				sheet.autoSizeColumn(27);
				sheet.autoSizeColumn(28);					
				sheet.autoSizeColumn(29);
				sheet.autoSizeColumn(30);
				sheet.autoSizeColumn(31);
				sheet.autoSizeColumn(32);
				sheet.autoSizeColumn(33);
				sheet.autoSizeColumn(34);
				sheet.autoSizeColumn(35);
				sheet.autoSizeColumn(36);
				sheet.autoSizeColumn(37);
				sheet.autoSizeColumn(38);
				sheet.autoSizeColumn(39);					
				sheet.autoSizeColumn(40);
				sheet.autoSizeColumn(41);
				sheet.autoSizeColumn(42);
				sheet.autoSizeColumn(43);
				sheet.autoSizeColumn(44);
				sheet.autoSizeColumn(45);
				sheet.autoSizeColumn(46);
				sheet.autoSizeColumn(47);
				sheet.autoSizeColumn(48);
				sheet.autoSizeColumn(49);
				sheet.autoSizeColumn(50);					
				sheet.autoSizeColumn(51);
				sheet.autoSizeColumn(52);
				sheet.autoSizeColumn(53);
				sheet.autoSizeColumn(54);
				return temp;

	}

}
