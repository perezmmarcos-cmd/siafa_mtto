package finanmadrid.xls;

import hildebrando.framework.util.Fechas;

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
public class ReporteSeguroVidaXLS extends HttpServlet 
{

	private static final long serialVersionUID = 1L;

	public ReporteSeguroVidaXLS() {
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
		res.setHeader("Content-Disposition", "attachment; filename=SEGUROVIDA.xls");
		HSSFWorkbook wb = new HSSFWorkbook();
		try {
			HttpSession session = req.getSession(true);
		    List datos = (List) session.getAttribute("listaDatos");
			ServletOutputStream sOStream = res.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Reporte Seguro Vida");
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
		sheet.setColumnWidth(1, (short) (4 * 1000));
		sheet.setColumnWidth(2, (short) (4 * 1000));
		sheet.setColumnWidth(3, (short) (10 * 1000));
		sheet.setColumnWidth(4, (short) (3 * 1000));
		sheet.setColumnWidth(5, (short) (4 * 1000));
		sheet.setColumnWidth(6, (short) (3 * 1000));
		sheet.setColumnWidth(7, (short) (5 * 1000));

		HSSFRow row = sheet.createRow((short) 0);
		HSSFCell cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("FECHA FIRMA"));
		cell.setCellStyle(style);
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		cell.setCellStyle(style);
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("No CONTRATO"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("CLIENTE"));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("PLAZO"));
		cell.setCellStyle(style);
		cell = row.createCell( 5);
		cell.setCellValue(new HSSFRichTextString("IMPORTE"));
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString("EDAD"));
		cell.setCellStyle(style);
		cell = row.createCell( 7);
		cell.setCellValue(new HSSFRichTextString("MONTO A FINANCIAR"));
		cell.setCellStyle(style);
	}

	public void creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List datos) {

		int iRow = 1;
		double imp = 0;
		double impFinan = 0;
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
			cell.getDateCellValue();
			cell.setCellValue(new HSSFRichTextString(Fechas.strFormateaFecha(datoPago.getId().getFechafirma(), "dd-MM-yyyy", false)));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(Fechas.strFormateaFecha(datoPago.getId().getFechaactivacion(), "dd-MM-yyyy", false)));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(datoPago.getId().getContrato());
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(datoPago.getId().getClientevida()));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(datoPago.getId().getPlazo());
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(datoPago.getId().getImporte());
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(datoPago.getId().getEdad());
			cell.setCellStyle(style);
			cell = row.createCell( 7);
			cell.setCellValue(datoPago.getId().getMontoafinanciar());
			cell.setCellStyle(style);
			imp+= datoPago.getId().getImporte().doubleValue();
			impFinan+= datoPago.getId().getMontoafinanciar().doubleValue();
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
		cell.setCellValue(new HSSFRichTextString("SUMA"));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString(""));
		cell.setCellStyle(style);
		cell = row.createCell( 5);
		cell.setCellValue(imp);
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString(""));
		cell.setCellStyle(style);
		cell = row.createCell( 7);
		cell.setCellValue(impFinan);
		cell.setCellStyle(style);
	}
}
