package finanmadrid.pdf.pagare;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.lowagie.text.Cell;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import edu.emory.mathcs.backport.java.util.Collections;
import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivacionCenterService;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtBitMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.ConversionNumeroALetra;

public class PagarePDF extends SiafaAction {
	ActivacionRecaService activacionRecaManejador; 
	private ActivacionCenterService activaManejador;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	private AmortizacionService amortizacionManejador;
	
	private Font a10, a10n, a10ns, c6n, fbr, a8n, pagina,A9n;
	private boolean saltos = true;
	
	/**
	 * crea fuentes
	 * @param oper
	 * @throws FinanMadridException
	 */
	public void creaFuentes(OperacionBean oper) throws FinanMadridException{
		try 
		{
			int szs[] = {8, 8, 8, 8, 8, 8};
			if(oper.getSol().getOperBean().getExtPays().size() > 9)
			{
				saltos = false;
				for(int i =0; i < (szs.length - 2); i++)
				{	
					szs[i]-= 1; 
				}
				szs[5] = 7; 
			}
			pagina = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			a10 = FontFactory.getFont(FontFactory.HELVETICA, szs[0], Font.NORMAL, new Color(0x00, 0x00, 0x00));
			fbr = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			a10n = FontFactory.getFont(FontFactory.HELVETICA, szs[1], Font.BOLD, new Color(0x00, 0x00, 0x00));
			a8n = FontFactory.getFont(FontFactory.HELVETICA, szs[2], Font.NORMAL, new Color(0x00, 0x00, 0x00));
			a10ns = FontFactory.getFont(FontFactory.HELVETICA, szs[3], Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			c6n = FontFactory.getFont(FontFactory.HELVETICA, szs[4], Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));

		} catch (Exception e) {
			log.error("PagarePDF en metodo creaFuentes " + e.getMessage());			
		}
	}
	
	/**
	 * inicia ejecución de PDF
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		try {
			generaRelacion(request, response);
		} catch (Exception e) {
			log.error("PagarePDF " + e.getMessage());			
		}	
		
		return null;
	}
	
	/**
	 * genera la relación de tablas
	 * @param req
	 * @param res
	 * @throws FinanMadridException
	 */
	public void generaRelacion(HttpServletRequest req, HttpServletResponse res) throws FinanMadridException{
		try 
		{
	    	OperacionBean oper = activaManejador.mkOpera(Parser.mkLong(req.getParameter("idOper"))); 
	    	Operaciones operaciones = (Operaciones) 
	    	getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", Parser.mkLong(req.getParameter("idOper")));

			creaFuentes(oper);	
			Document document = new Document();
    		ByteArrayOutputStream baos = new ByteArrayOutputStream();
    		PdfWriter writer = PdfWriter.getInstance(document, baos);
    		
    		document.open();
    		document.newPage();
    		document.add(tableEncabezado());
    		
    		
    	    Double sumaCapital = 0.0;
    	    Double sumaMensualidad = 0.0;
    	    
            Double mensualidadVida = 0.0;
            Double mensualidadAuto = 0.0;
          
    		List<Amortizaciones> recibosListVidaDoceMeses = new ArrayList<Amortizaciones>();
    		List<Amortizaciones> recibosListAutoDoceMeses = new ArrayList<Amortizaciones>();
    		List<Amortizaciones> amortizacionesListaContrato  = new ArrayList<Amortizaciones>();
    		Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
    		
    		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

    		if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
    		
    			
    					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",prospectoOperaciones.getIdProsOper());
    					
    					SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(prospectoOperaciones.getIdProsOper());
    					
    					List<FmatFtBitMensualidadNivelada> obtenerMensualidadesList = (List<FmatFtBitMensualidadNivelada>) siafaManejador.findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
    					if(!obtenerMensualidadesList.isEmpty()) {
    						for (FmatFtBitMensualidadNivelada element : obtenerMensualidadesList) {
    							mensualidadVida = element.getMensualidadVidaActual();
    							mensualidadAuto = element.getMensualidadAutoActual();
    							break;
    						}
    					}
    			        
    					if(mensualidadVida > 0.0) {
    						recibosListVidaDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(operaciones.getIdOper(), SiafaConstantes.UNO_LONG, operaciones.getFechaFirma(), mensualidadVida, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida()), extraordinariosDoceMesesVacio);
    					}
    	
    					if(mensualidadAuto > 0.0) {
    						recibosListAutoDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(operaciones.getIdOper(), SiafaConstantes.UNO_LONG, operaciones.getFechaFirma(), mensualidadAuto, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes()), extraordinariosDoceMesesVacio);
    					}
    					
