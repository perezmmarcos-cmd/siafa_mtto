package finanmadrid.xls.procesos.cierre;

import finanmadrid.actions.SiafaAction;

//@SuppressWarnings("unchecked")
public class CarteraXLS extends SiafaAction {
	
//	private HSSFCellStyle style;
//	private HSSFFont font;
//
//	public ActionForward generaRelacion(ActionMapping mapping, ActionForm form, HttpServletRequest req, HttpServletResponse res) {
//		Logger.log(Logger.INFO, " FECHA: " + new java.util.Date() + " CarteraXLS");
//
//		res.setContentType("application/vnd.ms-excel");
//		res.setHeader("Content-Disposition", "attachment; filename=Cartera.xls");
//		HSSFWorkbook wb = new HSSFWorkbook();
//		try {
////			CarteraSPCaller materializaVistaCartera = new CarteraSPCaller("FMATF_T_CARTERA_XX");
////			getSiafaManejador().ejecutarSP(materializaVistaCartera);
//			
//			ServletOutputStream sOStream = res.getOutputStream();
//			HSSFSheet sheet = wb.createSheet("Cartera");
//			style = wb.createCellStyle();
//			font = wb.createFont();
//			creaTitulos(sheet, wb);
//			List<VwCartera> carteraList = (List<VwCartera>) getCatalogosService().findCatalog(VwCartera.class);
//
//			font.setFontHeightInPoints((short) 9);
//			font.setFontName("Arial");
//			style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
//			style.setBottomBorderColor(HSSFColor.BLACK.index);
//			style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
//			style.setLeftBorderColor(HSSFColor.BLACK.index);
//			style.setBorderRight(HSSFCellStyle.BORDER_NONE);
//			style.setRightBorderColor(HSSFColor.BLACK.index);
//			style.setBorderTop(HSSFCellStyle.BORDER_NONE);
//			style.setTopBorderColor(HSSFColor.BLACK.index);
//			style.setFont(font);
//
//			int iRow = 2;
//			int ipage = 0;
//			iRow = creaTabla(sheet, wb, carteraList, iRow);
//			ajustarColumnas(wb, 58);
//			ipage++;
//			wb.write(sOStream);
//			sOStream.close();
//		} catch (Exception e) {
//
//			Logger.log(Logger.ERROR, "txt: " + e.toString());
//			e.printStackTrace();
//		}
//		return null;
//	}
//
//	public void creaTitulos(HSSFSheet sheet, HSSFWorkbook wb) {
//		font.setFontHeightInPoints((short) 9);
//		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
//		font.setFontName("Arial");
//		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
//		style.setBottomBorderColor(HSSFColor.BLACK.index);
//		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
//		style.setLeftBorderColor(HSSFColor.BLACK.index);
//		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
//		style.setRightBorderColor(HSSFColor.BLACK.index);
//		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
//		style.setTopBorderColor(HSSFColor.BLACK.index);
//		style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
//		style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
//		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
//		style.setFont(font);
//
//		sheet.setColumnWidth(0, (short) (5 * 1000));
//		sheet.setColumnWidth(1, (short) (5 * 1000));
//		sheet.setColumnWidth(2, (short) (5 * 1000));
//		sheet.setColumnWidth(3, (short) (5 * 1000));
//		sheet.setColumnWidth(4, (short) (5 * 1000));
//		sheet.setColumnWidth(5, (short) (15 * 1000));
//		sheet.setColumnWidth(6, (short) (5 * 1000));
//		sheet.setColumnWidth(7, (short) (5 * 1000));
//		sheet.setColumnWidth(8, (short) (5 * 1000));
//		sheet.setColumnWidth(9, (short) (5 * 1000));
//		sheet.setColumnWidth(10, (short) (5 * 1000));
//		sheet.setColumnWidth(11, (short) (5 * 1000));
//		sheet.setColumnWidth(12, (short) (5 * 1000));
//		sheet.setColumnWidth(13, (short) (5 * 1000));
//		sheet.setColumnWidth(14, (short) (5 * 1000));
//		sheet.setColumnWidth(15, (short) (5 * 1000));
//		sheet.setColumnWidth(16, (short) (5 * 1000));
//		sheet.setColumnWidth(17, (short) (5 * 1000));
//		sheet.setColumnWidth(18, (short) (5 * 1000));
//		sheet.setColumnWidth(19, (short) (5 * 1000));
//		sheet.setColumnWidth(20, (short) (5 * 1000));
//		sheet.setColumnWidth(21, (short) (5 * 1000));
//		sheet.setColumnWidth(22, (short) (5 * 1000));
//		sheet.setColumnWidth(23, (short) (5 * 1000));
//		sheet.setColumnWidth(24, (short) (5 * 1000));
//		sheet.setColumnWidth(25, (short) (5 * 1000));
//		sheet.setColumnWidth(26, (short) (5 * 1000));
//		sheet.setColumnWidth(27, (short) (5 * 1000));
//		sheet.setColumnWidth(28, (short) (5 * 1000));
//		sheet.setColumnWidth(29, (short) (5 * 1000));
//		sheet.setColumnWidth(30, (short) (7 * 1000));
//		sheet.setColumnWidth(31, (short) (7 * 1000));
//
//		HSSFRow row = sheet.createRow(0);
//		HSSFCell cell = row.createCell( 0);
//		HSSFRichTextString rchText = new HSSFRichTextString("");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//
//		row = sheet.createRow(1);
//		cell = row.createCell( 0);
//		rchText = new HSSFRichTextString("ID OPER");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 1);
//		rchText = new HSSFRichTextString("NUMERO DE CONTRATO");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 2);
//		rchText = new HSSFRichTextString("CIERRE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 3);
//		rchText = new HSSFRichTextString("FECHA ACTIVACION");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 4);
//		rchText = new HSSFRichTextString("MES ACTIVACION");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 5);
//		rchText = new HSSFRichTextString("CRFC");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 6);
//		rchText = new HSSFRichTextString("TITULAR");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 7);
//		rchText = new HSSFRichTextString("FECHA NACIMIENTO");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 8);
//		rchText = new HSSFRichTextString("MONTO FINANCIADO");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 9);
//		rchText = new HSSFRichTextString("ENGANCHE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 10);
//		rchText = new HSSFRichTextString("PORCENTAJE ENGANCHE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 11);
//		rchText = new HSSFRichTextString("COMISION APERTURA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 12);
//		rchText = new HSSFRichTextString("PORCENTAJE COM APERTURA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 13);
//		rchText = new HSSFRichTextString("COMISION CEDIDA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 14);
//		rchText = new HSSFRichTextString("PORCENTAJE COM CEDIDA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 15);
//		rchText = new HSSFRichTextString("IMPORTE AUTO FINANCIADO");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 16);
//		rchText = new HSSFRichTextString("IMPORTE SEGURO AUTO");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 17);
//		rchText = new HSSFRichTextString("IMPORTE SEGURO VIDA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 18);
//		rchText = new HSSFRichTextString("IMPORTE LOCALIZADOR");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 19);
//		rchText = new HSSFRichTextString("GARANTIA EXTENDIDA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 20);
//		rchText = new HSSFRichTextString("ACCESORIOS");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 21);
//		rchText = new HSSFRichTextString("OTROS GASTOS");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 22);
//		rchText = new HSSFRichTextString("MENSUALIDAD");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 23);
//		rchText = new HSSFRichTextString("CAPITAL_EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 24);
//		rchText = new HSSFRichTextString("CAPITAL NO EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 25);
//		rchText = new HSSFRichTextString("CAPITAL_VDO_EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 26);
//		rchText = new HSSFRichTextString("CAPITAL_VDO_NO_EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 27);
//		rchText = new HSSFRichTextString("INTERES_EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 28);
//		rchText = new HSSFRichTextString("INTERES NO EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//
//		cell = row.createCell( 29);
//		rchText = new HSSFRichTextString("INTERES VDO EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//
//		cell = row.createCell( 30);
//		rchText = new HSSFRichTextString("IVA_INTERES_EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//
//		cell = row.createCell( 31);
//		rchText = new HSSFRichTextString("IVA INTERES NO EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//
//		cell = row.createCell( 32);
//		rchText = new HSSFRichTextString("IVA INTERES VDO EXIGIBLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 33);
//		rchText = new HSSFRichTextString("CUANTA ORDEN");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 34);
//		rchText = new HSSFRichTextString("CUANTA ORDEN 2");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 35);
//		rchText = new HSSFRichTextString("PROVISION ESPECIFICA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 36);
//		rchText = new HSSFRichTextString("FONDO DE PROVISION");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 37);
//		rchText = new HSSFRichTextString("FECHA ULTIMO IMP");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 38);
//		rchText = new HSSFRichTextString("RECIBOS IMPAGADOS");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 39);
//		rchText = new HSSFRichTextString("SALDO IMPAGADOS");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 40);
//		rchText = new HSSFRichTextString("STATUS");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 41);
//		rchText = new HSSFRichTextString("PRESCRIPTOR");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 42);
//		rchText = new HSSFRichTextString("PRES RFC");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 43);
//		rchText = new HSSFRichTextString("PLAZO");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 44);
//		rchText = new HSSFRichTextString("TASA ANUAL");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 45);
//		rchText = new HSSFRichTextString("OFICINA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 46);
//		rchText = new HSSFRichTextString("ASESOR");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 47);
//		rchText = new HSSFRichTextString("PRESCRIPTOR");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 48);
//		rchText = new HSSFRichTextString("AGENTE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 49);
//		rchText = new HSSFRichTextString("IMPORTEDUDOSO");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 50);
//		rchText = new HSSFRichTextString("PORC APLICABLE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 51);
//		rchText = new HSSFRichTextString("FONDO ESPECIFICO MES ANTER");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 52);
//		rchText = new HSSFRichTextString("FONDO ESPECIFICO MES ACTUAL");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 53);
//		rchText = new HSSFRichTextString("FONDO DIFE");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 54);
//		rchText = new HSSFRichTextString("CODIGO INSOLVENCIA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 55);
//		rchText = new HSSFRichTextString("PROVEEDOR");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 56);
//		rchText = new HSSFRichTextString("TIPO PERSONA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//		cell = row.createCell( 57);
//		rchText = new HSSFRichTextString("CARTERA");
//		cell.setCellValue(rchText);
//		cell.setCellStyle(style);
//
//	}
//
//	public int creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<VwCartera> carteraList, int iRow) {
//
//		HSSFRow row = null;
//		HSSFCell cell = null;
//		HSSFCellStyle cellStyle = wb.createCellStyle();
//		cellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("mm/dd/yyyy"));
//
//		for (VwCartera pago : carteraList) {
//			row = sheet.createRow(iRow);
//			cell = row.createCell( 0);
//			if (pago.getIdOper() != null)
//				cell.setCellValue(pago.getIdOper());
//			cell = row.createCell( 1);
//			if (pago.getNumeroContrato() != null)
//				cell.setCellValue(new Long(pago.getNumeroContrato()));
//
//			cell = row.createCell( 2);
//			if (pago.getCierre() != null)
//				cell.setCellValue(new HSSFRichTextString(FechaUtil.cambiaFormatoFecha("yyyy-MM-dd kk:mm:ss.S", "dd/MM/yyyy", pago.getCierre())));
//
//			cell = row.createCell( 3);
//			if (pago.getFechaActivacion() != null) {
//				cell.setCellValue(new HSSFRichTextString(FechaUtil.cambiaFormatoFecha("yyyy-MM-dd kk:mm:ss.S", "dd/MM/yyyy", pago.getFechaActivacion())));
//				cell.setCellStyle(cellStyle);
//			}
//			cell = row.createCell( 4);
//			if (pago.getMesActivacion() != null)
//				cell.setCellValue(new HSSFRichTextString(pago.getMesActivacion()));
//
//			cell = row.createCell( 5);
//			if (pago.getCrfc() != null)
//				cell.setCellValue(new HSSFRichTextString(pago.getCrfc()));
//
//			cell = row.createCell( 6);
//			if (pago.getTitular() != null)
//				cell.setCellValue(new HSSFRichTextString(pago.getTitular()));
//
//			cell = row.createCell( 7);
//			if (pago.getFechaNacimiento() != null)
//				cell.setCellValue(new HSSFRichTextString(pago.getFechaNacimiento()));
//
//			cell = row.createCell( 8);
//			if (pago.getMontoFinanciado() != null)
//				cell.setCellValue(pago.getMontoFinanciado());
//
//			cell = row.createCell( 9);
//			if (pago.getEnganche() != null)
//				cell.setCellValue(pago.getEnganche());
//
//			cell = row.createCell( 10);
//			if (pago.getPorcentajeEnganche() != null)
//				cell.setCellValue(new HSSFRichTextString(pago.getPorcentajeEnganche()));
//
//			cell = row.createCell( 11);
//			if (pago.getComisionApertura() != null)
//				cell.setCellValue(pago.getComisionApertura() != null ? pago.getComisionApertura() : 0.0);
//
//			cell = row.createCell( 12);
//			String porcApertura = "";
//			if (pago.getComisionApertura() != null) {
//				porcApertura = pago.getPorcentajeComApertura();
//			}
//			cell.setCellValue(new HSSFRichTextString(porcApertura));
//
//			cell = row.createCell( 13);
//			if (pago.getComisionCedida() != null)
//				cell.setCellValue(pago.getComisionCedida());
//
//			cell = row.createCell( 14);
//			String porcCedida = "";
//			if (pago.getPorcentajeComCedida() != null) {
//				porcCedida = pago.getPorcentajeComCedida();
//			}
//			cell.setCellValue(new HSSFRichTextString(porcCedida));
//
//			cell = row.createCell( 15);
//			if (pago.getImporteAutoFinanciado() != null)
//				cell.setCellValue(pago.getImporteAutoFinanciado());
//			cell = row.createCell( 16);
//
//			if (pago.getImporteSeguroAuto() != null)
//				cell.setCellValue(pago.getImporteSeguroAuto());
//
//			cell = row.createCell( 17);
//			if (pago.getImporteSeguroVida() != null)
//				cell.setCellValue(pago.getImporteSeguroVida());
//
//			cell = row.createCell( 18);
//			if (pago.getImporteLocalizador() != null)
//				cell.setCellValue(pago.getImporteLocalizador());
//
//			cell = row.createCell( 19);
//			if (pago.getGarantiaExtendida() != null)
//				cell.setCellValue(pago.getGarantiaExtendida());
//
//			cell = row.createCell( 20);
//			if (pago.getAccesorios() != null)
//				cell.setCellValue(pago.getAccesorios());
//
//			cell = row.createCell( 21);
//			if (pago.getOtrosGastos() != null)
//				cell.setCellValue(pago.getOtrosGastos());
//
//			cell = row.createCell( 22);
//			if (pago.getMensualidad() != null)
//				cell.setCellValue(pago.getMensualidad());
//
//			cell = row.createCell( 23);
//			if (pago.getCapitalExigible() != null)
//				cell.setCellValue(pago.getCapitalExigible());
//			cell = row.createCell( 24);
//			if (pago.getCapitalNoExigible() != null)
//				cell.setCellValue(pago.getCapitalNoExigible());
//			cell = row.createCell( 25);
//			if (pago.getCapitalVdoExigible() != null)
//				cell.setCellValue(pago.getCapitalVdoExigible());
//			cell = row.createCell( 26);
//			if (pago.getCapitalVdoNoExigible() != null)
//				cell.setCellValue(pago.getCapitalVdoNoExigible());
//			cell = row.createCell( 27);
//			if (pago.getInteresExigible() != null)
//				cell.setCellValue(pago.getInteresExigible());
//
//			cell = row.createCell( 28);
//			if (pago.getInteresNoExigible() != null)
//				cell.setCellValue(pago.getInteresNoExigible());
//			cell = row.createCell( 29);
//			if (pago.getInteresVdoExigible() != null)
//				cell.setCellValue(pago.getInteresVdoExigible());
//
//			cell = row.createCell( 30);
//			if (pago.getIvaInteresExigible() != null)
//				cell.setCellValue(pago.getIvaInteresExigible());
//
//			cell = row.createCell( 31);
//			if (pago.getIvaInteresNoExigible() != null)
//				cell.setCellValue(pago.getIvaInteresNoExigible());
//
//			cell = row.createCell( 32);
//			if (pago.getIvaInteresVdoExigible() != null)
//				cell.setCellValue(pago.getIvaInteresVdoExigible());
//
//			cell = row.createCell( 33);
//			if (pago.getCuentaOrden() != null)
//				cell.setCellValue(pago.getCuentaOrden());
//
//			cell = row.createCell( 34);
//			if (pago.getCuentaOrden2() != null)
//				cell.setCellValue(pago.getCuentaOrden2());
//			cell = row.createCell( 35);
//			if (pago.getProvisionEspecifica() != null)
//				cell.setCellValue(pago.getProvisionEspecifica());
//			cell = row.createCell( 36);
//			if (pago.getFondoDeProvision() != null)
//				cell.setCellValue(pago.getFondoDeProvision());
//			cell = row.createCell( 37);
//			if (pago.getFechaUltimoImp() != null)
//				cell.setCellValue(new HSSFRichTextString(FechaUtil.cambiaFormatoFecha("yyyy-MM-dd kk:mm:ss.S", "dd/MM/yyyy", pago.getFechaUltimoImp())));
//			cell = row.createCell( 38);
//			if (pago.getRecibosImpagados() != null)
//				cell.setCellValue(pago.getRecibosImpagados());
//			cell = row.createCell( 39);
//			if (pago.getSaldoImpagados() != null)
//				cell.setCellValue(pago.getSaldoImpagados());
//
//			cell = row.createCell( 40);
//			String columna = "";
//			if (pago.getStatus() != null) {
//				columna = pago.getStatus();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 41);
//			columna = "";
//			if (pago.getPrescriptor() != null) {
//				columna = pago.getPrescriptor();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 42);
//			columna = "";
//			if (pago.getPresRfc() != null) {
//				columna = pago.getPresRfc();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 43);
//			if (pago.getPlazo() != null)
//				cell.setCellValue(pago.getPlazo());
//
//			cell = row.createCell( 44);
//			columna = "";
//			if (pago.getTasaAnual() != null) {
//				columna = pago.getTasaAnual();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 45);
//			columna = "";
//			if (pago.getOficina() != null) {
//				columna = pago.getOficina();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 46);
//			columna = "";
//			if (pago.getAsesor() != null) {
//				columna = pago.getAsesor();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 47);
//			columna = "";
//			if (pago.getPrescriptor() != null) {
//				columna = pago.getPrescriptor();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 48);
//			columna = "";
//			if (pago.getAgente() != null) {
//				columna = pago.getAgente();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 49);
//
//			if (pago.getImporteDudoso() != null)
//				cell.setCellValue(pago.getImporteDudoso());
//			cell = row.createCell( 50);
//			if (pago.getPorcAplicable() != null)
//				cell.setCellValue(pago.getPorcAplicable());
//			cell = row.createCell( 51);
//			if (pago.getFondoEspecificoMesAnter() != null)
//				cell.setCellValue(pago.getFondoEspecificoMesAnter());
//			cell = row.createCell( 52);
//			if (pago.getFondoEspecificoMesActual() != null)
//				cell.setCellValue(pago.getFondoEspecificoMesActual());
//			cell = row.createCell( 53);
//			if (pago.getFondoDife() != null)
//				cell.setCellValue(pago.getFondoDife());
//
//			cell = row.createCell( 54);
//			if (pago.getCodigoInsolvencia() != null)
//				cell.setCellValue(pago.getCodigoInsolvencia());
//
//			cell = row.createCell( 55);
//			columna = "";
//			if (pago.getProvedor() != null) {
//				columna = pago.getProvedor();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//
//			cell = row.createCell( 56);
//			columna = "";
//			if (pago.getProvedor() != null) {
//				columna = pago.getTipoPersona();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//			
//			cell = row.createCell( 57);
//			columna = "";
//			if (Str.tieneValor(pago.getCartera())) {
//				columna = pago.getCartera();
//			}
//			cell.setCellValue(new HSSFRichTextString(columna));
//			
//			iRow++;
//		}
//		return iRow;
//	}
//
//	/**
//	 * 
//	 * @param columnas
//	 */
//	private void ajustarColumnas(HSSFWorkbook wb, int columnas) {
//		for (int k = 0; k < columnas + 1; k++) {
//			HSSFSheet shet = wb.getSheetAt(0);
//			shet.autoSizeColumn((short) k); // ajusta el tama�o de las
//											// columnas
//		}
//	}
}
