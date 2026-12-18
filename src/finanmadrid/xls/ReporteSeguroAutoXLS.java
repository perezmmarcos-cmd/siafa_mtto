package finanmadrid.xls;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

import finanmadrid.persistencia.pojo.VwRptPagosActiva;

@SuppressWarnings("unchecked")
public class ReporteSeguroAutoXLS extends HttpServlet 
{
	private static final long serialVersionUID = 1L;

	public ReporteSeguroAutoXLS() {
	}

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		generaRelacion(req, res);
	}

	public void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{
		res.setContentType("application/vnd.ms-excel");
		res.setHeader("Content-Disposition", "attachment; filename=SEGUROAUTO.xls");
		HSSFWorkbook wb = new HSSFWorkbook();
		try {
			HttpSession session = req.getSession(true);
		    List datos = (List) session.getAttribute("listaDatos");
			ServletOutputStream sOStream = res.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Reporte Seguro Auto");
			creaTitulos(sheet, wb);
			if (datos != null)
				creaTabla(sheet, wb, datos);
			wb.write(sOStream);
			sOStream.close();
		} catch (Exception e) {
		}

	}

	public void creaTitulos(HSSFSheet sheet, HSSFWorkbook wb) {
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 8);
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

		sheet.setColumnWidth(0, (short) (4 * 1000));
		sheet.setColumnWidth(1, (short) (5 * 1000));
		sheet.setColumnWidth(2, (short) (4 * 1000));
		sheet.setColumnWidth(3, (short) (10 * 1000));
		sheet.setColumnWidth(4, (short) (4 * 1000));

		HSSFRow row = sheet.createRow((short) 0);
		HSSFCell cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("CLAVE AGENTE"));
		cell.setCellStyle(style);
		cell = row.createCell( 1);		
		cell.setCellValue(new HSSFRichTextString("No POLIZA"));
		cell.setCellStyle(style);
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("No CONTRATO"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("NOMBRE DEL CLIENTE"));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("IMP. PRIMA TOTAL"));
		cell.setCellStyle(style);
	}

	public void creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List datos) {

		int iRow = 1;
		double imp = 0;
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 8);
		font.setFontName("Arial");
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);

		HSSFRow row = null;
		HSSFCell cell = null;

		for (Iterator iter = datos.iterator(); iter.hasNext();) {
			VwRptPagosActiva datoPago = (VwRptPagosActiva) iter.next();
			row = sheet.createRow((short) iRow);			
			cell = row.createCell( 0);
			cell.setCellValue(datoPago.getId().getClaveagente());
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.getNumericCellValue();
			cell.setCellValue(new HSSFRichTextString(datoPago.getId().getPoliza().toString()));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(datoPago.getId().getContrato());
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(datoPago.getId().getClienteauto()));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(datoPago.getId().getImporteprimatotal());
			cell.setCellStyle(style);
			imp+= datoPago.getId().getImporteprimatotal().doubleValue();
			iRow++;
		}
		row = sheet.createRow((short) iRow);			
		cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString(""));
		cell.setCellStyle(style);
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString(""));
		cell.setCellStyle(style);
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString(""));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString(""));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(imp);
		cell.setCellStyle(style);
	}
}

