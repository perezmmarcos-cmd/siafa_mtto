package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReporteSeguros;
import finanmadrid.xls.GenerarExcel;

public class ReporteSegurosXLS extends GenerarExcel {

	private List<SqlReporteSeguros> listaSeguros;
	
	public ReporteSegurosXLS(List<SqlReporteSeguros> listaSeguros) {
			super();
			this.listaSeguros = listaSeguros;
		}

	private void generarEncabezadoRpt1(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("ASEGURADORA"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("TIPO_POLIZA"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("SEGURO_AUTO"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("MONTO_SEGURO_CONTADO"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("MONTO_SEGURO_EXTERNO"));
		
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("SEGURO_VIDA"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("FECHA_ACTIVACION"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("FECHA_VENCIMIENTO_POLIZA"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("FINANCIAMIENTO"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("SEGURO_ESPECIAL"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("POLIZA_AUTO"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("POLIZA_VIDA"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("NOMBRE_CLIENTE"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("NOMBRE_ASEGURADORA"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("NOMBRE_PAQUETE"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("TIPO_BROKER"));

		dataRow.getCell(18).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("ASESOR"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("FECHA_FINAL_CONTRATO"));
		
		dataRow.getCell(21).setCellValue(new HSSFRichTextString("SOLICITUD"));
		dataRow.getCell(22).setCellValue(new HSSFRichTextString("SERIE"));
		dataRow.getCell(23).setCellValue(new HSSFRichTextString("SEGURO_GRATIS"));

		
	}

	
	private int  reporte1(){
	int temp=0;
	int columnas=24;
	
		for(int j=1;j<=listaSeguros.size();j++){
			SqlReporteSeguros registro= listaSeguros.get(j-1);
			if(j==1){
				dataRow = sheet.createRow(j-1);
				crearCeldas(columnas,1);
				generarEncabezadoRpt1();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas,3);
			
			dataRow.getCell(0).setCellStyle(styleDates);
			dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getContrato()==null)?"":registro.getContrato()+""));
			dataRow.getCell(1).setCellStyle(styleDates);
			dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getAseguradora()==null)?"":registro.getAseguradora()+""));
			dataRow.getCell(2).setCellStyle(styleDates);
			dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getTipoPoliza()==null)?"":registro.getTipoPoliza()));
			
			dataRow.getCell(3).setCellStyle(styleFloatDouble);
			dataRow.getCell(3).setCellValue((registro.getMontoSeguroAuto()==null)?0.0:registro.getMontoSeguroAuto());
			
			dataRow.getCell(4).setCellStyle(styleFloatDouble);
			dataRow.getCell(4).setCellValue((registro.getMontoSeguroContado()==null)?0.0:registro.getMontoSeguroContado());

			dataRow.getCell(5).setCellStyle(styleFloatDouble);
			dataRow.getCell(5).setCellValue((registro.getMontoSeguroExterno()==null)?0.0:registro.getMontoSeguroExterno());

			dataRow.getCell(6).setCellStyle(styleFloatDouble);
			dataRow.getCell(6).setCellValue((registro.getMontoSeguroVida()==null)?0.0:registro.getMontoSeguroVida());
			dataRow.getCell(7).setCellStyle(styleDates);
			dataRow.getCell(7).setCellValue((registro.getFechaActivacion()==null)?"":Parser.shDate(registro.getFechaActivacion()));
			dataRow.getCell(8).setCellStyle(styleDates);
			dataRow.getCell(8).setCellValue((registro.getFechaVencimiento()==null)?"":Parser.shDate(registro.getFechaVencimiento()));
			dataRow.getCell(9).setCellStyle(styleFloatDouble);
			dataRow.getCell(9).setCellValue((registro.getFinanciado()==null)?0.0:registro.getFinanciado());
			dataRow.getCell(10).setCellStyle(styleFloatDouble);
			dataRow.getCell(10).setCellValue((registro.getPlazo()==null)?0:registro.getPlazo());
			dataRow.getCell(11).setCellStyle(styleDates);
			dataRow.getCell(11).setCellValue((registro.getSeguroEspecial()==null)?"":registro.getSeguroEspecial());
			dataRow.getCell(12).setCellStyle(styleDates);
			dataRow.getCell(12).setCellValue(new HSSFRichTextString((registro.getPolizaAuto()==null)?"":registro.getPolizaAuto()+""));
			dataRow.getCell(13).setCellStyle(styleDates);
			dataRow.getCell(13).setCellValue(new HSSFRichTextString((registro.getPolizaVida()==null)?"":registro.getPolizaVida()+""));
			dataRow.getCell(14).setCellStyle(styleDates);
			dataRow.getCell(14).setCellValue(new HSSFRichTextString((registro.getNombreCliente()==null)?"":registro.getNombreCliente()+""));

			dataRow.getCell(15).setCellStyle(styleDates);
			dataRow.getCell(15).setCellValue(new HSSFRichTextString((registro.getNombreAseguradora()==null)?"":registro.getNombreAseguradora()+""));
			dataRow.getCell(16).setCellStyle(styleDates);
			dataRow.getCell(16).setCellValue(new HSSFRichTextString((registro.getNombrePaquete()==null)?"":registro.getNombrePaquete()+""));
			dataRow.getCell(17).setCellStyle(styleDates);
			dataRow.getCell(17).setCellValue(new HSSFRichTextString((registro.getTipoBroker()==null)?"":registro.getTipoBroker()+""));

			dataRow.getCell(18).setCellStyle(styleDates);
			dataRow.getCell(18).setCellValue(new HSSFRichTextString((registro.getOficina()==null)?"":registro.getOficina()+""));

			dataRow.getCell(19).setCellStyle(styleDates);
			dataRow.getCell(19).setCellValue(new HSSFRichTextString((registro.getAsesor()==null)?"":registro.getAsesor()+""));

			dataRow.getCell(20).setCellStyle(styleDates);
			dataRow.getCell(20).setCellValue((registro.getFechaFinalContrato()==null)?"":Parser.shDate(registro.getFechaFinalContrato())+"");

			dataRow.getCell(21).setCellStyle(styleDates);
			dataRow.getCell(21).setCellValue(new HSSFRichTextString((registro.getSolicitud()==null)?"":registro.getSolicitud()+""));

			dataRow.getCell(22).setCellStyle(styleDates);
			dataRow.getCell(22).setCellValue(new HSSFRichTextString((registro.getSerie()==null)?"":registro.getSerie()+""));
			if(registro.getSeguroGratis()!=null){
				dataRow.getCell(23).setCellStyle(styleDates);
				dataRow.getCell(23).setCellValue(new HSSFRichTextString((registro.getSeguroGratis()==null)?"":registro.getSeguroGratis()+""));
			}

			
			temp=j+1;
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
		return temp;
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			reporte1();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteSegurosXLS ");
		}
		
	}

}
