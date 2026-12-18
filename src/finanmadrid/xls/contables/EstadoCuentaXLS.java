package finanmadrid.xls.contables;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.consulta.expediente.ReporteBean;
import finanmadrid.comun.dominio.decora.DetalleDeco;
import finanmadrid.comun.dominio.decora.EdoCuentaDeco;
import finanmadrid.comun.dominio.decora.MovtoECDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.dominio.consultas.EstadoCuentaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuenta;
import finanmadrid.xls.comun.ComunItems;

public class EstadoCuentaXLS extends SiafaBaseAction
{
	private EstadoCuentaService estadoCuentaManejador;
	private static final long serialVersionUID = 1L;
	private HSSFCellStyle style;
	private HSSFCellStyle numStyle;
	private HSSFCellStyle dtStyle;
	private HSSFCellStyle titleStyle;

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
		
		dtStyle = wb.createCellStyle();
		dtStyle.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		dtStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		dtStyle.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		dtStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		dtStyle.setBorderRight(HSSFCellStyle.BORDER_NONE);
		dtStyle.setRightBorderColor(HSSFColor.BLACK.index);
		dtStyle.setBorderTop(HSSFCellStyle.BORDER_NONE);
		dtStyle.setTopBorderColor(HSSFColor.BLACK.index);
		dtStyle.setFont(font);
		dtStyle.setDataFormat(wb.createDataFormat().getFormat("dd/mm/yyyy"));
		
