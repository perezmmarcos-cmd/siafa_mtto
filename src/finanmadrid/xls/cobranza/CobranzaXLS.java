package finanmadrid.xls.cobranza;

import hildebrando.framework.logging.Logger;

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
import finanmadrid.dominio.cobranza.CobranzaRptService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Cartera;

@SuppressWarnings("unchecked")
public class CobranzaXLS extends SiafaBaseAction
{
	private static final long serialVersionUID = 1L;
	private CobranzaRptService cobranzaRptManejador;// = new CarteraManejador();
	
	public void creaTitulos(HSSFSheet sheet, HSSFWorkbook wb) 
	{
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

		sheet.setColumnWidth( 0, (short) (7 * 1000));
		sheet.setColumnWidth( 1, (short) (7 * 1000));
		sheet.setColumnWidth( 2, (short) (7 * 1000));
		sheet.setColumnWidth( 3, (short) (7 * 1000));
		sheet.setColumnWidth( 4, (short) (7 * 1000));
		sheet.setColumnWidth( 5, (short) (7 * 1000));
		sheet.setColumnWidth( 6, (short) (7 * 1000));
		
		HSSFRow row = sheet.createRow(0);
		HSSFCell cell = row.createCell( 0);
		cell.setCellStyle(style);
		row = sheet.createRow((short) 1);
		cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("Contrato"));
		cell.setCellStyle(style);
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString("Nombre de Cliente"));
		cell.setCellStyle(style);
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("Adeudo"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("Cobro"));
		cell.setCellStyle(style); 
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("Interes"));
		cell.setCellStyle(style);
		cell = row.createCell( 5);
		cell.setCellValue(new HSSFRichTextString("Moratorio"));
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString("Fecha Cobro"));
		cell.setCellStyle(style);
	}
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
		try 
		{
			response.setContentType("application/vnd.ms-excel");
			response.setHeader("Content-Disposition", "attachment; filename=CarteraCobranza.xls");
			HSSFWorkbook wb = new HSSFWorkbook();
			//CarteraManejador handler = new CarteraManejador();
			Object vo = session.getAttribute("xlsCartera");
			ServletOutputStream sOStream = response.getOutputStream();
			List<Cartera> cartes = (List<Cartera>) cobranzaRptManejador.getCatalogosService().findCatalog(Cartera.class);//(new CarteraExtDAO()).findAll();
			for(Cartera carte : cartes)
			{
				HSSFSheet sheet = wb.getSheet(carte.getDescripcion());
				if(sheet == null)
					sheet = wb.createSheet(carte.getDescripcion());
				
				creaTitulos(sheet, wb);
				cobranzaRptManejador.mkRptCobranza(carte, vo, wb, sheet);
			}
			wb.write(sOStream);
			sOStream.close();
			session.removeAttribute("xlsCartera");
			form.setForward(null);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName() + " Error:generaRelacion " + e.getMessage());
			e.printStackTrace();
			form.setForward("PRNTERROR");
		}		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public CobranzaRptService getCobranzaRptManejador() {
		return cobranzaRptManejador;
	}

	public void setCobranzaRptManejador(CobranzaRptService cobranzaRptManejador) {
		this.cobranzaRptManejador = cobranzaRptManejador;
	}

}
