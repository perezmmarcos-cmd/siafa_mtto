package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.CpDAO;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.AccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import hildebrando.framework.util.ConversionNumeroALetra;

public class CartaOperaSinIvaPDF  extends SiafaAction{
	private ActivaManejador activaManejador;

	protected Font nomC = FontFactory.getFont(FontFactory.TIMES, 11, Font.BOLD, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.TIMES, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.TIMES, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.TIMES_BOLD, 8, Font.UNDERLINE);
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	

	public String getColDesc(String colonia)
	{
		if(colonia==null)
			return "";
		try{
			return (new CpDAO()).findById(new Long(colonia)).getAsenta();
		}catch(Exception e){
			return colonia;	
		}
	}
	
	@SuppressWarnings({ "unused", "unchecked" })
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(request.getParameter("idOper")));
			AccesoriosFinanciadosSqlFilter filter = new AccesoriosFinanciadosSqlFilter(oper.getProsOper().getIdProsOper());
			filter.setUniqueOperation(UniqueOperation.single());
			SqlAccesorios accesorios = (SqlAccesorios) getFilterService().getUniqueResultBySqlFilter(filter);
			
			/*
			 * 
			 * 
			 * */
			
			VwMontoFinanciado vwMontoFinanciado =(VwMontoFinanciado)getSiafaManejador().findUniqueByProperties(VwMontoFinanciado.class, "idProsOper = ?", oper.getProsOper().getIdProsOper());
			
		    int pesos = (int)Parser.round(vwMontoFinanciado.getMonto());
		    int cents = (int)(Parser.round(Parser.round(vwMontoFinanciado.getMonto()) - pesos) * 100);
		    ConversionNumeroALetra conv = new ConversionNumeroALetra();
		    /*VERIFICAR SI SE METEN TODOS LOS ACESORIOS MPM*/
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(headerLogo());
			Paragraph p1 = new Paragraph("",t7);
			p1.add(new Phrase(10, "\n" + "Fecha firma: "+Parser.shDate(oper.getOperDB().getFechaFirma())+"\n\n\n\n" +
			"", t7));
			p1.setAlignment(Element.ALIGN_JUSTIFIED);
			
			
			p1.add(new Phrase(10, "\n"+
			"", t7));
			String direccionFinal = "";
			List<Prospecto> prospectoNuevoLista = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (27) and statusActivo = 'S' ",accesorios.getIdProsOper());
			if(!prospectoNuevoLista.isEmpty()){
				  for (Prospecto element : prospectoNuevoLista) {
					  Domicilios domi = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", element.getId().getIdAccesorio());
				      direccionFinal = "Calle: "+((domi.getCalle()==null)?"":domi.getCalle())+"; No Ext: "+((domi.getNumeroExt()==null)?"":domi.getNumeroExt())+"; Ciudad: "+
					  ((domi.getCatCiudades()==null)?"":domi.getCatCiudades().getDescripcion())+"; Estado: "+((domi.getCatEstados()==null)?"":domi.getCatEstados().getDescripcion())+"; CP: "+((domi.getCp()==null)?"":domi.getCp())+" Colonia:"+getColDesc(domi.getColonia());
				  }	
			}
				
			
			p1.add(new Phrase(10, "En mi carácter de persona física con actividad empresarial con RFC "+oper.getRFC()+" y señalando " +
		    		  			  "como domicilio fiscal el ubicado en "+direccionFinal+", para efectos del segundo párrafo del inciso b) de la " +
		    		  			  "fracción X del artículo 15 de la Ley del Impuesto al Valor Agregado y 39 de su Reglamento, " +
		    		  			  "manifiesto bajo protesta de decir verdad que el crédito que me será otorgado por "+Mensajes.messages.getMessage("general.razon.social")+", en cantidad de "+Parser.toMoneda(vwMontoFinanciado.getMonto())+" ("+new String(conv.convertirLetras(pesos)+ " PESOS " + cents + "/100 MN").toUpperCase()+") " +
		    		  			  "será utilizado en su totalidad para la adquisición de bienes de inversión que serán utilizados para la consecución de mis actividades empresariales, o para habilitación.\n\n " +
		    		  			  
//		    		  			  "Estoy consciente de que en caso de no utilizar el crédito para los fines antes mencionados me será cobrado el IVA correspondiente a los intereses.\n\n" +
		    		  			  
		    		  			  "Se adjunta copia de mi cédula del Registro Federal de Contribuyentes a fin de demostrar que me encuentro dada de alta ante el Servicio de Administración Tributaria como persona física con actividad empresarial.\n\n"+
		    		  			  "\n\n", t7));	
			
			p1.add(new Phrase(10, "" +
		    		  			  "" +
		    		  			  "\n", t7));	

			document.add(p1);
			
			
			Paragraph p2 = new Paragraph("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAtentamente\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\n\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t_________________________________\n",t7);
			p2.add(new Phrase(10, " \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+oper.getTitular()+" " +
			"", t7));
			p2.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(p2);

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
			throw new FinanMadridException(e, "error.general", "Error al Generar Anexo Buro PDF.");
		}
		return null;
	}
	
	private Paragraph headerLogo() throws FinanMadridException{
		try{
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_CENTER);
	    	Image jpg;
	    	Chunk ch;
	    	jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
	    	jpg.scalePercent(40);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}


	
}