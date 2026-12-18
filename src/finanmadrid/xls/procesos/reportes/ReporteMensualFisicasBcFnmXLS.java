package finanmadrid.xls.procesos.reportes;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcFmXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmXlsPf;
import finanmadrid.xls.GenerarExcel;

public class ReporteMensualFisicasBcFnmXLS  extends GenerarExcel{
//	private List <SpBuroMensualFisicaFNMXls> lista;
	private List <RptBuroMenBcFmXlsPf> lista;

//	public ReporteMensualFisicasFnmXLS(List<SpBuroMensualFisicaFNMXls> lista) {
//		this.lista = lista;
//		this.setSubirRespons(true);
//		this.setContCol(54);
//	}
	
	public ReporteMensualFisicasBcFnmXLS(List<RptBuroMenBcFmXlsPf> lista) {
		this.lista = lista;
		this.setSubirRespons(true);
		this.setContCol(54);
	}
	
	private void generarEncabezado(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("ID_OPER"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("ID_PERIODO"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("PATERNO"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("MATERNO"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("NOMBRE1"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("NOMBRE2"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("FECHA_NACIMIENTO"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("RFC"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("NACIONALIDAD"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("CVE_VIVIENDA"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("CVE_EDO_CIVIL"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("SEXO"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("FECHA_DEFUNCION"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("DEFUNCION"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("DEPENDIENTES"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("DIRECCION1"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("DIRECCION2"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("COLONIA"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("CIUDAD"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("ESTADO"));
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("CP"));
		dataRow.getCell(22).setCellValue(new HSSFRichTextString("EMPLEO"));
		dataRow.getCell(23).setCellValue(new HSSFRichTextString("PUESTO"));
		dataRow.getCell(24).setCellValue(new HSSFRichTextString("FECHA_CONTRATO_ACTUAL"));
		dataRow.getCell(25).setCellValue(new HSSFRichTextString("INGRESO_FIJO"));
		dataRow.getCell(26).setCellValue(new HSSFRichTextString("NUMERO_BURO"));
		dataRow.getCell(27).setCellValue(new HSSFRichTextString("NOMBRE_BURO"));
		dataRow.getCell(28).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell(29).setCellValue(new HSSFRichTextString("TIPO_RESPON"));
		dataRow.getCell(30).setCellValue(new HSSFRichTextString("TIPO_CUENTA"));
		dataRow.getCell(31).setCellValue(new HSSFRichTextString("TIPO_CONTRATO"));
		dataRow.getCell(32).setCellValue(new HSSFRichTextString("UNIDAD_MONETARIA"));
		dataRow.getCell(33).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(34).setCellValue(new HSSFRichTextString("FRECUENCIA_PAGOS"));
		dataRow.getCell(35).setCellValue(new HSSFRichTextString("MENSUALIDAD_ACTUAL"));
		dataRow.getCell(36).setCellValue(new HSSFRichTextString("FECHA_FIRMA"));
		dataRow.getCell(37).setCellValue(new HSSFRichTextString("ULTIMO_COBRO"));
		dataRow.getCell(38).setCellValue(new HSSFRichTextString("ULTIMA_DISPOSICION"));
		dataRow.getCell(39).setCellValue(new HSSFRichTextString("FECHA_CIERRE"));
		dataRow.getCell(40).setCellValue(new HSSFRichTextString("ADEUDO_TOTAL"));
		dataRow.getCell(41).setCellValue(new HSSFRichTextString("SALDO_PENDIENTE"));
		dataRow.getCell(42).setCellValue(new HSSFRichTextString("SALDO_VENCIDO"));
		dataRow.getCell(43).setCellValue(new HSSFRichTextString("RECIBOS_PENDIENTES"));
		dataRow.getCell(44).setCellValue(new HSSFRichTextString("MOP"));
		dataRow.getCell(45).setCellValue(new HSSFRichTextString("STATUS"));
		dataRow.getCell(46).setCellValue(new HSSFRichTextString("CLAVE_OBSERVACION"));
		dataRow.getCell(47).setCellValue(new HSSFRichTextString("REPORTAR"));
		dataRow.getCell(48).setCellValue(new HSSFRichTextString("CVE_STATUS"));
		dataRow.getCell(49).setCellValue(new HSSFRichTextString("FECHA_INCUMP"));
		dataRow.getCell(50).setCellValue(new HSSFRichTextString("CAPITAL"));
		dataRow.getCell(51).setCellValue(new HSSFRichTextString("SALDO_INSOLUTO_PRIN"));
		dataRow.getCell(52).setCellValue(new HSSFRichTextString("MONTO_ULTIMO_PAGO"));
		dataRow.getCell(53).setCellValue(new HSSFRichTextString("ID_PROPIETARIO"));
	
	}
	
	private void  reporte() throws ParseException{
		int columnas=54;
		SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd"); 
		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MM-yyyy");
		
			for(int j=1;j<=lista.size();j++){
				RptBuroMenBcFmXlsPf registro= lista.get(j-1);
				if(j==1){
					dataRow = sheet.createRow(j-1);
					crearCeldas(columnas,1);
					generarEncabezado();
				}
				dataRow = sheet.createRow(j);
				crearCeldas(columnas,3);
				dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
				dataRow.getCell(1).setCellStyle(styleGeneral);
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getIdOper()==null)?"":registro.getIdOper()+""));
				
				dataRow.getCell(2).setCellStyle(styleGeneral2);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getIdPeriodo()==null)?"":registro.getIdPeriodo()+""));
				
				dataRow.getCell(3).setCellStyle(styleGeneral);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getPaterno()==null)?"":registro.getPaterno()+""));
				
				dataRow.getCell(4).setCellStyle(styleGeneral);
				dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getMaterno()==null)?"":registro.getMaterno()+""));
				
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getNombre1()==null)?"":registro.getNombre1()+""));

				dataRow.getCell(6).setCellStyle(styleFloatDouble);
				dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getNombre2()==null)?"":registro.getNombre2()+""));
				
				dataRow.getCell(7).setCellStyle(styleFloatDouble);
				dataRow.getCell(7).setCellValue(new HSSFRichTextString((registro.getFechaNacimiento() ==null)?"":dt1.format(dt.parse(registro.getFechaNacimiento().substring(0, 10)))+""));
				
				dataRow.getCell(8).setCellStyle(styleFloatDouble);
				dataRow.getCell(8).setCellValue(new HSSFRichTextString((registro.getRfc()==null)?"":registro.getRfc()+""));

				dataRow.getCell(9).setCellStyle(styleFloatDouble);
				dataRow.getCell(9).setCellValue(new HSSFRichTextString((registro.getNacionalidad()==null)?"":registro.getNacionalidad()+""));

				dataRow.getCell(10).setCellStyle(styleFloatDouble);
				dataRow.getCell(10).setCellValue(new HSSFRichTextString((registro.getCveVivienda()==null)?"":registro.getCveVivienda()+""));

				dataRow.getCell(11).setCellStyle(styleFloatDouble);
				dataRow.getCell(11).setCellValue(new HSSFRichTextString((registro.getCveEdoCivil()==null)?"":registro.getCveEdoCivil()+""));

				dataRow.getCell(12).setCellStyle(styleFloatDouble);
				dataRow.getCell(12).setCellValue(new HSSFRichTextString((registro.getSexo()==null)?"":registro.getSexo()+""));

				dataRow.getCell(13).setCellStyle(styleFloatDouble);
				dataRow.getCell(13).setCellValue(new HSSFRichTextString((registro.getFechaDefuncion()==null)?"":dt1.format(dt.parse(registro.getFechaDefuncion().substring(0, 10)))+""));

				dataRow.getCell(14).setCellStyle(styleFloatDouble);
				dataRow.getCell(14).setCellValue(new HSSFRichTextString((registro.getDefuncion()==null)?"":registro.getDefuncion()+""));

				dataRow.getCell(15).setCellStyle(styleFloatDouble);
				dataRow.getCell(15).setCellValue(new HSSFRichTextString((registro.getDependientes()==null)?"":registro.getDependientes()+""));

				dataRow.getCell(16).setCellStyle(styleFloatDouble);
				dataRow.getCell(16).setCellValue(new HSSFRichTextString((registro.getDireccion1()==null)?"":registro.getDireccion1()+""));

				dataRow.getCell(17).setCellStyle(styleFloatDouble);
				dataRow.getCell(17).setCellValue(new HSSFRichTextString((registro.getDireccion2()==null)?"":registro.getDireccion2()+""));

				dataRow.getCell(18).setCellStyle(styleFloatDouble);
				dataRow.getCell(18).setCellValue(new HSSFRichTextString((registro.getColonia()==null)?"":registro.getColonia()+""));

				dataRow.getCell(19).setCellStyle(styleFloatDouble);
				dataRow.getCell(19).setCellValue(new HSSFRichTextString((registro.getCiudad()==null)?"":registro.getCiudad()+""));

				dataRow.getCell(20).setCellStyle(styleFloatDouble);
				dataRow.getCell(20).setCellValue(new HSSFRichTextString((registro.getEstado()==null)?"":registro.getEstado()+""));

				dataRow.getCell(21).setCellStyle(styleFloatDouble);
				dataRow.getCell(21).setCellValue(new HSSFRichTextString((registro.getCp()==null)?"":registro.getCp()+""));

				dataRow.getCell(22).setCellStyle(styleFloatDouble);
				dataRow.getCell(22).setCellValue(new HSSFRichTextString((registro.getEmpleo()==null)?"":registro.getEmpleo()+""));

				dataRow.getCell(23).setCellStyle(styleFloatDouble);
				dataRow.getCell(23).setCellValue(new HSSFRichTextString((registro.getPuesto()==null)?"":registro.getPuesto()+""));

				dataRow.getCell(24).setCellStyle(styleFloatDouble);
				dataRow.getCell(24).setCellValue(new HSSFRichTextString((registro.getFechaContratoActual()==null)?"":dt1.format(dt.parse(registro.getFechaContratoActual().substring(0, 10)))+""));

				dataRow.getCell(25).setCellStyle(styleFloatDouble);
				dataRow.getCell(25).setCellValue(new HSSFRichTextString((registro.getIngresoFijo()==null)?"":registro.getIngresoFijo()+""));

				dataRow.getCell(26).setCellStyle(styleFloatDouble);
				dataRow.getCell(26).setCellValue(new HSSFRichTextString((registro.getNumeroBuro()==null)?"":registro.getNumeroBuro()+""));

				dataRow.getCell(27).setCellStyle(styleFloatDouble);
				dataRow.getCell(27).setCellValue(new HSSFRichTextString((registro.getNombreBuro()==null)?"":registro.getNombreBuro()+""));

				dataRow.getCell(28).setCellStyle(styleFloatDouble);
				dataRow.getCell(28).setCellValue(new HSSFRichTextString((registro.getNumeroContrato()==null)?"":registro.getNumeroContrato()+""));

				dataRow.getCell(29).setCellStyle(styleFloatDouble);
				dataRow.getCell(29).setCellValue(new HSSFRichTextString((registro.getTipoRespon()==null)?"":registro.getTipoRespon()+""));

				dataRow.getCell(30).setCellStyle(styleFloatDouble);
				dataRow.getCell(30).setCellValue(new HSSFRichTextString((registro.getTipoCuenta()==null)?"":registro.getTipoCuenta()+""));

				dataRow.getCell(31).setCellStyle(styleFloatDouble);
				dataRow.getCell(31).setCellValue(new HSSFRichTextString((registro.getTipoContrato()==null)?"":registro.getTipoContrato()+""));

				dataRow.getCell(32).setCellStyle(styleFloatDouble);
				dataRow.getCell(32).setCellValue(new HSSFRichTextString((registro.getUnidadMonetaria()==null)?"":registro.getUnidadMonetaria()+""));

				dataRow.getCell(33).setCellStyle(styleFloatDouble);
				dataRow.getCell(33).setCellValue(new HSSFRichTextString((registro.getPlazo()==null)?"":registro.getPlazo()+""));

				dataRow.getCell(34).setCellStyle(styleFloatDouble);
				dataRow.getCell(34).setCellValue(new HSSFRichTextString((registro.getFrecuenciaPagos()==null)?"":registro.getFrecuenciaPagos()+""));

				dataRow.getCell(35).setCellStyle(styleFloatDouble);
				dataRow.getCell(35).setCellValue(new HSSFRichTextString((registro.getMensualidadActual()==null)?"":registro.getMensualidadActual()+""));

				dataRow.getCell(36).setCellStyle(styleFloatDouble);
				dataRow.getCell(36).setCellValue(new HSSFRichTextString((registro.getFechaFirma()==null)?"":dt1.format(dt.parse(registro.getFechaFirma().substring(0, 10)))+""));

				dataRow.getCell(37).setCellStyle(styleFloatDouble);
				dataRow.getCell(37).setCellValue(new HSSFRichTextString((registro.getUltimoCobro()==null)?"":dt1.format(dt.parse(registro.getUltimoCobro().substring(0, 10)))+""));

				dataRow.getCell(38).setCellStyle(styleFloatDouble);
				dataRow.getCell(38).setCellValue(new HSSFRichTextString((registro.getUltimaDisposicion()==null)?"":dt1.format(dt.parse(registro.getUltimaDisposicion().substring(0, 10)))+""));

				dataRow.getCell(39).setCellStyle(styleFloatDouble);
				dataRow.getCell(39).setCellValue(new HSSFRichTextString((registro.getFechaCierre()==null)?"":dt1.format(dt.parse(registro.getFechaCierre().substring(0, 10)))+""));

				dataRow.getCell(40).setCellStyle(styleFloatDouble);
				dataRow.getCell(40).setCellValue(new HSSFRichTextString((registro.getAdeudoTotal()==null)?"":registro.getAdeudoTotal()+""));

				dataRow.getCell(41).setCellStyle(styleFloatDouble);
				dataRow.getCell(41).setCellValue(new HSSFRichTextString((registro.getSaldoPendiente()==null)?"":registro.getSaldoPendiente()+""));

				dataRow.getCell(42).setCellStyle(styleFloatDouble);
				dataRow.getCell(42).setCellValue(new HSSFRichTextString((registro.getSaldoVencido()==null)?"":registro.getSaldoVencido()+""));

				dataRow.getCell(43).setCellStyle(styleFloatDouble);
				dataRow.getCell(43).setCellValue(new HSSFRichTextString((registro.getRecibosPendientes()==null)?"":registro.getRecibosPendientes()+""));

				dataRow.getCell(44).setCellStyle(styleFloatDouble);
				dataRow.getCell(44).setCellValue(new HSSFRichTextString((registro.getMop()==null)?"":registro.getMop()+""));

				dataRow.getCell(45).setCellStyle(styleFloatDouble);
				dataRow.getCell(45).setCellValue(new HSSFRichTextString((registro.getStatus()==null)?"":registro.getStatus()+""));

				dataRow.getCell(46).setCellStyle(styleFloatDouble);
				dataRow.getCell(46).setCellValue(new HSSFRichTextString((registro.getClaveObservacion()==null)?"":registro.getClaveObservacion()+""));

				dataRow.getCell(47).setCellStyle(styleFloatDouble);
				dataRow.getCell(47).setCellValue(new HSSFRichTextString((registro.getReportar()==null)?"":registro.getReportar()+""));

				dataRow.getCell(48).setCellStyle(styleFloatDouble);
				dataRow.getCell(48).setCellValue(new HSSFRichTextString((registro.getCveStatus()==null)?"":registro.getCveStatus()+""));
				
				dataRow.getCell(49).setCellStyle(styleFloatDouble);
				dataRow.getCell(49).setCellValue(new HSSFRichTextString((registro.getFechaIncumplimiento()==null)?"":dt1.format(dt.parse(registro.getFechaIncumplimiento().substring(0, 10)))+""));

				dataRow.getCell(50).setCellStyle(styleFloatDouble);
				dataRow.getCell(50).setCellValue(new HSSFRichTextString((registro.getCapital()==null)?"":registro.getCapital()+""));

				dataRow.getCell(51).setCellStyle(styleFloatDouble);
				dataRow.getCell(51).setCellValue(new HSSFRichTextString((registro.getSaldoInsolutoPrin()==null)?"":registro.getSaldoInsolutoPrin()+""));
				
				dataRow.getCell(52).setCellStyle(styleFloatDouble);
				dataRow.getCell(52).setCellValue(new HSSFRichTextString((registro.getMontoUltimoPago()==null)?"":registro.getMontoUltimoPago()+""));

				dataRow.getCell(53).setCellStyle(styleFloatDouble);
				dataRow.getCell(53).setCellValue(new HSSFRichTextString((registro.getIdPropietario()==null)?"":registro.getIdPropietario()+""));
			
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
			sheet.autoSizeColumn((short)53);
			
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
