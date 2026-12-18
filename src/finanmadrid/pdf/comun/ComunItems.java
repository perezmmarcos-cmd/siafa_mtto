package finanmadrid.pdf.comun;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.lowagie.text.Cell;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.persistencia.ext.pojo.VariantesExtraExt;

public class ComunItems 
{
	public static Paragraph setNSpaces(int ns, Font font)
	{
		Paragraph para = new Paragraph();
		for(int i =0; i<ns; i++)
		{
			para.add(setSpace(15, font));
		}
		return para;
	}

	public static Paragraph setSpace(float inter, Font font)
	{
		return new Paragraph(new Phrase(inter, " ", font));
	}

	public static void ponLogo(Document document, HttpServletRequest req)throws Exception 
	{
		Image jpg;
		Chunk ch=null;
		Phrase p;
		HeaderFooter header;
		try
		{
			jpg = Image.getInstance( DataHard.ADDSERV + "logo3.gif" );
		    jpg.scalePercent(50);
		    ch = new Chunk(jpg, -15, -25);
		    p=new Phrase(10,"\n");
			p.add(ch);
		}catch(Exception e){
			Logger.log(Logger.ERROR,"Excepcion que eta ocurriendo por la imagen.");
			p=new Phrase(10,"\n");
		}
		header = new HeaderFooter(p, false);
		header.setAlignment(Element.ALIGN_RIGHT);
		header.setBorder(0);
		document.setHeader(header);
	}

	  /**
	   * Descripción: Método que crea la tabla que contiene el importe a pagar junto con las imagenes de los bancos
	   * @param datos ArrayList necesarios para rellenar los datos de la tabla del importe
	   * @param _req HttpServletRequest necesario para hacer la referencia del URL dinamico
	   * @return Table tabla creada y llena por datos del SP
	   */
	public static Table tableBanks(OperacionBean oper) 
	{
	    try 
	    {
	    	Table table = new Table(2);
	    	int H2widths[] = {70, 25};
	    	Image jpg;
	    	Chunk chs[] = new Chunk[6];
	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(2);
	    	table.setSpacing(0);
	    	table.setBorder(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	try 
	    	{
	    		jpg = Image.getInstance(DataHard.ADDSERV + "banamex.jpg");
	    		jpg.scalePercent(50);
	    		chs[0] = new Chunk(jpg, 0, -5);
	    		jpg = Image.getInstance(DataHard.ADDSERV + "bancomer.jpg");
	    		jpg.scalePercent(50);
	    		chs[2] = new Chunk(jpg, 0, -5);
	    		jpg = Image.getInstance(DataHard.ADDSERV + "scotiabank.jpg");
	    		jpg.scalePercent(50);
	    		chs[3] = new Chunk(jpg, 0, -5);
	    		jpg = Image.getInstance(DataHard.ADDSERV + "serfin.jpg");
	    		jpg.scalePercent(50);
	    		chs[4] = new Chunk(jpg, 0, -5);
	    	} catch (Exception e) {
	    		Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen.");
	    		for(int i=0; i <chs.length; i++)
	    		{
	    			if(chs[i]== null)
	    				chs[i] = new Chunk();
	    		}
	    	}
	    	p = new Phrase();
	    	p.add(chs[0]);
	    	p.add(new Phrase("          PA: " + oper.getOper().getReferenciaUnica() + "\n\n"));
	    	//p.add(chs[1]);
	    	//p.add(new Phrase("       TXN 5503 RAP 6863 REF: " + oper.getOper().getReferenciaUnica() + "\n\n"));
	    	p.add(chs[2]);
	    	p.add(new Phrase("     CIE: 664332 REF: " + oper.getOper().getReferenciaUnica() + "\n\n"));
	    	p.add(chs[3]);
	    	p.add(new Phrase("     CONV. 2489 REF: " + oper.getOper().getReferenciaUnica() + " \n\n"));
	    	p.add(chs[4]);
	    	p.add(new Phrase("     CTA:65501701987 REF: " + oper.getOper().getReferenciaUnica() + " \n\n"));
	    	cell = new Cell(p);
	    	cell.setColspan(2);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	table.addCell(cell);
	    	return table;
	    } catch (Exception E) {
	    	Logger.log(Logger.ERROR, "Error en la creacion de TablaImporte PDF" + E.toString());
	    	return null;
	    }
	}
	  
	public static Table tableExtraPay(OperacionBean oper)
	{
		try 
		{
			int sfont = 8;
			List<VariantesExtraExt> epays = oper.getSol().getOperBean().getExtPays();
			if(epays.size() > 9)
				sfont -= 2;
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

		    if(oper.getSol().getOperBean().getExtPays()==null || oper.getSol().getOperBean().getExtPays().size() ==0)
		    	return table;
		        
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

		    
		    for(VariantesExtraExt epay : epays)
		    {
		    	p = new Phrase(10, epay.getFechaPago(), a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    table.addCell(cell);

			    p = new Phrase(10, epay.getImportePago(), a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    table.addCell(cell);
		    }

		    return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de ResumenFechaMonto PDF " + e.toString());
		    return null;
		}
	}

}
