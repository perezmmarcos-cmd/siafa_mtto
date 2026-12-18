package finanmadrid.xls;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;

/**
 * 
 * @author mpm
 *
 */

public class ReporteUsuariosComXLS extends GenerarExcel {

	private List<SqlDatosUsuarios> personasList;

	public ReporteUsuariosComXLS(List<SqlDatosUsuarios> personasList) {
		this.personasList = personasList;
		this.setContCol(4);
		this.setSubirRespons(true);
	}

	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		short col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("USUARIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PERFIL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			int columnas = 4;
		
			generarEncabezado();
			
			if(!personasList.isEmpty()){
				int index = 1;				
				HSSFCellStyle estilo ;
				for (SqlDatosUsuarios registro : personasList) {
					dataRow = sheet.createRow(index);
					crearCeldas(columnas,3);
					short col = 0;
					
					//CLAVE DE USUARIO
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getUsuario()));

					//NOMBRE
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombre() + " " +
																			(registro.getPaterno() == null?"":
																					registro.getPaterno())
																				+" " +
																				(registro.getMaterno()  == null?"":
																						registro.getMaterno() )
					));

					//PERFIL
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPerfNombre()));

					//ESTATUS
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getStatusDescripcion()));
					
					index++;
				}
				for (int i = 0; i < columnas; i++) {				
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar XLS usuarios");
		}
	}
	public void generarExcel(HttpServletRequest request, HttpServletResponse response, String titulo1, String titulo2, String nombreArchivo) throws FinanMadridException  {
		
		String nameArchivo = nombreArchivo + ".xls";
		
		try {
			try {
				
//				wb = new HSSFWorkbook();
//				sheet = wb.createSheet();
//				font = wb.createFont();
//				super.crearStilos();
				
				
				wb = new HSSFWorkbook();
				sheet = wb.createSheet();
				font = wb.createFont();
				
				fuente = wb.createFont();
				fuenteTitulo = wb.createFont();
				
				HSSFFont fuenteRoja1 = wb.createFont();
				HSSFFont fuenteRoja2 = wb.createFont();
				
				fuente3 = wb.createFont();
				palette = wb.getCustomPalette();
				palette.setColorAtIndex(HSSFColor.LIGHT_YELLOW.index, (byte) 255, (byte) 255, (byte) 200);
				palette.setColorAtIndex(HSSFColor.DARK_GREEN.index, (byte) 7, (byte) 118, (byte) 24);
				palette.setColorAtIndex(HSSFColor.YELLOW.index, (byte) 255, (byte) 255, (byte) 160);
				palette.setColorAtIndex(HSSFColor.LIGHT_GREEN.index, (byte) 208, (byte) 231, (byte) 163);
				palette.setColorAtIndex(HSSFColor.GREY_25_PERCENT.index, (byte) 220, (byte) 220, (byte) 220);
				crearStilos();
				font.setFontHeightInPoints((short) 10);
				font.setColor(HSSFColor.LIGHT_YELLOW.index);
				font.setFontName("Arial");
				font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				
				fuente.setFontHeightInPoints((short) 8);
				fuente.setColor(HSSFColor.BLACK.index);
				fuente.setFontName("Arial");
				fuente.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

				fuenteTitulo.setFontHeightInPoints((short) 7);
				fuenteTitulo.setColor(HSSFColor.BLACK.index);
				fuenteTitulo.setFontName("Arial");
				fuenteTitulo.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

				
				fuenteRoja1.setFontHeightInPoints((short) 8);
				fuenteRoja1.setColor(HSSFColor.RED.index);
				fuenteRoja1.setFontName("Arial");
				fuenteRoja1.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				fuenteRoja2.setColor(HSSFColor.RED.index);
				fuente3.setFontHeightInPoints((short) 10);
				fuente3.setItalic(false);
				style2.setFont(font);
				
				style.setFont(fuente);				
				
				styleTitulo3.setFont(fuenteTitulo);
				styleTitulo3.setWrapText(true);
				
				styleFondoRojo.setFont(fuente);
				style1.setFont(fuente3);
				style3.setFont(fuente3);
				styleDates.setFont(fuente3);
				styleDates3.setFont(fuente3);
				
				styleFloatDouble.setFont(fuente3);
				styleDecimal.setFont(fuente3);
				styleNumber.setFont(fuente3);
				
				styleIntegers.setFont(fuente3);
				styleIntegers2.setFont(fuente3);
				
				style10.setFont(fuenteRoja1);
				style11.setFont(fuenteRoja2);
				style12.setFont(fuenteRoja2);
				style13.setFont(fuenteRoja2);
				style14.setFont(fuente);
				style18.setFont(fuente);
				style19.setFont(fuente3);
				stylePercent.setFont(fuente3);
				stylePercentDouble.setFont(fuente3);

				
				
				HSSFFont fuente = wb.createFont();
				//HSSFFont fuenteRoja1 = wb.createFont();
				//HSSFFont fuenteRoja2 = wb.createFont();
				fuente3 = wb.createFont();
				palette = wb.getCustomPalette();
				palette.setColorAtIndex(HSSFColor.LIGHT_YELLOW.index, (byte) 255, (byte) 255, (byte) 200);
				palette.setColorAtIndex(HSSFColor.DARK_GREEN.index, (byte) 7, (byte) 118, (byte) 24);
				palette.setColorAtIndex(HSSFColor.YELLOW.index, (byte) 255, (byte) 255, (byte) 160);
				palette.setColorAtIndex(HSSFColor.LIGHT_GREEN.index, (byte) 208, (byte) 231, (byte) 163);
				palette.setColorAtIndex(HSSFColor.GREY_25_PERCENT.index, (byte) 220, (byte) 220, (byte) 220);
				
				font.setFontHeightInPoints((short) 10);
				font.setColor(HSSFColor.LIGHT_YELLOW.index);
				font.setFontName("Arial");
				font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				fuente.setFontHeightInPoints((short) 8);
				fuente.setColor(HSSFColor.BLACK.index);
				fuente.setFontName("Arial");
				fuente.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				fuenteRoja1.setFontHeightInPoints((short) 8);
				fuenteRoja1.setColor(HSSFColor.RED.index);
				fuenteRoja1.setFontName("Arial");
				fuenteRoja1.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				fuenteRoja2.setColor(HSSFColor.RED.index);
				fuente3.setFontHeightInPoints((short) 10);
				fuente3.setItalic(false);
				style2.setFont(font);
				style.setFont(fuente);
				style1.setFont(fuente3);
				style3.setFont(fuente3);
				styleDates.setFont(fuente3);
				
				
				styleFloatDouble.setFont(fuente3);
				
				styleIntegers.setFont(fuente3);
				
				
				style10.setFont(fuenteRoja1);
				style11.setFont(fuenteRoja2);
				style12.setFont(fuenteRoja2);
				style13.setFont(fuenteRoja2);
				style14.setFont(fuente);
				style18.setFont(fuente);
				style19.setFont(fuente3);
				stylePercent.setFont(fuente3);
				stylePercentDouble.setFont(fuente3);

				generarGrid();

				FileOutputStream fos = new FileOutputStream(new File(SiafaConstantes.PATH_ARCHIVOS_SIAFA + "/" + nameArchivo));
				wb.write(fos);
				fos.close();				
			
			} catch (Exception e) {
				// FIXME: Esta validacion funciona para IE8 o menor. Cuando se cancela el reporte lanza la siguiete excepcion
				System.out.println(e.getMessage());
				throw e;/*
				if (e.toString().contains("ClientAbortException")) {
					log.info("El reporte fue cancelado.");
				} else {
					throw e;
				}*/
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al construir el reporte en Excel.");
		}
	}
}
