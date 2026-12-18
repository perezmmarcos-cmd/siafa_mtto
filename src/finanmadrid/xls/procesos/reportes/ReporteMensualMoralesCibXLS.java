package finanmadrid.xls.procesos.reportes;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiXlsPm;
import finanmadrid.xls.GenerarExcel;

public class ReporteMensualMoralesCibXLS extends GenerarExcel {
//	private List <SpBuroMensualMoralCIBXls> lista;
	private List <RptBuroMenCiXlsPm> lista;

//	public ReporteMensualMoralesCibXLS(List<SpBuroMensualMoralCIBXls> lista) {
//		this.lista = lista;
//		this.setSubirRespons(true);
//		this.setContCol(53);
//	}
	
	public ReporteMensualMoralesCibXLS(List<RptBuroMenCiXlsPm> lista) {
		this.lista = lista;
		this.setSubirRespons(true);
		this.setContCol(53);
	}

	private void generarEncabezado(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("ID_OPER"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("RFC"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("CURP"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("NUMERO_DUM"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("COMPANIA"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("NOMBRE1"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("NOMBRE2"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("PATERNO"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("MATERNO"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("NACIONALIDAD"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("CALIFICA_CARTERA"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("BANXICO1"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("BANXICO2"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("BANXICO3"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("DIRECCION1"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("DIRECCION2"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("COLONIA"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("MUNICIPIO"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("CIUDAD"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("ESTADO"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("CP"));
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("TELEFONO"));
		dataRow.getCell(22).setCellValue(new HSSFRichTextString("EXTENSION"));
		dataRow.getCell(23).setCellValue(new HSSFRichTextString("FAX"));
		dataRow.getCell(24).setCellValue(new HSSFRichTextString("TIPO_CLIENTE"));
		dataRow.getCell(25).setCellValue(new HSSFRichTextString("FILLER_EM"));
		dataRow.getCell(26).setCellValue(new HSSFRichTextString("NUM_EXPERIEN"));
		dataRow.getCell(27).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell(28).setCellValue(new HSSFRichTextString("DESCRIPCION"));
		dataRow.getCell(29).setCellValue(new HSSFRichTextString("CONTRATO_ANT"));
		dataRow.getCell(30).setCellValue(new HSSFRichTextString("FECHA_APERTURA"));
		dataRow.getCell(31).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(32).setCellValue(new HSSFRichTextString("TIPO_CREDITO"));
		dataRow.getCell(33).setCellValue(new HSSFRichTextString("SALDO_INICIAL"));
		dataRow.getCell(34).setCellValue(new HSSFRichTextString("MONEDA"));
		dataRow.getCell(35).setCellValue(new HSSFRichTextString("NUMERO_PAGOS"));
		dataRow.getCell(36).setCellValue(new HSSFRichTextString("FRECUENCIA"));
		dataRow.getCell(37).setCellValue(new HSSFRichTextString("IMPORTE_PAGOS"));
		dataRow.getCell(38).setCellValue(new HSSFRichTextString("FECHA_REESTRUCTURA"));
		dataRow.getCell(39).setCellValue(new HSSFRichTextString("PAGO_EFECTIVO"));
		dataRow.getCell(40).setCellValue(new HSSFRichTextString("MONTO_QUITA"));
		dataRow.getCell(41).setCellValue(new HSSFRichTextString("MONTO_DACION"));
		dataRow.getCell(42).setCellValue(new HSSFRichTextString("CLAVE_OBSERVACION"));
		dataRow.getCell(43).setCellValue(new HSSFRichTextString("ESPECIALES"));
		dataRow.getCell(44).setCellValue(new HSSFRichTextString("FILLER_CR"));
		dataRow.getCell(45).setCellValue(new HSSFRichTextString("FILLER_DE"));		
		dataRow.getCell(46).setCellValue(new HSSFRichTextString("FECHA_LIQUIDACION"));
		dataRow.getCell(47).setCellValue(new HSSFRichTextString("FECHA_ULTIMO_COBRO"));
		dataRow.getCell(48).setCellValue(new HSSFRichTextString("MONTO_QUEBRANTO"));
		dataRow.getCell(49).setCellValue(new HSSFRichTextString("DIAS_VENCIMIENTO"));
		dataRow.getCell(50).setCellValue(new HSSFRichTextString("CANTIDAD"));
		dataRow.getCell(51).setCellValue(new HSSFRichTextString("FECHA_PRIMER_INCUMPLIMIENTO"));
		dataRow.getCell(52).setCellValue(new HSSFRichTextString("SALDO_DEL_PRINCIPAL"));
	
	}
	
	

	private void  reporte() throws ParseException{
	int columnas=53;
	SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd"); 
	SimpleDateFormat dt1 = new SimpleDateFormat("dd-MM-yyyy");
	
		for(int j=1;j<=lista.size();j++){
			RptBuroMenCiXlsPm registro= lista.get(j-1);
			if(j==1){
				dataRow = sheet.createRow(j-1);
				crearCeldas(columnas,1);
				generarEncabezado();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas,3);			
			dataRow.getCell(0).setCellStyle(styleGeneral);
			dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getIdOper()==null)?"":registro.getIdOper()+""));
			
			dataRow.getCell(1).setCellStyle(styleGeneral);
			dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getRfc()==null)?"":registro.getRfc()+""));
			
			dataRow.getCell(2).setCellStyle(styleGeneral);
			dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getCurp()==null)?"":registro.getCurp()+""));
			
			dataRow.getCell(3).setCellStyle(styleFloatDouble);
			dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getNumeroDun()==null)?"":registro.getNumeroDun()+""));

			dataRow.getCell(4).setCellStyle(styleFloatDouble);
			dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getCompania()==null)?"":registro.getCompania()+""));
			
			dataRow.getCell(5).setCellStyle(styleFloatDouble);
			dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getNombre1()==null)?"":registro.getNombre1()+""));
			
			dataRow.getCell(6).setCellStyle(styleFloatDouble);
			dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getNombre2()==null)?"":registro.getNombre2()+""));

			dataRow.getCell(7).setCellStyle(styleFloatDouble);
			dataRow.getCell(7).setCellValue(new HSSFRichTextString((registro.getPaterno()==null)?"":registro.getPaterno()+""));

			dataRow.getCell(8).setCellStyle(styleFloatDouble);
			dataRow.getCell(8).setCellValue(new HSSFRichTextString((registro.getMaterno()==null)?"":registro.getMaterno()+""));

			dataRow.getCell(9).setCellStyle(styleFloatDouble);
			dataRow.getCell(9).setCellValue(new HSSFRichTextString((registro.getNacionalidad()==null)?"":registro.getNacionalidad()+""));

			dataRow.getCell(10).setCellStyle(styleFloatDouble);
			dataRow.getCell(10).setCellValue(new HSSFRichTextString((registro.getCalificaCartera()==null)?"":registro.getCalificaCartera()+""));

			dataRow.getCell(11).setCellStyle(styleFloatDouble);
			dataRow.getCell(11).setCellValue(new HSSFRichTextString((registro.getBanxico1()==null)?"":registro.getBanxico1()+""));

			dataRow.getCell(12).setCellStyle(styleFloatDouble);
			dataRow.getCell(12).setCellValue(new HSSFRichTextString((registro.getBanxico2()==null)?"":registro.getBanxico2()+""));

			dataRow.getCell(13).setCellStyle(styleFloatDouble);
			dataRow.getCell(13).setCellValue(new HSSFRichTextString((registro.getBanxico3()==null)?"":registro.getBanxico3()+""));

			dataRow.getCell(14).setCellStyle(styleFloatDouble);
			dataRow.getCell(14).setCellValue(new HSSFRichTextString((registro.getDireccion1()==null)?"":registro.getDireccion1()+""));

			dataRow.getCell(15).setCellStyle(styleFloatDouble);
			dataRow.getCell(15).setCellValue(new HSSFRichTextString((registro.getDireccion2()==null)?"":registro.getDireccion2()+""));

			dataRow.getCell(16).setCellStyle(styleFloatDouble);
			dataRow.getCell(16).setCellValue(new HSSFRichTextString((registro.getColonia()==null)?"":registro.getColonia()+""));

			dataRow.getCell(17).setCellStyle(styleFloatDouble);
			dataRow.getCell(17).setCellValue(new HSSFRichTextString((registro.getMunicipio()==null)?"":registro.getMunicipio()+""));

			dataRow.getCell(18).setCellStyle(styleFloatDouble);
			dataRow.getCell(18).setCellValue(new HSSFRichTextString((registro.getCiudad()==null)?"":registro.getCiudad()+""));

			dataRow.getCell(19).setCellStyle(styleFloatDouble);
			dataRow.getCell(19).setCellValue(new HSSFRichTextString((registro.getEstado()==null)?"":registro.getEstado()+""));

			dataRow.getCell(20).setCellStyle(styleFloatDouble);
			dataRow.getCell(20).setCellValue(new HSSFRichTextString((registro.getCp()==null)?"":registro.getCp()+""));

			dataRow.getCell(21).setCellStyle(styleFloatDouble);
			dataRow.getCell(21).setCellValue(new HSSFRichTextString((registro.getTelefono()==null)?"":registro.getTelefono()+""));

			dataRow.getCell(22).setCellStyle(styleFloatDouble);
			dataRow.getCell(22).setCellValue(new HSSFRichTextString((registro.getExtension()==null)?"":registro.getExtension()+""));

			dataRow.getCell(23).setCellStyle(styleFloatDouble);
			dataRow.getCell(23).setCellValue(new HSSFRichTextString((registro.getFax()==null)?"":registro.getFax()+""));

			dataRow.getCell(24).setCellStyle(styleFloatDouble);
			dataRow.getCell(24).setCellValue(new HSSFRichTextString((registro.getTipoCliente()==null)?"":registro.getTipoCliente()+""));

			dataRow.getCell(25).setCellStyle(styleFloatDouble);
			dataRow.getCell(25).setCellValue(new HSSFRichTextString((registro.getFillerM()==null)?"":registro.getFillerM()+""));

			dataRow.getCell(26).setCellStyle(styleFloatDouble);
			dataRow.getCell(26).setCellValue(new HSSFRichTextString((registro.getNumExperien()==null)?"":registro.getNumExperien()+""));

			dataRow.getCell(27).setCellStyle(styleFloatDouble);
			dataRow.getCell(27).setCellValue(new HSSFRichTextString((registro.getNumeroContrato()==null)?"":registro.getNumeroContrato()+""));

			dataRow.getCell(28).setCellStyle(styleFloatDouble);
			dataRow.getCell(28).setCellValue(new HSSFRichTextString((registro.getDescripcion()==null)?"":registro.getDescripcion()+""));

			dataRow.getCell(29).setCellStyle(styleFloatDouble);
			dataRow.getCell(29).setCellValue(new HSSFRichTextString((registro.getContratoAnt()==null)?"":registro.getContratoAnt()+""));

			dataRow.getCell(30).setCellStyle(styleFloatDouble);
			dataRow.getCell(30).setCellValue(new HSSFRichTextString((registro.getFechaApertura()==null)?"":dt1.format(dt.parse(registro.getFechaApertura().substring(0, 10)))+""));

			dataRow.getCell(31).setCellStyle(styleFloatDouble);
			dataRow.getCell(31).setCellValue(new HSSFRichTextString((registro.getPlazo()==null)?"":registro.getPlazo()+""));

			dataRow.getCell(32).setCellStyle(styleFloatDouble);
			dataRow.getCell(32).setCellValue(new HSSFRichTextString((registro.getTipoCredito()==null)?"":registro.getTipoCredito()+""));

			dataRow.getCell(33).setCellStyle(styleFloatDouble);
			dataRow.getCell(33).setCellValue(new HSSFRichTextString((registro.getSaldoInicial()==null)?"":registro.getSaldoInicial()+""));

			dataRow.getCell(34).setCellStyle(styleFloatDouble);
			dataRow.getCell(34).setCellValue(new HSSFRichTextString((registro.getMoneda()==null)?"":registro.getMoneda()+""));

			dataRow.getCell(35).setCellStyle(styleFloatDouble);
			dataRow.getCell(35).setCellValue(new HSSFRichTextString((registro.getNumeroPagos()==null)?"":registro.getNumeroPagos()+""));

			dataRow.getCell(36).setCellStyle(styleFloatDouble);
			dataRow.getCell(36).setCellValue(new HSSFRichTextString((registro.getFrecuencia()==null)?"":registro.getFrecuencia()+""));

			dataRow.getCell(37).setCellStyle(styleFloatDouble);
			dataRow.getCell(37).setCellValue(new HSSFRichTextString((registro.getImportePagos()==null)?"":registro.getImportePagos()+""));

			dataRow.getCell(38).setCellStyle(styleFloatDouble);
			dataRow.getCell(38).setCellValue(new HSSFRichTextString((registro.getFechaReestructura()==null)?"":dt1.format(dt.parse(registro.getFechaReestructura().substring(0, 10)))+""));

			dataRow.getCell(39).setCellStyle(styleFloatDouble);
			dataRow.getCell(39).setCellValue(new HSSFRichTextString((registro.getPagoEfectivo()==null)?"":registro.getPagoEfectivo()+""));

			dataRow.getCell(40).setCellStyle(styleFloatDouble);
			dataRow.getCell(40).setCellValue(new HSSFRichTextString((registro.getMontoQuita()==null)?"":registro.getMontoQuita()+""));

			dataRow.getCell(41).setCellStyle(styleFloatDouble);
			dataRow.getCell(41).setCellValue(new HSSFRichTextString((registro.getMontoDacion()==null)?"":registro.getMontoDacion()+""));
			
			dataRow.getCell(42).setCellStyle(styleFloatDouble);
			dataRow.getCell(42).setCellValue(new HSSFRichTextString((registro.getClaveObservacion()==null)?"":registro.getClaveObservacion()+""));

			dataRow.getCell(43).setCellStyle(styleFloatDouble);
			dataRow.getCell(43).setCellValue(new HSSFRichTextString((registro.getEspeciales()==null)?"":registro.getEspeciales()+""));

			dataRow.getCell(44).setCellStyle(styleFloatDouble);
			dataRow.getCell(44).setCellValue(new HSSFRichTextString((registro.getFillerCr()==null)?"":registro.getFillerCr()+""));			

			dataRow.getCell(45).setCellStyle(styleFloatDouble);
			dataRow.getCell(45).setCellValue(new HSSFRichTextString((registro.getFillerDe()==null)?"":registro.getFillerDe()+""));
			
			dataRow.getCell(46).setCellStyle(styleFloatDouble);
			dataRow.getCell(46).setCellValue(new HSSFRichTextString((registro.getFechaLiquidacion()==null)?"":dt1.format(dt.parse(registro.getFechaLiquidacion().substring(0, 10)))+""));

			dataRow.getCell(47).setCellStyle(styleFloatDouble);
			dataRow.getCell(47).setCellValue(new HSSFRichTextString((registro.getFechaUltimoCobro()==null)?"":dt1.format(dt.parse(registro.getFechaUltimoCobro().substring(0, 10)))+""));
			
			dataRow.getCell(48).setCellStyle(styleFloatDouble);
			dataRow.getCell(48).setCellValue(new HSSFRichTextString((registro.getMontoQuebranto()==null)?"":registro.getMontoQuebranto()+""));
			
			dataRow.getCell(49).setCellStyle(styleFloatDouble);
			dataRow.getCell(49).setCellValue(new HSSFRichTextString((registro.getDiasVencimiento()==null)?"":registro.getDiasVencimiento()+""));

			dataRow.getCell(50).setCellStyle(styleFloatDouble);
			dataRow.getCell(50).setCellValue(new HSSFRichTextString((registro.getCantidad()==null)?"":registro.getCantidad()+""));
			
			dataRow.getCell(51).setCellStyle(styleFloatDouble);
			dataRow.getCell(51).setCellValue(new HSSFRichTextString((registro.getFechaPrimerIncump()==null)?"":dt1.format(dt.parse(registro.getFechaPrimerIncump().substring(0, 10)))+""));

			dataRow.getCell(52).setCellStyle(styleFloatDouble);
			dataRow.getCell(52).setCellValue(new HSSFRichTextString((registro.getSaldoDelPrincipal()==null)?"":registro.getSaldoDelPrincipal()+""));
		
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
		sheet.autoSizeColumn((short)13);
		sheet.autoSizeColumn((short)14);
		sheet.autoSizeColumn((short)15);
		sheet.autoSizeColumn((short)16);
		sheet.autoSizeColumn((short)17);
		sheet.autoSizeColumn((short)18);
		sheet.autoSizeColumn((short)19);
		sheet.autoSizeColumn((short)20);
		sheet.autoSizeColumn((short)21);
		sheet.autoSizeColumn((short)22);
		sheet.autoSizeColumn((short)23);
		sheet.autoSizeColumn((short)24);
		sheet.autoSizeColumn((short)25);
		sheet.autoSizeColumn((short)26);
		sheet.autoSizeColumn((short)27);
		sheet.autoSizeColumn((short)28);
		sheet.autoSizeColumn((short)29);
		sheet.autoSizeColumn((short)30);
		sheet.autoSizeColumn((short)31);
		sheet.autoSizeColumn((short)32);
		sheet.autoSizeColumn((short)33);
		sheet.autoSizeColumn((short)34);
		sheet.autoSizeColumn((short)35);
		sheet.autoSizeColumn((short)36);
		sheet.autoSizeColumn((short)37);
		sheet.autoSizeColumn((short)38);
		sheet.autoSizeColumn((short)39);
		sheet.autoSizeColumn((short)40);
		sheet.autoSizeColumn((short)41);
		sheet.autoSizeColumn((short)42);
		sheet.autoSizeColumn((short)43);
		sheet.autoSizeColumn((short)44);
		sheet.autoSizeColumn((short)45);
		sheet.autoSizeColumn((short)46);
		sheet.autoSizeColumn((short)47);
		sheet.autoSizeColumn((short)48);
		sheet.autoSizeColumn((short)49);
		sheet.autoSizeColumn((short)50);
		sheet.autoSizeColumn((short)51);
		sheet.autoSizeColumn((short)52);
		
	}
	
	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteMensualFisicasFnmXLS");
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
