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

import finanmadrid.persistencia.pojo.VwAutenticaciones;

@SuppressWarnings("serial")
public class ReporteBuroXLS extends HttpServlet {

	public ReporteBuroXLS() {
	}

	public void doGet(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		generaRelacion(req, res);
	}

	@SuppressWarnings("unchecked")
	public void generaRelacion(HttpServletRequest req, HttpServletResponse res) {
		res.setContentType("application/vnd.ms-excel");
		res.setHeader("Content-Disposition",
				"attachment; filename=ReporteBuro.xls");
		HSSFWorkbook wb = new HSSFWorkbook();
		try {
			HttpSession session = req.getSession(true);
		    List<VwAutenticaciones> datos = (List<VwAutenticaciones>) session.getAttribute("lstAutenticaciones");
			ServletOutputStream sOStream = res.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Consulta");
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

		sheet.setColumnWidth(0, (short) (4 * 1000));
		sheet.setColumnWidth(1, (short) (6 * 1000));
		sheet.setColumnWidth(2, (short) (3.5 * 1000));
		sheet.setColumnWidth(3, (short) (3.5 * 1000));
		sheet.setColumnWidth(4, (short) (3.5 * 1000));
		sheet.setColumnWidth(5, (short) (3.5 * 1000));
		sheet.setColumnWidth(6, (short) (3.5 * 1000));
		sheet.setColumnWidth(7, (short) (3.5 * 1000));
		sheet.setColumnWidth(8, (short) (3.5 * 1000));
		sheet.setColumnWidth(9, (short) (4 * 1000));
		sheet.setColumnWidth(10, (short) (6 * 1000));
		sheet.setColumnWidth(11, (short) (6 * 1000));
		sheet.setColumnWidth(12, (short) (3.5 * 1000));
		sheet.setColumnWidth(13, (short) (3.5 * 1000));
		sheet.setColumnWidth(14, (short) (3.5 * 1000));
		sheet.setColumnWidth(15, (short) (3.5 * 1000));
		sheet.setColumnWidth(16, (short) (3.5 * 1000));
		sheet.setColumnWidth(17, (short) (3.5 * 1000));
		sheet.setColumnWidth(18, (short) (3.5 * 1000));
		sheet.setColumnWidth(19, (short) (3.5 * 1000));

		HSSFRow row = sheet.createRow((short) 0);
		HSSFCell cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("No."));
		cell.setCellStyle(style);
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString("No. Solicitud"));
		cell.setCellStyle(style);
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("Fecha"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("Hora"));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("Nombre (s)"));
		cell.setCellStyle(style);
		cell = row.createCell( 5);
		cell.setCellValue(new HSSFRichTextString("Paterno"));
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString("Materno"));
		cell.setCellStyle(style);
		cell = row.createCell( 7);
		cell.setCellValue(new HSSFRichTextString("RFC"));
		cell.setCellStyle(style);
		cell = row.createCell( 8);
		cell.setCellValue(new HSSFRichTextString("Calle - No."));
		cell.setCellStyle(style);
		cell = row.createCell( 9);
		cell.setCellValue(new HSSFRichTextString("Colonia"));
		cell.setCellStyle(style);
		cell = row.createCell( 10);
		cell.setCellValue(new HSSFRichTextString("Ciudad"));
		cell.setCellStyle(style);
		cell = row.createCell( 11);
		cell.setCellValue(new HSSFRichTextString("Edo."));
		cell.setCellStyle(style);
		cell = row.createCell( 12);
		cell.setCellValue(new HSSFRichTextString("Tarjeta Crédito"));
		cell.setCellStyle(style);
		cell = row.createCell( 13);
		cell.setCellValue(new HSSFRichTextString("Utimos 4 dígitos"));
		cell.setCellStyle(style);
		cell = row.createCell( 14);
		cell.setCellValue(new HSSFRichTextString("Hipotecario"));
		cell.setCellStyle(style);
		cell = row.createCell( 15);
		cell.setCellValue(new HSSFRichTextString("Automotriz"));
		cell.setCellStyle(style);
		cell = row.createCell( 16);
		cell.setCellValue(new HSSFRichTextString("Autoriza"));
		cell.setCellStyle(style);
		cell = row.createCell( 17);
		cell.setCellValue(new HSSFRichTextString("Id Autentica"));
		cell.setCellStyle(style);
		cell = row.createCell( 18);
		cell.setCellValue(new HSSFRichTextString("No. Control BC"));
		cell.setCellStyle(style);
	}

	public void creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<VwAutenticaciones> datos) {

		int iRow = 1;
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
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

		for (Iterator<VwAutenticaciones> iter = datos.iterator(); iter.hasNext();) {
			VwAutenticaciones datoAutentica = (VwAutenticaciones) iter.next();
			row = sheet.createRow((short) iRow);
			cell = row.createCell( 0);
			cell.setCellValue(iRow);
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(datoAutentica.getNumeroSolicitud());
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getFecha()));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getHora()));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getNombre()));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getPaterno()));
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getMaterno()));
			cell.setCellStyle(style);
			cell = row.createCell( 7);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getRfc()));
			cell.setCellStyle(style);
			cell = row.createCell( 8);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getCalle()));
			cell.setCellStyle(style);
			cell = row.createCell( 9);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getColonia()));
			cell.setCellStyle(style);
			cell = row.createCell( 10);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getCiudad()));
			cell.setCellStyle(style);
			cell = row.createCell( 11);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getEstado()));
			cell.setCellStyle(style);
			cell = row.createCell( 12);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getTarjeta()));
			cell.setCellStyle(style);
			cell = row.createCell( 13);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getDigitos()));
			cell.setCellStyle(style);
			cell = row.createCell( 14);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getHipotecario()));
			cell.setCellStyle(style);
			cell = row.createCell( 15);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getAutomotriz()));
			cell.setCellStyle(style);
			cell = row.createCell( 16);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getAutoriza()));
			cell.setCellStyle(style);
			cell = row.createCell( 17);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getAutentica()));
			cell.setCellStyle(style);
			cell = row.createCell( 18);
			cell.setCellValue(new HSSFRichTextString(datoAutentica.getNumControlBc()));
			cell.setCellStyle(style);
			iRow++;
		}
	}
}
