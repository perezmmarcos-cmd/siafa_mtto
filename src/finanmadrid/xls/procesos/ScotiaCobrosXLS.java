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
import finanmadrid.beans.procesos.cobros.DomiciliadoBean;
import finanmadrid.dominio.cobros.CargaCobrosManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;


public class ScotiaCobrosXLS extends SiafaBaseAction {
	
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
		
		
		HSSFRow row = sheet.createRow(0);
		HSSFCell cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("APLICACION DOMICILIACION SCOTIABANK"));
		cell.setCellStyle(style);
		
		row = sheet.createRow(1);
		
		cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("FECHA LIQUIDACION"));
		cell.setCellStyle(style);
		
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString("REFERENCIA"));
		cell.setCellStyle(style);
		
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("CLIENTE"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("IMPORTE"));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("CAUSA DEVOLUCION"));
		cell.setCellStyle(style); 
		cell = row.createCell( 5);
		cell.setCellValue(new HSSFRichTextString("DESCRIPCION DEVOLUCION"));
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString("CLAVE TIPO CUENTA"));
		cell.setCellStyle(style);
		cell = row.createCell( 7);
		cell.setCellValue(new HSSFRichTextString("NUMERO BANCO"));
		cell.setCellStyle(style);
		cell = row.createCell( 8);
		cell.setCellValue(new HSSFRichTextString("CLABE"));
		cell.setCellStyle(style);
		 
		 
		cell = row.createCell( 14);
		cell.setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		cell.setCellStyle(style);
	}
	
	
	public int creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<DomiciliadoBean> cobros, int iRow) {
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
		for(DomiciliadoBean cobroDom : cobros)
		{
			if(cobroDom == null) 
				continue;
			row = sheet.createRow(iRow);
			
			cell = row.createCell( 0);			
			cell.setCellValue(new HSSFRichTextString(cobroDom.getFechaLiquidacion() ) );
			cell.setCellStyle(style);
			
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(cobroDom.getReferenciaUnica()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(cobroDom.getNombre() + " "+ cobroDom.getPaterno() + " " + cobroDom.getMaterno()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(cobroDom.getImporte()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 4);
			cell.setCellValue(new HSSFRichTextString( cobroDom.getCveDevolucion()) );
			cell.setCellStyle(style);
			
			cell = row.createCell( 5);
			cell.setCellValue(new HSSFRichTextString( cobroDom.getDescDevolucion()) );
			cell.setCellStyle(style);
			
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString(cobroDom.getCveTipoCta()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 7);
			cell.setCellValue(new HSSFRichTextString(cobroDom.getIdBanco()));
			cell.setCellStyle(style);
			
			cell = row.createCell( 8);
			cell.setCellValue(new HSSFRichTextString(cobroDom.getNumCuenta() ) );
			cell.setCellStyle(style);			
			
			iRow = iRow +1;
		}
		return iRow;
	}
	

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		String fileName = "DOMSCOTIAMAYO21_8";
		CargaCobrosManejador manejador = new CargaCobrosManejador();
		try 
		{
			Logger.log(Logger.INFO, ScotiaCobrosXLS.class.getName() + " generaRelacion" );
			response.setContentType("application/vnd.ms-excel");
			response.setHeader("Content-Disposition", "attachment; filename=" + fileName + ".xls");
			HSSFWorkbook wb = new HSSFWorkbook();
			ServletOutputStream sOStream = response.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Cobros Domiciliados ScotiaBank");
			creaTitulos(sheet, wb);
		 
			int iRow = 2;			 
				iRow = creaTabla(sheet, wb, manejador.getCobrosDomScotia(fileName + ".txt"), iRow);
			 
			wb.write(sOStream);
			sOStream.close();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, InsolvenciaXLS.class.getName() + " Error:generaRelacion " + e.getMessage());
			e.printStackTrace();
			baseForm.setForward("PRNTERROR");
		}
		
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}
	
	

}
