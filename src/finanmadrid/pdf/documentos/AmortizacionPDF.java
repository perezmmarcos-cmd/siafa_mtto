package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lowagie.text.Cell;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.ext.pojo.AmortizacionesExt;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.FmatFtBitMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import hildebrando.framework.logging.Logger;

public class AmortizacionPDF extends SiafaBaseAction
{
	ActivaManejador activaManejador; 
	ActivacionRecaService activacionRecaManejador; 
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	private AmortizacionService amortizacionManejador;


	public ActivaManejador getActivaManejador() {
		return activaManejador;
	}

	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	private Font ef1,ef2, T7, T7n,pagina, titulo;
	private int falla;
	int cont = 0;
	
	 /**
	  * Descripción: Método que inicializa las fuentes necesarias para imprimer el anexo
	  * @param pID int es el id_Oper de la tabla Operacion
	  * @return
	  */

	private void creaFuentes() 
	{
		try 
		{
			titulo = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			pagina = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			T7 = FontFactory.getFont(FontFactory.TIMES, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			T7n = FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			ef1 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			ef2 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
		} catch (Exception e) {
			Logger.log(Logger.ERROR,"error al inicializar fuentes" + e.toString());
			falla++;
	    }
	}

	  /**
	 * Descripción: Método que crea el encabezado del Anexo
	 * @param datos ArrayList contiene todos los datos que se obtubieron del p_anexo
	 * @param document Document es el Documento PDF en el cual se agregaran todos los componentes
	 * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	 * @return
	 */


	public void creaEncabezado(Document document, OperacionBean amor) throws DocumentException, ServletException, IOException, 
	  	Exception 
	{
		Paragraph pf;
		pf= new Paragraph(10, "ACREDITADO: "+amor.getTitular() +"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFecha Firma: ",titulo);
		pf.add(new Phrase(10,amor.getOper().getFechaFirma(),titulo));
		pf.setAlignment(Element.ALIGN_LEFT);
		document.add(pf);
	}


	   /**
	   * Descripción: Método que crea el PDF del anexo
	   * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	   * @param _res HttpServletResponse
	   * @return
	   */
	
	public Table tablaFirmas(OperacionBean bean) 
	{
	    try {
	    	java.util.List<String> signs = bean.mkSignsAmortizacion(1);
	    	Table table = new Table(signs.size());
	    	int h2widths[] = new int[signs.size()];
	    	for(int i=0; i<h2widths.length;i++)
	    	{
	    		h2widths[i] = 100/signs.size();
	    	}
	    	Cell cell;
	    	Phrase p;
	        table.setPadding(1);
	        table.setSpacing(0);
	        table.setBorder(0);
	        table.setWidths(h2widths);
	        table.setWidth(100);

	        p = new Paragraph(new Phrase(""+ 
	    	        	"         ", T7));
	        cell = new Cell(p);
	        cell.setBorderWidth(0.0f);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(signs.size());
	        table.addCell(cell);

	        for(int i=0; i<signs.size(); i++)
	        {
	        	p = new Phrase(10, (String)signs.get(i), T7);
	        	cell = new Cell(p);
		        cell.setBorderWidth(0.0f);
	        	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        	table.addCell(cell);
	        }
	        return table;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Error en la creacion de Tabla Firma PDF" + e.toString());
	    	falla++;
	    	return null;
	    }
	}

	   /**
	  * Descripción: Método que crea el PDF del anexo
	  * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	  * @param _res HttpServletResponse
	  * @return
	  */
	
	@SuppressWarnings("unchecked")
	public void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{
	    creaFuentes();
	    try
	    {
	        falla=0;
	        Document document = new Document();
	        ByteArrayOutputStream baos = new ByteArrayOutputStream();
	        PdfWriter.getInstance(document, baos);
	        OperacionBean oper = activaManejador.mkOpera(Parser.mkLong(req.getParameter("idOper"))); 
	        if(oper == null)
	        {
	        	res.sendRedirect("errorPage.jsp");
		        Logger.log(Logger.ERROR,"error al intentar obtener los datos del SP Anexo");
		        return;
	        }
	        document.open();
	        
	        Double mensualidadVida = 0.0;
	        Double mensualidadAuto = 0.0;
	        
			List<Amortizaciones> recibosListVidaDoceMeses = new ArrayList<Amortizaciones>();
			List<Amortizaciones> recibosListAutoDoceMeses = new ArrayList<Amortizaciones>();
			List<Amortizaciones> amortizacionesLista = new ArrayList<Amortizaciones>();
			
			Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
	        
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",oper.getProsOper().getIdProsOper());

			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			
				
						FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",oper.getProsOper().getIdProsOper());
						
						SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(oper.getProsOper().getIdProsOper());
						
						List<FmatFtBitMensualidadNivelada> obtenerMensualidadesList = (List<FmatFtBitMensualidadNivelada>) siafaManejador.findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",oper.getProsOper().getIdProsOper());
						if(!obtenerMensualidadesList.isEmpty()) {
							for (FmatFtBitMensualidadNivelada element : obtenerMensualidadesList) {
								mensualidadVida = element.getMensualidadVidaActual();
								mensualidadAuto = element.getMensualidadAutoActual();
								break;
							}
						}
				        
						if(mensualidadVida > 0.0) {
							recibosListVidaDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(oper.getOperDB().getIdOper(), SiafaConstantes.UNO_LONG, oper.getOperDB().getFechaFirma(), mensualidadVida, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida()), extraordinariosDoceMesesVacio);
						}
		
						if(mensualidadAuto > 0.0) {
							recibosListAutoDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(oper.getOperDB().getIdOper(), SiafaConstantes.UNO_LONG, oper.getOperDB().getFechaFirma(), mensualidadAuto, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes()), extraordinariosDoceMesesVacio);
						}
						
						long   totalTablasParaConstruir = oper.getAmor().getAmortiza().size()-12;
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
						
						Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", prospectoOperaciones.getIdProsOper());

						amortizacionesLista = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
						
						for (Amortizaciones element : amortizacionesLista) {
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
						
						VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ",oper.getProsOper().getIdProsOper());
						if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
							
						    //suma por recibo de tabla base contra tabla de vida
							for (Amortizaciones element : amortizacionesLista) {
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
						
						for (Amortizaciones element : oper.getAmor().getAmortiza()) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
						}
						
						//suma por recibo de tabla base contra tabla de auto
						for (Amortizaciones element : amortizacionesLista) {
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
						
						for (Amortizaciones element : amortizacionesLista) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
						}
						
						oper.getAmor().setAmortiza(null);
						oper.getAmor().setAmortiza(amortizacionesLista);
			
			}

			
	        if(60 < oper.getAmor().getAmortiza().size()){
		        document.add(tablaNumeracionHojas72A(oper));

	        }else{
		        document.add(tablaNumeracionHojas(oper));

	        }
			
	        
	        document.add(headerLogo());
	        document.add(obtenerContratoRazonSocial(oper));
	        creaEncabezado(document,oper);
	        
	        if(oper.getAmor().getTotalBy(4) == 0){
	          	document.add(tablaAmortizacion(oper));
		        	if(60 < oper.getAmor().getAmortiza().size()){
		        		
		    	        document.add(tablaFirmas(oper));
		    	        Paragraph pReca	 = new Paragraph("RECA.- "+activacionRecaManejador.obtenerRECA(oper.getProsOper().getIdProsOper())+"",T7n);
		    			pReca.add(new Phrase("", titulo));
		    			pReca.setAlignment(Element.ALIGN_LEFT);
		    			document.add(pReca);
		    	    	
		        		document.newPage();
				        document.add(tablaNumeracionHojas72B(oper));
				        document.add(headerLogo());
				        document.add(obtenerContratoRazonSocial(oper));
				        creaEncabezado(document,oper);
				        document.add(tablaAmortizacionComplmento72(oper));	        		
		        	}
	        }else{
	        	document.add(tablaAmortizacionExtra(oper));
		        	if(60 < oper.getAmor().getAmortiza().size()){
		        		
		    	        document.add(tablaFirmas(oper));
		    	        Paragraph pReca	 = new Paragraph("RECA.- "+activacionRecaManejador.obtenerRECA(oper.getProsOper().getIdProsOper())+"",T7n);
		    			pReca.add(new Phrase("", titulo));
		    			pReca.setAlignment(Element.ALIGN_LEFT);
		    			document.add(pReca);
		    	        
		        		document.newPage();
				        document.add(tablaNumeracionHojas72B(oper));
				        document.add(headerLogo());
				        document.add(obtenerContratoRazonSocial(oper));
				        creaEncabezado(document,oper);
				        document.add(tablaAmortizacionExtraComplmento72(oper));	        		
		        	}
	        	
	        	
	        }
	        	
	        document.add(tablaFirmas(oper));
	        
	        Paragraph pReca	 = new Paragraph("RECA.- "+activacionRecaManejador.obtenerRECA(oper.getProsOper().getIdProsOper())+"",T7n);
			
			pReca.add(new Phrase("", titulo));
			pReca.setAlignment(Element.ALIGN_LEFT);
			document.add(pReca);
	        
	        if(document!=null)
	           document.close(); //CERRANDO EL DOCUMENTO
	        if(falla==0)
	        {
	          res.setContentType("application/pdf");
	          res.setContentLength(baos.size());
	          ServletOutputStream out = res.getOutputStream();
	          baos.writeTo(out);
	          out.flush();
	        } else
	          res.sendRedirect("errorPage.jsp");
	    } catch (IllegalStateException ie) {
	    	Logger.log(Logger.ERROR,"En relrep1  : " + ie.toString());
	    	ie.printStackTrace();
	    	try{
	            res.sendRedirect("errorPage.jsp");
	    	} catch(Exception e){
	             Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	    	}
	    } catch (DocumentException de) {
	       Logger.log(Logger.ERROR,"Error  : " + de + de.getMessage());
	       de.printStackTrace();
	       try{
	            res.sendRedirect("errorPage.jsp");
	       } catch(Exception e){
	            Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	       }
	    } catch (Exception ex) {
	    	Logger.log(Logger.ERROR,"Error EXC : " + ex + ex.getMessage());
	    	ex.printStackTrace();
	    	try{
	    		res.sendRedirect("errorPage.jsp");
	    	} catch(Exception e){
	            Logger.log(Logger.ERROR,"ERROR  al intentar redireccioner a la pagina de Error : " + e.toString());
	        }
	    }
	}

	  /**
	 * Descripción: Método que crea el PDF del anexo
	 * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	 * @param _res HttpServletResponse
	 * @return Table regresa el objeto tabla el cual contiene la tabla de amortizacion
	 */

	public Table tablaAmortizacion(OperacionBean amor) 
	{
	    try 
	    {	
	    	Table table = new Table(7);
	    	int H6widths[] = {10,15,15,15,15,15,15};
	    	Cell cell;
	    	table.setPadding(0);
	    	table.setSpacing(0);
	    	table.setBorderWidth(0);
	    	table.setWidths(H6widths);
	    	table.setWidth(100);
	    	
	    	cell=new Cell(new Phrase("Periodo", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	
	    	cell=new Cell(new Phrase("Fecha Pago", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    
	    	cell=new Cell(new Phrase("Saldo Insoluto", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Amortización", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Interés", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("IVA", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	/*
	    	cell=new Cell(new Phrase("Interés Diferido", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("IVA Diferido", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	*/
	    	cell=new Cell(new Phrase("Mensualidad", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cont = 0;
			CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
			List<FmatfTBitComisionInteres> listaComision= catTarifasExtDAO.findByIdBitacoraComisionProspecto(amor.getOperDB().getProspectoOperaciones().getIdProsOper());
		
	    	for (int i = 0; i < amor.getAmor().getAmortiza().size(); i++){
	    		
	    		if(60L < amor.getAmor().getAmortiza().get(i).getId().getNumeroRecibo()){
	    			continue;
	    		}
	    		cont++;
	    		AmortizacionesExt pago = new AmortizacionesExt((Amortizaciones) amor.getAmor().getAmortiza().get(i));
	    		
	    		cell=new Cell(new Phrase(10, String.valueOf(cont), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	table.addCell(cell);
	    		
	    		cell=new Cell(new Phrase(10, pago.getVencimiento(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);	    		  
	    		
		    	cell=new Cell(new Phrase(10, pago.getMonInsoluto(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonAmortizacion(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonInteres(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		
		    	cell=new Cell(new Phrase(10, pago.getMonIva(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
		    	/*
		    	if(!listaComision.isEmpty()){
					for (FmatfTBitComisionInteres element : listaComision) {
						if(element.getRecibo().equals(new Long(cont))){
							System.out.println(cont+"::::"+element.getRecibo());

							cell=new Cell(new Phrase(10,Parser.toFmtMoneda(element.getComision()==null?0.0:element.getComision()), T7));
							System.out.println(""+element.getComision());
						    cell.setBorderWidth(0.0f);
					    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    	table.addCell(cell);		

							cell=new Cell(new Phrase(10,Parser.toFmtMoneda(element.getIva_comision()==null?0.0:element.getIva_comision())+"", T7));
							System.out.println(""+element.getIva_comision());
						    cell.setBorderWidth(0.0f);
					    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    	table.addCell(cell);		
							break;
				    	}
					}	    		
		    	}else{
			    	cell=new Cell(new Phrase(10, "$0.00", T7));
			        cell.setBorderWidth(0.0f);
			    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    	table.addCell(cell);

			    	cell=new Cell(new Phrase(10, "$0.00", T7));
			        cell.setBorderWidth(0.0f);
			    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    	table.addCell(cell);
		    	}
		    	*/
		    	
		    	if(!listaComision.isEmpty()){
					for (FmatfTBitComisionInteres element : listaComision) {
						if(element.getRecibo().equals(new Long(cont))){
							cell=new Cell(new Phrase(10,Parser.toFmtMoneda((pago.getPagoMensual()+(element.getComision()==null?0.0:element.getComision())
				    						+(element.getIva_comision()==null?0.0:element.getIva_comision())))+"", T7));
							break;
				    	}
					}	    		
		    	}else{
		    		cell=new Cell(new Phrase(10, Parser.toFmtMoneda(pago.getPagoMensual()), T7));
		    	}
		    	
		    	
		    	
		    	
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    	}	        
	    	cell=new Cell(new Phrase(3,"\n", ef1));
	        cell.setBorderWidth(0.0f);
	    	cell.setColspan(6);
	    	table.addCell(cell);
	    	cell = new Cell();
		      cell.setBorderWidth(0);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(1)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(2)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(3)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(5)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	return table;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR,"Error al crea la tabla de Amortizacion PDF " + e.toString());
	    	falla++;
	    	return null;
	    }
	}
	
	
	public Table tablaAmortizacionComplmento72(OperacionBean amor) 
	{
	    try 
	    {	
	    	Table table = new Table(7);
	    	int H6widths[] = {10,15,15,15,15,15,15};
	    	Cell cell;
	    	table.setPadding(0);
	    	table.setSpacing(0);
	    	table.setBorderWidth(0);
	    	table.setWidths(H6widths);
	    	table.setWidth(100);
	    	
	    	cell=new Cell(new Phrase("Periodo", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	
	    	cell=new Cell(new Phrase("Fecha Pago", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    
	    	cell=new Cell(new Phrase("Saldo Insoluto", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Amortización", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Interés", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("IVA", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	/*
	    	cell=new Cell(new Phrase("Interés Diferido", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("IVA Diferido", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	*/
	    	cell=new Cell(new Phrase("Mensualidad", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	int cont2 = cont;
			CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
			List<FmatfTBitComisionInteres> listaComision= catTarifasExtDAO.findByIdBitacoraComisionProspecto(amor.getOperDB().getProspectoOperaciones().getIdProsOper());
		
	    	for (int i = 0; i < amor.getAmor().getAmortiza().size(); i++){
	    		
	    		if(60L >= amor.getAmor().getAmortiza().get(i).getId().getNumeroRecibo()){
	    			continue;
	    		}
	    		cont2++;
	    		AmortizacionesExt pago = new AmortizacionesExt((Amortizaciones) amor.getAmor().getAmortiza().get(i));
	    		
	    		cell=new Cell(new Phrase(10, String.valueOf(cont2), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	table.addCell(cell);
		    	
	    		cell=new Cell(new Phrase(10, pago.getVencimiento(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);	    		  
	    		
		    	cell=new Cell(new Phrase(10, pago.getMonInsoluto(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonAmortizacion(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonInteres(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		
		    	cell=new Cell(new Phrase(10, pago.getMonIva(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
		    	
		    	/*
		    	if(!listaComision.isEmpty()){
					for (FmatfTBitComisionInteres element : listaComision) {
						if(element.getRecibo().equals(new Long(cont))){
							System.out.println(cont+"::::"+element.getRecibo());

							cell=new Cell(new Phrase(10,Parser.toFmtMoneda(element.getComision()==null?0.0:element.getComision()), T7));
							System.out.println(""+element.getComision());
						    cell.setBorderWidth(0.0f);
					    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    	table.addCell(cell);		

							cell=new Cell(new Phrase(10,Parser.toFmtMoneda(element.getIva_comision()==null?0.0:element.getIva_comision())+"", T7));
							System.out.println(""+element.getIva_comision());
						    cell.setBorderWidth(0.0f);
					    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    	table.addCell(cell);		
							break;
				    	}
					}	    		
		    	}else{
			    	cell=new Cell(new Phrase(10, "$0.00", T7));
			        cell.setBorderWidth(0.0f);
			    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    	table.addCell(cell);

			    	cell=new Cell(new Phrase(10, "$0.00", T7));
			        cell.setBorderWidth(0.0f);
			    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    	table.addCell(cell);
		    	}
		    	*/
		    	
		    	if(!listaComision.isEmpty()){
					for (FmatfTBitComisionInteres element : listaComision) {
						if(element.getRecibo().equals(new Long(cont))){
							cell=new Cell(new Phrase(10,Parser.toFmtMoneda((pago.getPagoMensual()+(element.getComision()==null?0.0:element.getComision())
				    						+(element.getIva_comision()==null?0.0:element.getIva_comision())))+"", T7));
							break;
				    	}
					}	    		
		    	}else{
		    		cell=new Cell(new Phrase(10, Parser.toFmtMoneda(pago.getPagoMensual()), T7));
		    	}
		    	
		    	
		    	
		    	
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    	}	        
	    	cell=new Cell(new Phrase(3,"\n", ef1));
	        cell.setBorderWidth(0.0f);
	    	cell.setColspan(6);
	    	table.addCell(cell);
	    	cell = new Cell();
		      cell.setBorderWidth(0);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(1)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(2)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(3)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(5)), T7)*/);
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	return table;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR,"Error al crea la tabla de Amortizacion PDF " + e.toString());
	    	falla++;
	    	return null;
	    }
	}
	
	
	public Table tablaAmortizacionExtra(OperacionBean amor) 
	{
	    try 
	    {
	      Table table = new Table(8);
	      int H6widths[] = {10,15,15,15,15,15,15,15};
	      Cell cell;
	      table.setPadding(0);
	      table.setSpacing(0);
	      table.setBorderWidth(0);
	      table.setWidths(H6widths);
	      table.setWidth(100);
	      
    	cell=new Cell(new Phrase("Periodo", T7n));
        cell.setBorderWidth(0.0f);
    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    	table.addCell(cell);
	      
	      cell=new Cell(new Phrase("Fecha Pago", T7n));
	      cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Saldo Insoluto", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Amortización", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Interés", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("IVA", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Extraordinario", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Mensualidad", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cont = 0;
	      for (int i = 0; i < amor.getAmor().getAmortiza().size(); i++){
	    	  
    		if(60L < amor.getAmor().getAmortiza().get(i).getId().getNumeroRecibo()){
    			continue;
    		}

	    	  cont++;
	    	  AmortizacionesExt pago = new AmortizacionesExt((Amortizaciones) amor.getAmor().getAmortiza().get(i));
	    		//cell=new Cell(new Phrase(10, pago.getVencimiento(), T7));
	    		
	    		cell=new Cell(new Phrase(10, String.valueOf(cont), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	table.addCell(cell);
	    	  
	    	    cell=new Cell(new Phrase(10, /*String.valueOf(cont)+*/"              "+pago.getVencimiento(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);	    		  
	    		cell=new Cell(new Phrase(10, pago.getMonInsoluto(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonAmortizacion(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonInteres(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonIva(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonExtra(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonMensual(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	      }
	        
	      cell=new Cell(new Phrase(3,"\n", ef2));
	        cell.setBorderWidth(0.0f);
	      cell.setColspan(7);
	      table.addCell(cell);
	      cell = new Cell();
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);

	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(1)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(2)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(3)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(4)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);

	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(5)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error al crea lla tabla de Amortizacion PDF " + e.toString());
	      falla++;
	      return null;
	    }
	
	}
	
	
	public Table tablaAmortizacionExtraComplmento72(OperacionBean amor) 
	{
	    try 
	    {
	      Table table = new Table(8);
	      int H6widths[] = {10,15,15,15,15,15,15,15};
	      Cell cell;
	      table.setPadding(0);
	      table.setSpacing(0);
	      table.setBorderWidth(0);
	      table.setWidths(H6widths);
	      table.setWidth(100);
	      
	    	cell=new Cell(new Phrase("Periodo", T7n));
	        cell.setBorderWidth(0.0f);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	      
	      cell=new Cell(new Phrase("Fecha Pago", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Saldo Insoluto", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Amortización", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Interés", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("IVA", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Extraordinario", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Mensualidad", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      int cont2 = cont;
	      for (int i = 0; i < amor.getAmor().getAmortiza().size(); i++){
	    	  
    		if(60L >= amor.getAmor().getAmortiza().get(i).getId().getNumeroRecibo()){
    			continue;
    		}

	    	  cont2++;
	    	  AmortizacionesExt pago = new AmortizacionesExt((Amortizaciones) amor.getAmor().getAmortiza().get(i));
	    		//cell=new Cell(new Phrase(10, pago.getVencimiento(), T7));
	    	  
	    		cell=new Cell(new Phrase(10, String.valueOf(cont2), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	table.addCell(cell);
	    	  
	    		cell=new Cell(new Phrase(10, /*String.valueOf(cont)+*/"              "+pago.getVencimiento(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);	    		  
	    		cell=new Cell(new Phrase(10, pago.getMonInsoluto(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonAmortizacion(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonInteres(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonIva(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonExtra(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonMensual(), T7));
		        cell.setBorderWidth(0.0f);
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    	table.addCell(cell);
	      }
	        
	      cell=new Cell(new Phrase(3,"\n", ef2));
	        cell.setBorderWidth(0.0f);
	      cell.setColspan(7);
	      table.addCell(cell);
	      cell = new Cell();
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("", T7n));
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);

	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(1)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(2)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(3)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(4)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);

	      cell=new Cell(/*new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(5)), T7)*/);
	        cell.setBorderWidth(0.0f);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      table.addCell(cell);
	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error al crea lla tabla de Amortizacion PDF " + e.toString());
	      falla++;
	      return null;
	    }
	
	}
	
	
	public Paragraph tablaNumeracionHojas(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			
			
			Paragraph pp =null;
			if("S".equals(oper.getTPerson())){
				pp = new Paragraph(new Phrase("Pag 17-17 ", pagina));
			}else {
				pp = new Paragraph(new Phrase("Pag 16-16 ", pagina));
			}
			
			
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}
	
	public Paragraph tablaNumeracionHojas72A(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			
			
			Paragraph pp =null;
			if("S".equals(oper.getTPerson())){
				pp = new Paragraph(new Phrase("Pag 17a-17 ", pagina));
			}else {
				pp = new Paragraph(new Phrase("Pag 16a-16 ", pagina));
			}
			
			
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}
	
	public Paragraph tablaNumeracionHojas72B(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			
			
			Paragraph pp =null;
			if("S".equals(oper.getTPerson())){
				pp = new Paragraph(new Phrase("Pag 17b-17 ", pagina));
			}else {
				pp = new Paragraph(new Phrase("Pag 16b-16 ", pagina));
			}
			
			
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}
	
	private Paragraph headerLogo() throws FinanMadridException{
		try{
//			Paragraph para = new Paragraph();
//			para.add("");
//			para.setAlignment(Element.ALIGN_LEFT);
//	    	Image jpg;
//	    	Chunk ch;
//	    	jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
//	    	jpg.scalePercent(30);
//	    	ch = new Chunk(jpg, 5, -1);
//	    	para.add(ch);
	    	
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_LEFT);
	    	Image jpg;
	    	Chunk ch;
	    	jpg = Image.getInstance(DataHard.ADDSERV + "logo20240109.gif");
	    	jpg.scalePercent(50);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "headerLogo.");
		}
	}
	
	
	public Paragraph obtenerContratoRazonSocial(OperacionBean oper)throws FinanMadridException {

		try
		{
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			
			Paragraph pp = new Paragraph(new Phrase(""+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+""+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tContrato N° "+ oper.getOper().getNumeroContrato(), titulo));
			para.setAlignment(Element.ALIGN_LEFT);
			para.add(pp);
			return para;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "obtenerContratoRazonSocial.");
		}
	}
	
	
	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		generaRelacion(request, response);
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}
	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}
	
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}
	
}