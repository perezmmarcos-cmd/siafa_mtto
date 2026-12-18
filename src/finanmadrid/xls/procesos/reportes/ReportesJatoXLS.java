package finanmadrid.xls.procesos.reportes;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletOutputStream;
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

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.ReportesJatoForm;
import finanmadrid.persistencia.pojo.SqlRptJato;
import finanmadrid.xls.comun.ComunItems;

public class ReportesJatoXLS extends SiafaBaseAction {
	
	private void printList(String tittle, List<SqlRptJato> lista, HSSFWorkbook libro) {
		if (lista == null)
			return;
		List<String> titulos = new ArrayList<String>();
		titulos.add(tittle);
		titulos.add("Cantidad");
		HSSFSheet sheet = libro.createSheet(tittle);
		ComunItems.mkRowTitles(sheet, libro, titulos, 0);
		creaTabla(sheet, libro, lista);
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {

		Logger.log(Logger.INFO, getClass().getName() + "ejecutarOperacion");
		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=ReporteJato.xls");

		HSSFWorkbook libro = new HSSFWorkbook();// crea libro
		ReportesJatoForm forma = (ReportesJatoForm) baseForm;// obtener info
		ServletOutputStream sOStream = response.getOutputStream();// escribir

		printList("Marca", forma.getListaMarca(), libro);
		printList("Plazo", forma.getListaPlazo(), libro);
		printList("Estado", forma.getListaEstado(), libro);
		printList("Uso", forma.getListaUso(), libro);

		libro.write(sOStream); 
		sOStream.close();
	}

	public void creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<SqlRptJato> datos) {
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
		style.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		style.setFont(font);
		HSSFCellStyle style2 = wb.createCellStyle();
		style2.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style2.setBottomBorderColor(HSSFColor.BLACK.index);
		style2.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style2.setLeftBorderColor(HSSFColor.BLACK.index);
		style2.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style2.setRightBorderColor(HSSFColor.BLACK.index);
		style2.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style2.setTopBorderColor(HSSFColor.BLACK.index);
		style2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style2.setFont(font);

		HSSFRow row = null;
		HSSFCell cell = null;

		for (SqlRptJato datosCliente : datos) {
			row = sheet.createRow((short) iRow);
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(datosCliente.getMarca()));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(datosCliente.getCantidad());
			cell.setCellStyle(style);
			iRow++;
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		// TODO Auto-generated method stub

	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		// TODO Auto-generated method stub

	}

}// fin clase