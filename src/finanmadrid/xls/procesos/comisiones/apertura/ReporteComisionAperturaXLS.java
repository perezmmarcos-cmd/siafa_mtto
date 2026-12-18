package finanmadrid.xls.procesos.comisiones.apertura;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlComisionAperturaReporte;
import finanmadrid.xls.GenerarExcel;
/**
 * 
 * Genera un reporte en formato excel, de 
 * 
 * @author chora
 * @author amarroqu
 *
 */
public class ReporteComisionAperturaXLS extends GenerarExcel{
	private List <SqlComisionAperturaReporte> comisiones;

	public ReporteComisionAperturaXLS(List <SqlComisionAperturaReporte> comisiones){
		super(true, 23);
		this.comisiones = comisiones;
	}
	
	public void generarGrid() throws FinanMadridException {
		try {
			bodyExcel();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte XLS provisión comisión apertura");
		}

	}
	
	private void generarEncabezadoDetalle(){
		
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("ID OPER"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("FECHA DE ACTIVACION"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("FINANCIADO"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("BASE COMIS APERT"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("TASA COMIS APERT"));
		

		dataRow.getCell(7).setCellValue(new HSSFRichTextString("COMISION DE APERTURA"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("IVA COMIS APERT"));

		dataRow.getCell(9).setCellValue(new HSSFRichTextString("PROVISION ACUMULADA"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("PROVISION PENDIENTE"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("PROVISION DEL MES"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("IVA PROVISION ACUMULADA"));	
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("IVA PROVISION PENDIENTE"));
		dataRow.getCell(14).setCellValue(new HSSFRichTextString("IVA PROVISION DEL MES"));
		dataRow.getCell(15).setCellValue(new HSSFRichTextString("TOTAL COMISION COBRADO"));
		dataRow.getCell(16).setCellValue(new HSSFRichTextString("TOTAL IVA COMISION COBRADO"));
		dataRow.getCell(17).setCellValue(new HSSFRichTextString("COMISION X COBRAR"));
		dataRow.getCell(18).setCellValue(new HSSFRichTextString("IVA COMISION X COBRAR"));
		dataRow.getCell(19).setCellValue(new HSSFRichTextString("FECHA ULTIMO PAGO"));
		dataRow.getCell(20).setCellValue(new HSSFRichTextString("RECIBOS IMPAGADOS"));

		dataRow.getCell(21).setCellValue(new HSSFRichTextString("CARTERA"));
		dataRow.getCell(22).setCellValue(new HSSFRichTextString("TIPO CARTERA"));
	}
	
	private void bodyExcel(){
		
		int columnas=23;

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
			for(int j=1;j<=comisiones.size();j++){
				SqlComisionAperturaReporte registro= comisiones.get(j-1);
				
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas,3);
				
				//cuerpo del grid
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getIdOper()==null)?"":registro.getIdOper().toString()));
				
				dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));	
				
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getFechaActivacion()==null)?"":Parser.shDate(registro.getFechaActivacion())));
				dataRow.getCell(2).setCellStyle(styleDates);
				
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getEstatus()==null)?"":registro.getEstatus()));
				dataRow.getCell(4).setCellValue((registro.getFinanciado()==null)?0.0:registro.getFinanciado());
				dataRow.getCell(5).setCellValue((registro.getBaseComisionApertura()==null)?0.0:registro.getBaseComisionApertura());
				dataRow.getCell(6).setCellValue((registro.getTasaComisionApertura()==null)?0.0:registro.getTasaComisionApertura()/100);
				dataRow.getCell(6).setCellStyle(stylePercent);
				dataRow.getCell(7).setCellValue((registro.getComisionApertura()==null)?0.0:registro.getComisionApertura());
				dataRow.getCell(8).setCellValue((registro.getIvaApertura()==null)?0.0:registro.getIvaApertura());
				dataRow.getCell(9).setCellValue((registro.getAcumulado()==null)?0.0:registro.getAcumulado());
				dataRow.getCell(10).setCellValue((registro.getPendiente()==null)?0.0:registro.getPendiente());
				dataRow.getCell(11).setCellValue((registro.getProvisionPeriodo()==null)?0.0:registro.getProvisionPeriodo());
				dataRow.getCell(12).setCellValue((registro.getIvaAcumulado()==null)?0.0:registro.getIvaAcumulado());
				dataRow.getCell(13).setCellValue((registro.getIvaPendiente()==null)?0.0:registro.getIvaPendiente());
				dataRow.getCell(14).setCellValue((registro.getIvaProvision()==null)?0.0:registro.getIvaProvision());
				dataRow.getCell(15).setCellValue((registro.getTotalComisionCobrada()==null)?0.0:registro.getTotalComisionCobrada());
				dataRow.getCell(16).setCellValue((registro.getTotalIvaComisionCobrada()==null)?0.0:registro.getTotalIvaComisionCobrada());
				dataRow.getCell(17).setCellValue((registro.getComisionPorCobrar()==null)?0.0:registro.getComisionPorCobrar());
				dataRow.getCell(18).setCellValue((registro.getIvaComisionPorCobrar()==null)?0.0:registro.getIvaComisionPorCobrar());
				dataRow.getCell(19).setCellValue(new HSSFRichTextString((registro.getFechaUltimoPago()==null)?"":Parser.shDate(registro.getFechaUltimoPago())));
				dataRow.getCell(19).setCellStyle(styleDates);
				
				dataRow.getCell(20).setCellValue(new HSSFRichTextString((registro.getRecibosImpagados()==null)?"":registro.getRecibosImpagados().toString()));
				
				dataRow.getCell(21).setCellValue(new HSSFRichTextString(registro.getCartera()));
				dataRow.getCell(22).setCellValue(new HSSFRichTextString(registro.getTipoCartera()));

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
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public List<SqlComisionAperturaReporte> getComisiones() {
		return comisiones;
	}

	public void setComisiones(List<SqlComisionAperturaReporte> comisiones) {
		this.comisiones = comisiones;
	}
}
