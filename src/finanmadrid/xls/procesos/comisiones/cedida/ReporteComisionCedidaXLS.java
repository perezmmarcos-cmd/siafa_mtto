package finanmadrid.xls.procesos.comisiones.cedida;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlComisionCedidaReporte;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author amarroqu
 *
 */
public class ReporteComisionCedidaXLS extends GenerarExcel{
	private List <SqlComisionCedidaReporte> comisiones;

	public ReporteComisionCedidaXLS(List <SqlComisionCedidaReporte> comisiones){
		super(true, 9);
		this.comisiones = comisiones;
	}
	
	public void generarGrid() throws FinanMadridException {
		try {
			bodyExcel();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar reporte XLS provision comision cedida");
		}
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("ID OPER"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("FECHA DE ACTIVACION"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("FINANCIADO"));
		
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("BASE DE COMISIONAMIENTO ANT"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("BASE DE COMISIONAMIENTO"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("% COMISION ASIGNADA"));
		
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("PAGO A COMISIONISTAS"));
		
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("COMISION INICIAL"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("TASA DE INTERES"));
		
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("COMISION PAGADA"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("PROVISION ACUMULADA"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("PROVISION PENDIENTE"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("PROVISION DEL MES"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("CARTERA"));
		
		
		//dataRow.getCell(5).setCellValue(new HSSFRichTextString("COMISION CEDIDA"));
		//dataRow.getCell(13).setCellValue(new HSSFRichTextString("COMISION PAGADA"));
		//dataRow.getCell(15).setCellValue(new HSSFRichTextString("TASA"));
	}
	
	/**
	 * 
	 */
	private void bodyExcel(){
		
		int columnas=16;

		try{
			if(comisiones.size()==0){
				dataRow = sheet.createRow(0);
				crearCeldas(columnas,1);
				generarEncabezadoDetalle();
			}
			
			int index=0;
			
			dataRow = sheet.createRow(index);
			crearCeldas(columnas,1);
			generarEncabezadoDetalle();
			
			for (SqlComisionCedidaReporte registro : comisiones) {
				
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas,3);

				//CONTENIDO
				
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getIdOper()==null)?"":registro.getIdOper()+""));
				dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getFechaActivacion()==null)?"":Parser.shDate(registro.getFechaActivacion())+""));
				dataRow.getCell(2).setCellStyle(styleDates);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getEstatus()==null)?"":registro.getEstatus()+""));
				dataRow.getCell(4).setCellValue((registro.getFinanciado()==null)?0.0:registro.getFinanciado());
				
				dataRow.getCell(5).setCellValue((registro.getBaseComisionamientoAnt()==null)?0.0:registro.getBaseComisionamientoAnt());
				dataRow.getCell(6).setCellValue((registro.getBaseComisionamiento()==null)?0.0:registro.getBaseComisionamiento());
				dataRow.getCell(7).setCellValue((registro.getPuntos()==null)?0.0:registro.getPuntos());
				
				
				dataRow.getCell(8).setCellValue((registro.getComisionPagadaDos()==null)?0.0:registro.getComisionPagadaDos());
				dataRow.getCell(9).setCellValue((registro.getComisionCedidaIni()==null)?0.0:registro.getComisionCedidaIni());
				
				dataRow.getCell(10).setCellValue((registro.getTasaComisionamiento()==null)?0.0:registro.getTasaComisionamiento());
				
				
				dataRow.getCell(11).setCellValue((registro.getComisionPagada()==null)?0.0:registro.getComisionPagada());
				dataRow.getCell(12).setCellValue((registro.getAcumulado()==null)?0.0:registro.getAcumulado());
				dataRow.getCell(13).setCellValue((registro.getPendiente()==null)?0.0:registro.getPendiente());
				dataRow.getCell(14).setCellValue((registro.getProvisionPeriodo()==null)?0.0:registro.getProvisionPeriodo());
				dataRow.getCell(15).setCellValue(new HSSFRichTextString(registro.getCartera()));
				
				
				//COMISION CEDIDA
				//dataRow.getCell(5).setCellValue((registro.getComisionCedida()==null)?0.0:registro.getComisionCedida());
				//dataRow.getCell(13).setCellValue((registro.getComisionPagadaDos()==null)?0.0:registro.getComisionPagadaDos());
				//dataRow.getCell(15).setCellValue((registro.getTasaComisionamiento()==null)?0.0:registro.getTasaComisionamiento());
				
				
				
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
			
			//sheet.autoSizeColumn((short)13);
			//sheet.autoSizeColumn((short)14);
			//sheet.autoSizeColumn((short)15);

		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public List<SqlComisionCedidaReporte> getComisiones() {
		return comisiones;
	}

	public void setComisiones(List<SqlComisionCedidaReporte> comisiones) {
		this.comisiones = comisiones;
	}
}