    					amortizacionesListaContrato = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
    					
    					long   totalTablasParaConstruir = amortizacionesListaContrato.size()-12;
    					totalTablasParaConstruir = totalTablasParaConstruir / 12L;
    	
    					List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
    					List<Amortizaciones> tablaIntermediaVidaDoce = new ArrayList<Amortizaciones>();
    					tablaIntermediaVidaDoce.addAll(recibosListVidaDoceMeses);
    					
    					int controlRecibosVida = 12;
    					int controlRecibosVidaMemoria = 0;
    	
    					if(!tablaIntermediaVidaDoce.isEmpty()) {
    					
    						for (int i = 0; i < totalTablasParaConstruir; i++) {
    							for (Amortizaciones element : tablaIntermediaVidaDoce) {
    								
    								Amortizaciones pagoBean = new Amortizaciones();
    								controlRecibosVida++;
    								
    								pagoBean.setId(new AmortizacionesId());
    								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
    								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
    								pagoBean.getId().setIdOPer(element.getIdOper());
    								pagoBean.setInsoluto(element.getInsoluto());
    								pagoBean.setAmortizacion(element.getAmortizacion());
    								pagoBean.setInteres(element.getInteres());
    								pagoBean.setIva(element.getIva());
    								pagoBean.setExtra(element.getExtra());
    								pagoBean.setFechaFin(null);
    								pagoBean.setFechaInicio(null);
    								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
    								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
    								pagoBean.setProvision(element.getProvision());
    								pagoBean.setComisionApertura(element.getComisionApertura());
    								pagoBean.setComisionCedida(element.getComisionCedida());
    								tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
    								controlRecibosVidaMemoria++;
    							}
    							
    						}	
    					}
    					
    					List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
    					List<Amortizaciones> tablaIntermediaAutoDoce = new ArrayList<Amortizaciones>();
    					tablaIntermediaAutoDoce.addAll(recibosListAutoDoceMeses);
    					
    					int controlRecibosAuto = 12;
    					int controlRecibosAutoMemoria = 0;
    					
    					if(!tablaIntermediaAutoDoce.isEmpty()) {
    						
    						for (int i = 0; i < totalTablasParaConstruir; i++) {
    							for (Amortizaciones element : tablaIntermediaAutoDoce) {
    								
    								Amortizaciones pagoBean = new Amortizaciones();
    								controlRecibosAuto++;
    								
    								pagoBean.setId(new AmortizacionesId());
    								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
    								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
    								pagoBean.getId().setIdOPer(element.getIdOper());
    								pagoBean.setInsoluto(element.getInsoluto());
    								pagoBean.setAmortizacion(element.getAmortizacion());
    								pagoBean.setInteres(element.getInteres());
    								pagoBean.setIva(element.getIva());
    								pagoBean.setExtra(element.getExtra());
    								pagoBean.setFechaFin(null);
    								pagoBean.setFechaInicio(null);
    								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
    								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
    								pagoBean.setProvision(element.getProvision());
    								pagoBean.setComisionApertura(element.getComisionApertura());
    								pagoBean.setComisionCedida(element.getComisionCedida());
    								tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
    								controlRecibosAutoMemoria++;
    							}
    						}	
    					}
    					
    					System.out.println("principal......................................");
    					
    					//Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", prospectoOperaciones.getIdProsOper());
    					
    					//List<Amortizaciones> amortizacionesListaContrato = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
    					
    					for (Amortizaciones element : amortizacionesListaContrato) {
    						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
    						
    					}
    					
    					System.out.println("vida......................................");
    					
    					for (Amortizaciones element : tablaFinalVida) {
    						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
    						
    					}
    					
    					System.out.println("auto......................................");
    					
