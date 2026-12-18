package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.Calendar;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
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

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

public class AnexoComisionesPDF extends SiafaAction{
	private static Log log = LogFactory.getLog(AnexoComisionesPDF.class);
	private ActivaManejador activaManejador;
	private ActivacionRecaService activacionRecaManejador; 

	protected Font t7 = FontFactory.getFont(FontFactory.TIMES, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.TIMES, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
	protected Font t7c = FontFactory.getFont(FontFactory.TIMES, 9, Font.ITALIC, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.TIMES_BOLD, 9, Font.UNDERLINE);
	protected Font ef2 = FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.BOLD);
	public Font a10 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));	
	public Font a10n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font  pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));

	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Iniciando generación de AnexoComisionesPDF..");
			String tipoPersona = "";
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(request.getParameter("idOper")));
			
			@SuppressWarnings("unused")
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(tablaNumeracionHojas(oper));
			document.add(headerLogo());
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(oper.getOperDB().getFechaFirma());
			Paragraph p1 = new Paragraph("",t7n);
			p1.add(new Phrase("", ef1));
			p1.setAlignment(Element.ALIGN_CENTER);
			
			p1.add(new Phrase(10, "\n\n"+
			"", t7));
			p1.setAlignment(Element.ALIGN_CENTER);
			
			
			if("S".equals(oper.getTPerson())){
				tipoPersona = TipoPersona.FISICA.getDescripcion();
			}else{
				tipoPersona = TipoPersona.MORAL.getDescripcion();
			}
			
			p1.add(new Phrase(10, "" + "Anexo de Comisiones Persona "+tipoPersona+". \n"+
			"", t7n));
				
			p1.add(new Phrase(10, "Contrato de Apertura de Crédito Automotriz\n\n", t7));	
			
			p1.add(new Phrase(10, "" +
		    		  "El presente anexo de Comisiones forma parte integrante del contrato de Apertura de Crédito Automotriz celebrado por una " +
		    		  "parte por "+Mensajes.messages.getMessage("general.razon.social")+" y por la otra, la Persona "+(tipoPersona=="FISICA"?"Física":"Moral")+" cuyo nombre se indica en el citado contrato. " +
		      		  "\n\n", t7));	

			
			p1.add(new Phrase(10, "" +
		    		  "Contrato No. "+oper.getOper().getNumeroContrato()+"                                               Fecha:     "+Parser.shDate(oper.getOperDB().getFechaFirma())+"\n\n" +
		    		  "\n", t7));	

			document.add(p1);
			document.add(tablaConceptoImporte(oper));
			
			String leyendaIva = "";
			if(oper.getOper().getIdProsOper() != null ){
	    		VwProsVehiculoCotizacion vw = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", new Long(oper.getOper().getIdProsOper()));
	    		if(vw.getCotizaciones().getCatIva().getCveIva()!=5){
	    			leyendaIva = "Todas las comisiones son más IVA";
	    		}else{
	    			leyendaIva = "Todas las comisiones son más IVA";
	    		}
	    	}
			
			Paragraph pz = new Paragraph(leyendaIva+
					" ",t7n);
			pz.add(new Phrase("", ef1));
			pz.setAlignment(Element.ALIGN_RIGHT);
			document.add(pz);
			
			Paragraph px =  null;
		    if(oper.getSol().getSolFisBean() != null){
				px = new Paragraph("El importe de las comisiones correspondientes a estos conceptos, se entrega a 'El Cliente' al momento de la firma del "+
						" Contrato de Apertura de Crédito Automotriz , denominado 'Anexo de Comisiones'\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n "+
						"                                                                                                            'El Cliente'\n" +
						"",t7);
		    
		    }else if(oper.getSol().getSolMorBean() != null){
				px = new Paragraph("El importe de las comisiones correspondientes a estos conceptos, se entrega a 'El Cliente' al momento de la firma del "+
						" Contrato de Apertura de Crédito Automotriz , denominado 'Anexo de Comisiones'\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n "+
						"                                                                                                            'El Cliente'\n" +
						"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t",t7);
		    }
		
			
			px.add(new Phrase("", t7));
			px.setAlignment(Element.ALIGN_LEFT);
			document.add(px);
			
			document.add(tablaNombreFirma(oper));
			
			Paragraph pReca	 = new Paragraph("RECA.- "+activacionRecaManejador.obtenerRECA(oper.getProsOper().getIdProsOper()),t7n);
			
			pReca.add(new Phrase("", t7));
			pReca.setAlignment(Element.ALIGN_LEFT);
			document.add(pReca);
			
			
			if (document != null) 
			{
				document.close(); 
			}
				response.setContentType("application/pdf");
				response.setContentLength(baos.size());
				ServletOutputStream out = response.getOutputStream();
				baos.writeTo(out);
				out.flush();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Generar Anexo Comisiones PDF.");
		}
		return null;
		}
	
		private Paragraph headerLogo()throws FinanMadridException{
			try{
				Paragraph para = new Paragraph();
				para.add("");
				para.setAlignment(Element.ALIGN_LEFT);
				Image jpg;
				Chunk ch;
				jpg = Image.getInstance(DataHard.ADDSERV + "logo20240109.gif");
				jpg.scalePercent(60);
				ch = new Chunk(jpg, 0, -5);
				para.add(ch);
				return para;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error al Regenerar headerLogo en Anexo Comisiones PDF.");
			}
		}

		private Table tablaConceptoImporte(OperacionBean oper){
			try {
				Table table = new Table(2);
				int H2widths[] = {80,20};
				table.setPadding(2);
			    table.setSpacing(0);
			    table.setBorder(10);
			    table.setWidths(H2widths);
			    table.setWidth(100);
			    table.setAlignment(Element.ALIGN_LEFT);
			 	Cell cell;
				Phrase p = null;
				
				String porcentajeApertura = "";
				
		    	if(oper.getOper().getIdProsOper() != null ){
		    		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", new Long(oper.getOper().getIdProsOper()));
		    		CondicionesTarifa condicionesTarifa = (CondicionesTarifa) getSiafaManejador().findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getCondicionesTarifa().getIdCondicion());
		    		porcentajeApertura = condicionesTarifa.getComisionApertura()+"";
		    	}
				
				p = new Phrase(10, "");
			    p.add(new Phrase(6, "CONCEPTO:", a10n));
			    cell = new Cell();
			    cell.add(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell);
			    
			    p = new Phrase(10, "");
			    p.add(new Phrase(6, "IMPORTE:", a10n));
			    cell = new Cell();
			    cell.add(p);
			    cell.setBorder(3);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(cell);
		
			    p = new Phrase(6, "Apertura de Crédito sobre el monto a financiar del vehículo.\n\n" +" ", a10);
			    cell = new Cell();
			    cell.add(p);
			    table.addCell(cell);
			    
			    p = new Phrase(6, "     "+porcentajeApertura+"%\n\n" +" ", a10);
			    cell = new Cell();
			    cell.add(p);
			    table.addCell(cell);
			 	return table;
			} catch (Exception e) {
				e.printStackTrace();
				//Logger.log(Logger.ERROR, ContratoPDF.class.getName() + " Error:tablaComisionesConceptos " + e.toString());
		   		return null;
				
			}
		}



		private Paragraph tablaNombreFirma(OperacionBean oper){
			try 
			{
				
			    Paragraph para = new Paragraph();
			    para.add(new Phrase("" ,a10));
			    Phrase p = new Phrase(10, "", a10);
				  
				String titular = "";
				
				if(oper.getSol().getSolFisBean() != null)
					titular += oper.getSol().getSolFisBean().getTitularBean().getFis().getName();
				if(oper.getSol().getSolMorBean() != null)
					titular += oper.getSol().getSolMorBean().getTitular().getMoral().getRazonsocial();
			
			    if(oper.getSol().getSolFisBean() != null){
			    	p.add(new Phrase(6, "   "+titular+"\n\n_____________________________________\n", a10n));
			    }else if(oper.getSol().getSolMorBean() != null){
			    	p.add(new Phrase(6, "   "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getRepresentanteLegal()+"\n\n_____________________________________\n", a10n));
			    }
				
				para.setAlignment(Element.ALIGN_CENTER);
			    para.add(p);
			    
			    return para;
			} catch (Exception e) {
				e.printStackTrace();
				//Logger.log(Logger.ERROR, ContratoPDF.class.getName() + " Error:tablaNombreFirma " + e.toString());
		   		return null;
				
			}
		}
		
		public Paragraph tablaNumeracionHojas(OperacionBean oper)throws FinanMadridException{
			try {
				Paragraph para = new Paragraph();
				para.add(new Phrase("" ,pagina));
				
				
				Paragraph pp =null;
				if("S".equals(oper.getTPerson())){
					pp = new Paragraph(new Phrase("Pag 16-17 ", pagina));
				}else {
					pp = new Paragraph(new Phrase("Pag 15-16 ", pagina));
				}
				
				
				
				para.setAlignment(Element.ALIGN_RIGHT);
				para.add(pp);
				return para;
			
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
			}
		}	
		
		
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}
	
	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}

}