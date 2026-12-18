package finanmadrid.pdf.documentos.reportes;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EstadoCuentaPDF extends HttpServlet
{
	private static final long serialVersionUID = 1L;
	//private Font tp, tt, dt;//, dtm; //titulo principal, titulo, dato, dato movto 
	   /**
	  * Descripción: Método que inicializa las fuentes necesarias para la Poliza
	  * @return
	  *   */
	/*private void creaFuentes() throws Exception 
	{
		tp = FontFactory.getFont(FontFactory.HELVETICA, 13, Font.BOLD, new Color(0x00, 0x00, 0x00));
		tt = FontFactory.getFont(FontFactory.COURIER, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
		dt = FontFactory.getFont(FontFactory.COURIER, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
		//dtm = FontFactory.getFont(FontFactory.COURIER, 5, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	}

	  /**
	   * Direcciona a el metodo doPost
	   *
	   * @param _req HttpServletRequest
	   * @param _res HttpServletResponse
	   * @throws ServletException
	   * @throws IOException
	   */
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
	    /* Direcciona a el metodo doPos */
		doPost(req, res);
	}

	  /**
	   * @param _req HttpServletRequest
	   * @param _res HttpServletResponse
	   * @throws ServletException
	   * @throws IOException
	   */
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		//req.getContextPath();
	    generaRelacion(req, res);
	}
	/*
	private Paragraph mkTitle()
	{
		Paragraph para = new Paragraph(new Phrase("ESTADO DE CUENTA",tp));
		para.setAlignment(Element.ALIGN_CENTER);
		return  para;
	}
/*	
	private Table tbContra(EstadoCuentaBean bean) throws Exception
	{
    	Table table = new Table(4);
    	int widths[] = {25,25,25,25 };
    	Cell cell;
    	table.setPadding(0);
    	table.setSpacing(0);
    	table.setBorderWidth(0);
    	table.setWidths(widths);
    	table.setWidth(100);
    	if(bean == null)
    		return table;
    	cell=new Cell(new Phrase("Contrato", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getContrato(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Fecha", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(Parser.shDate(), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("R.F.C.", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getRFC(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Cliente", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getCliente(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	return table;
	}

	private Table tbCini(EstadoCuentaBean bean) throws Exception
	{
    	Table table = new Table(6);
    	int widths[] = { 15,15,15,15,15,15 };
    	Cell cell;
    	table.setPadding(0);
    	table.setSpacing(0);
    	table.setBorderWidth(0);
    	table.setWidths(widths);
    	table.setWidth(100);
    	cell=new Cell(new Phrase("Condiciones Iniciales", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setColspan(6);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Importe Concedido", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(Parser.toFmtMoneda(EdoCuentaDeco.getMontoFinan(bean)), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Sistema Amortizacion", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getTpAmortiza(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Comision Apertura", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getComAper(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Tipo Interes", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getTasa(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Cuota", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getMensual(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Comision Cedida", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getComCed(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Plazo", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getPlazo(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Periodicidad", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getPeriod(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Fecha Contrato Fin ", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getFinContra(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Moneda Contrato", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getMoneda(bean, EdoCuentaDeco.INICIAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	return table;
	}
	/*
	private Table initTlMovtos() throws Exception //titles
	{
		Table table = new Table(17);
    	int widths[] = { 6,4,4,4,4,5,6,6,6,6,6,6,6,6,6,7,6 };
    	Cell cell;
    	table.setPadding(1);
    	table.setSpacing(0);
    	table.setBorderWidth(0);
    	table.setWidths(widths);
    	table.setWidth(100);

    	cell=new Cell(new Phrase("Fecha Operacion", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Fecha Valor", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Puesto Tecleo", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Tipo Movimiento", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Recibo", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Cuenta Actuacion", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Descripcion", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Importe Capital", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Importe Interes", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("IVA Interes", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Importe Comisiones", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Interes Moratorio", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("IVA Moratorio", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	cell=new Cell(new Phrase("Importe Demora", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
     	cell=new Cell(new Phrase("Importe Total", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
   
     	cell=new Cell(new Phrase("Saldo Capital No Vencido", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
   
     	cell=new Cell(new Phrase("Saldo Capital Vencido", tt));
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setBackgroundColor(Color.DARK_GRAY);
    	table.addCell(cell);
    	
    	return table;
	}
	/*
	private void abonaSaldos(Table table, List<SaldoAbonautoBean> saldos, int i) throws Exception
	{
		for(SaldoAbonautoBean saldo : saldos)
		{
			if(saldo == null)
				continue;
			Cell cell;
         	cell=new Cell(new Phrase(MovtoECDeco.getDtConta(saldo), dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase(saldo.getMovto(), dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase(MovtoECDeco.getCuentaConta(saldo), dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
        	cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
        	cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase(MovtoECDeco.getMonto(saldo), dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm));
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	cell=new Cell(new Phrase("", dtm)); //Saldo Capital Vencido
            cell.setBorderWidth(0.0f);
        	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	if(i%2 == 0) cell.setBackgroundColor(Color.LIGHT_GRAY);
        	table.addCell(cell);
        	i++;
		}
	}
	private Table tbCactual(EstadoCuentaBean bean) throws Exception
	{
    	Table table = new Table(6);
    	int widths[] = { 15,15,15,15,15,15 };
    	Cell cell;
    	table.setPadding(0);
    	table.setSpacing(0);
    	table.setBorderWidth(0);
    	table.setWidths(widths);
    	table.setWidth(100);

    	cell=new Cell(new Phrase("Condiciones Actuales", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	cell.setColspan(6);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Tipo Interes Cobro", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getTasa(bean, EdoCuentaDeco.ACTUAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Pendiente Total", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getPendiente(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Fecha Fin Contrato", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getFinContra(bean, EdoCuentaDeco.ACTUAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Condicion Actual", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getCondicion(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Pendiente No Vencido", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getPendienteNoVence(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Cuota", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getMensual(bean, EdoCuentaDeco.ACTUAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Tipo Interes", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getTasa(bean, EdoCuentaDeco.ACTUAL), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Estatus", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getStatus(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase("Cuenta Domiciliacion", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getCtaDomicilia(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	cell=new Cell(new Phrase("Fecha Ultimo Cambio Estatus", tt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);
    	cell=new Cell(new Phrase(EdoCuentaDeco.getUltStatus(bean), dt));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	table.addCell(cell);

    	return table;
	}
*/
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{/*no released
	    try 
	    {
			creaFuentes();
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	EstadoCuentaManejador handler = new EstadoCuentaManejador();
	    	EstadoCuentaBean bean = handler.cargar(Parser.mkLong(req.getParameter("idProsOper")));
	    	PdfWriter.getInstance(document, baos);
	    	document.open();
	    	ComunItems.ponLogo(document, req);
	    	document.newPage();
	    	document.add(mkTitle());
	    	document.add(tbContra(bean));
	    	document.add(tbCini(bean));
	    	document.add(tbCactual(bean));
	    	//tbMovtos(document,bean);
	    	if (document!=null)
	    		document.close(); 
    		res.setContentType("application/pdf");
    		res.setContentLength(baos.size());
    		ServletOutputStream out = res.getOutputStream();
    		baos.writeTo(out);
    		out.flush();
	    } catch (Exception ie) {
	    	Logger.log(Logger.ERROR, EstadoCuentaPDF.class.getName() + " Error:generaRelacion " + ie.getMessage());
	    	ie.printStackTrace();
	    	try{
	    		res.sendRedirect("errorPage.jsp");
	    	}catch(Exception e){
	    		Logger.log(Logger.ERROR, EstadoCuentaPDF.class.getName() + " Error:Redirect " + e.getMessage());
	    	}
	    }*/
	}
}