    					for (Amortizaciones element : tablaFinalAuto) {
    						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
    						
    					}
    					
    					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ",prospectoOperaciones.getIdProsOper());
    					if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
    						
    					    //suma por recibo de tabla base contra tabla de vida
    						for (Amortizaciones element : amortizacionesListaContrato) {
    							for (Amortizaciones elementVida : tablaFinalVida) {
    								if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
    									
    									element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
    									element.setExtra((element.getExtra()+elementVida.getExtra()));
    									element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
    									element.setInteres((element.getInteres()+elementVida.getInteres()));
    									element.setIva((element.getIva()+elementVida.getIva()));
    								}
    							}
    						}
    						
    					}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())) {
    						System.out.println("no se suma lista de vida xq es moral...");
    					}
    					
    					System.out.println("final a......................................");
    					
    					for (Amortizaciones element : amortizacionesListaContrato) {
    						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
    						
    					}
    					
    					//suma por recibo de tabla base contra tabla de auto
    					for (Amortizaciones element : amortizacionesListaContrato) {
    						for (Amortizaciones elementAuto : tablaFinalAuto) {
    							if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
    								
    								element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
    								element.setExtra((element.getExtra()+elementAuto.getExtra()));
    								element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
    								element.setInteres((element.getInteres()+elementAuto.getInteres()));
    								element.setIva((element.getIva()+elementAuto.getIva()));
    							}
    						}
    					}
    					
    					System.out.println("final b......................................");
    					
    					for (Amortizaciones element : amortizacionesListaContrato) {
    						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
    						sumaCapital = sumaCapital + element.getAmortizacion();
    					    sumaMensualidad = sumaMensualidad + (element.getAmortizacion()+element.getInteres()+element.getIva());
    					}
    					
    		
    		}
    		
    		
    		
    		
    		
    		document.add(tablaFecha(oper,sumaMensualidad));
    		document.add(tableIDebt(oper,sumaMensualidad));
		    document.add(tablaResumenFechaMonto(operaciones.getProspectoOperaciones().getIdProsOper(),amortizacionesListaContrato));
		    document.add(tablaPagosExtraOrdinarios(operaciones.getProspectoOperaciones().getIdProsOper()));
    		document.add(tableFDebt(oper));
    		document.add(tablaFirmaTitular(oper));
    		List<AvalBean> avales = oper.getSol().getAvales();
    		int inxa = 1;
    		for(AvalBean aval : avales)
    		{
				document.add(tableFirmaPerson(aval, "OBLIGADO SOLIDARIO " + inxa));
				inxa ++;
    		}
    		
    		
			Paragraph pReca	 = new Paragraph("RECA.- "+activacionRecaManejador.obtenerRECA(new Long(oper.getOper().getIdProsOper()))+"",a10);
			
			pReca.add(new Phrase("", a10));
			pReca.setAlignment(Element.ALIGN_LEFT);
			document.add(pReca);
    		

    		if (document != null) 
    		{
    			document.close();
    		}
			
    		res.setContentType("application/pdf");
    		res.setContentLength(baos.size());
    		ServletOutputStream out = res.getOutputStream();
    		baos.writeTo(out);
    		out.flush();
    		
		} catch (Exception e) {
			log.error("PagarePDF en generaRelacion" + e.getMessage());			
		}	
	}
	
	/**
	 * tabla encabezado
	 * @param oper
	 * @param writer
	 * @throws FinanMadridException
	 */
	private Paragraph tableEncabezado()throws FinanMadridException {		
    	try 
    	{
    		Paragraph para = new Paragraph();
    		para.add("");
    		try{
    		para.setAlignment(Element.ALIGN_LEFT);
        	Image jpg;
        	Chunk ch;
        	jpg = Image.getInstance(DataHard.ADDSERV + "logo20240109.gif");
        	jpg.scalePercent(60);
        	ch = new Chunk(jpg, 0, -5);
        	para.add(ch);

    		} catch (Exception e) {
    	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
    	    }
    		return para;
		} catch (Exception e) {
			log.error("PagarePDF en tableEncabezado" + e.getMessage());			
		}
		return null;	
    }
	
	/**
	 * tabla para obtener fecha
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaFecha(OperacionBean oper, Double sumaMensualidad)throws FinanMadridException{		
		try {
			Table table = new Table(2);
    		int H2widths[] = {70,30};
    		table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",oper.getProsOper().getIdProsOper());
    		
    		Cell cell;
    		Phrase p = null;
    		
    		p = new Phrase(10, "" +
    				"");
			p.add(new Phrase(10, "" +
					"Tel. 55 1100 2400 y 800-388-8080\n" +
					"R.F.C. FME050125MS0\n" +
					"Correo: atencionaclientes@finanmadrid.com.mx\n" +
					"Web: www.finanmadrid.com.mx\n" +
    				"" +
    				"N° CONTRATO: " +oper.getOper().getNumeroContrato()+""+
    				"" +
					"" +
					"" +
					"" +
					"" +
					"" +
					"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAnexo 4" +
					"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tPAGARÉ", a10));
			cell = new Cell();
			cell.add(p);
			cell.setBorderWidth(0);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", oper.getOperDB().getIdOper());
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());


    		p = new Phrase(10, "\n\n\n\n\n\n\n\n\n");
		    p.add(new Phrase(10, "BUENO POR: ", a10));
		    
    		if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
    			p.add(new Phrase(10, Str.toMoneda(sumaMensualidad), a10n));

    		}else {
    			p.add(new Phrase(10, Str.toMoneda(oper.getPagare()+(cotizaciones.getOriginalComisionInteres()==null?0.0:cotizaciones.getOriginalComisionInteres())+(cotizaciones.getOriginalComisionIva()==null?0.0:cotizaciones.getOriginalComisionIva())), a10n));

    		}
		    
			cell = new Cell();
		    cell.add(p);
		    cell.setBorderWidth(0);
		    table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(10, "" +  
		    		"", a8n));
		    cell = new Cell();
		    cell.add(p);
		    cell.setBorderWidth(0);
		    table.addCell(cell);
		    
    		return table;
		} catch (Exception e) {
			log.error("PagarePDF en tablaFecha" + e.getMessage());	
			return null;
		}	
	}
	
	/**
	 * 1er tabla de parrafo
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Paragraph tableIDebt(OperacionBean oper, Double sumaMensualidad)throws FinanMadridException{	
		try 
		{
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", oper.getProsOper().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",oper.getProsOper().getIdProsOper());

			Double totalComision  = 0.0;
			totalComision = (cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal())+
			(cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal());
		
			 double importe = 0.0;
			
			 if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				    importe = (double)Parser.redondear(sumaMensualidad);

			 }else {
				    importe = (double)Parser.redondear(oper.getPagare());

			 }
			
		    importe = importe + totalComision;
		    int pesos = (int)importe;
		    int cents = (int)(Parser.round(importe - pesos) * 100);
		    ConversionNumeroALetra conv = new ConversionNumeroALetra();
		    
			
			Paragraph doc = new Paragraph();
			Paragraph para= new Paragraph();
			if(saltos)
				para.add(new Phrase(10, "Calzada Mariano Escobedo N° 595, Col. Polanco V Sección, Alcaldía Miguel Hidalgo, Ciudad de México C.P. 11560,  a "+Parser.shDate(oper.getOperDB().getFechaFirma())+"", a10));
		    para.add(new Phrase(10, "\nDebo y pagaré incondicionalmente a la orden de ", a10));
		    para.add(new Phrase(10, ""+Mensajes.messages.getMessage("general.razon.social")+"", a10n));
		    para.add(new Phrase(10, ", en su domicilio o en cualquier parte de la República Mexicana la suma de: "+Parser.toMoneda(importe)+" "+"("+(new String(conv.convertirLetras(pesos)+ " PESOS " + cents + "/100 MN").toUpperCase())+")", a10));
		    para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
		    doc.add(para);
		    
		    para= new Paragraph();
		    para.add(new Phrase(10, ""));
		    
		    //int pesos = (int)oper.getPagare();
		    //int cents = (int)(Parser.round(oper.getPagare() - pesos) * 100);
		    //ConversionNumeroALetra conv = new ConversionNumeroALetra();
		    para.add(new Phrase(10, "",a10ns));
		    para.setAlignment(Paragraph.ALIGN_CENTER);
		    doc.add(para);
		    
		    para= new Paragraph();
		    para.add(new Phrase(10, ""));
		    para.add(new Phrase(10, "Que cubriré mediante abonos mensuales consecutivos a partir del día 1 del mes " + 
		    	Parser.getDate(1, oper.getAmor().getDVenceAmor(0)) + " del año " + 
		    	Parser.getDate(3, oper.getAmor().getDVenceAmor(0)) + ", en la siguiente forma:", a10)); 
		    doc.add(para);
		    doc.setAlignment(Paragraph.ALIGN_JUSTIFIED);
    		return doc;
		} catch (Exception e) {
			log.error("PagarePDF en tableIDebt" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * 2da tabla de parrafo
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Paragraph tableFDebt(OperacionBean oper) throws FinanMadridException{	
		try 
		{
			Paragraph doc = new Paragraph();
			Paragraph para= new Paragraph();
		    //para.add(new Phrase(10, ""));
		    para.add(new Phrase(10, "Los días 1, de cada mes hasta cubrir el importe total de este documento, estipulándose que " +
		    	"a falta de 2 de dichos abonos mensuales, se dará por vencido el saldo total de este Pagaré, con fundamento en lo " +
		    	"dispuesto por el artículo 79 de la Ley General de Títulos y Operaciones de Crédito.", a10));
		    doc.add(para);
		    if(saltos)
		    	doc.add(new Phrase(1, "", fbr));
		    para= new Paragraph();
		    para.add(new Phrase(10,"Este Pagaré es de naturaleza mercantil y representa el saldo de la operación de " +
		    	"financiamiento celebrado por el contratante cuyo número se indica en la parte superior de este documento.",
		    	a10));
		    doc.add(para);
		    if(saltos)
		    	doc.add(new Phrase(10, "", fbr));
		    para= new Paragraph();
		    para.add(new Phrase(10,"La falta de pago oportuno de las obligaciones consignadas de este documento, causaran un " +
		    	"interés moratorio fijo del ", a10));
		    para.add(new Phrase(10,"5.00%", a10n)); 
		    para.add(new Phrase(10," mensual, a partir de la fecha del incurrimiento en mora y hasta la total liquidación del adeudo.",
		    	a10));
		    doc.add(para);
		    if(saltos)
		    	doc.add(new Phrase(10, "", fbr));
		    para= new Paragraph();
		    para.add(new Phrase(10,"Para la solución de cualquier controversia o conflicto que surgiere con motivo de la interpretación o cumplimiento del presente contrato las partes se someten expresamente a las Leyes y Jurisdicción y Competencia de los Tribunales de la Ciudad de México, o los que correspondan al domicilio de “EL CLIENTE SUSCRIPTOR” y/o del “OBLIGADO SOLIDARIO”, en su caso, a elección de la parte actora en el juicio, renunciando al fuero de cualquier otro domicilio que tengan en el presente o que pudieran adquirir en lo futuro.", a10));
		    para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
		    doc.add(para);
		    doc.setAlignment(Paragraph.ALIGN_JUSTIFIED);
    		return doc;
		} catch (Exception e) {
			log.error("PagarePDF en tableFDebt" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * tabla de firma
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	private Table tablaFirmaTitular(OperacionBean oper)throws FinanMadridException {
		try 
		{
			Table table = new Table(2);
			int H2widths[] = {70,30};
			table.setPadding(2);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
			
			Cell cell;
			Phrase p = null;
			
			p = new Phrase(10, "");
		    p.add(new Phrase(10, "ACEPTANTE SUSCRIPTOR", a10n));
		    cell = new Cell();
		    cell.add(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(10, "ACEPTO", a10));
		    cell = new Cell();
		    cell.add(p);
		    cell.setBorder(3);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(6, "Nombre: "+ oper.getTitular() + "     RFC: " + oper.getRFC(), a10));
		    p.add(new Phrase(6, "\nDomicilio: "+ oper.getDomExt().getDomicilio(), a10));
		    p.add(new Phrase(6, "\nColonia: "+ oper.getDomExt().getColDesc(), a10));
		    p.add(new Phrase(6, "\nPoblación: " + oper.getDomExt().getCdDesc() + "\nEstado: " + 
		    	oper.getDomExt().getEdoDesc() + " C.P. " + oper.getDomExt().getCp(), a10));
		    cell = new Cell();
		    cell.add(p);
		    table.addCell(cell);
		   
		    
		    p = new Phrase(10, "");
		    cell = new Cell();
		    cell.add(p);
		    table.addCell(cell);
			
			return table;
		} catch (Exception e) {
			log.error("PagarePDF en tablaFirmaTitular" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * tabla firma de aval
	 * @param person
	 * @param rol
	 * @return
	 * @throws FinanMadridException
	 */
	private Table tableFirmaPerson(AvalBean person, String rol)throws FinanMadridException {
		try 
		{
			Table table = new Table(2);
			int H2widths[] = {70,30};
			table.setPadding(2);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
			
			Cell cell;
			Phrase p = null;
			
			p = new Phrase(10, "");
		    p.add(new Phrase(6, rol, a10n));
		    cell = new Cell();
		    cell.add(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(6, "ACEPTO", a10));
		    cell = new Cell();
		    cell.add(p);
		    cell.setBorder(3);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    
		   p = new Phrase(10, "");
		    p.add(new Phrase(6, "Nombre: "+ person.getName() + "     RFC: " + person.getRfc(), a10));
		    p.add(new Phrase(6, "\nCalle: "+ person.getDomStatus("S").getDomicilio(), a10));
		    p.add(new Phrase(6, "\nColonia: "+ person.getDomStatus("S").getColDesc(), a10));
		    p.add(new Phrase(6, "\nPoblación: " + person.getDomStatus("S").getCdDesc() + " Estado: " + 
		    	person.getDomStatus("S").getEdoDesc() + " C.P. " + person.getDomStatus("S").getCp(), a10));
		    cell = new Cell();
		    cell.add(p);
		    table.addCell(cell);
		   
			return table;
		} catch (Exception e) {
			log.error("PagarePDF en tableFirmaPerson" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * numeracion de hojas
	 * @return
	 * @throws FinanMadridException
	 */
	public Paragraph tablaNumeracionHojas()throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp = new Paragraph(new Phrase("", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}

	  /**
	   * tablaResumenFechaMonto
	   *
	   * @return Element
	   */
	  @SuppressWarnings("unchecked")
	private Table tablaResumenFechaMonto(Long idProsOper, List<Amortizaciones> amortizacionesListaContrato)throws FinanMadridException {
	    try {
	    	
		  VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
		  Cotizaciones cotizaciones = (Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		  List<Amortizaciones> amortizaciones = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());
		  ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

		  Double importe = 0.0;
		  String fechaImporte = "";
		  Double importe2 = 0.0;
		  String fechaImporte2 = "";
		  Double importe3 = 0.0;
		  String fechaImporte3 = "";
		  String fechaImporte4 = "";
		  
	      Table table = new Table(3);
	      int H2widths[] = {
	          50, 25, 15};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "NÚMERO DE MENSUALIDADES\t\t\t" + cotizaciones.getPlazo(), A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(10, "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(10, "FECHA", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(10, "IMPORTE", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(10, "VENCIMIENTO DE MENSUALIDAD\t\t 1", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      table.addCell(cell);
	      
	      //Para recibo inicial
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	 
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
	    		 importe = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva();
	    		 break;
	    	  }
		  }
	      
	  	List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTBitComisionInteres>) 
		getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  "
				,operaciones.getProspectoOperaciones().getIdProsOper());

		Double comisionInicial =0.0;
		Double comisionFinal =0.0;
		if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
			for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidLista) {
				comisionInicial = (element.getComision()==null?0.0:element.getComision())+(element.getIva_comision()==null?0.0:element.getIva_comision());
				break;
			}
		}
      
		
		List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidListaFinal = (List<FmatfTBitComisionInteres>) 
		getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo desc  "
				,operaciones.getProspectoOperaciones().getIdProsOper());
		if(!fmatfTBitComisionInteresCovidListaFinal.isEmpty()){
			for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidListaFinal) {
				comisionFinal = (element.getComision()==null?0.0:element.getComision())+(element.getIva_comision()==null?0.0:element.getIva_comision());
				break;
			}
		}
	      
	      p = new Phrase(10, fechaImporte, A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, Parser.toFmtMoneda(importe+comisionInicial), A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      //Para 2do recibo
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(2).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte2 = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	 
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(2).equals(elemento.getId().getNumeroRecibo())){
	    		 importe2 = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva();
	    		 break;
	    	  }
		  }
	      
	      //Para Fecha penultimo recibo
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(amortizaciones.size()-1).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte4 = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	      
	      p = new Phrase(10, "VENCIMIENTO MENSUALIDAD 2\tA\t" + (amortizaciones.size()-1), A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      table.addCell(cell);

	      p = new Phrase(10, "Del\t " + fechaImporte2 + "\t Al\t " +fechaImporte4 , A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      
	      if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
		      p = new Phrase(10,Parser.toFmtMoneda(cotizaciones.getMensualidad()), A9n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		      table.addCell(cell);
	      }else {
		      p = new Phrase(10,Parser.toFmtMoneda(importe2+comisionInicial), A9n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		      table.addCell(cell);
	      }
	      
	      p = new Phrase(10, "VENCIMIENTO MENSUALIDAD \t\t" + (amortizaciones.size()), A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      table.addCell(cell);
	      
	      
	      //Para ultimo recibo
	      Collections.reverse(amortizaciones);
	      
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(amortizaciones.size()).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte3 = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	 
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(amortizaciones.size()).equals(elemento.getId().getNumeroRecibo())){
	    		 importe3 = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva();
	    		 break;
	    	  }
		  }
	      
	      p = new Phrase(10, fechaImporte3, A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				  Double capital = amortizacionesListaContrato.get(amortizacionesListaContrato.size()-1).getAmortizacion();
				  Double interes = amortizacionesListaContrato.get(amortizacionesListaContrato.size()-1).getInteres();
				  Double iva = amortizacionesListaContrato.get(amortizacionesListaContrato.size()-1).getIva();
				
			      p = new Phrase(10, Parser.toFmtMoneda((capital==null?0.0:capital)+(interes==null?0.0:interes)+(iva==null?0.0:iva)), A9n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);
			}else {
			      p = new Phrase(10, Parser.toFmtMoneda(importe3+comisionFinal), A9n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);
			}

	      
	      
	      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaResumenFechaMonto.");
		}
	  }
	
	
		@SuppressWarnings("unchecked")
		public Table tablaPagosExtraOrdinarios(Long idProsOper)throws FinanMadridException{
			try 
			{
				int sfont = 8;
				Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
				
				Table table = new Table(2);
			    int H2widths[] = {50, 50};
			    Cell cell;
			    Phrase p;
			    table.setPadding(1);
			    table.setSpacing(0);
			    table.setBorder(0);
			    table.setWidths(H2widths);
			    table.setWidth(100);

				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
				List<VariantesExtra> variantesExtra = (List<VariantesExtra>) getSiafaManejador().findByProperties(VariantesExtra.class, "id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				
				if(!variantesExtra.isEmpty()){
					
				    p = new Phrase(10, "Pagos Extraordinarios", a9n);
				    cell = new Cell(p);
				    cell.setBorder(0);
				    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				    cell.setColspan(2);
				    table.addCell(cell);

				    p = new Phrase(10, "FECHA", a9n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);

				    p = new Phrase(10, "IMPORTE", a9n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);
					
				    for (VariantesExtra elemento : variantesExtra) {

				    	p = new Phrase(10, Parser.shDate(Parser.getVence(Parser.obtenerUltimoDiaXmes(elemento.getFechaPago()))), a9n);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					    table.addCell(cell);

					    p = new Phrase(10, Parser.toFmtMoneda(elemento.getImportePago()), a9n);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    table.addCell(cell);
					}
				    
				}
				
			    return table;
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en recibo.");
			}
		}
	
	public void setActivaManejador(ActivacionCenterService activaManejador) {
		this.activaManejador = activaManejador;
	}
	
	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}
	  
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}
	
	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}
}
