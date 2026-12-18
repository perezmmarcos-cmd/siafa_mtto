package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteMapfreRenovaciones;
import finanmadrid.xls.GenerarExcel;

public class ReporteMapfreRenovacionXLS extends GenerarExcel {

	private List <ReporteMapfreRenovaciones> list;
	
	public ReporteMapfreRenovacionXLS (List <ReporteMapfreRenovaciones> list){
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CREDITO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("STATUS CREDITO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("POLIZA"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("INIVIGPOL_MULTI"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("FINVIGPOL_MULTI"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("FINCREDITO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("PATERNO"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("MATERNO"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("NOMBRE"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("COMPLETO"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("DOMICILIO"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("COLONIA"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("POBLACION"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("CP"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("ESTADO"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("CVEMAPFRE"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("MARCA"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("TIPO"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("SUB_TIPO"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("TRANSM"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("PUERTAS"));
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("OPCIONAL"));
		dataRow.getCell(22).setCellValue(new HSSFRichTextString("CILIND"));
		dataRow.getCell(23).setCellValue(new HSSFRichTextString("AUTO"));
		dataRow.getCell(24).setCellValue(new HSSFRichTextString("MODELO"));
		dataRow.getCell(25).setCellValue(new HSSFRichTextString("MOTOR"));
		dataRow.getCell(26).setCellValue(new HSSFRichTextString("SERIE"));
		dataRow.getCell(27).setCellValue(new HSSFRichTextString("SEGURADORA"));
		dataRow.getCell(28).setCellValue(new HSSFRichTextString("TIPREG"));
		dataRow.getCell(29).setCellValue(new HSSFRichTextString("RENOVACION"));
		dataRow.getCell(30).setCellValue(new HSSFRichTextString("EXCREDITO"));
		dataRow.getCell(31).setCellValue(new HSSFRichTextString("sin tel"));
		dataRow.getCell(32).setCellValue(new HSSFRichTextString("email"));
		dataRow.getCell(33).setCellValue(new HSSFRichTextString("CASA"));
		dataRow.getCell(34).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(35).setCellValue(new HSSFRichTextString("CELULAR"));
		dataRow.getCell(36).setCellValue(new HSSFRichTextString("CASA2"));
		dataRow.getCell(37).setCellValue(new HSSFRichTextString("NEXTEL"));
		dataRow.getCell(38).setCellValue(new HSSFRichTextString("OTRO3"));
		dataRow.getCell(39).setCellValue(new HSSFRichTextString("Persona Juridica (F/M)"));
		dataRow.getCell(40).setCellValue(new HSSFRichTextString("Nombre Empresa"));
		dataRow.getCell(41).setCellValue(new HSSFRichTextString("Prima Seguro Auto"));
		
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		int index = 0;
		int columnas = 42;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReporteMapfreRenovaciones registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
			
				dataRow.getCell(0).setCellStyle(style19);
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getCredito()==null)?"":registro.getCredito()));
				
				dataRow.getCell(1).setCellStyle(style19);
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getEstatusCredito()==null)?"":registro.getEstatusCredito()));
				
				dataRow.getCell(2).setCellStyle(style19);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getPoliza()==null)?"":registro.getPoliza()));
				
				dataRow.getCell(3).setCellStyle(style19);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getIniVigPolMulti()==null)?"":registro.getIniVigPolMulti()));
				
				dataRow.getCell(4).setCellStyle(style19);
				dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getFinVigPolMulti()==null)?"":registro.getFinVigPolMulti()));

				dataRow.getCell(5).setCellStyle(style19);
				dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getFinCredito()==null)?"":registro.getFinCredito()));

				dataRow.getCell(6).setCellStyle(style19);
				dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getPaterno()==null)?"":registro.getPaterno()));
				
				dataRow.getCell(7).setCellStyle(style19);
				dataRow.getCell(7).setCellValue(new HSSFRichTextString((registro.getMaterno()==null)?"":registro.getMaterno()));
				
				dataRow.getCell(8).setCellStyle(style19);
				dataRow.getCell(8).setCellValue(new HSSFRichTextString((registro.getNombre()==null)?"":registro.getNombre()));
			
				dataRow.getCell(9).setCellStyle(style19);
				dataRow.getCell(9).setCellValue(new HSSFRichTextString((registro.getCompleto()==null)?"":registro.getCompleto()));

				dataRow.getCell(10).setCellStyle(style19);
				dataRow.getCell(10).setCellValue(new HSSFRichTextString((registro.getDomicilio()==null)?"":registro.getDomicilio()));
				
				dataRow.getCell(11).setCellStyle(style19);
				dataRow.getCell(11).setCellValue(new HSSFRichTextString((registro.getColonia()==null)?"":registro.getColonia()));
				
				dataRow.getCell(12).setCellStyle(style19);
				dataRow.getCell(13).setCellValue(new HSSFRichTextString((registro.getPoblacion()==null)?"":registro.getPoblacion()));
				
				dataRow.getCell(13).setCellStyle(style19);
				dataRow.getCell(13).setCellValue(new HSSFRichTextString((registro.getCp()==null)?"":registro.getCp()));
				
				dataRow.getCell(14).setCellStyle(style19);
				dataRow.getCell(14).setCellValue(new HSSFRichTextString((registro.getEstado()==null)?"":registro.getEstado()));
				
				dataRow.getCell(15).setCellStyle(style19);
				dataRow.getCell(15).setCellValue(new HSSFRichTextString((registro.getCveMapfre()==null)?"":registro.getCveMapfre()));
				
				dataRow.getCell(16).setCellStyle(style19);
				dataRow.getCell(16).setCellValue(new HSSFRichTextString((registro.getMarca()==null)?"":registro.getMarca()));
				
				dataRow.getCell(17).setCellStyle(style19);
				dataRow.getCell(17).setCellValue(new HSSFRichTextString((registro.getTipo()==null)?"":registro.getTipo()));
				
				dataRow.getCell(18).setCellStyle(style19);
				dataRow.getCell(18).setCellValue(new HSSFRichTextString((registro.getSubTipo()==null)?"":registro.getSubTipo()));
				
				dataRow.getCell(19).setCellStyle(style19);
				dataRow.getCell(19).setCellValue(new HSSFRichTextString((registro.getTransm()==null)?"":registro.getTransm()));
				
				dataRow.getCell(20).setCellStyle(style19);
				dataRow.getCell(20).setCellValue(new HSSFRichTextString((registro.getPuertas()==null)?"":registro.getPuertas()));
				
				dataRow.getCell(21).setCellStyle(style19);
				dataRow.getCell(21).setCellValue(new HSSFRichTextString((registro.getOpcional()==null)?"":registro.getOpcional()));
				
				dataRow.getCell(22).setCellStyle(style19);
				dataRow.getCell(22).setCellValue(new HSSFRichTextString((registro.getCilind()==null)?"":registro.getCilind()));
				
				dataRow.getCell(23).setCellStyle(style19);
				dataRow.getCell(23).setCellValue(new HSSFRichTextString((registro.getAuto()==null)?"":registro.getAuto()));
				
				dataRow.getCell(24).setCellStyle(style19);
				dataRow.getCell(24).setCellValue(new HSSFRichTextString((registro.getModelo()==null)?"":registro.getModelo()));
				
				dataRow.getCell(25).setCellStyle(style19);
				dataRow.getCell(25).setCellValue(new HSSFRichTextString((registro.getMotor()==null)?"":registro.getMotor()));
				
				dataRow.getCell(26).setCellStyle(style19);
				dataRow.getCell(26).setCellValue(new HSSFRichTextString((registro.getSerie()==null)?"":registro.getSerie()));
				
				dataRow.getCell(27).setCellStyle(style19);
				dataRow.getCell(27).setCellValue(new HSSFRichTextString((registro.getSeguradora()==null)?"":registro.getSeguradora()));
				
				dataRow.getCell(28).setCellStyle(style19);
				dataRow.getCell(28).setCellValue(new HSSFRichTextString((registro.getTipReg()==null)?"":registro.getTipReg()));
				
				dataRow.getCell(29).setCellStyle(style19);
				dataRow.getCell(29).setCellValue(new HSSFRichTextString((registro.getRenovacion()==null)?"":registro.getRenovacion()));
				
				dataRow.getCell(30).setCellStyle(style19);
				dataRow.getCell(30).setCellValue(new HSSFRichTextString((registro.getExcredito()==null)?"":registro.getExcredito()));
				
				dataRow.getCell(31).setCellStyle(style19);
				dataRow.getCell(31).setCellValue(new HSSFRichTextString((registro.getSinTel()==null)?"":registro.getSinTel()));
				
				dataRow.getCell(32).setCellStyle(style19);
				dataRow.getCell(32).setCellValue(new HSSFRichTextString((registro.getEmail()==null)?"":registro.getEmail()));
				
				dataRow.getCell(33).setCellStyle(style19);
				dataRow.getCell(33).setCellValue(new HSSFRichTextString((registro.getCasa()==null)?"":registro.getCasa()));
				
				dataRow.getCell(34).setCellStyle(style19);
				dataRow.getCell(34).setCellValue(new HSSFRichTextString((registro.getOficina()==null)?"":registro.getOficina()));
				
				dataRow.getCell(35).setCellStyle(style19);
				dataRow.getCell(35).setCellValue(new HSSFRichTextString((registro.getCelular()==null)?"":registro.getCelular()));
				
				dataRow.getCell(36).setCellStyle(style19);
				dataRow.getCell(36).setCellValue(new HSSFRichTextString((registro.getCasa2()==null)?"":registro.getCasa2()));
				
				dataRow.getCell(37).setCellStyle(style19);
				dataRow.getCell(37).setCellValue(new HSSFRichTextString((registro.getNextel()==null)?"":registro.getNextel()));
				
				dataRow.getCell(38).setCellStyle(style19);
				dataRow.getCell(38).setCellValue(new HSSFRichTextString((registro.getOtro3()==null)?"":registro.getOtro3()));
				
				dataRow.getCell(39).setCellStyle(style19);
				dataRow.getCell(39).setCellValue(new HSSFRichTextString((registro.getPersonaJuridica()==null)?"":registro.getPersonaJuridica()));
				
				dataRow.getCell(40).setCellStyle(style19);
				dataRow.getCell(40).setCellValue(new HSSFRichTextString((registro.getNombreEmpresa()==null)?"":registro.getNombreEmpresa()));
				
				dataRow.getCell(41).setCellStyle(style6);
				dataRow.getCell(41).setCellValue(new HSSFRichTextString((registro.getPrimaSegAuto()==null)?"":registro.getPrimaSegAuto()));
				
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

		}

}
