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
import finanmadrid.dominio.cobranza.SegCobraService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.ActaTraspasoJuridicoForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobranza.SaldosPendientesSqlFilter;
import finanmadrid.persistencia.filters.solicitud.AccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.SqlGestionesAutomaticas;
import finanmadrid.persistencia.pojo.SqlImpagadosPendientes;

public class ActaTraspasoJuridicoPDF  extends SiafaAction {
	private ActivaManejador activaManejador;
	private SegCobraService segCobraManejador;

	private Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font A8n = FontFactory.getFont(FontFactory.TIMES, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	private Font ABlanco = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0xFF, 0xFF, 0xFF));

	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
		    String aval = "SI( ) NO(X)";
		    String nombreAval = "";
		    String relacionAval = "";
			Document document = new Document();
			ActaTraspasoJuridicoForm iform = (ActaTraspasoJuridicoForm) form;
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			
		    Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato like ? ", iform.getTxtContrato());

		    OperacionBean oper = activaManejador.prntOpera(operaciones.getIdOper());
		
		    if(!oper.getSol().getAvales().isEmpty()){
		    	if(oper.getSol().getAvales().get(0).getFis() != null){
		    		nombreAval = oper.getSol().getAvales().get(0).getFis().getFis().getNamePaternoPrimero();
		    		relacionAval = oper.getSol().getAvales().get(0).getFis().getRefPersonales().getParentescos() ;
		    	}else if(oper.getSol().getAvales().get(0).getMora() != null){
		    		nombreAval = oper.getSol().getAvales().get(0).getMora().getMoral().getRazonsocial();
		    	}		    	
		    	aval= "SI(X) NO( )";
		    }
		    
			@SuppressWarnings("unused")
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(headerLogo());
			
			AccesoriosFinanciadosSqlFilter filter = new AccesoriosFinanciadosSqlFilter(operaciones.getProspectoOperaciones().getIdProsOper());
			filter.setUniqueOperation(UniqueOperation.single());
			SqlAccesorios accesorios = (SqlAccesorios) getFilterService().getUniqueResultBySqlFilter(filter);
			
			document.add(tablaTitulo(oper));
			document.add(tablaDatosCliente(oper));
			document.add(tablaCondicionesContratacionVehiculo(oper,accesorios));
			
			SaldosPendientesSqlFilter saldosPendientesSqlFilter = new SaldosPendientesSqlFilter(operaciones.getIdOper());
			saldosPendientesSqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlImpagadosPendientes impagadosPendientes = (SqlImpagadosPendientes) getFilterService().getUniqueResultBySqlFilter(saldosPendientesSqlFilter);
			
			iform.setLstGestAuto(segCobraManejador.consultarGestionesAutomaticas(operaciones.getIdOper()));
			
			document.add(tablaCondicionesActualesCredito(oper,impagadosPendientes,iform.getLstGestAuto(),iform.getTxtActaJuridico(),aval,nombreAval,relacionAval));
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
			throw new FinanMadridException(e, "error.general", "Error al generar init de Acta Traspaso Juridico PDF.");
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
				throw new FinanMadridException(e, "error.general", "Error al generar headerLogo de Acta Traspaso Juridico PDF.");
		   }
		}
	
	
	
	private Table tablaTitulo(OperacionBean oper)throws FinanMadridException {
		try {
			Table table = new Table(2);
			int H2widths[] = {50,50};
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			 p = new Phrase(8, "Acta de Traspaso a Juridico\n\n", A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(2);
			 table.addCell(cell);
			 
			 
			 p = new Phrase(8, "Fecha: "+Parser.shDate(oper.getOperDB().getFechaFirma()), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			 cell.setColspan(2);
			 table.addCell(cell);
				
			 table.setBorderColor(new Color(0xFF,0xFF,0xFF));
			 table.setBorderColorBottom(new Color(0xFF,0xFF,0xFF));
			 table.setBorderColorTop(new Color(0xFF,0xFF,0xFF));
			
			 return table;
			 
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaAsesorComercial de Acta Traspaso Juridico PDF.");
		}
	}
	
	private Table tablaDatosCliente(OperacionBean oper)throws FinanMadridException {
		try {
			Table table = new Table(7);
			int H2widths[] = {14,14,14,14,14,14,14};
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			 p = new Phrase(8, "DATOS DEL CLIENTE", A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			 cell.setColspan(7);
			 table.addCell(cell);
			 
			 
			 p = new Phrase(8, "Nombre  O Razón Social", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(3);
			 table.addCell(cell);
						 
			 p = new Phrase(8, "RFC", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(2);
			 table.addCell(cell);

			 p = new Phrase(8, "Numero de Contrato", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(2);
			 table.addCell(cell);
			 
			 p = new Phrase(8,oper.getTitular() , A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			 cell.setColspan(3);
			 table.addCell(cell);
						 
			 p = new Phrase(8,oper.getRFC() , A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(2);
			 table.addCell(cell);

			 p = new Phrase(8,oper.getOperDB().getNumeroContrato() , A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(2);
			 table.addCell(cell);

			 return table;
			 
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaDatosCliente de Acta Traspaso Juridico PDF.");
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
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 double totalSeguros = accesorios.getSeguroVida()+accesorios.getSeguroAuto();
			 p = new Phrase(8, Str.toMoneda(totalSeguros), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8,Str.toMoneda(accesorios.getComisionApertura() + accesorios.getIvaComisionApertura()), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8,Str.toMoneda(accesorios.getSeguroEspecial()+accesorios.getGarantiaExtendida()) , A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 /*VERIFICAR SI SE METEN TODOS LOS ACESORIOS MPM*/
			 p = new Phrase(8, Str.toMoneda(Parser.round(accesorios.getAuto()+accesorios.getSeguroVida()+accesorios.getSeguroAuto()+accesorios.getComisionApertura()+
					 									accesorios.getIvaComisionApertura()+accesorios.getLocalizador()+accesorios.getAccesorios()+
					 									accesorios.getSeguroEspecial()+accesorios.getGarantiaExtendida()+ accesorios.getAsistenciaIntegral()+
					 									accesorios.getGarantiaEstetica())), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, oper.getSol().getOperBean().getCot().getPlazo(), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8,oper.getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getTasaBase()+"" , A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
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
			 			 
			 return table;
			 
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaCondicionesContratacionVehiculo de Acta Traspaso Juridico PDF.");
		}
	}
	
	

	private Table tablaCondicionesActualesCredito(OperacionBean oper,SqlImpagadosPendientes impagadosPendientes, List<SqlGestionesAutomaticas> lstGestAuto, String observacionesTraspasoJuri, String aval, String nombreAval, String relacionAval)throws FinanMadridException {
		
		try {
			Table table = new Table(6);
			int H2widths[] = {16,16,16,16,16,16};
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			 p = new Phrase(8, "CONDICIONES ACTUALES DEL CRÉDITO\n\n", A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			 cell.setColspan(6);
			 table.addCell(cell);
			 
			 
			 p = new Phrase(8, "Saldo Actual", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, "Saldo Pendiente", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, "IVA", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, "Intereses", ABlanco);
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
			 
			 p = new Phrase(8, "Obligado Solidario", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(1);
			 table.addCell(cell);
		 
			 p = new Phrase(8,Str.toMoneda(impagadosPendientes.getImpagadoAmortiza()), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, Str.toMoneda(impagadosPendientes.getPendienteAmortiza()), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8,Str.toMoneda(impagadosPendientes.getPendienteIva()), A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8,Str.toMoneda(impagadosPendientes.getPendienteInteres()) , A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, Str.toMoneda(impagadosPendientes.getPendienteAmortiza()+impagadosPendientes.getPendienteIva()+impagadosPendientes.getPendienteInteres()) , A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, aval, A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(1);
			 table.addCell(cell);

			 
			 p = new Phrase(8, "Nombre:"+nombreAval, A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			 cell.setColspan(3);
			 table.addCell(cell);
			 
			 p = new Phrase(8, "Relación:"+relacionAval, A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			 cell.setColspan(3);
			 table.addCell(cell);
			 
			 p = new Phrase(8, "Gestiones de Cobranza:", A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			 cell.setColspan(6);
			 table.addCell(cell);
			 
			 String gestionesCobranza ="\n";
			 for (SqlGestionesAutomaticas elemento : lstGestAuto) {
				 gestionesCobranza +=Parser.shDate(elemento.getFechaGestion())+"; "+elemento.getAccion()+"; "+elemento.getRespuesta()+"; "+elemento.getSeguimiento()+"; "+elemento.getObservacion()+"\n";
				}
			
			 p = new Phrase(8, gestionesCobranza, A8);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			 cell.setColspan(6);
			 table.addCell(cell);
			 
			 p = new Phrase(8, "Causa del Traspaso", A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			 cell.setColspan(6);
			 table.addCell(cell);
			 
			 p = new Phrase(8, (observacionesTraspasoJuri==null)?"":observacionesTraspasoJuri, A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			 cell.setColspan(6);
			 table.addCell(cell);
			 
			 return table;
			 
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaCondicionesActualesCredito de Acta Traspaso Juridico PDF.");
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
			
			 p = new Phrase(8, "Autorización Dirección de Crédito", ABlanco);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setBackgroundColor(new Color(99, 00, 00));
			 cell.setColspan(1);
			 table.addCell(cell);
			 
			 p = new Phrase(8, "Autorización Dirección General", ABlanco);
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
			 
			 p = new Phrase(8, "Nombre, Firma y Fecha", ABlanco);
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
			 
			 p = new Phrase(8,"Recepción Jurídico" , A8n);
			 cell = new Cell(p);
			 cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			 cell.setColspan(2);
			 table.addCell(cell);
			 
				 
			 return table;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaFirmas de Acta Traspaso Juridico PDF.");
		}
	}
	
	
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}
	
	public void setSegCobraManejador(SegCobraService segCobraManejador) {
		this.segCobraManejador = segCobraManejador;
	}
	
}
