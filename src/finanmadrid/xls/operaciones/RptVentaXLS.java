package finanmadrid.xls.operaciones;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.PagerBean;
import hildebrando.framework.util.hql.PagerInx;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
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

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.decora.operaciones.RptVentaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.operaciones.RptsOperacionManejador;
import finanmadrid.persistencia.pojo.SqlRptVenta;
import finanmadrid.persistencia.pojo.SqlRsmVenta;
import finanmadrid.xls.comun.ComunItems;

@SuppressWarnings("unchecked")
public class RptVentaXLS extends HttpServlet
{
	private static final long serialVersionUID = 1L;
	private HSSFCellStyle style;
	private HSSFCellStyle numStyle;
	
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
		generaRelacion(req,res);
	}

	private void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{
		try 
		{
			Date range[] = {null,null};
			range[0] = Parser.mkDate(req.getParameter("fini"));
			range[1] = Parser.mkDate(req.getParameter("ffin"));
			Logger.log(Logger.INFO, getClass().getName() + " generaRelacion");
			res.setContentType("application/vnd.ms-excel");
			res.setHeader("Content-Disposition", "attachment; filename=Coordinaciones.xls");
			HSSFWorkbook wb = new HSSFWorkbook();
			mkStyle(wb);
			ServletOutputStream soStream = res.getOutputStream();
			RptsOperacionManejador handler = new RptsOperacionManejador();
			HashMap<String, Long>sheetMap= new HashMap<String, Long>();
			HSSFSheet sheet = null;
			for(NombreValor central : handler.mkCentrales())
			{
				int irow = 1;
				sheet = null;
				if(sheetMap.containsKey(central.getNombre()))
				{
					sheet = wb.getSheet(central.getNombre());
					irow = sheetMap.get(central.getNombre()).intValue();
				}else{
					sheet = wb.createSheet(central.getNombre());
					ComunItems.mkRowTitles(sheet, wb, handler.mkTitlesSolds(), 0);
				}
				PagerBean pager = handler.mkPgSolds(central.getValor(), range);
				for(PagerInx pg : pager.getPages())
				{
					irow = tableSolds(sheet, (List<SqlRptVenta>) HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), pg), irow);
				}
				sheetMap.put(central.getNombre(), new Long(irow));
			}
			sheet = wb.createSheet("Resumen");
			ComunItems.mkRowTitles(sheet, wb, handler.mkTitlesResume(), 0);
			tableResume(sheet, handler.resumeVenta(range), 1);
			wb.write(soStream);
			soStream.close();
		} catch (Exception e) {
			e.printStackTrace();
			Logger.log(Logger.ERROR, getClass().getName() + " Error:generaRelacion " + e.getMessage());
			try{
				res.sendRedirect("errorPage.jsp");
			} catch (Exception ie){
				Logger.log(Logger.ERROR, getClass().getName() + " Error:sendRedirect " + ie.getMessage());				
			}
		}
	}

	private void mkStyle(HSSFWorkbook wb)
	{
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
		font.setFontName("Arial");
		
		style = wb.createCellStyle();
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);
		
		numStyle = wb.createCellStyle();
		numStyle.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		numStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		numStyle.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		numStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		numStyle.setBorderRight(HSSFCellStyle.BORDER_NONE);
		numStyle.setRightBorderColor(HSSFColor.BLACK.index);
		numStyle.setBorderTop(HSSFCellStyle.BORDER_NONE);
		numStyle.setTopBorderColor(HSSFColor.BLACK.index);
		numStyle.setFont(font);
		numStyle.setDataFormat(wb.createDataFormat().getFormat("###,###,##0.00"));
	}

	private int tableResume(HSSFSheet sheet, List<SqlRsmVenta> stsc, int irow)
	{
		HSSFRow row = null;
		HSSFCell cell = null;
		for(SqlRsmVenta srv : stsc)
		{
			if(srv == null)
				continue;
			row = sheet.createRow(irow);
			cell = row.createCell((int) 0);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getCoordina(srv)));
			cell.setCellStyle(style);
			cell = row.createCell((int) 1);
			cell.setCellValue(RptVentaDeco.getMontoFinanciado(srv));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 2);
			cell.setCellValue(RptVentaDeco.getOperaciones(srv));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 3);
			cell.setCellValue(RptVentaDeco.getTasa(srv));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 4);
			cell.setCellValue(RptVentaDeco.getPlazo(srv));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 5);
			cell.setCellValue((srv.getPorcentajeEnganche()==null)?0.0:srv.getPorcentajeEnganche()*100);
			cell.setCellStyle(numStyle);
			irow++;
		}
		return irow;
	}
	
	private int tableSolds(HSSFSheet sheet, List<SqlRptVenta> stsc, int irow) 
	{
		HSSFRow row = null;
		HSSFCell cell = null;
		for(SqlRptVenta stc : stsc)
		{
			if(stc == null)
				continue;
			row = sheet.createRow(irow);
			cell = row.createCell((int) 0);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getFechaActivacion(stc)));
			cell.setCellStyle(style);
			cell = row.createCell((int) 1);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getContrato(stc)));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 2);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getCliente(stc)));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 3);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getPrescriptor(stc)));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 4);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getTipoAseguradora(stc)));
			cell.setCellStyle(style);
			cell = row.createCell((int) 5);
			cell.setCellValue(RptVentaDeco.getMontoFinanciado(stc));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 6);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getAsesor(stc)));
			cell.setCellStyle(style);
			cell = row.createCell((int) 7);
			cell.setCellValue(RptVentaDeco.getTasa(stc));
			cell.setCellStyle(style);
			cell = row.createCell((int) 8);
			cell.setCellValue(RptVentaDeco.getPlazo(stc));
			cell.setCellStyle(style);
			cell = row.createCell((int) 9);
			cell.setCellValue(((stc.getCotizaciones().getEnganche()/stc.getCotizaciones().getValorVehiculo())*100));
			cell.setCellStyle(numStyle);
			cell = row.createCell((int) 10);
			cell.setCellValue(new HSSFRichTextString(RptVentaDeco.getProveedor(stc)));
			cell.setCellStyle(style);
			
			cell = row.createCell((int) 11);
			cell.setCellValue(new HSSFRichTextString(stc.getId().getOperaciones().getProspectoOperaciones().getNombreAseguradora()==null?"":stc.getId().getOperaciones().getProspectoOperaciones().getNombreAseguradora()));
			cell.setCellStyle(style);
			cell = row.createCell((int) 12);
			cell.setCellValue(new HSSFRichTextString(stc.getId().getOperaciones().getProspectoOperaciones().getNombrePaquete()==null?"":stc.getId().getOperaciones().getProspectoOperaciones().getNombrePaquete()));
			cell.setCellStyle(style);
			cell = row.createCell((int) 13);
			cell.setCellValue(new HSSFRichTextString(stc.getId().getOperaciones().getProspectoOperaciones().getFmatfTCatTipoBroker().getDescripcion()==null?"":stc.getId().getOperaciones().getProspectoOperaciones().getFmatfTCatTipoBroker().getDescripcion()));
			cell.setCellStyle(style);
			cell = row.createCell((int) 14);
			cell.setCellValue(new HSSFRichTextString(stc.getCotizaciones()==null?"":stc.getCotizaciones().getEjecutivoC()));
			cell.setCellStyle(style);
			
			cell = row.createCell((int) 15);
			cell.setCellValue(new HSSFRichTextString(stc.getCotizaciones()==null?"":stc.getCotizaciones().getSucursalCi()));
			cell.setCellStyle(style);
			cell = row.createCell((int) 16);
			cell.setCellValue(new HSSFRichTextString(stc.getCotizaciones()==null?"":stc.getCotizaciones().getRegionalCi()));
			cell.setCellStyle(style);

			irow++;
		}
		return irow;
	}
}
