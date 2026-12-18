package finanmadrid.xls.cobranza;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.PagerBean;
import hildebrando.framework.util.hql.PagerInx;

import java.io.IOException;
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
import org.fmm.dao.HibernateSessionFactory;

import finanmadrid.comun.dominio.decora.AccionDeco;
import finanmadrid.dominio.cobranza.SegCobraManejador;
import finanmadrid.persistencia.pojo.SqlSiguePendiente;
import finanmadrid.xls.comun.ComunItems;

@SuppressWarnings("unchecked")
public class PendAccCobraXLS extends HttpServlet
{
	private SegCobraManejador handler =new SegCobraManejador();
	//private CobranzaRptService cobranzaRptManejador;
	private static final long serialVersionUID = 1L;
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		doPost(req, res);
	}
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		HttpSession session = req.getSession(true);
		if(session.getAttribute("ctUsr") == null)
		{
			res.sendRedirect("errorPage.jsp");
			return;
		}
		generaRelacion(res);
	}
		
	public void generaRelacion(HttpServletResponse res) 
	{
		try 
		{
			res.setContentType("application/vnd.ms-excel");
			res.setHeader("Content-Disposition", "attachment; filename=PendAccionesCobranza.xls");
			HSSFWorkbook wb = new HSSFWorkbook();
			//handler = SegCobraManejador.getSegCobraManejador();
			ServletOutputStream sOStream = res.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Acciones Pendientes Cobranza");
			ComunItems.mkRowTitles(sheet, wb, handler.getTitlesPendAccCobra(), 0);//creaTitulos(sheet, wb);
			//ComunItems.mkRowTitles(sheet, wb, cobranzaRptManejador.getTitlesPendAccCobra(), 0);//creaTitulos(sheet, wb);
			PagerBean pager = handler.pendAccCobra();
			int iRow = 1;
			int ipage = 0;
			for (PagerInx page : pager.getPages())
			{
				List<SqlSiguePendiente> conta = (List<SqlSiguePendiente>) HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), page); 
				iRow = mkTable(sheet, wb, conta, iRow);
				ipage ++;
			}
			wb.write(sOStream);
			sOStream.close();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, PendAccCobraXLS.class.getName() + " Error:generaRelacion " + e.getMessage());
			//e.printStackTrace();
			try{
				res.sendRedirect("errorPage.jsp");
			} catch (Exception ie){
				Logger.log(Logger.ERROR, PendAccCobraXLS.class.getName() + " Error:generaRelacion " + ie.getMessage());				
			}
		}
	}
	
	private int mkTable(HSSFSheet sheet, HSSFWorkbook wb, List<SqlSiguePendiente> accs, int iRow) 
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
		for(SqlSiguePendiente acc : accs)
		{
			if(acc == null)
				continue;
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getContrato(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getCliente(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getCarte(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getEmpreCarte(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getUser(acc)));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(new HSSFRichTextString(AccionDeco.getFechaGestion(acc)));
			cell.setCellStyle(style);
			iRow = iRow +1;
		}
		return iRow;
	}	
}
