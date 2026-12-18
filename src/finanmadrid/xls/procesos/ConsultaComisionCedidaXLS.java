package finanmadrid.xls.procesos;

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

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.comisiones.ConsultaComisionesManejador;
import finanmadrid.forms.comision.ConsultaComisionesForm;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaComisiones;

@SuppressWarnings("unchecked")
public class ConsultaComisionCedidaXLS extends HttpServlet 
{
	private static final long serialVersionUID = 1L;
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
		try 
		{
			HttpSession session = req.getSession(true);
			if(session.getAttribute("xlsFComCed") == null || !(session.getAttribute("xlsFComCed") instanceof ConsultaComisionesForm))
			{
				res.sendRedirect("errorPage.jsp");
				return;
			}
			
			ConsultaComisionesManejador handler = new ConsultaComisionesManejador();
			ConsultaComisionesForm bean= (ConsultaComisionesForm) session.getAttribute("xlsFComCed");
			session.removeAttribute("xlsFComCed");
			
			PagerBean pager = handler.rptPages(vaciaDatosBusqueda(bean), Parser.mkDate(bean.getTxtFechaInicio()), Parser.mkDate(bean.getTxtFechaFin()));

			String fileName = "ConsultaComCedida";
			res.setContentType("application/vnd.ms-excel");
			res.setHeader("Content-Disposition", "attachment; filename=" + fileName + ".xls");
			HSSFWorkbook wb = new HSSFWorkbook();
			ServletOutputStream sOStream = res.getOutputStream();
			HSSFSheet sheet = wb.createSheet("Consulta Comision Cedida");
			creaTitulos(sheet, wb, fileName);
			int iRow = 2;
			int ipage = 0;
			for (PagerInx page : pager.getPages())
			{	
				List<VwConsultaComisiones> comisiones = (List<VwConsultaComisiones>) HqlFactory.contentPage(HibernateSessionFactory.getSession(), pager.getHql(), page);
				iRow = creaTabla(sheet, wb, comisiones, iRow);
				ipage ++;
			}
			wb.write(sOStream);
			sOStream.close();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, ConsultaComisionCedidaXLS.class.getName() + " Error " + e.getMessage());
			try {
				res.sendRedirect("errorPage.jsp");
			} catch (Exception ie){
				Logger.log(Logger.ERROR, ConsultaComisionCedidaXLS.class.getName() + " Error " + ie.getMessage());				
			}
		}
	}
	
		
	public void creaTitulos(HSSFSheet sheet, HSSFWorkbook wb, String fileName) 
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
		cell.setCellValue(new HSSFRichTextString(fileName));
		cell.setCellStyle(style);
		
		row = sheet.createRow((short) 1);
		cell = row.createCell( 0);
		cell.setCellValue(new HSSFRichTextString("Contrato"));
		cell.setCellStyle(style);
		cell = row.createCell( 1);
		cell.setCellValue(new HSSFRichTextString("Nombre de Cliente"));
		cell.setCellStyle(style);
		cell = row.createCell( 2);
		cell.setCellValue(new HSSFRichTextString("Asesor"));
		cell.setCellStyle(style);
		cell = row.createCell( 3);
		cell.setCellValue(new HSSFRichTextString("Prescriptor"));
		cell.setCellStyle(style); 
		cell = row.createCell( 4);
		cell.setCellValue(new HSSFRichTextString("Fecha Activacion"));
		cell.setCellStyle(style);
		cell = row.createCell( 5);
		cell.setCellValue(new HSSFRichTextString("Importe Financiado"));
		cell.setCellStyle(style);
		cell = row.createCell( 6);
		cell.setCellValue(new HSSFRichTextString("Comisión Inicial"));
		cell.setCellStyle(style);
		cell = row.createCell( 7);
		cell.setCellValue(new HSSFRichTextString("Comision Actual"));
		cell.setCellStyle(style);
		cell = row.createCell( 8);
		cell.setCellValue(new HSSFRichTextString("Importe Pagado"));
		cell.setCellStyle(style);
	}

	public int creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<VwConsultaComisiones> comis, int iRow) 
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
		for(VwConsultaComisiones cedida : comis)
		{
			if(cedida == null)
				continue;
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);
			cell.setCellValue(new HSSFRichTextString(cedida.getOperaciones() != null && cedida.getOperaciones().getNumeroContrato() != null ?
				cedida.getOperaciones().getNumeroContrato(): ""));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(Decora.getFullName(cedida.getVwClientesProspecto())));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(new HSSFRichTextString(Decora.getFullName(cedida.getDatosPerNiveles2())));
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(new HSSFRichTextString(Decora.getFullName(cedida.getDatosPerNiveles3())));
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue(new HSSFRichTextString(cedida.getOperaciones() != null ? 
				Parser.shDate(cedida.getOperaciones().getFechaActivacion()) : ""));
			cell.setCellStyle(style);
			cell = row.createCell( 5);
			cell.setCellValue(cedida.getVwMontoFinanciado() != null &&  cedida.getVwMontoFinanciado().getMonto() != null ? 
				cedida.getVwMontoFinanciado().getMonto() : 0);
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(cedida.getComisionInicial() != null ? cedida.getComisionInicial() : 0);
			cell.setCellStyle(style);
			cell = row.createCell( 7);
			cell.setCellValue(cedida.getComisionActual() != null ? cedida.getComisionActual() : 0);
			cell.setCellStyle(style);
			cell = row.createCell( 8);
			cell.setCellValue(cedida.getVwComisionPagado() != null ? cedida.getVwComisionPagado().getImportePagado() : 0);
			cell.setCellStyle(style);
			iRow = iRow +1;			
		}
		return iRow;
	}	
	
	private VwConsultaComisiones vaciaDatosBusqueda(ConsultaComisionesForm forma) {
		VwConsultaComisiones vc = new VwConsultaComisiones();
		vc.setOperaciones(new Operaciones());
		if (Parser.isCad(forma.getTxtContrato())) // Numero de Contrato
			vc.getOperaciones().setNumeroContrato(forma.getTxtContrato());
		vc.setVwClientesProspecto(new VwClientesProspecto());

		if (Parser.isCad(forma.getTxtRfcC())) // RFC Cliente
			vc.getVwClientesProspecto().setRfc(forma.getTxtRfcC());
		if (Parser.isCad(forma.getTxtNombreC())) // Nombre Cliente
			vc.getVwClientesProspecto().setNombre(forma.getTxtNombreC());
		if (Parser.isCad(forma.getTxtPaternoC())) // Paterno Cliente
			vc.getVwClientesProspecto().setPaterno(forma.getTxtPaternoC());
		if (Parser.isCad(forma.getTxtMaternoC())) // Materno Cliente
			vc.getVwClientesProspecto().setMaterno(forma.getTxtMaternoC());

		vc.setDatosPerNiveles2(new DatosPerNiveles());
		if (Parser.isCad(forma.getTxtRfcA())) // RFC Asesor
			vc.getDatosPerNiveles2().setRfc(forma.getTxtRfcA());
		if (Parser.isCad(forma.getTxtNombreA())) // Nombre Asesor
			vc.getDatosPerNiveles2().setNombre(forma.getTxtNombreA());
		if (Parser.isCad(forma.getTxtPaternoA())) // Paterno Asesor
			vc.getDatosPerNiveles2().setPaterno(forma.getTxtPaternoA());
		if (Parser.isCad(forma.getTxtMaternoA())) // Materno Asesor
			vc.getDatosPerNiveles2().setMaterno(forma.getTxtMaternoA());

		vc.setDatosPerNiveles3(new DatosPerNiveles());
		if (Parser.isCad(forma.getTxtRfcP())) // RFC Asesor
			vc.getDatosPerNiveles3().setRfc(forma.getTxtRfcP());
		if (Parser.isCad(forma.getTxtNombreP())) // Nombre Asesor
			vc.getDatosPerNiveles3().setNombre(forma.getTxtNombreP());
		if (Parser.isCad(forma.getTxtPaternoP())) // Paterno Asesor
			vc.getDatosPerNiveles3().setPaterno(forma.getTxtPaternoP());
		if (Parser.isCad(forma.getTxtMaternoP())) // Materno Asesor
			vc.getDatosPerNiveles3().setMaterno(forma.getTxtMaternoP());

		return vc;
	}
}
