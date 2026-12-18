package finanmadrid.xls.consultas;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;
import finanmadrid.xls.GenerarExcel;

public class CriteriosConsultaXLS  extends GenerarExcel{

	private List <SqlUsuarioCriteriosConsulta> listaCriteriosConsuulta;
	
	public CriteriosConsultaXLS(List<SqlUsuarioCriteriosConsulta> listaCriteriosConsuulta){
		this.listaCriteriosConsuulta=listaCriteriosConsuulta;
		this.setSubirRespons(true);
		this.setContCol(11);
	}

	private void generarEncabezado(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("TIPO"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("NOMBRE DE CLIENTE"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("IMPORTE FINANCIADO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("SALDO INSOLUTO"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("IMPORTE IMPAGADO"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("ASESOR"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("ASESOR_MULTIMARCA"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("SUCURSAL_BANCO"));
		dataRow.getCell(12).setCellValue(new HSSFRichTextString("REGIONAL_BANCO"));
		dataRow.getCell(13).setCellValue(new HSSFRichTextString("REESTRUCTURA"));
		
	}
	
	
	private void  reporte1(){
		int columnas=13;
		
			for(int j=1;j<=listaCriteriosConsuulta.size();j++){
				SqlUsuarioCriteriosConsulta registro= listaCriteriosConsuulta.get(j-1);
				if(j==1){
					dataRow = sheet.createRow(j-1);
					crearCeldas(columnas,1);
					generarEncabezado();
				}
				dataRow = sheet.createRow(j);
				crearCeldas(columnas,3);
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getNumeroContrato()==null)?"":registro.getNumeroContrato()+""));
				dataRow.getCell(1).setCellStyle(styleGeneral);
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getTipoPersona()==null)?"":registro.getTipoPersona()+""));
				
				dataRow.getCell(2).setCellStyle(styleGeneral2);
				dataRow.getCell(2).setCellValue(new HSSFRichTextString((registro.getNombreCliente()==null)?"":registro.getNombreCliente()+""));
				
				dataRow.getCell(4).setCellStyle(styleGeneral);
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getFechaActivacion()==null)?"":Parser.shDate(registro.getFechaActivacion())+""));
				
				dataRow.getCell(4).setCellStyle(styleGeneral);
				dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getEstatus()==null)?"":registro.getEstatus()+""));
				
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getFinanciadoFormateado()==null)?"":registro.getFinanciadoFormateado()+""));

				dataRow.getCell(6).setCellStyle(styleFloatDouble);
				dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getInsolutoFormateado()==null)?"":registro.getInsolutoFormateado()+""));
				
				dataRow.getCell(7).setCellStyle(styleFloatDouble);
				dataRow.getCell(7).setCellValue(new HSSFRichTextString((registro.getImpagadoFormateado()==null)?"":registro.getImpagadoFormateado()+""));
				
				dataRow.getCell(8).setCellStyle(styleGeneral);
				dataRow.getCell(8).setCellValue(new HSSFRichTextString((registro.getAsesor()==null)?"":registro.getAsesor()+""));
				dataRow.getCell(9).setCellStyle(styleGeneral);
				dataRow.getCell(9).setCellValue(new HSSFRichTextString((registro.getOficina()==null)?"":registro.getOficina()+""));
				
				dataRow.getCell(10).setCellStyle(styleGeneral);
				dataRow.getCell(10).setCellValue(new HSSFRichTextString((registro.getVendedor()==null)?"":registro.getVendedor()+""));
				
				dataRow.getCell(11).setCellStyle(styleGeneral);
				dataRow.getCell(11).setCellValue(new HSSFRichTextString((registro.getSucursalCi()==null)?"":registro.getSucursalCi()+""));
				dataRow.getCell(12).setCellStyle(styleGeneral);
				dataRow.getCell(12).setCellValue(new HSSFRichTextString((registro.getRegionalCi()==null)?"":registro.getRegionalCi()+""));
				dataRow.getCell(13).setCellStyle(styleGeneral);
				dataRow.getCell(13).setCellValue(new HSSFRichTextString((registro.getRegionalCi()==null)?"":registro.getReestructurado()+""));
				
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

		}
		
	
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