		titleStyle = ComunItems.stylerTitle(wb.createCellStyle(), wb.createFont());
	}
	private int tableCondActual(HSSFSheet sheet, ReporteBean bean, int irow) throws Exception
	{
    	if(bean == null)
    		throw new FinanMadridException();
    	HSSFRow row = sheet.createRow(irow++);
    	int col = 0;
    	ComunItems.mkCelda(row, "Condiciones Actuales", (short) col++, titleStyle);
		row = sheet.createRow(irow++);
		
		col = 0;
		ComunItems.mkCelda(row, "Mensualidad", (short) col++, titleStyle);
		ComunItems.mkCelda(row, DetalleDeco.getMensualVigente(bean.getDetail()), (short) col++, numStyle);
		ComunItems.mkCelda(row, "Estatus", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getStatus(bean), (short) col++, style);
		ComunItems.mkCelda(row, EdoCuentaDeco.getTitleDomicilia(bean), (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getDomicilia(bean), (short) col++, style);
		ComunItems.mkCelda(row, "Fecha Contrato Actual", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getFinContra(bean, EdoCuentaDeco.ACTUAL), (short) col++, dtStyle);
		ComunItems.mkCelda(row, "CAT", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getCat(bean, EdoCuentaDeco.ACTUAL), (short) col++, numStyle);

		row = sheet.createRow(irow++);
		col = 1;
		ComunItems.mkCelda(row, "Capital", (short) col++, titleStyle);
		ComunItems.mkCelda(row, "Interes", (short) col++, titleStyle);
		ComunItems.mkCelda(row, "IVA", (short) col++, titleStyle);
		
		row = sheet.createRow(irow++);
		col = 0;
		ComunItems.mkCelda(row, "Pendiente Vencido", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getVencidoAmortiza(bean), (short) col++, numStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getVencidoInteres(bean), (short) col++, numStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getVencidoIva(bean), (short) col++, numStyle);
		
		row = sheet.createRow(irow++);
		col = 0;
		ComunItems.mkCelda(row, "Pendiente No Vencido", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getPendienteNoVence(bean), (short) col++, numStyle);

		row = sheet.createRow(irow++);
		col = 0;
		ComunItems.mkCelda(row, "Pendiente", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getPendiente(bean), (short) col++, numStyle);
				
    	return irow;
	}

	private int tableCondInicial(HSSFSheet sheet, ReporteBean bean, int irow) throws Exception
	{
    	if(bean == null)
    		throw new FinanMadridException();
    	
    	HSSFRow row = sheet.createRow(irow++);
    	int col = 0;
    	ComunItems.mkCelda(row, "Condiciones Iniciales", (short) col++, titleStyle);

    	row = sheet.createRow(irow++);
		col = 0;
		ComunItems.mkCelda(row, "Importe Concedido", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getMontoFinan(bean), (short) col++, numStyle);
		ComunItems.mkCelda(row, "Moneda", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getMoneda(bean, EdoCuentaDeco.INICIAL), (short) col++, style);
		ComunItems.mkCelda(row, "Plazo", (short) col++, titleStyle);
		ComunItems.mkCelda(row, bean.getDetail().getPlazoActual(), (short) col++, style);
		ComunItems.mkCelda(row, "Comision Apertura", (short) col++, titleStyle);
		ComunItems.mkCelda(row, bean.getOpera().getMontoAcc(AccesoriosFinanciados.COMISION_APERTURA), (short) col++, numStyle);
		ComunItems.mkCelda(row, "Comision Cedida", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getComCed(bean, EdoCuentaDeco.INICIAL), (short) col++, numStyle);

		row = sheet.createRow(irow++);
		col = 0;
		ComunItems.mkCelda(row, "Mensualidad", (short) col++, titleStyle);
		ComunItems.mkCelda(row, DetalleDeco.getMensualContrato(bean.getOpera()), (short) col++, numStyle);
		ComunItems.mkCelda(row, "Periodicidad", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getFrecuencia(bean, EdoCuentaDeco.INICIAL), (short) col++, style);
		ComunItems.mkCelda(row, "Sistema Amortizacion", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getTpAmortiza(bean, EdoCuentaDeco.INICIAL), (short) col++, style);
		ComunItems.mkCelda(row, "Fecha Contrato Inicial", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getFinContra(bean, EdoCuentaDeco.INICIAL), (short) col++, dtStyle);
		
		return irow;
	}
	private int tableContra(HSSFSheet sheet, ReporteBean bean, int irow) throws Exception
	{
    	if(bean == null)
    		throw new FinanMadridException();
    	HSSFRow row = sheet.createRow(irow++);
    	int col = 0;
    	ComunItems.mkCelda(row, "Contrato", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getContrato(bean), (short) col++, style);
		ComunItems.mkCelda(row, "Fecha Firma", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getFechaFirma(bean), (short) col++, dtStyle);
		ComunItems.mkCelda(row, "Tasa", (short) col++, titleStyle);
		ComunItems.mkCelda(row, DetalleDeco.getTasa(bean.getOpera()), (short) col++, style);
		
		row = sheet.createRow(irow++);
		
		col = 0;
		ComunItems.mkCelda(row, "R.F.C.", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getRFC(bean), (short) col++, style);
		ComunItems.mkCelda(row, "Cliente", (short) col++, titleStyle);
		ComunItems.mkCelda(row, EdoCuentaDeco.getCliente(bean), (short) col++, style);
		return irow;
	}

	private int fillTable(HSSFSheet sheet, List<FmatfTEstadoCuenta>movtos, int irow)
	{
		HSSFRow row;
		for(FmatfTEstadoCuenta movto : movtos)
		{	
			row = sheet.createRow(irow);
			int col = 0;
			ComunItems.mkCelda(row, MovtoECDeco.getDateValor(movto), (short) col++, dtStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getDate(movto), (short) col++, dtStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getPerson(movto), (short) col++, style);
			ComunItems.mkCelda(row, MovtoECDeco.getMovimiento(movto), (short) col++, style);
			ComunItems.mkCelda(row, MovtoECDeco.getRecibo(movto), (short) col++, style);
			ComunItems.mkCelda(row, MovtoECDeco.getActua(movto), (short) col++, style);
			ComunItems.mkCelda(row, MovtoECDeco.getDesc(movto), (short) col++, style);
			ComunItems.mkCelda(row, MovtoECDeco.getCapital(movto), (short) col++, numStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getInteres(movto), (short) col++, numStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getIva(movto), (short) col++, numStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getMoratorio(movto), (short) col++, numStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getMonto(movto), (short) col++, numStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getNoVence(movto), (short) col++, numStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getVencido(movto), (short) col++, numStyle);
			ComunItems.mkCelda(row, MovtoECDeco.getContrato(movto), (short) col++, numStyle);
			irow++;
		}
		return irow;
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
		
		String conjuntoFecha =  request.getParameter("conjuntoFecha");
		String conjuntoIdOper =  request.getParameter("conjuntoIdOper");
		ReporteBean bean = null;
		if(conjuntoFecha == null  ){
			if(conjuntoIdOper == null){
				bean = estadoCuentaManejador.cargar(Parser.mkLong(request.getParameter("idProsOper")));
			}
		}else if(conjuntoFecha != null){
			bean = estadoCuentaManejador.cargarReverso(10233L,conjuntoFecha,conjuntoIdOper);
	   }
    	
    	
    	response.setContentType("application/vnd.ms-excel");
    	response.setHeader("Content-Disposition", "attachment; filename=EstadoCuenta.xls");

		HSSFWorkbook wb = new HSSFWorkbook();
		try 
		{
			mkStyle(wb);
			HSSFSheet sheet = wb.createSheet("ESTADO DE CUENTA");
			int irow = 0;
			ComunItems.mkCelda(sheet.createRow(irow++), "ESTADO DE CUENTA", (short) 0, titleStyle);
			irow = tableContra(sheet, bean, irow++);
			irow = tableCondInicial(sheet, bean, irow++);
			irow = tableCondActual(sheet, bean, irow++);
			ComunItems.mkRowTitles(sheet, wb, estadoCuentaManejador.titlesMovtos(), irow++);
			irow = fillTable(sheet, bean.getMovtos(), irow++);
			wb.write(response.getOutputStream());
			response.getOutputStream().close();
			baseForm.setForward(null);
		} catch (Exception e) {
			baseForm.setForward("PRNTERROR");
			e.printStackTrace();
		}	
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception 
	{
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception 
	{
		
	}
	public EstadoCuentaService getEstadoCuentaManejador() {
		return estadoCuentaManejador;
	}
	public void setEstadoCuentaManejador(EstadoCuentaService estadoCuentaManejador) {
		this.estadoCuentaManejador = estadoCuentaManejador;
	}
}
