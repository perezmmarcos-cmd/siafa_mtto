package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.ClientesBIBM;
import finanmadrid.xls.GenerarExcel;

public class ReporteClientesCNRXLS extends GenerarExcel {
	private List <ClientesBIBM> list;
	
	public ReporteClientesCNRXLS(List <ClientesBIBM> list,boolean subirRespons, int contCol){
		super(subirRespons, contCol);
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("FOLIO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("FOLIO_BURO"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("FOLIO_CIRCULO"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("PERSONALIDAD"));
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("NOMBRE"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("APELLIDO"));
		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("NACIONALIDAD"));
		dataRow.getCell((int)7).setCellValue(new HSSFRichTextString("FECHA_NACIMIENTO"));
		dataRow.getCell((int)8).setCellValue(new HSSFRichTextString("SECTOR_ECONOMICO"));
		dataRow.getCell((int)9).setCellValue(new HSSFRichTextString("RFC"));
		dataRow.getCell((int)10).setCellValue(new HSSFRichTextString("CURP"));
		dataRow.getCell((int)11).setCellValue(new HSSFRichTextString("GENERO"));
		dataRow.getCell((int)12).setCellValue(new HSSFRichTextString("ESTADO_CIVIL"));
		dataRow.getCell((int)13).setCellValue(new HSSFRichTextString("SECTOR_LABORAL"));
		dataRow.getCell((int)14).setCellValue(new HSSFRichTextString("INGRESO"));
		dataRow.getCell((int)15).setCellValue(new HSSFRichTextString("CP"));
		dataRow.getCell((int)16).setCellValue(new HSSFRichTextString("PAIS"));
		dataRow.getCell((int)17).setCellValue(new HSSFRichTextString("ESTADO"));
		dataRow.getCell((int)18).setCellValue(new HSSFRichTextString("DELEGACION"));
		dataRow.getCell((int)19).setCellValue(new HSSFRichTextString("LOCALIDAD"));
		dataRow.getCell((int)20).setCellValue(new HSSFRichTextString("ACTIVIDAD_ECONOMICA"));
		dataRow.getCell((int)21).setCellValue(new HSSFRichTextString("NUMERO_EMPLEADOS"));
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException{
		int index=0;
		int columnas=22;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ClientesBIBM registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
				
				dataRow.getCell((int)0).setCellStyle(style19);
				dataRow.getCell((int)0).setCellValue(new HSSFRichTextString((registro.getFolio()==null)?"":registro.getFolio()+""));

				dataRow.getCell((int)1).setCellStyle(style19);
				dataRow.getCell((int)1).setCellValue(new HSSFRichTextString((registro.getFolioBuro()==null)?"":registro.getFolioBuro()+""));

				dataRow.getCell((int)2).setCellStyle(style19);
				dataRow.getCell((int)2).setCellValue(new HSSFRichTextString((registro.getFolioCirculo()==null)?"":registro.getFolioCirculo()+""));
				
				dataRow.getCell((int)3).setCellStyle(style19);
				dataRow.getCell((int)3).setCellValue(new HSSFRichTextString((registro.getPersonalidad()==null)?"":registro.getPersonalidad()+""));

				dataRow.getCell((int)4).setCellStyle(style19);
				dataRow.getCell((int)4).setCellValue(new HSSFRichTextString((registro.getNombre()==null)?"":registro.getNombre()+""));

				dataRow.getCell((int)5).setCellStyle(style19);
				dataRow.getCell((int)5).setCellValue(new HSSFRichTextString((registro.getApellido()==null)?"":registro.getApellido()+""));

				dataRow.getCell((int)6).setCellStyle(style19);
				dataRow.getCell((int)6).setCellValue(new HSSFRichTextString((registro.getNacionalidad()==null)?"":registro.getNacionalidad()+""));

				dataRow.getCell((int)7).setCellStyle(style19);
				dataRow.getCell((int)7).setCellValue(new HSSFRichTextString((registro.getFechaNacimiento()==null)?"":registro.getFechaNacimiento()+""));

				dataRow.getCell((int)8).setCellStyle(style19);
				dataRow.getCell((int)8).setCellValue(new HSSFRichTextString((registro.getSectorEconomico()==null)?"":registro.getSectorEconomico()+""));
				
				dataRow.getCell((int)9).setCellStyle(style19);
				dataRow.getCell((int)9).setCellValue(new HSSFRichTextString((registro.getRfc()==null)?"":registro.getRfc()+""));

				dataRow.getCell((int)10).setCellStyle(style19);
				dataRow.getCell((int)10).setCellValue(new HSSFRichTextString((registro.getCurp()==null)?"":registro.getCurp()+""));

				dataRow.getCell((int)11).setCellStyle(style19);
				dataRow.getCell((int)11).setCellValue(new HSSFRichTextString((registro.getGenero()==null)?"":registro.getGenero()+""));
				
				dataRow.getCell((int)12).setCellStyle(style19);
				dataRow.getCell((int)12).setCellValue(new HSSFRichTextString((registro.getEstadoCivil()==null)?"":registro.getEstadoCivil()+""));

				dataRow.getCell((int)13).setCellStyle(style19);
				dataRow.getCell((int)13).setCellValue(new HSSFRichTextString((registro.getSectorLaboral()==null)?"":registro.getSectorLaboral()+""));

				dataRow.getCell((int)14).setCellStyle(style19);
				dataRow.getCell((int)14).setCellValue(new HSSFRichTextString((registro.getIngreso()==null)?"":registro.getIngreso()+""));
				
				dataRow.getCell((int)15).setCellStyle(style19);
				dataRow.getCell((int)15).setCellValue(new HSSFRichTextString((registro.getCp()==null)?"":registro.getCp()+""));

				dataRow.getCell((int)16).setCellStyle(style19);
				dataRow.getCell((int)16).setCellValue(new HSSFRichTextString((registro.getPais()==null)?"":registro.getPais()+""));

				dataRow.getCell((int)17).setCellStyle(style19);
				dataRow.getCell((int)17).setCellValue(new HSSFRichTextString((registro.getEstado()==null)?"":registro.getEstado()+""));

				dataRow.getCell((int)18).setCellStyle(style19);
				dataRow.getCell((int)18).setCellValue(new HSSFRichTextString((registro.getDelegacion()==null)?"":registro.getDelegacion()+""));

				dataRow.getCell((int)19).setCellStyle(style19);
				dataRow.getCell((int)19).setCellValue(new HSSFRichTextString((registro.getLocalidad()==null)?"":registro.getLocalidad()+""));

				dataRow.getCell((int)20).setCellStyle(style19);
				dataRow.getCell((int)20).setCellValue(new HSSFRichTextString((registro.getActividadEconomica()==null)?"":registro.getActividadEconomica()+""));

				dataRow.getCell((int)21).setCellStyle(style19);
				dataRow.getCell((int)21).setCellValue(new HSSFRichTextString((registro.getNumeroEmpleados()==null)?"":registro.getNumeroEmpleados()+""));
				
			}
					
			sheet.autoSizeColumn((int)0);
			sheet.autoSizeColumn((int)1);
			sheet.autoSizeColumn((int)2);
			sheet.autoSizeColumn((int)3);
			sheet.autoSizeColumn((int)4);
			sheet.autoSizeColumn((int)5);
			sheet.autoSizeColumn((int)6);
			sheet.autoSizeColumn((int)7);
			sheet.autoSizeColumn((int)8);
			sheet.autoSizeColumn((int)9);
			sheet.autoSizeColumn((int)10);
			sheet.autoSizeColumn((int)11);
			sheet.autoSizeColumn((int)12);
			sheet.autoSizeColumn((int)13);
			sheet.autoSizeColumn((int)14);
			sheet.autoSizeColumn((int)15);
			sheet.autoSizeColumn((int)16);
			sheet.autoSizeColumn((int)17);
			sheet.autoSizeColumn((int)18);
			sheet.autoSizeColumn((int)19);
			sheet.autoSizeColumn((int)20);
			sheet.autoSizeColumn((int)21);
			
		}
	
}
