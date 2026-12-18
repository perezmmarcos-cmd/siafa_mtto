package finanmadrid.xls.comun;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

public class ComunItems 
{
	/**
	 * estilizar celdas y fuente para titulos
	 * @param style 
	 * @param font
	 * @return estilo titulos
	 */
	public static HSSFCellStyle stylerTitle(HSSFCellStyle style, HSSFFont font)
	{
		font.setFontHeightInPoints((short) 9);
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontName("Arial");
		
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style.setFont(font);
		return style;
	}
	
	/**
	 * ingresar encabezado de tablas
	 * @param sheet 
	 * @param wb
	 * @param titles
	 * @param irow nivel del encabezado de tabla
	 */
	public static void mkRowTitles(HSSFSheet sheet, HSSFWorkbook wb, List<String> titles, int irow) 
	{
		HSSFCellStyle style = stylerTitle(wb.createCellStyle(), wb.createFont());
		for(int i=0;titles != null && i<titles.size(); i++)
		{
			sheet.setColumnWidth((int) i, (int) (7 * 500));
		}

		HSSFRow row = sheet.createRow(irow);
		int icol = 0;
		for(String title : titles)
		{
			HSSFCell cell = row.createCell((int) icol++);
			cell.setCellValue(new HSSFRichTextString(title));
			cell.setCellStyle(style);
		}
	}
	
	/**
	 * validar el contenido de seldas
	 * @param row renglon
	 * @param vo objeto
	 * @param col columna
	 * @param style estilo
	 */
	public static void mkCelda(HSSFRow row, Object vo, short col, HSSFCellStyle style)
	{
		if(vo == null)
			return;
		HSSFCell cell = row.createCell(col);
		if(vo instanceof Double)
		{
			cell.setCellValue((Double)vo);
		} else if(vo instanceof BigDecimal) {
			cell.setCellValue(((BigDecimal)vo).doubleValue());
		} else if(vo instanceof Long) {
			cell.setCellValue((Long)vo);
		} else if(vo instanceof Integer) {
			cell.setCellValue((Integer)vo);
		} else if(vo instanceof Date) {
			cell.setCellValue((Date)vo);
		} else {
			cell.setCellValue(new HSSFRichTextString((String)vo));
		}
		cell.setCellStyle(style);
	}
}
