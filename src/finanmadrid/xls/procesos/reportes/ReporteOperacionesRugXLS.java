package finanmadrid.xls.procesos.reportes;



import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.ss.usermodel.DataFormat;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlDatosRepRUG;
import finanmadrid.xls.GenerarExcel;

public class ReporteOperacionesRugXLS extends GenerarExcel {
	
	private List<SqlDatosRepRUG> reporList;
	
	public ReporteOperacionesRugXLS(List<SqlDatosRepRUG> reporList){
		
		this.reporList = reporList;
		this.setContCol(11);
		this.setSubirRespons(true);
	}
	
	
	private void generarEncabezado(){
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(), 1);
		
		int col = 0;
		
		sheet.setColumnWidth(col, 3663);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Contrato"));
		
		sheet.setColumnWidth(col, 3000);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha de Activación"));
		
		sheet.setColumnWidth(col, 10100);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Nombre de Cliente"));
		
		sheet.setColumnWidth(col, 7000);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Estatus del crédito"));
		
		sheet.setColumnWidth(col, 4000);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Valor de Garantía"));		
		
		sheet.setColumnWidth(col, 4000);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Monto Inicial del Crédito"));		
		
		sheet.setColumnWidth(col, 15300);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Vehículo"));
		
		sheet.setColumnWidth(col, 3000);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Folio de RUG"));
		
		sheet.setColumnWidth(col, 3000);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha de Inscripción en RUG"));
		
		sheet.setColumnWidth(col, 4000);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Estatus en RUG"));
		
		sheet.setColumnWidth(col, 3500);
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Propietario"));
	}
	
	

	@Override
	public void generarGrid() throws FinanMadridException {
		
		try {
			generarEncabezado();
			
			if(!reporList.isEmpty()){
				int index = 1;
				
				int secuencia = 1;
				for (SqlDatosRepRUG registro : reporList) {
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol(),1);					

					int col = 0;
					//
					dataRow.getCell(col).setCellStyle(styleIntegers2);//align centro
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getId().getContrato()));

					//
					dataRow.getCell(col).setCellStyle(styleDates2);
					dataRow.getCell(col).getCellStyle().setAlignment(HSSFCellStyle.ALIGN_CENTER);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFechaActivacion()));
					DataFormat df = wb.createDataFormat();
										
					//
					dataRow.getCell(col).setCellStyle(styleIntegers);//align izq
					String nombre = "";
					if(registro.getDenominacionRazonSocial()!= null){
						nombre = registro.getDenominacionRazonSocial();
					}else{
						nombre = (registro.getNombre() == null ? " " : registro.getNombre() ) +" " +
								 (registro.getApellidoPaterno()== null ? " " :registro.getApellidoPaterno()) + " " +
								 (registro.getApellidoMaterno()== null ? " " : registro.getApellidoMaterno());	
					}
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(nombre));

					//
					dataRow.getCell(col).setCellStyle(styleIntegers2);//align
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatusCredito()));					

					//
					dataRow.getCell(col).setCellStyle(styleDecimal);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getValorGarantia().toString()));
					
					
					//
					dataRow.getCell(col).setCellStyle(styleDecimal);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getImporteFinanciado().toString()));
					
					//
					dataRow.getCell(col).setCellStyle(styleIntegers);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDescVehiculo()));								
					
					//
					dataRow.getCell(col).setCellStyle(styleIntegers2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFolioRug()));			
					
					//
					dataRow.getCell(col).setCellStyle(styleDates3);
					dataRow.getCell(col).getCellStyle().setAlignment(HSSFCellStyle.ALIGN_CENTER);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFechaInscrRug()));					

					//
					dataRow.getCell(col).setCellStyle(styleIntegers2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatusRug()));					
					
					//
					dataRow.getCell(col).setCellStyle(styleIntegers2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPropietario()));					
					index++;										
				}
				
			}
		} catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("Error al generar XLS reporte rug");
		}
			
	}
	protected void crearCeldas(int columnas, int j) {
		for (int i = 1; i < columnas + 1; i++) {
			cell = dataRow.createCell((int) (i - 1));
			if (j == 1) {				
				cell.setCellStyle(style);
				cell.getCellStyle().setWrapText(true);
			} else if (j == 2) {
				cell.setCellStyle(style18);
			} else if (j == 33) {
				cell.setCellStyle(styleTitulo3);
			} else if (j == 10) {
				cell.setCellStyle(styleTitulo1);
			}else if(j==99){
				cell.setCellStyle(styleTitulo2);
				
				cell.getCellStyle().setWrapText(true);
			}
			else {
				cell.setCellStyle(style3);
			}
		}
	}

}
