package finanmadrid.xls.procesos;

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
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.procesos.cierre.InsolvenciaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.VwInsolvencias;

public class InsolvenciaXLS extends SiafaBaseAction
{
	private static final long serialVersionUID = 1L;	
	private InsolvenciaService insolvenciasManejador;
	
	private void creaTitulos(HSSFSheet sheet, HSSFWorkbook wb) 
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
		sheet.setColumnWidth( 7, (short) (7 * 1000));
		sheet.setColumnWidth( 8, (short) (7 * 1000));
		sheet.setColumnWidth( 9, (short) (7 * 1000));
		sheet.setColumnWidth(10, (short) (7 * 1000));
		sheet.setColumnWidth(11, (short) (7 * 1000));
		sheet.setColumnWidth(12, (short) (7 * 1000));
		sheet.setColumnWidth(13, (short) (7 * 1000));
		sheet.setColumnWidth(14, (short) (7 * 1000));
		
		HSSFRow row = sheet.createRow(0);
		HSSFCell cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("INSOLVENCIAS"));
		cell.setCellStyle(style);
		
		row = sheet.createRow(1);
		
		cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("NUMERO CONTRATO"));
		cell.setCellStyle(style);
		
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString("NOMBRE"));
		cell.setCellStyle(style);
		
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("RECIBO IA"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("PORCENTAJE"));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("INSOLUTO"));
		cell.setCellStyle(style); 
		cell = row.createCell( 5);
		cell.setCellValue(new HSSFRichTextString("CODIGO INSOLVENCIA"));
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString("DESCRIPCION INSOLVENCIA"));
		cell.setCellStyle(style);
		cell = row.createCell( 7);
		cell.setCellValue(new HSSFRichTextString("MONTO"));
		cell.setCellStyle(style);
		cell = row.createCell( 8);
		cell.setCellValue(new HSSFRichTextString("SALDO INSOLVENCIA"));
		cell.setCellStyle(style);
		cell = row.createCell( 9);
		cell.setCellValue(new HSSFRichTextString("ESTATUS"));
		cell.setCellStyle(style);
		cell = row.createCell( 10);
		cell.setCellValue(new HSSFRichTextString("MESES VENCIMIENTO"));
		cell.setCellStyle(style);
		cell = row.createCell( 11);
		cell.setCellValue(new HSSFRichTextString("IMPAGADOS"));
		cell.setCellStyle(style);
		cell = row.createCell( 12);
		cell.setCellValue(new HSSFRichTextString("TIPO PERSONA"));
		cell.setCellStyle(style);
		
		cell = row.createCell( 13);
		cell.setCellValue(new HSSFRichTextString("PROPIETARIO"));
		cell.setCellStyle(style);
		
		cell = row.createCell( 14);
		cell.setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		cell.setCellStyle(style);
	}
	
	public int creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<VwInsolvencias> insos, int iRow) 
	{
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
		for(VwInsolvencias inso : insos)
		{
			if(inso == null)// || inso.getImpagados() == null)
				continue;
			row = sheet.createRow(iRow);
			
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(inso.getOperaciones().getNumeroContrato() != null ? inso.getOperaciones().getNumeroContrato() : "" ));
			cell.setCellStyle(style);
			
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(inso.getNombrePersona()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(Parser.shDate(inso.getUltimoPago())));
			cell.setCellStyle(style);
			
			cell = row.createCell( 3);
			cell.setCellValue(inso.getPorcentaje()!= null ? inso.getPorcentaje() : 0);
			cell.setCellStyle(style);
			
			cell = row.createCell( 4);
			cell.setCellValue(inso.getInsoluto()!= null ?inso.getInsoluto() : 0);
			cell.setCellStyle(style);
			
			cell = row.createCell( 5);
			cell.setCellValue(inso.getCodigoInsolvencia()!= null ? inso.getCodigoInsolvencia(): 0);
			cell.setCellStyle(style);
			
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString(inso.getDescripcionInsolv()!= null ? inso.getDescripcionInsolv():""));
			cell.setCellStyle(style);
			
			cell = row.createCell( 7);
			cell.setCellValue(inso.getInsolvencia());
			cell.setCellStyle(style);
			
			cell = row.createCell( 8);
			cell.setCellValue(inso.getSaldoInsolvencia()!= null ? inso.getSaldoInsolvencia() : 0);
			cell.setCellStyle(style);
			
			cell = row.createCell( 9);
			cell.setCellValue(new HSSFRichTextString(inso.getStatus()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 10);
			cell.setCellValue(inso.getMesesVencimiento()!= null ? inso.getMesesVencimiento() : 0);
			cell.setCellStyle(style);
			
			cell = row.createCell( 11);
			cell.setCellValue(inso.getImpagados() != null ? inso.getImpagados() : 0);
			cell.setCellStyle(style);
			
			cell = row.createCell( 12);
			cell.setCellValue(new HSSFRichTextString(inso.getTipoPersona()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 13);
			cell.setCellValue(new HSSFRichTextString(inso.getPropietario()));
			cell.setCellStyle(style);
						
			cell = row.createCell( 14);
			cell.setCellValue(new HSSFRichTextString(Parser.shDate(inso.getFechaActivacion())));
			cell.setCellStyle(style);
			
			iRow = iRow +1;
		}
		return iRow;
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response)
		throws ValidationException, FinanMadridException, Exception 
	{
		try 
		{
			Logger.log(Logger.INFO, InsolvenciaXLS.class.getName() + " generaRelacion" );
			response.setContentType("application/vnd.ms-excel");
			response.setHeader("Content-Disposition", "attachment; filename=Insolvencias.xls");
			HSSFWorkbook wb = new HSSFWorkbook();
			ServletOutputStream sOStream = response.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Reporte Insolvencias");
			creaTitulos(sheet, wb);
			//handler.viewer();
			//PagerBean pager = ;
			int iRow = 2;
			//int ipage = 0;
			/*for (PagerInx page : pager.getPages())
			{
				List conta = HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), page);*/ 
				iRow = creaTabla(sheet, wb, insolvenciasManejador.obtenerReporteInsolvencias(), iRow);
				/*ipage ++;
			}*/
			wb.write(sOStream);
			sOStream.close();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, InsolvenciaXLS.class.getName() + " Error:generaRelacion " + e.getMessage());
			e.printStackTrace();
			baseForm.setForward("PRNTERROR");
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public InsolvenciaService getInsolvenciasManejador() {
		return insolvenciasManejador;
	}

	public void setInsolvenciasManejador(InsolvenciaService insolvenciasManejador) {
		this.insolvenciasManejador = insolvenciasManejador;
	}
}
