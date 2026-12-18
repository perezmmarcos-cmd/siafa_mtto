package finanmadrid.xls;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReporteBuroAutorizaciones;

public class ReporteConsultaBuroXLS extends GenerarExcel {

	private List<SqlReporteBuroAutorizaciones> lista;
	
	public ReporteConsultaBuroXLS(List<SqlReporteBuroAutorizaciones> lista){
		this.lista = lista;
	}
	
	/**
	 * 
	 */
	private void generarEncabezadoRpt1(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("Fecha (DD/MM/yyyy)"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("Usuario"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("Cliente"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("Tipo Prospecto"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("Forma Autenticacion"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("BC"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("Solicitud"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("Oficina"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("Asesor"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("Estatus Operacion"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("Asesor Multimarca"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("Sucursal Banco"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("Regional Banco"));
	}
	
	
	/**
	 * 
	 * @return
	 */
	private int  reporte1(){
	int temp=0;
	int columnas=13;
	
		for(int j=1;j<=lista.size();j++){
			SqlReporteBuroAutorizaciones registro= lista.get(j-1);
			if(j==1){
				dataRow = sheet.createRow(j-1);
				crearCeldas(columnas,1);
				generarEncabezadoRpt1();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas,3);
			dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getFecha()==null)?"":registro.getFecha()+""));
			dataRow.getCell(1).setCellStyle(styleGeneral);
			dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getUsuario()==null)?"":registro.getUsuario()+""));
			dataRow.getCell(2).setCellStyle(styleGeneral2);
			dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getCliente()==null)?"":registro.getCliente()+""));
			dataRow.getCell(3).setCellStyle(styleGeneral);
			dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getTipoProspecto()==null)?"":registro.getTipoProspecto()+""));
			dataRow.getCell(4).setCellStyle(styleGeneral);
			dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getFormaAutenticacion()==null)?"":registro.getFormaAutenticacion()+""));
			dataRow.getCell(5).setCellStyle(styleGeneral);
			dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getNumControl()==null)?"":registro.getNumControl()+""));
			dataRow.getCell(6).setCellStyle(styleGeneral);
			dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getIdProsOper()==null)?"":+registro.getIdProsOper()+""));
			dataRow.getCell(7).setCellStyle(styleGeneral);
			dataRow.getCell(7).setCellValue(new HSSFRichTextString((registro.getOficina()==null)?"":registro.getOficina()+""));
			dataRow.getCell(8).setCellStyle(styleGeneral2);
			dataRow.getCell(8).setCellValue(new HSSFRichTextString((registro.getAsesor()==null)?"":registro.getAsesor()+""));
			dataRow.getCell(9).setCellStyle(styleGeneral2);
			dataRow.getCell(9).setCellValue(new HSSFRichTextString((registro.getAsesor()==null)?"":registro.getEstatusOper()+""));
			dataRow.getCell(10).setCellStyle(styleGeneral2);
			dataRow.getCell(10).setCellValue(new HSSFRichTextString((registro.getVendedor()==null)?"":registro.getVendedor()+""));
			dataRow.getCell(11).setCellStyle(styleGeneral2);
			dataRow.getCell(11).setCellValue(new HSSFRichTextString((registro.getSucursalCi()==null)?"":registro.getSucursalCi()+""));
			dataRow.getCell(12).setCellStyle(styleGeneral2);
			dataRow.getCell(12).setCellValue(new HSSFRichTextString((registro.getRegionalCi()==null)?"":registro.getRegionalCi()+""));
			
			
			temp=j+1;
		}
		dataRow = sheet.createRow(temp);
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

		return temp;
	}
	
	/**
	 * 
	 */
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
				reporte1();
			} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteBuroXLS");
		}
		
	}
	

}
