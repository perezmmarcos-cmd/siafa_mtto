package finanmadrid.actions.reportes.comerciales;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.reportes.comercial.ReporteJatoManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.ReportesJatoForm;
import finanmadrid.persistencia.pojo.SqlRptJato;
import finanmadrid.xls.comun.ComunItems;

/**
 * 
 * @author amarroqu
 *
 */
public class ReporteJatoAction extends MenuSiafaAction {

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReportesJatoForm forma = (ReportesJatoForm) form;
		ReporteJatoManejador manejador = new ReporteJatoManejador();
		forma.setListaMarca(manejador.controlaFechasMarca(forma.getFechaInicial(), forma.getFechaFinal()));
		forma.setListaPlazo(manejador.controlaFechasPlazo(forma.getFechaInicial(), forma.getFechaFinal()));
		forma.setListaEstado(manejador.controlaFechasEstado(forma.getFechaInicial(), forma.getFechaFinal()));
		forma.setListaUso(manejador.controlaFechasUsado(forma.getFechaInicial(), forma.getFechaFinal()));
		ejecutarOperacion(forma, response);
			
	}
	
	
	private void ejecutarOperacion(BaseForm baseForm, HttpServletResponse response) throws ValidationException, FinanMadridException {

		try {

			HSSFWorkbook libro = new HSSFWorkbook();// crea libro
			ReportesJatoForm forma = (ReportesJatoForm) baseForm;// obtener info
	
			printList("Marca", forma.getListaMarca(), libro);
			printList("Plazo", forma.getListaPlazo(), libro);
			printList("Estado", forma.getListaEstado(), libro);
			printList("Uso", forma.getListaUso(), libro);
			
			response.setContentType("application/octet-stream");
			response.setHeader("Content-disposition", "attachment;filename=ReporteJato.xls");
			response.addHeader("Content-description", "Event Attendees");
			ServletOutputStream sOStream = response.getOutputStream();// escribir
			libro.write(sOStream); 
			sOStream.close();
		} catch (Exception e){
			throw new FinanMadridException(e, "error.general", "al crear excel Jasto");
		}
	}
	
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
	
	private void creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<SqlRptJato> datos) {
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
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) {
	}
}
