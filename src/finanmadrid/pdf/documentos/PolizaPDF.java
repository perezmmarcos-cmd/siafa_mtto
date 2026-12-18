package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import com.lowagie.text.Cell;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.documentos.PolizaBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.servicios.ServiciosManejador;

@SuppressWarnings("unchecked")
public class PolizaPDF extends Action 
{
	private ActivaManejador activaManejador ; 
	public ActivaManejador getActivaManejador() {
		return activaManejador;
	}

	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	private static final long serialVersionUID = 1L;
	private Font A6, A6n, A8, A8n, ef1; 
	private int fallas;

	/**
	 * Descripción: Método que inicializa las fuentes necesarias para la Poliza
	 * 
	 * @return
	 */
	public void creaFuentes() 
	{
		try {
			A6 = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A6n = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			ef1 = FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "error al inicializar fuentes " + e.toString());
			e.printStackTrace();
			fallas++;
		}
	}

	public PolizaPDF() {
	}

	

	/**
	 * Proceso requesr usando la clase Action y ReqUtility
	 * 
	 * @param _req
	 *            HttpServletRequest
	 * @param _res
	 *            HttpServletResponse
	 * @throws ServletException
	 * @throws IOException
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		request.getContextPath();
		generaRelacion(request, response);
		return null;
	}

	public Table tableLogos(HttpServletRequest req) 
	{
		Table table = null;
		try {
			table = new Table(2);
			//table.setDefaultCellBorder(0);
			table.setBorder(0);
			table.setWidth(100);
			Image jpg;
			Chunk ch;
			Phrase p;
			Cell cell = new Cell();
			jpg = Image.getInstance(DataHard.ADDSERV + "logo_mapfre.gif");
			jpg.scalePercent(50);
			ch = new Chunk(jpg, 0, -5);
			p = new Phrase(10, "");
			p.add(ch);
			cell.add(p);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
			jpg.scalePercent(50);
			ch = new Chunk(jpg, 0, -5);
			p = new Phrase(10, "");
			p.add(ch);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(0);
			table.addCell(cell);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen.");
		}

		return table;
	}

	/**
	 * Descripción: Método que crea la tabla que contiene el Logo de Mapfre y el
	 * numero de poliza
	 * 
	 * @param polizaVO
	 *            PolizaVO contiene los datos necesarios para rellenar la poliza
	 * @param _req
	 *            HttpServletRequest necesario para obtener la URL dinamica
	 * @return Table contiene la tabla llena de informacion
	 */
	public Table tablaUno(HttpServletRequest _req, PolizaBean polizaVO) {
		try {
			Table table = new Table(3);
			Table table2 = new Table(2);
			int H3widths[] = { 30, 40, 30 };
			String sply[];
			// Image jpg;
			// Chunk ch;
			Cell cell;
			Phrase p;
			table.setPadding(2);
			//table.setDefaultCellBorder(0);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H3widths);
			table.setWidth(100);
			table.setPadding(2);
			//table2.setDefaultCellBorder(0);
			table2.setSpacing(0);
			table2.setBorderWidth(1);
			table2.setWidths(new int[] { 50, 50 });
			table2.setWidth(100);
			p = new Phrase(10, "MANUEL AVILA CAMACHO 50 P 4 LOMAS DE CHAPULTEPEC I SECCION MIGUEL HIDALGO,\nMIGUEL HIDALGO DISTRITO FEDERAL 11000\n" +
				"Tel. 52-30-70-00 R.F.C. MTE-440316 E54", ef1);
			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(polizaVO.getCAMPO1(), A8));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBorder(0);
			table.addCell(cell);
			sply = polizaVO.getCAMPO3().split(":");
			cell = new Cell(new Phrase(10, sply[0].trim() + ":", A8));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(Rectangle.LEFT | Rectangle.TOP);
			
			table2.addCell(cell);
			cell = new Cell(new Phrase(10, sply[1].trim(), A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(Rectangle.RIGHT | Rectangle.TOP);
			
			table2.addCell(cell);
			sply = polizaVO.getCAMPO4().split(":");
			cell = new Cell(new Phrase(10, sply[0].trim() + ":", A8));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(Rectangle.LEFT);
			
			table2.addCell(cell);
			cell = new Cell(new Phrase(10, sply[1].trim(), A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(Rectangle.RIGHT);
			
			table2.addCell(cell);
			sply = polizaVO.getCAMPO5().split(":");
			cell = new Cell(new Phrase(10, sply[0].trim() + ":", A8));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(Rectangle.LEFT | Rectangle.BOTTOM);
			
			table2.addCell(cell);
			cell = new Cell(new Phrase(10, sply[1].trim(), A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(Rectangle.RIGHT | Rectangle.BOTTOM);
			
			table2.addCell(cell);
			table.insertTable(table2);
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla1 PDF " + e.toString());
			fallas++;
			return null;
		}
	}

	/**
	 * Descripción: Método que crea la tabla que contiene todos los datos de la
	 * Poliza, hasta la firma y el codigo de barras
	 * 
	 * @param polizaVO
	 *            PolizaVO contiene los datos necesarios para rellenar la poliza
	 * @param _req
	 *            HttpServletRequest necesario para obtener la URL dinamica
	 * @param poliza
	 *            String contiene el numero de la poliza
	 * @return Table contiene la tabla llena de informacion
	 */

	public Table tablaDos(HttpServletRequest _req, PolizaBean polizaVO,
			String poliza) {
		try {
			Table table = new Table(5);
			Table table2 = new Table(2);
			int H5widths[] = { 20, 20, 20, 20, 20 };
			Cell cell;
			Phrase p;
			//String temp[], strin;
			table.setWidths(H5widths);
			table.setWidth(100);
			table.setPadding(2);
			table.setSpacing(2);
			table.setBorder(0);
			table2.setWidths(new int[] { 50, 50 });
			table2.setWidth(100);
			table2.setPadding(2);
			table2.setSpacing(2);
			table2.setBorder(1);

			cell = new Cell(new Phrase(10, polizaVO.getCAMPO7() + polizaVO.getCAMPO8() + polizaVO.getCAMPO9(), A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			
			table.addCell(cell);
			cell = new Cell(new Phrase(polizaVO.getCAMPO10() + polizaVO.getCAMPO11() + polizaVO.getCAMPO12(), A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			
			//temp = polizaVO.getCAMPO13().split("");
			//strin = ;
			cell = new Cell(new Phrase(10, 
				polizaVO.getCAMPO13().replace("Sexo:","                                         Sexo:") + polizaVO.getCAMPO14(), A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(5);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO16().trim() + "\n", A8n);
			p.add(new Phrase(10, polizaVO.getCAMPO17().trim(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(2);
			// table.setCellpadding(4);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO18(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO19(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO20(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO21(), A8n));
			cell = new Cell(p);
			cell.setColspan(2);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			String vigencia = polizaVO.getCAMPO16();
			vigencia = vigencia.substring(33, 43);
			p = new Phrase(10, polizaVO.getCAMPO22(), A8);
			p.add(new Phrase(10, /*polizaVO.getCAMPO23()*/vigencia, A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO24(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO25(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO26(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO27(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO28(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO29(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, "Gestor de Cobro:\n", A8);
			p.add(new Phrase(10, polizaVO.getCAMPO31(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO32(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO33(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO34(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO35(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO36(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO37(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO38(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO39(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO40(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO41(), A8n));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			p = new Phrase(10, polizaVO.getCAMPO42(), A8);
			p.add(new Phrase(10, polizaVO.getCAMPO43(), A8));
			cell = new Cell(p);
			cell.setColspan(5);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			
			table.addCell(cell);
			cell = new Cell();
			cell.setColspan(5);
			cell.setBorder(0);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de TablaDOS PDF "
					+ e.toString());
			fallas++;
			return null;
		}
	}

	private ArrayList arrayDetalle(String campo) {
		String linea[] = campo.split("\n");
		ArrayList tablaDetalle = new ArrayList();
		for (int j = 11; j < linea.length; j++) {
			String sply[] = linea[j].split("  ");
			ArrayList renglon = new ArrayList();
			for (int i = 0; i < sply.length; i++)
				if (!sply[i].equals(""))
					renglon.add(sply[i].trim());

			tablaDetalle.add(renglon);
		}

		return tablaDetalle;
	}

	private List<String> arrayAuto(String campo) 
	{
		List<String> auto = new ArrayList<String>();
		String linea[] = campo.split("\n");
		int indices[] = new int[20];
		indices[1] = linea[1].indexOf(":");
		indices[2] = linea[1].indexOf("Uso:");
		indices[3] = linea[1].indexOf(":", indices[2]);
		indices[4] = linea[1].indexOf("Placas:");
		indices[5] = linea[1].lastIndexOf(":");
		if(indices[1] > -1 && indices[2] > -1 && linea[1].length() > indices[1] + 1 && linea[1].length() > indices[2])
			auto.add(linea[1].substring(indices[1] + 1, indices[2]).trim());
		if(indices[3] > -1 && indices[4] > -1 && linea[1].length() > indices[3] + 1 && linea[1].length() > indices[4])
			auto.add(linea[1].substring(indices[3] + 1, indices[4]).trim());
		if(indices[5] > -1 && linea[1].length() > indices[5] + 1 ) 
			auto.add(linea[1].substring(indices[5] + 1, linea[1].length()).trim());
		indices[6] = linea[2].indexOf(":");
		indices[7] = linea[2].indexOf("Tipo:");
		indices[8] = linea[2].indexOf(":", indices[7]);
		indices[9] = linea[2].indexOf("Año de fabricación:");
		indices[10] = linea[2].lastIndexOf(":");
		if(indices[6] > -1 && indices[7] > -1 && linea[2].length() > indices[6] + 1 && linea[2].length() > indices[7])
			auto.add(linea[2].substring(indices[6] + 1, indices[7]).trim());
		if(indices[8] > -1 && indices[9] > -1 && linea[2].length() > indices[8] + 1 && linea[2].length() > indices[9])
			auto.add(linea[2].substring(indices[8] + 1, indices[9]).trim());
		if(indices[10] > -1 && linea[2].length() > indices[10] + 1 )
			auto.add(linea[2].substring(indices[10] + 1, linea[2].length()).trim());

		indices[11] = linea[3].indexOf(":");
		indices[12] = linea[3].indexOf("Remolque:");
		indices[13] = linea[3].indexOf(":", indices[12]);
		indices[14] = linea[3].indexOf("Valor:");
		indices[15] = linea[3].indexOf(":", indices[14]);
		indices[16] = linea[3].indexOf("M-M-T:");
		indices[17] = linea[3].lastIndexOf(":");
		if(indices[11] > -1 && indices[12] > -1 && linea[3].length() > indices[11] + 1 && linea[3].length() > indices[12])
			auto.add(linea[3].substring(indices[11] + 1, indices[12]).trim());
		if(indices[13] > -1 && indices[14] > -1 && linea[3].length() > indices[13] + 1 && linea[3].length() > indices[14])
			auto.add(linea[3].substring(indices[13] + 1, indices[14]).trim());
		if(indices[15] > -1 && indices[16] > -1 && linea[3].length() > indices[15] + 1 && linea[3].length() > indices[16])
			auto.add(linea[3].substring(indices[15] + 1, indices[16]).trim());
		if(indices[17] > -1 && linea[3].length() > indices[17] + 1)
			auto.add(linea[3].substring(indices[17] + 1, linea[3].length()).trim());
		return auto;
	}

	private Table tablaAuto(List<String> auto,String indicePoliza) 
	{
		Table table = null;
		Cell cell;
		try {
			table = new Table(6);
			table.setWidth(100);
			table.setBorderWidthTop(0.5f);
			table.setBorderWidthLeft(0.5f);
			table.setBorderWidthRight(0.5f);
			table.setBorderWidthBottom(0);
			table.setPadding(0.5f);
			table.setWidths(new int[] { 20, 14, 14, 25, 15, 12 });
			//table.setDefaultHorizontalAlignment(Element.ALIGN_RIGHT);
			cell = new Cell(new Phrase("Descripción de la Unidad:  ", A8));
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase(auto.size() > 0 ? auto.get(0) : "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase("Uso:  ", A8));
			cell.setBorder(0);
			table.addCell(cell);
			
			//poliza de camion
			if(indicePoliza.equals("402")){
				cell = new Cell(new Phrase("COMERCIAL", A8));
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				cell.setBorder(0);
			//poliza automovil	
			}else{
				cell = new Cell(new Phrase(auto.size() > 1 ? auto.get(1) : "", A8));
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				cell.setBorder(0);
			}
			
			table.addCell(cell);
			cell = new Cell(new Phrase("Placas:  ", A8));
			cell.setBorder(0);
			
			table.addCell(cell);
			cell = new Cell(new Phrase(auto.size() > 2 ? auto.get(2) : "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			
			table.addCell(cell);
			cell = new Cell(new Phrase("Marca:  ", A8));
			//cell.setBorder(Rectangle.LEFT);
			cell.setBorder(0);
			
			table.addCell(cell);
			cell = new Cell(new Phrase(auto.size() > 3 ? auto.get(3) : "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			cell = new Cell();
			
			cell = new Cell(new Phrase("Tipo:  ", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(auto.size() > 4 ? auto.get(4) : "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Año de Fabricación:  ", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(auto.size() > 5 ? auto.get(5) : "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("No de Serie:  ", A8));
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(auto.size() > 6 ? auto.get(6) : "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Remolque:  ", A8));
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase((auto.size() > 7 ? auto.get(7) : "") + "          Valor:  " + (auto.size() > 8 ? auto.get(8) : ""), A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("M-M-T:  ", A8));
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(auto.size() > 9 ? auto.get(9) : "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de tablaAuto  PDF" + e.toString());
			return null;
		}
	}

	// public Table tablaDetalle( ArrayList detalle,String CAMPO44A1, String
	// CAMPO44A2,String CAMPO44AA) {

	public Table tablaDetalle(ArrayList detalle, String CAMPO44A,
			String CAMPO44AA) {
		Table table = null;
		Cell cell;
		try {
			table = new Table(5);
			table.setWidth(100);
			table.setWidths(new int[] { 32, 19, 17, 18, 13 });
			table.setBorderWidthBottom(0.5f);
			table.setBorderWidthLeft(0.5f);
			table.setBorderWidthRight(0.5f);
			table.setBorderWidthTop(0);
			//table.setDefaultHorizontalAlignment(Element.ALIGN_RIGHT);
			//table.setDefaultCellBorder(0);

			cell = new Cell(new Phrase(10, "Coberturas", A8));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			//cell.setBorder(Rectangle.LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(10, "Límite máximo de responsabilidad", A8));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(10, "Deducible", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(10, "Primas", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			//cell.setBorder(Rectangle.RIGHT);
			cell.setBorder(0);
			table.addCell(cell);
//			table.setDefaultCellBorder(0);
			for (int i = 0; i < detalle.size(); i++) 
			{
				ArrayList renglon = (ArrayList) detalle.get(i);
				for (int j = 0; j < renglon.size(); j++) 
				{
					if (j == 2 && renglon.size() == 3) 
					{
						cell = new Cell();
						cell.setColspan(2);
						cell.setBorder(0);
						table.addCell(cell);
						cell = new Cell(new Phrase(10, (String) renglon.get(j),A8));
						//cell.setBorder(Rectangle.RIGHT);
						cell.setHorizontalAlignment(Element.ALIGN_LEFT);
						cell.setBorder(0);
						table.addCell(cell);
					} else {
						cell = new Cell(new Phrase(10, (String) renglon.get(j), A8));
						cell.setHorizontalAlignment(Element.ALIGN_LEFT);
						//if (j == 0)cell.setBorder(Rectangle.LEFT); else if (j == 4) cell.setBorder(Rectangle.RIGHT);
						cell.setBorder(0);
						table.addCell(cell);
						
						if (j == renglon.size() - 1 && j != 4) 
						{
							cell = new Cell();
							//cell.setBorder(Rectangle.RIGHT);
							cell.setColspan(4 - j);
							cell.setBorder(0);
							table.addCell(cell);
						}
					}
				}
			}
			cell = new Cell();
			cell.setColspan(3);
			//cell.setBorder(Rectangle.LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			// String temp[]=CAMPO44AA.split(":"); //PRIMA NETA
			cell = new Cell(new Phrase(10, "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBorder(0);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(10, "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			//cell.setBorder(Rectangle.RIGHT);
			cell.setBorder(0);
			table.addCell(cell);
			
			//table.setDefaultHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell = new Cell( new Phrase( 10, "EL LIM. MAX. RC DAÑOS A TERCEROS (LUC) ES DE: 1,000,000.EQUIV. A LA SUMA DE LOS " +
				"LIMITES DE COBERTURAS RCP Y RCB \n", A8));
			cell.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			cell.setColspan(5);
			cell.setBorder(0);
			table.addCell(cell);
//			table.setDefaultHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell = new Cell( new Phrase( 10, 
				"EN CASO DE SINIESTRO FAVOR DE COMUNICARSE AL: 01800 8-49-85-85 Y EN EL D.F. 59-50-77-77 \n\n\n", A8));
			//cell.setBorder(Rectangle.LEFT | Rectangle.RIGHT);
			cell.setColspan(5);
			cell.setBorder(0);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de tablaDetalle  PDF " + e);
			return null;
		}
	}

	/**
	 * Descripción: Método que crea la tabla que contiene EL BENEFICIARIO
	 * PREFERENTE DE LA POLIZA
	 * 
	 * @param polizaVO
	 *            PolizaVO contiene los datos necesarios para rellenar la poliza
	 * @return Table contiene la tabla llena de informacion
	 */

	public Table tablaTres(PolizaBean polizaVO, OperacionBean oper) {
		try {
			int intPlazo = Integer.parseInt(oper.getSol().getOperBean().getCot().getPlazo());
			// int intAnio= Integer.parseInt(datos.getStrAnio().trim());

			Table table = new Table(1);
			table.setBorderWidth(0);
			table.setPadding(2);
			table.setSpacing(0);
			table.setWidth(100);
			Phrase p;
			p = new Phrase(15,"EL BENEFICIARIO PREFERENTE DE ESTA POLIZA ES: \n", A6);
			p.add(new Phrase(10, ""+Mensajes.messages.getMessage("general.razon.social")+" \n", A6n));
			p.add(new Phrase(10,"EL CONTRATANTE NO PODRA HACER NINGUNA MODIFICACION A LOS TERMINOS DE CONTRATO DE SEGURO A QUE SE "
				+ "REFIERE ESTA POLIZA SIN LA AUTORIZACION POR ESCRITO DEL BENEFICIARIO PREFERENTE. ",A6));
			p.add(new Phrase(10,
				"LOS DEMAS TERMINOS, CONDICIONES Y EXCEPCIONES DE LA PRESENTE POLIZA QUEDAN SIN VARIACION ALGUNA. \n",A6));

			if (oper.getSol().getOperBean().getVehi().getVehi().getUsado().equals("S")) 
			{
				p.add(new Phrase(10, "LA UNIDAD ESTA ASEGURADA " + intPlazo + " MESES A VALOR COMERCIAL \n", A6n));
			} else {
				if (intPlazo <= 12) 
				{
					p.add(new Phrase(10, "LA UNIDAD ESTA ASEGURADA " + intPlazo + " MESES A VALOR FACTURA \n", A6n));
				} else {
					p.add(new Phrase(10,"LA UNIDAD ESTA ASEGURADA LOS PRIMEROS 12 MESES A VALOR FACTURA, ",A6n));
					p.add(new Phrase(10,"Y EL PERIODO RESTANTE ES A VALOR COMERCIAL \n",A6n));
				}
			}
			table.addCell(new Cell(p));
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla1 PDF " + e.toString());
			fallas++;
			return null;
		}
	}

	public Table tablaFirma(String poliza, HttpServletRequest req, PolizaBean polizaVO, PdfContentByte cb) 
	{
		try {
			Table table = new Table(1);
			table.setPadding(2);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidth(100);
			Phrase p;
			Cell cell;
			Chunk ch;
			Image jpg;
			p = new Phrase(10, "Este testimonio de lo cual MAPFRE TEPEYAC, S.A. firma la presente forma en México, D.F.\n" +
				"Autorización C.N.S.F. S0041-0004-2012\n\n", A8);
			Parser par = new Parser();
			p=new Phrase(10,"Este testimonio de lo cual MAPFRE TEPEYAC, S.A. firma la presente forma en México, D.F.\nAutorización C.N.S.F. S0041-0004-2012\n\n",A8);
		       String strFontsPath =  par.getPathApp("fonts") + "CODE39.TTF";
		       
		    try
		    {
		    	 com.lowagie.text.pdf.Barcode39 barcode39 = new com.lowagie.text.pdf.Barcode39();
		    	 BaseFont.createFont(strFontsPath, "winansi", false);
		    	 barcode39.setFont(BaseFont.createFont(strFontsPath, "winansi", false));
		    	 barcode39.setSize(10);
		    	 barcode39.setCode(poliza);
		    	 barcode39.setStartStopText(false);
		         Image image39 = barcode39.createImageWithBarcode(cb, null, null);
		         ch = new Chunk(image39,5,-13);
		         p.add(ch);
		    }catch(Exception e){
		         Logger.log(Logger.ERROR,"Error al crear el barcode!"+e.toString());
		    }
			 
			p.add(new Phrase(10,"\n                                                                                            " +
					"                                                                        ",A8));
			try 
			{
				jpg = Image.getInstance(DataHard.ADDSERV + "Firma_Autos_Miguel_Angel_Coello_Con_Mapfre_70por.jpg");
				jpg.scalePercent(40);
				ch = new Chunk(jpg, 0, -5);
				p.add(ch);
				p.add(new Phrase("\n\n"));
			} catch (Exception e) {
				Logger.log(Logger.ERROR,
						"Excepcion que eta ocurriendo por la imagen.");
			}

			cell = new Cell(p);
			table.addCell(cell);
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de TablaFirma PDF "
					+ e.toString());
			fallas++;
			return null;
		}
	}

	/**
	 * Descripción: Método que crea el PDF del Recibo
	 * 
	 * @param _req
	 *            HttpServletRequest necesario para obtener la URL dinamica del
	 *            sitio
	 * @param _res
	 *            HttpServletResponse
	 * @return
	 */
	public void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{
		//HttpSession session = req.getSession(false);
		
        OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(req.getParameter("idOper"))); //(OperacionBean) session.getAttribute("bean");
		creaFuentes();
		fallas = 0;
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			PdfContentByte cb = writer.getDirectContent();

			document.newPage();
			int i = 0;
			String poliza = "", temp = "";
			if (req.getParameter("poliza") != null)
				poliza = req.getParameter("poliza");
			poliza = oper.getOper().getPolizaAuto();
			ServiciosManejador manejador = new ServiciosManejador();
			org.w3c.dom.Document xml = manejador.mkPolizaGeneral(poliza);
			
			RegistroTiempos tiempo = new RegistroTiempos("IMPRESION_AUTO","WS");
			tiempo.start();
			PolizaBean polizaVO = (PolizaBean) manejador.generaPoliza(xml);//recibimos la informacion del xml[aca ya estan los datos]
			tiempo.detener();
			tiempo.imprimir();
			
			if (polizaVO == null || polizaVO.getCAMPO44().equals(""))
				Logger.log(Logger.ERROR,"error al intentar obtener los datos del Web-Service Poliza VO");
			document.add(tableLogos(req));
			document.add(tablaUno(req, polizaVO));
			
			String indicePoliza = "";
			if(polizaVO.getPOLIZA()!=null){
				if(polizaVO.getPOLIZA().length()>3){
					indicePoliza = polizaVO.getPOLIZA().substring(0, 3);
				}
			}
			
			polizaVO.getPOLIZA();
			document.add(tablaDos(req, polizaVO, poliza));
			document.add(tablaAuto(arrayAuto(polizaVO.getCAMPO44()),indicePoliza));
			i = polizaVO.getCAMPO44().indexOf("Prima Neta");
			if (i > -1)
				temp = polizaVO.getCAMPO44().substring(0, i);
			else
				temp = polizaVO.getCAMPO44();

			document.add(tablaDetalle(arrayDetalle(temp), polizaVO.getCAMPO44(), polizaVO.getCAMPO44()));
			document.add(tablaFirma(poliza, req, polizaVO, cb));
			document.add(new Phrase(10, "\n\nMANUEL AVILA CAMACHO 50 P 4 LOMAS DE CHAPULTEPEC I SECCION MIGUEL HIDALGO\n " 
				+ "MIGUEL HIDALGO DISTRITO FEDERAL 11000 Tel. 5230 7000 R.F.C. FME050125MS0",A8));
			document.add(tablaTres(polizaVO, oper));

			if (document != null)
				document.close(); // CERRANDO EL DOCUMENTO
			if (fallas == 0) {
				res.setContentType("application/pdf");
				res.setContentLength(baos.size());
				ServletOutputStream out = res.getOutputStream();
				baos.writeTo(out);
				out.flush();
			} else
				res.sendRedirect("errorPagePoliza.jsp");
		} catch (Exception ie) {
			Logger.log(Logger.ERROR, "En relrep1  : " + ie.toString());
			ie.printStackTrace();
			try {
				res.sendRedirect("errorPagePoliza.jsp");
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
			}
		}
	}
}
