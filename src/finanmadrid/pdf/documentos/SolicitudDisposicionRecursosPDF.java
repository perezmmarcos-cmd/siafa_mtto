package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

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

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.OperacionSolicitudForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.AccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.Vehiculos;

public class SolicitudDisposicionRecursosPDF  extends SiafaAction {
	private ActivaManejador activaManejador;

	private Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font A8n = FontFactory.getFont(FontFactory.TIMES, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	private Font ABlanco = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0xFF, 0xFF, 0xFF));

	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			OperacionSolicitudForm forma = (OperacionSolicitudForm)form;
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
    		
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ",forma.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			OperacionBean oper = activaManejador.obtenerDatosProspecto(forma.getIdOper(),prospectoOperaciones.getCatStatusOperacion().getCveStatus());
			Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 14 and id.catRoles.idRol = 1 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			Vehiculos vehiculo = (Vehiculos) getSiafaManejador().findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ",prospecto.getId().getIdAccesorio());
			
			@SuppressWarnings("unused")
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(headerLogo());
    		AccesoriosFinanciadosSqlFilter filter = new AccesoriosFinanciadosSqlFilter(operaciones.getProspectoOperaciones().getIdProsOper());
			filter.setUniqueOperation(UniqueOperation.single());
			SqlAccesorios accesorios = (SqlAccesorios) getFilterService().getUniqueResultBySqlFilter(filter);
			

			
			document.add(tablaAsesorComercial(oper,vehiculo));
			document.add(tablaCondicionesContratacionVehiculo(oper,accesorios));
			document.add(tablaFirmas(oper));
			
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
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar init de Solicitud Disposicion Recursos PDF..");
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
				jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
				jpg.scalePercent(40);
				ch = new Chunk(jpg, 0, -5);
				para.add(ch);
				return para;
		    } catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error al generar headerLogo de Solicitud Disposicion Recursos PDF.");
		    }
		}
	
	
	
	private Table tablaAsesorComercial(OperacionBean oper,Vehiculos vehiculo)throws FinanMadridException {
		try {
			Table table = new Table(3);
			int H2widths[] = {33,33,33};
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			  p = new Phrase(8, "Solicitud de Disposición de Recursos\n\n", A8n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(3);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Fecha:   "+oper.getOper().getFechaFirma()+"\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			  cell.setColspan(3);
			  table.addCell(cell);
			
			  p = new Phrase(8, "Nombre del Asesor Comercial:"+oper.getSol().getOperBean().getDatosNivel(2), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(3);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Nombre  completo del Cliente\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Numero de Contrato", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, "No. De Factura", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, oper.getTitular(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, oper.getOper().getNumeroContrato(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);

			  p = new Phrase(8, vehiculo.getNumFactura(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  
			  p = new Phrase(8, "Nombre de la Agencia", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, "RFC", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Cuenta Clabe (18 digitos)", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, oper.getAgencia(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, oper.getAgenciaRfc(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, oper.getAgenciaCuenta(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);

			  p = new Phrase(8, "Institución Bancaria", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Importe a Depositar", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, oper.getBancoProvAcc(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			  			  
			  p = new Phrase(8, oper.getMontoProvAcc(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			 
			  return table;
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaAsesorComercial de Solicitud Disposicion Recursos PDF.");
		}
	}
	
	
	private Table tablaCondicionesContratacionVehiculo(OperacionBean oper,SqlAccesorios accesorios)throws FinanMadridException {
		
		try {
			Table table = new Table(7);
			int H2widths[] = {14,14,14,14,14,14,14};
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			  p = new Phrase(8, "Condiciones de Contratación\n\n", A8n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			  cell.setColspan(7);
			  table.addCell(cell);
			  
			  
			  p = new Phrase(8, "Valor Total del Vehículo\n\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Importe Total Seguros\n\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Comisión de Apertura\n\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Accesorios y Garantia extendida\n\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Total a Financiar\n\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Plazo\n\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Tasa\n\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
		  
			  
			  p = new Phrase(8,Str.toMoneda(accesorios.getAuto()), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			 
			  double totalSeguros = accesorios.getSeguroVida()+accesorios.getSeguroAuto();
			  p = new Phrase(8, Str.toMoneda(totalSeguros), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,Str.toMoneda(accesorios.getComisionApertura() + accesorios.getIvaComisionApertura()), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,Str.toMoneda(accesorios.getSeguroEspecial()+accesorios.getGarantiaExtendida()) , A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  /*VERIFICAR SI SE METEN TODOS LOS ACESORIOS MPM*/
			  p = new Phrase(8, Str.toMoneda(Parser.round(accesorios.getAuto()+accesorios.getSeguroVida()+accesorios.getSeguroAuto()+accesorios.getComisionApertura() + accesorios.getIvaComisionApertura()+accesorios.getLocalizador()+accesorios.getAccesorios()+accesorios.getSeguroEspecial()+accesorios.getGarantiaExtendida())), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, oper.getSol().getOperBean().getCot().getPlazo(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,oper.getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getTasaBase()+"" , A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Datos de Vehiculo\n\n", A8n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			  cell.setColspan(7);
			  table.addCell(cell);
			  
			  p = new Phrase(8, ""+oper.getSol().getOperBean().getVehi().getUsadoContrato()+"    Marca: "+oper.getSol().getOperBean().getVehi().getMarca()+"    Tipo: "+oper.getSol().getOperBean().getVehi().getCveTipoVehiculoDescripcion()+"    Modelo: "+oper.getSol().getOperBean().getVehi().getModelo(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(7);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "No. De Serie."+oper.getSol().getOperBean().getVehi().getSerie(), A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(7);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "OBSERVACIONES", A8n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			  cell.setColspan(7);
			  table.addCell(cell);			  
			  	
			  p = new Phrase(8,"\n\n\n\n\n" , A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(7);
			  table.addCell(cell);
			 
			  return table;
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaCondicionesContratacionVehiculo de Solicitud Disposicion Recursos PDF.");
		}
	}
	
	
	
	private Table tablaFirmas(OperacionBean oper)throws FinanMadridException {
		
		try {
			Table table = new Table(2);
			int H2widths[] = {50,50};
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			  p = new Phrase(8, "Nombre y Firma Analista de Crédito", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Nombre y Firma Tipo B", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"\n\n" , A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Nombre y Firma Tipo 'A'", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Nombre y Firma Tipo 'A'", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"\n\n" , A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(1);
			  table.addCell(cell);
		
			  p = new Phrase(8, "Nombre y Firma Mesa de Control", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"\n\n" , A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  return table;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaFirmas de Solicitud Disposicion Recursos PDF.");
		}
	}
	
	
	
	
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}
	
}
