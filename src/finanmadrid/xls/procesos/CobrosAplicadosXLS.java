package finanmadrid.xls.procesos;

import java.io.IOException;
import java.util.Date;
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

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.VwCobrosAplicadosExtExtDAO;
import finanmadrid.persistencia.pojo.VwCobrosAplicadosExt;

@SuppressWarnings("unchecked")
public class CobrosAplicadosXLS extends HttpServlet
{
	private static final long serialVersionUID = 1L;

	public CobrosAplicadosXLS() 
	{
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
		res.setHeader("Content-Disposition", "attachment; filename=CobrosAplicados.xls");
		HSSFWorkbook wb = new HSSFWorkbook();
		try {
			HttpSession session = req.getSession(true);
			VwCobrosAplicadosExt vwCobrosAplicadosExt = (VwCobrosAplicadosExt) session.getAttribute("vwCobAplExt");		
			Date fechaIni = (Date) session.getAttribute("fhIni");
			Date fechaFin = (Date) session.getAttribute("fhFin");
			List lstCobros = null;
			if (vwCobrosAplicadosExt!= null){
				VwCobrosAplicadosExtExtDAO vwCobrosApExtExtDAO = new VwCobrosAplicadosExtExtDAO();			
				lstCobros = vwCobrosApExtExtDAO.find(vwCobrosAplicadosExt, Parser.mkDateIni(fechaIni),  Parser.mkDateFin(fechaFin));
			}			
			ServletOutputStream sOStream = res.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Consulta");
			creaTitulo(sheet, wb);
			creaSubTitulos(sheet, wb);
			if (lstCobros != null && lstCobros.size() > 0 )
				creaTabla(sheet, wb, lstCobros);
			wb.write(sOStream);
			sOStream.close();
		} catch (Exception e) {
		}

	}
	
	public void creaTitulo(HSSFSheet sheet, HSSFWorkbook wb) 
	{
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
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
		
		sheet.setColumnWidth(0, (short) (20 * 1000));
		
		HSSFRow row = sheet.createRow((short) 0);
		
		HSSFCell cell = row.createCell( 0);
		cell.setCellStyle(style);
		cell.setCellValue(new HSSFRichTextString("COBROS APLICADOS"));
		
	}	

	public void creaSubTitulos(HSSFSheet sheet, HSSFWorkbook wb) {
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

		sheet.setColumnWidth(0, (short) (5 * 1000));
		sheet.setColumnWidth(1, (short) (4 * 1000));
		sheet.setColumnWidth(2, (short) (5 * 1000));
		sheet.setColumnWidth(3, (short) (10 * 1000));
		sheet.setColumnWidth(4, (short) (7 * 1000));
		sheet.setColumnWidth(5, (short) (3 * 1000));
		sheet.setColumnWidth(6, (short) (4 * 1000));
		sheet.setColumnWidth(7, (short) (4 * 1000));
		sheet.setColumnWidth(8, (short) (4 * 1000));
		sheet.setColumnWidth(9, (short) (4 * 1000));
		sheet.setColumnWidth(10, (short) (4 * 1000));
		sheet.setColumnWidth(11, (short) (4 * 1000));
		sheet.setColumnWidth(12, (short) (4 * 1000));
		sheet.setColumnWidth(13, (short) (4 * 1000));
		
		HSSFRow row = sheet.createRow(1);
		HSSFCell cell = row.createCell( 1);		
		cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("CONTRATO"));
		cell.setCellStyle(style);
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString("FECHA PAGO"));
		cell.setCellStyle(style);
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("FECHA EXIGIBILIDAD"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("CLIENTE"));
		cell.setCellStyle(style);
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("BANCO"));
		cell.setCellStyle(style);
		cell = row.createCell( 5);
		cell.setCellValue(new HSSFRichTextString("RECIBO"));
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString("IMPORTE INGRESADO"));
		cell.setCellStyle(style);
		cell = row.createCell( 7);
		cell.setCellValue(new HSSFRichTextString("AMORTIZACION"));
		cell.setCellStyle(style);
		cell = row.createCell( 8);
		cell.setCellValue(new HSSFRichTextString("INTERES"));
		cell.setCellStyle(style);
		cell = row.createCell( 9);
		cell.setCellValue(new HSSFRichTextString("IVA"));
		cell.setCellStyle(style);
		cell = row.createCell( 10);
		cell.setCellValue(new HSSFRichTextString("TOTAL NOMINAL"));
		cell.setCellStyle(style);
		cell = row.createCell( 11);
		cell.setCellValue(new HSSFRichTextString("INT MORATORIO"));
		cell.setCellStyle(style);
		cell = row.createCell( 12);
		cell.setCellValue(new HSSFRichTextString("IVA INT MORATORIO"));
		cell.setCellStyle(style);
		cell = row.createCell( 13);
		cell.setCellValue(new HSSFRichTextString("TOTAL MORATORIO"));
		cell.setCellStyle(style);
		cell = row.createCell( 14);
	}

	public void creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<VwCobrosAplicadosExt> pagos) {

		int iRow = 2;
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
		for (VwCobrosAplicadosExt datos : pagos) {	
		 
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(datos.getNumeroContrato()));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(Parser.shDate(datos.getFechaCobro())));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(Parser.shDate(datos.getFechaExigibilidad())));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(datos.getNombre() + " " + datos.getPaterno() + " " + datos.getMaterno()));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(new HSSFRichTextString(datos.getBanco()));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(datos.getId().getNumeroRecibo());
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(datos.getImpCobro());
			cell.setCellStyle(style);
			cell = row.createCell( 7);
			cell.setCellValue(datos.getAmortizacion());
			cell.setCellStyle(style);
			cell = row.createCell( 8);
			cell.setCellValue(datos.getInteres());
			cell.setCellStyle(style);
			cell = row.createCell( 9);
			cell.setCellValue(datos.getIva());
			cell.setCellStyle(style);
			cell = row.createCell( 10);
			cell.setCellValue(datos.getImporteNominal());
			cell.setCellStyle(style);
			cell = row.createCell( 11);
			cell.setCellValue(datos.getMoratorios());
			cell.setCellStyle(style);
			cell = row.createCell( 12);
			cell.setCellValue(datos.getIvaMoratorios());
			cell.setCellStyle(style);
			cell = row.createCell( 13);
			cell.setCellValue(datos.getTotalMoratorio());
			
			iRow = iRow +1;			
		}	
		
	}
	
	
}
