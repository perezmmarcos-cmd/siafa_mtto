package finanmadrid.pdf.comision;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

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
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.decora.DomDeco;
import finanmadrid.comun.dominio.decora.TelDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.comision.ReciboPagoComisionForm;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelComisionistaDomicilios;
import finanmadrid.persistencia.pojo.RelComisionistaTelefonos;
import finanmadrid.persistencia.pojo.RepresentantesLegales;
import finanmadrid.persistencia.pojo.Telefonos;

public class ReciboPagoComisionPDF extends SiafaAction {
	private ImpuestosService impuestosManejador;
	
	private Font A4, A5, A6, A8, A6n, A8n, A10n, A8ns, C6n, A7, A7n;
	private int falla;

	/**
	 * Descripción: Método que inicializa las fuentes necesarias para el recibo
	 * 
	 * @return
	 * */
	private void creaFuentes() {
		try {
			A4 = FontFactory.getFont(FontFactory.HELVETICA, 4, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A5 = FontFactory.getFont(FontFactory.HELVETICA, 5, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A6 = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A7 = FontFactory.getFont(FontFactory.HELVETICA, 7, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A6n = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A7n = FontFactory.getFont(FontFactory.HELVETICA, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A10n = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8ns = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			C6n = FontFactory.getFont(FontFactory.COURIER, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));

		} catch (Exception E) {
			Logger.log(Logger.ERROR, "error creaFuentes" + E.toString());
			falla++;
		}
	}

	/**
	 * Proceso requesr usando la clase Action y ReqUtility
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReciboPagoComisionForm reciboPagoComisionForm = (ReciboPagoComisionForm)form;
		PagoComisiones pagoComision = (PagoComisiones) siafaManejador.findById(reciboPagoComisionForm.getIdPagoComision(), PagoComisiones.class);
		generaRelacion(pagoComision, response);
		return null;
	}

	/**
	 * Descripción: Método que crea el PDF del Recibo
	 * 
	 * @param req
	 * @param res
	 */
	private void generaRelacion(PagoComisiones pagoComision, HttpServletResponse res) {
		creaFuentes();
		try {
			
			falla = 0;
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			PdfWriter.getInstance(document, baos);
			document.open();
			recibo(document, pagoComision);
			if (document != null)
				document.close();
			if (falla == 0) {
				res.setContentType("application/pdf");
				res.setContentLength(baos.size());
				baos.writeTo(res.getOutputStream());
				res.getOutputStream().flush();
				return;
			}
			res.sendRedirect("errorPage.jsp");
		} catch (IllegalStateException ie) {
			Logger.log(Logger.ERROR, "En relrep1  : " + ie.toString());
			ie.printStackTrace();
			try {
				res.sendRedirect("errorPage.jsp");
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
			}
		} catch (DocumentException de) {
			Logger.log(Logger.ERROR, "Error  : " + de + de.getMessage());
			de.printStackTrace();
			try {
				res.sendRedirect("errorPage.jsp");
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
			}

		} catch (Exception ex) {
			Logger.log(Logger.ERROR, "Error EXC : " + ex + ex.getMessage());
			ex.printStackTrace();
			try {
				res.sendRedirect("errorPage.jsp");
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
			}
		}
	}

	/**
	 * Descripción: Método que imprime en el documento
	 */

	private void recibo(Document document, PagoComisiones pagoComisiones) throws Exception {
		document.newPage();
		
		document.add(tablaEncabezado(pagoComisiones));
		PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(pagoComisiones.getRelComisionistaOperaciones().getId().getOperaciones().getIdOper(), pagoComisiones.getFechaPago(), pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas(), pagoComisiones.getImportePago());
		document.add(tablaNombre(pagoComisiones,pagoComisionImportesBean));
		document.add(tablaRFC("ORIGINAL", pagoComisiones));
		ponTijeras(document);
		document.add(tablaEncabezado(pagoComisiones));
		document.add(tablaNombre(pagoComisiones, pagoComisionImportesBean));
		document.add(tablaRFC("COPIA      ", pagoComisiones));
		retenciones(document, pagoComisiones, pagoComisionImportesBean);
	}

	private void retenciones(Document document, PagoComisiones pagoComisiones, PagoComisionImportesBean pagoComisionImportesBean) throws Exception {
		document.add(tablaEncabezadoforma(pagoComisiones));
		document.add(tablaMaestroforma(pagoComisiones, pagoComisionImportesBean));
		document.add(tablaFirmasforma(pagoComisiones));
	}

	/**
	 * Descripción: Método que crea el encabezado del recibo de comision
	 * 
	 * @param datos
	 *            ArrayList datos necesarios para rellenar los datos del
	 *            encabezado
	 * @param req
	 *            HttpServletRequest necesario para hacer la referencia del URL
	 *            dinamico
	 * @return Table tabla creada y llena por datos del SP
	 */

	private Table tablaEncabezado(PagoComisiones pagoComisiones) {
		try {
			Table table = new Table(2);
			int H2widths[] = { 56, 44 };
			Image jpg;
			Chunk ch;
			Cell cell;
			Phrase p = null;
			Paragraph pr;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			table.getDefaultLayout().setBorder(0);
			table.setBorder(0);

			jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
			jpg.scalePercent(40);
			ch = new Chunk(jpg, 0, -5);

			p = new Phrase(10, "");

			p.add(ch);

			p.add(new Phrase(6, "\nMANUEL AVILA CAMACHO 50 P 4 LOMAS DE CHAPULTEPEC I SECCION MIGUEL HIDALGO", C6n));
			p.add(new Phrase("\nMIGUEL HIDALGO DISTRITO FEDERAL 11000 Tel. 5230-70-00 R.F.C. FME050125MS0\n\n", C6n));
			cell = new Cell();
			cell.add(p);
			table.addCell(cell);

			pr = new Paragraph(new Phrase("RECIBO DE PERCEPCIONES", A10n));
			pr.add(new Phrase("\n", A7));
			pr.add(new Phrase("RECIBO No.                 ", A7n));
			pr.add(new Phrase(pagoComisiones.getIdPagoComision().toString(), A7));
			pr.add(new Phrase("\nFECHA DE PAGO:              ", A7n));
			pr.add(new Phrase(Parser.shDate(pagoComisiones.getFechaPago()), A7));
			pr.setAlignment(Element.ALIGN_RIGHT);
			cell = new Cell(pr);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla Encabezado PDF" + e.toString());
			falla++;
			return null;
		}
	}

	/**
	 * Descripción: Método que crea la tabla que contiene el nombre del
	 * comisionista
	 * 
	 * @param datos
	 *            ArrayList necesarios para rellenar los datos de la tabla del
	 *            importe
	 * @param req
	 *            HttpServletRequest necesario para hacer la referencia del URL
	 *            dinamico
	 * @return Table tabla creada y llena por datos del SP
	 */

	private Table tablaNombre(PagoComisiones pagoComisiones, PagoComisionImportesBean pagoComisionImportesBean) {
		try {
			Table table = new Table(6);
			int H2widths[] = { 20, 18, 14, 14, 14, 20 };
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);

			p = new Phrase(8, "NOMBRE DEL AGENTE", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "R.F.C.", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "CONTRATO", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8,  Decora.getFullName(pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getComRfc(), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, pagoComisiones.getRelComisionistaOperaciones().getId().getOperaciones().getNumeroContrato(), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "DOMICILIO (Calle, N° Exterior, N° Interior)", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(5);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "CODIGO POSTAL", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
			RelComisionistaDomicilios relComisionistaDomicilios = (RelComisionistaDomicilios) siafaManejador.findUniqueByProperty("id.catComisionistas", pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas(), RelComisionistaDomicilios.class);
			Domicilios domicilio = relComisionistaDomicilios.getId().getDomicilios();
			p = new Phrase(8, DomDeco.getStEnIn(domicilio), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(5);
			table.addCell(cell);

			p = new Phrase(8, domicilio.getCp(), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "COLONIA", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "DELEGACION O MUNICIPIO", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setBackgroundColor(new Color(192, 192, 192));
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, "ESTADO", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "TELEFONOS", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, domicilio.getColDesc(), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, domicilio.getCatCiudades().getDescripcion(), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, domicilio.getCatEstados().getDescripcion(), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);
			
			RelComisionistaTelefonos relComisionistaTelefonos = (RelComisionistaTelefonos) siafaManejador.findUniqueByProperty("id.catComisionistas", pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas(), RelComisionistaTelefonos.class);
			if(relComisionistaTelefonos != null){
				if(relComisionistaTelefonos.getId().getTelefonos() != null){
					Telefonos telefono = relComisionistaTelefonos.getId().getTelefonos();
					if(telefono != null){
						p = new Phrase(8, TelDeco.getTelAllData(telefono), A6n);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(1);
						table.addCell(cell);
					}else{
						p = new Phrase(8, "", A6n);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(1);
						table.addCell(cell);
					}
				}else{
					p = new Phrase(8, "", A6n);
					cell = new Cell(p);
					cell.setHorizontalAlignment(Element.ALIGN_CENTER);
					cell.setColspan(1);
					table.addCell(cell);
				}
			}else{
				p = new Phrase(8, "", A6n);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);
			}



			p = new Phrase(8, "TIPOS DE PERCEPCIONES", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "IMPORTE DE PERCEPCIONES", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "I.V.A. TRASLADADO", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "I.S.R. RETENIDO", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "I.V.A. RETENIDO", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "IMPORTE TOTAL DEL RECIBO", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, "GRAVADAS POR I.V.A.", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(pagoComisiones.getImportePago()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(pagoComisionImportesBean.getIvaAcreditable()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(pagoComisionImportesBean.getIsrRetenido()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(pagoComisionImportesBean.getIvaRetenido()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(pagoComisionImportesBean.getImporte()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "TOTAL", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(pagoComisiones.getImportePago()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(pagoComisionImportesBean.getIvaAcreditable()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "||-"+Str.toMoneda(pagoComisionImportesBean.getIsrRetenido()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "|-"+Str.toMoneda(pagoComisionImportesBean.getIvaRetenido()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "|"+Str.toMoneda(pagoComisionImportesBean.getImporte()), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "IMPORTE CON LETRA", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			p = new Phrase(8, Parser.convertLetter(pagoComisiones.getImportePago()).toUpperCase(), A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(5);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de TablaNombre PDF " + e.toString());
			e.printStackTrace();
			falla++;
			return null;
		}
	}

	/**
	 * Descripción: Método que pone el RFC
	 * 
	 * @return Table table
	 */

	private Table tablaRFC(String tp, PagoComisiones pagoComisiones) {
		try {
			Calendar fecha = Calendar.getInstance();
			fecha.setTime(pagoComisiones.getFechaPago());
			Table table = new Table(2);
			int H2widths[] = { 15, 85 };
			// Image jpg;
			Image gif;
			Chunk ch;
			Cell cell;
			Phrase p = null;
			Paragraph pr;
			table.setPadding(2);
			table.getDefaultLayout().setBorder(0);
			table.setSpacing(0);
			table.getDefaultLayout().setBorderWidth(0);
			table.setBorder(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			try {
				gif = Image.getInstance(DataHard.ADDSERV + "/RFC_FINA.GIF");
				gif.scalePercent(40);
				ch = new Chunk(gif, 0, -5);
				p = new Phrase(10, "\n\n\n\n\n\n\n\n\n\n\n\n");
				p.add(ch);
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen " + e.toString());
			}

			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			table.addCell(cell);
			pr = new Paragraph(new Phrase("Impuesto retenido de conformidad con la Ley del Impuesto al ", A7));
			pr.add(new Phrase("Valor Agregado. En concordancia con el oficio No. 330-SAT-IV-2-2403, exp. ", A7));
			pr.add(new Phrase("No. AMI-400809-NJ4.", A7));
			pr.add(new Phrase("\nSuplicamos a usted hacernos sus observaciones, sobre las percepciones, impuestos ", A7));
			pr.add(new Phrase("y retenciones que se indican, de lo contrario, en un plazo de 30 días lo consideraremos correctos.", A7));
			pr.add(new Phrase("\nDe conformidad con las disposiciones que dicta el oficio No. 396-I-B23968 exp. No. ", A7));
			pr.add(new Phrase("AMI-400809-NJ4 de la Secretaría de Hacienda y Crédito Público y último confirmado ", A7));
			pr.add(new Phrase("del 03/07/02 por la Admón. Jurídica de Ingresos 330-SAT-IV-2-2397, AMI-400809-NJ4. ", A7));
			pr.add(new Phrase("Estoy de acuerdo que mi estado de cuenta de "+Mensajes.messages.getMessage("general.razon.social")+", así como este recibo ", A7));
			pr.add(new Phrase("sean mi constancia de retención del I.V.A., por lo que me relevo de la obligación ", A7));
			pr.add(new Phrase("de expedir comprobantes para efectos fiscales derivados de las operaciones de seguros que realizo " + "en esta compañía.", A7));
			pr.add(new Phrase("\nRecibí de "+Mensajes.messages.getMessage("general.razon.social")+", las comisiones y compensaciones ", A7));
			pr.add(new Phrase("que se detallan en mi estado de cuenta del presente mes, ", A7));
			pr.add(new Phrase("por la intermediación de seguros a la que estoy autorizado.\n\n", A7));
			pr.add(new Phrase("                           " + (fecha.get(Calendar.MONTH) + 1) + "       " + fecha.get(Calendar.YEAR) + "  \n", A7));
			pr.add(new Phrase("    IMPRESO     ------    --------                                        " + "EFECTOS FISCALES AL PAGO\n", A7));
			pr.add(new Phrase("                         MES     AÑO", A7));
			pr.add(new Phrase("                                                                                                   " + "           _________________________________\n", A7));
			pr.add(new Phrase("                                                                                                   " + "      " + tp + "                                                           FIRMA", A7));
			pr.add(new Phrase("\n\n", A8));
			pr.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
			cell = new Cell(pr);
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			table.addCell(cell);
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla Encabezado PDF" + e.toString());
			falla++;
			return null;
		}
	}

	/**
	 * Descripción: Método que pone la imagen de las tijeras que simulan el
	 * corte de hoja
	 */

	private void ponTijeras(Document document) {
		try {
			Image jpg = null;
			Chunk ch = null;
			try {
				jpg = Image.getInstance(DataHard.ADDSERV + "/tijeras.jpg");
				jpg.scalePercent(50);
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen " + e.toString());
			}
			ch = new Chunk(jpg, 0, -5);
			document.add(ch);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de TablaTres PDF" + e.toString());
			falla++;
		}
	}

	// ////////////////////////SEGUNDA PAGINA//////////////////////////

	private Table tablaEncabezadoforma(PagoComisiones pagoComisiones) {
		try {
			Calendar fecha = Calendar.getInstance();
			fecha.setTime(pagoComisiones.getFechaPago());
			Table table = new Table(10);
			int H2widths[] = { 0, 10, 10, 10, 10, 10, 10, 10, 10, 0 };
			Cell cell;
			Phrase p = null;
			Phrase forma = null;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);

			cell = new Cell();
			cell.setColspan(1);
			table.addCell(cell);
			forma = new Phrase(10, "");
			forma.add(new Phrase("37-A\n", A7n));
			forma.add(new Phrase("37AP1A04", A6));

			cell = new Cell();
			cell.setColspan(8);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.add(forma);
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			cell.setBorder(1);
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			cell.setBorder(1);
			table.addCell(cell);

			cell = new Cell();
			cell.add(new Phrase("CONSTANCIA DE PAGOS Y RETENCIONES\n DEL ISR, IVA E IEPS", A8n));
			cell.setColspan(8);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			cell = new Cell();
			cell.setColspan(1);
			table.addCell(cell);

			for (int y = 1; y <= 6; y++) {
				cell = new Cell();
				cell.setColspan(1);
				cell.setBorder(0);
				table.addCell(cell);

			}
			// 7
			p = new Phrase(10, "");
			p.add(new Phrase("MES INCIAL", A6));
			cell = new Cell(p);
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(0);
			table.addCell(cell);
			// 8
			p = new Phrase(10, "");
			p.add(new Phrase("MES FINAL", A6));
			cell = new Cell(p);
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBorder(0);
			table.addCell(cell);
			// 9
			p = new Phrase(10, "");
			p.add(new Phrase("EJERCICIO", A6));
			cell = new Cell(p);
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			cell.setBorder(1);
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			cell.setBorder(1);
			table.addCell(cell);

			for (int yy = 1; yy <= 3; yy++) {
				cell = new Cell();
				cell.setColspan(1);
				cell.setBorder(0);
				table.addCell(cell);

			}

			p = new Phrase(10, "");
			p.add(new Phrase("PERIODO QUE AMPARA LA CONSTANCIA", A6));
			cell = new Cell(p);
			cell.setColspan(2);
			cell.setBorder(0);
			table.addCell(cell);
			p = new Phrase(10, "");
			p.add(new Phrase("         "));
			p.add(new Phrase("  " + (fecha.get(Calendar.MONTH) + 1), A8ns));
			cell = new Cell(p);
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBorder(0);
			table.addCell(cell);
			// 8
			p = new Phrase(10, "");
			p.add(new Phrase("          "));
			p.add(new Phrase("  " + (fecha.get(Calendar.MONTH) + 1), A8ns));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBorder(0);
			table.addCell(cell);
			// 9
			p = new Phrase(10, "");
			p.add(new Phrase("" + fecha.get(Calendar.YEAR) + "\n\n", A8ns));
			cell = new Cell(p);
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBorder(0);
			table.addCell(cell);
			// 10
			cell = new Cell();
			cell.setColspan(1);
			cell.setBorder(1);
			table.addCell(cell);
			return table;
		} catch (Exception E) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla Encabezado PDF" + E.toString());
			falla++;
			return null;
		}
	}

	/**
	 * Descripción: Método que crea la tabla que contiene el importe a pagar
	 * junto con las imagenes de los bancos
	 * 
	 * @param datos
	 *            ArrayList necesarios para rellenar los datos de la tabla del
	 *            importe
	 * @param req
	 *            HttpServletRequest necesario para hacer la referencia del URL
	 *            dinamico
	 * @return Table tabla creada y llena por datos del SP
	 */

	public Table tablaMaestroforma(PagoComisiones pagoComisiones, PagoComisionImportesBean pagoComisionImportesBean) {
		try {
			
			Table table = new Table(6);
			int H2widths[] = { 17, 8, 5, 20, 25, 25 };
			Cell cell;
			table.setPadding(2);
			table.setSpacing(0);
			table.setBorder(2);
			table.setWidths(H2widths);
			table.setWidth(100);

			cell = new Cell();
			cell.add(new Phrase("1                                                        DATOS DE IDENTIFICACIÓN DEL " + "TERCERO                                             \n", A6n));
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED_ALL);
			cell.setColspan(6);
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("REGISTRO FEDERAL DE\nCONTRIBUYENTES", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			cell.add(new Phrase(pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getComRfc(), A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("CLAVE ÚNICA DE REGISTRO\nDE POBLACION(*)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("APELLIDO PATERNO, MATERNO Y\nNOMBRE(S) O DENOMINACIÓN" + " O RAZÓN SOCIAL", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			cell.add(new Phrase(10, Decora.getFullName(pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas()) , A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.add(new Phrase("2                                                        DIVIDENDOS O UTILIDADES " + "DISTRIBUIDOS                                             \n", A6n));
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED_ALL);
			cell.setColspan(6);
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("a.\tTIPO DE DIVIDENDO O UTILIDAD\n\tDISTRIBUIDO(1)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			cell.add(new Phrase("c.\tMONTO DEL DIVIDENDO O UTILIDAD\n\tACUMULABLE", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("", A6));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("B.\tMONTO DEL DIVIDENDO O UTILIDAD\n DISTRIBUIDO\n", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(2);
			table.addCell(cell);

			cell = new Cell();
			cell.setColspan(1);
			cell.add(new Phrase("B.\tMONTO DEL ISR ACREDITABLE", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("DOMICILIO DEL SOCIO O\nACCIONISTA(Calle, número,n\ncódigo postal,entidad federativa)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(5);
			cell.add(new Phrase("", A8n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED_ALL);
			cell.setColspan(6);
			cell.add(new Phrase("3.                   REMANENTE DISTRIBUIBLE                ", A6n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("e.\tPORCENTAJE DE PARTICIPACION", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("", A8n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("f.\tIMPUESTO RETENIDO(en su caso)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED_ALL);
			cell.setColspan(6);
			cell.add(new Phrase("4.                     OTROS PAGOS Y RETENCIONES                ", A6n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("h.\tCLAVE DEL PAGO(2)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.add(new Phrase("A1", A8n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setBackgroundColor(new Color(192, 192, 192));
			cell.setColspan(1);
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("j.\tPAGOS PROVISIONALES EFECTUADOS POR LA\n\tFIDUCIARIA (tratándose de arrendamiento en \n\t" + "fideicomiso)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("l.\tMONTO DEL INTERES NOMINAL(2)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setColspan(2);
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("k.\tDEDUCCIONES CORRESPONDIENTES\n \t (tratándose de arrendamiento en  fideicomiso)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("ESPECIFIQUE TIPO DE PAGO\n(solo si seleccionó la clave del\npago G1. Otros)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(5);
			cell.add(new Phrase("", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED_ALL);
			cell.setColspan(6);
			cell.add(new Phrase("                                  ISR                     IVA                     IEPS             \n", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("l.\tMONTO DE LA OPERACION O ACTIVIDAD \n\t GRAVADA(3)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(2);
			cell.add(new Phrase(pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getCatPersonas().getTipoPersona() == 2 ? " " : Parser.strPonComas(pagoComisiones.getImportePago().toString()), A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.add(new Phrase(Parser.strPonComas(pagoComisiones.getImportePago().toString()), A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.add(new Phrase("", A4));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("m.\tMONTO DE LA OPERACION O ACTIVIDAD \n\t EXENTA", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(2);
			cell.add(new Phrase("", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.add(new Phrase("", A4));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.add(new Phrase("", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("m.\tIMPUESTO RETENIDO", A5));
			table.addCell(cell);			
			
			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(2);
			cell.add(new Phrase(Str.toMoneda(pagoComisionImportesBean.getIsrRetenido()), A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.add(new Phrase(Str.toMoneda(pagoComisionImportesBean.getIvaRetenido()), A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.add(new Phrase("\n", A4));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setColspan(6);
			cell.add(new Phrase("5.                                                                                                                                  DATOS DEL RETENEDOR                                                ", A6n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("REGISTRO FEDERAL DE\nCONTRIBUYENTES", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(3);
			cell.add(new Phrase("FME050125MS0", A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("CLAVE ÚNICA DE REGISTRO\nDE POBLACIÓN(*)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("", A8n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("APELLIDO PATERNO, MATERNO Y\nNOMBRE(S) O DENOMINACIÓN\nO RAZÓN SOCIAL", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(5);
			cell.add(new Phrase(""+Mensajes.messages.getMessage("general.razon.social")+"", A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.add(new Phrase("DATOS DEL REPRESENTANTE LEGAL", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("APELLIDO PATERNO,\nMATERNO Y NOMBRES(S)", A5));
			table.addCell(cell);

			RepresentantesLegales representanteLegal = new RepresentantesLegales();

			cell = new Cell();
			cell.add(new Phrase(Decora.getFullName(representanteLegal), A7n));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(5);
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setColspan(1);
			cell.add(new Phrase("REGISTRO FEDERAL\nDE CONTRIBUYENTES", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(3);
			cell.add(new Phrase(representanteLegal.getRfc(), A7n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("CLAVE ÚNICA DE REGISTRO\nDE POBLACIÓN(*)", A5));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.add(new Phrase("\n", A6n));
			table.addCell(cell);

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			cell.add(new Phrase("columna izquierda\n(*)     Sólo personas físicas\n\n(1)    A. Proviene de CUFIN\n        " + "B. No proviene de CUFIN\n        C. Reembolso o deducción de capital\n        "
					+ "D. Liquidación de la persona moral\n        E. COFINRE(fracción XLV del Art. Segundio de las Disposiciones " + "Transitorias para 2002)\n\n(2)    A1. Servicios profesionales\n        "
					+ "A2. Regalias por derechos de autor\n        A3. Autotransporte terrestre de carga\n        " + "A4. Servicios prestados por comisionistas\n        B1. Arrendamiento\n        B2. Arrendamiento en fideicomiso", A5));

			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.add(new Phrase("     C1. Enajenación de acciones\n     " + "C2. Enajenación de bienes abjetos de la LIEPS, a través de mediadores, agentes, representantes\n                " + "corredores, consignatarios o distribuidores\n     "
					+ "C3. Enajenación de otros bienes, no consignada en escritura pública\n     " + "D1. Adquisición de desperdicios industriales\n     " + "D2. Adquisición de otros bienes, no consignada en escritura pública\n     E1. Intereses\n     "
					+ "E2. Operaciones financieras derivadas\n     F1. Premios\n     " + "G1. Otros\n\n(3) Deberá anotar el monto del interés nominal en el campo l y " + "el monto del interés real en el campo\n     l, tratándose de intereses\n\n", A5));

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla Encabezado PDF" + e.toString());
			falla++;
			return null;
		}
	}

	public Table tablaFirmasforma(PagoComisiones pagoComisiones) {

		try {
			Table table = new Table(10);

			int H2widths[] = { 0, 25, 5, 5, 15, 10, 5, 10, 25, 0 };

			Cell cell;
			Paragraph pr;
			table.setSpacing(0);
			table.setPadding(1);
			table.setBorder(2);
			table.setWidths(H2widths);
			table.setWidth(100);

			// 1
			cell = new Cell();
			cell.setColspan(1);
			// cell.setBorder(1);
			table.addCell(cell);
			// 2y3
			cell = new Cell();
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			cell.setBorder(0);
			pr = new Paragraph((new Phrase("\n(*)     Sólo personas físicas\n\n(1)    A. Proviene de CUFIN\n        " + "B. No proviene de CUFIN\n        C. Reembolso o deducción de capital\n        " + "D. Liquidación de la persona moral\n        "
					+ "E. COFINRE(fracción XLV del Art. Segundio de las Disposiciones Transitorias para 2002)\n\n(2)    " + "A1. Servicios profesionales\n        A2. Regalias por derechos de autor\n        "
					+ "A3. Autotransporte terrestre de carga\n        A4. Servicios prestados por comisionistas\n        " + "B1. Arrendamiento\n        B2. Arrendamiento en fideicomiso\n", A4)));
			cell.add(pr);
			table.addCell(cell);
			cell = new Cell();
			cell.setBorder(0);
			cell.setColspan(4);
			pr = new Paragraph((new Phrase("     C1. Enajenación de acciones\n     " + "C2. Enajenación de bienes abjetos de la LIEPS, a través de mediadores, agentes, representantes\n                " + "corredores, consignatarios o distribuidores\n     "
					+ "C3. Enajenación de otros bienes, no consignada en escritura pública\n     " + "D1. Adquisición de desperdicios industriales\n     " + "D2. Adquisición de otros bienes, no consignada en escritura pública\n     E1. Intereses\n     "
					+ "E2. Operaciones financieras derivadas\n     F1. Premios\n     " + "G1. Otros\n\n(3) Deberá anotar el monto del interés nominal en el campo l y " + "el monto del interés real en el campo\n     l, tratándose de intereses\n\n", A4)));
			cell.add(pr);
			table.addCell(cell);
			cell = new Cell();
			cell.setColspan(1);
			table.addCell(cell);
			// espacio para las firmas
			// 1y2
			pr = new Paragraph((new Phrase("\n\n\n\n\n\n\n\n\n\n\n\nFIRMA DEL RETENEDOR O REPRESENTANTE LEGAL", A4)));
			cell = new Cell(pr);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			table.addCell(cell);
			// 3 y 4
			cell = new Cell();
			cell.setColspan(2);
			cell.setBorder(0);
			table.addCell(cell);
			// 5y6
			pr = new Paragraph((new Phrase("\n\n\n\n\n\n\n\n\n\n\n\nSELLO DEL RETENEDOR(EN CASO DE TENERLO)", A4)));
			cell = new Cell(pr);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBorderColor(new Color(0x00, 0x00, 0x00));
			table.addCell(cell);
			// 7y8
			cell = new Cell();
			cell.setColspan(2);
			cell.setBorder(0);
			table.addCell(cell);
			// 9y10
			pr = new Paragraph((new Phrase("\n\n\n\n\n\n\n\n\n\n\n\nFIRMA DE RECIBIDO POR EL CONTRIBUYENTE", A4)));
			cell = new Cell(pr);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			table.addCell(cell);
			cell = new Cell();
			cell.setColspan(1);
			table.addCell(cell);
			pr = new Paragraph((new Phrase("SE EXPIDE POR DUPLICADO\n", A6n)));
			cell = new Cell(pr);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(8);
			cell.setBorder(0);
			table.addCell(cell);
			cell = new Cell();
			cell.setColspan(1);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla Encabezado PDF" + e.toString());
			falla++;
			return null;
		}
	}

	public Table tablaEspacio(ArrayList datos) {
		try {
			Table table = new Table(10);

			int H2widths[] = { 0, 25, 5, 5, 15, 10, 5, 10, 25, 0 };

			Cell cell;
			// Paragraph pr;
			table.setPadding(2);
			table.getDefaultLayout().setBorder(0);
			table.setSpacing(0);
			table.getDefaultLayout().setBorderWidth(0);
			table.setBorder(0);
			table.setWidths(H2widths);
			table.setWidth(100);

			cell = new Cell();
			cell.setColspan(10);
			cell.setBorder(0);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla Espacio PDF" + e.toString());
			falla++;
			return null;
		}
	}

	// para el pie de pagina
	public Table tablapie(PagoComisiones pagoComisiones) {
		try {
			Table table = new Table(10);

			int H2widths[] = { 0, 25, 5, 5, 15, 10, 5, 10, 25, 0 };

			Cell cell;
			Paragraph pr;
			table.setPadding(2);
			table.getDefaultLayout().setBorder(0);
			table.setSpacing(0);
			table.getDefaultLayout().setBorderWidth(0);
			table.setBorder(0);
			table.setWidths(H2widths);
			table.setWidth(100);

			// 1
			// Phase pr;
			pr = new Paragraph((new Phrase("Se declara bajo protesta de decir verdad que los datos asentados en la presente " + "constancia fueron manifestados en la declaración informativa múltiple presentada ante el SAT con " + "fecha 31/12/2004 y a la que le correspondió el número de folio 1",
					A6n)));
			cell = new Cell(pr);
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setColspan(10);
			cell.setBorder(0);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error en la creacion de Tabla Espacio PDF" + e.toString());
			falla++;
			return null;
		}
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

}
