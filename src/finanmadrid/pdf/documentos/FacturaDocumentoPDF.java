package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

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
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.VwProspectosTelefono;

public class FacturaDocumentoPDF  extends SiafaAction{
	@SuppressWarnings("unused")
	private ActivaManejador activaManejador;
	ActivacionRecaService activacionRecaManejador; 

	protected Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font nomC = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL);
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	
	@SuppressWarnings({ "unused", "unchecked" })
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
					"idOper = ? ", Parser.mkLong(request.getParameter("idOper")));

            SimpleDateFormat formateador = new SimpleDateFormat("EEEE ',' dd 'de' MMMM 'de' yyyy", new Locale("ES"));
            String fechaLugar = formateador.format(operaciones.getFechaFirma()) + ". CDMX.";

			
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, 
					"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			
			String rfc = "";
			String curp = "";
			String correo = "";
			String nombreTitularFirma = "";
			String telefono = "";
			if(SiafaConstantes.UNO_LONG.equals(vwClientesProspecto.getTp())){
				Fisicas fisicas = (Fisicas) getSiafaManejador().findUniqueByProperties(Fisicas.class, 
						"idPersona = ? ", vwClientesProspecto.getIdPersona());

				Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, 
						"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 " +
						"and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", new Long (vwClientesProspecto.getIdProsOper()));
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, 
						"idProsFisico = ? ", prospecto.getId().getIdAccesorio());
				
				correo = prospectosFisicos.getCorreo();
				rfc = fisicas.getRfc();
				curp = prospectosFisicos.getCurp();
			}else if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
				Morales morales = (Morales) getSiafaManejador().findUniqueByProperties(Morales.class, 
						"idPersona = ? ", vwClientesProspecto.getIdPersona());
				Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, 
						"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 " +
						"and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' ", new Long (vwClientesProspecto.getIdProsOper()));
				ProspectosMorales prospectosMorales = (ProspectosMorales) getSiafaManejador().findUniqueByProperties(ProspectosMorales.class, 
						"idProsMoral = ? ", prospecto.getId().getIdAccesorio());

				correo = prospectosMorales.getCorreo();
				rfc =morales.getRfc();
				curp = "---------";
			}
			
			Domicilios domicilios = null;
			List<VwProspectosDomicilio> domiList = (List<VwProspectosDomicilio>) getSiafaManejador().findByProperties
			(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			if(!domiList.isEmpty()){
				for (VwProspectosDomicilio element : domiList) {
					domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, 
							"idDomicilio = ? ", element.getId().getDomicilios().getIdDomicilio());
				}
			}

			List<VwProspectosTelefono> telefList = (List<VwProspectosTelefono>) getSiafaManejador().findByProperties(VwProspectosTelefono.class, "id.prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

			if(!telefList.isEmpty()){
				for (VwProspectosTelefono element : telefList) {
					Telefonos telefonos = (Telefonos) getSiafaManejador().findUniqueByProperties(Telefonos.class, 
							"idTelefono = ? ", element.getId().getTelefonos().getIdTelefono());
					if(telefonos != null){
						telefono += (telefonos.getLada()==null?"":telefonos.getLada()) +" "+(telefonos.getTelefono()==null?"":telefonos.getTelefono())+" "+(telefonos.getExtension()==null?"":telefonos.getExtension())+ ",  " ;
					}				
				}
			}
			

			
			
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(headerLogo());
			document.add(tablaNumeracionHojas(fechaLugar));
			Paragraph p1 = new Paragraph("",t7n);
			p1.add(new Phrase("", ef1));
			p1.setAlignment(Element.ALIGN_CENTER);
			
			
			
			p1.add(new Phrase(10, "\n" +
			"", t7));
			p1.setAlignment(Element.ALIGN_CENTER);
			
			
			p1.add(new Phrase(10, "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" + "AUTORIZACION PARA FACTURACION DEL CREDITO\n"+
			"\n", t7n));
				
			p1.add(new Phrase(10, "" +
		    		  "\nFinanmadrid México, S.A. de C.V., SOFOM, E.R., por medio del presente solicita su autorizacion para realizar la facturación" +
		    		  "  de su crédito automotriz, para fines de informacion al Sistema de Administración Tributaria (SAT) , el cual se relizara de" +
		    		  "  manera mensual de acuerdo a los pagos e intereses devengados o vencidos, así, mismo si usted es una persona moral y fisica" +
		    		  "  con actividad empresarial o profesional, que esta dada de alta ante la Secretaria de Hacienda y Credito Público por su organismo" +
		    		  "  centralizado Sistema de Administración Tributaria (SAT), le servira para poder relizar su comprobación de gastos deducibles" +
		    		  "  del crédito automotriz.  "+
		      		  "\n", t7n));	
			
			p1.add(new Phrase(10, "" +


					"\t\t\n1.Al aceptar la facturacion de su crédito automotriz necesitaremos nos proporcione su domicilio fiscal y la direccion "+
					"  electronica donde requiere se le haga llegar la factura. "+
					"\t\t\n2.Al rechazar la autoriacion de faturacion de su crédito automotriz, estaremos considerándolo como una venta al publico "+
					"  en general. "+
					"\t\t\n3.En caso de solicitar su facturacion posteriormente, se generara su primera factura a partir del proximo mes siguiente a la "+
					"  fecha de solicitud, cabe mencionar que no existira responsabilidad de la empresa en generar facturas anteriores a este "+
					"  respecto. "+
					"\t\t\n4.Favor de indicar a travez de una 'X' si autoriza ó rechaza la facturacion de su crédito automotriz: "+
					
					
					"\n", t7));	
			p1.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(p1);
			
			Prospecto prospectoFactura = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, 
					"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 " +
					"and id.catAccesorios.tipoAccesorio = 24 and statusActivo = 'S' ", new Long (vwClientesProspecto.getIdProsOper()));

			
			document.add(tablaAceptacionFactura(prospectoFactura.getId().getIdAccesorio()));
			
			Paragraph datos	 = new Paragraph("\n5.En caso de aceptación, favor de llenar los siguientes datos que servirán de base para el llenado de su factura: ",t7n);
			
		   
			Domicilios domiciliosFiscal = null;
			List<Prospecto> prospectoFiscal = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, 
					"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 " +
					"and id.catAccesorios.tipoAccesorio = 27 and statusActivo = 'S' ", new Long (vwClientesProspecto.getIdProsOper()));

			if(!prospectoFiscal.isEmpty()){
				for (Prospecto element : prospectoFiscal) {
						domiciliosFiscal = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, 
							"idDomicilio = ? ", element.getId().getIdAccesorio());
				}
			}
			
			InfJuridica infJuridica = null;
			String razonSocialCorta = null;
			Prospecto prospectoNombreCorto = (Prospecto) siafaManejador.findUniqueByProperties
			(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", vwClientesProspecto.getIdProsOper());
			 if(prospectoNombreCorto != null){
				 infJuridica = (InfJuridica) siafaManejador.findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospectoNombreCorto.getId().getIdAccesorio());
				 razonSocialCorta = infJuridica.getRazonSocialCorta(); 
			 } 
	  		
			 String nombreCompletoOrazonSocial = "";
			 if(SiafaConstantes.UNO_LONG.equals(vwClientesProspecto.getTp())){
				 nombreCompletoOrazonSocial = vwClientesProspecto.getNombreCompletop();
			 }else if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
				 nombreCompletoOrazonSocial = vwClientesProspecto.getNombreCompletop();
				 if(razonSocialCorta != null){
					 nombreCompletoOrazonSocial = razonSocialCorta;
				 }
				 
			 }
			 
			if(!prospectoFiscal.isEmpty()){
				
				   datos.add(new Phrase("\n" +
							"" +
							"\n\t\t\t* Número de Contrato: "+operaciones.getNumeroContrato()+"" +
							
							"\n\t\t\t* Nombre o Razón Social: "+nombreCompletoOrazonSocial+" " +
							"\n\t\t\t* R.F.C: "+rfc+"  C.U.R.P: "+curp+" " +
							"\n\t\t\t* Entidad Federativa: "+domiciliosFiscal.getCatEstados().getDescripcion()+"  " +
							"\n\t\t\t* Delegación o Municipio: "+domiciliosFiscal.getCatCiudades().getDescripcion()+"  " +
							"\n\t\t\t* Calle:  "+domiciliosFiscal.getCalle()+" " +
							"\n\t\t\t* NúmeroExterior: "+domiciliosFiscal.getNumeroExt()+"   Número Interior: "+(domiciliosFiscal.getNumeroInt()==null?"":domiciliosFiscal.getNumeroInt())+"  " +
							"\n\t\t\t* Colonia: "+domiciliosFiscal.getColDesc()+" *CP: "+domiciliosFiscal.getCp()+"  " +
							"\n\t\t\t* Correo electrónico: "+correo+"  Lada - Teléfono: "+telefono+"  " +
							"" +
							"", t7));
			}else{
				   datos.add(new Phrase("\n" +
							"" +
							"\n\t\t\t* Número de Contrato: "+operaciones.getNumeroContrato()+"" +
							"\n\t\t\t* Nombre o Razón Social: "+ nombreCompletoOrazonSocial +" " +
							"\n\t\t\t* R.F.C: "+rfc+"  C.U.R.P: "+curp+" " +
							"\n\t\t\t* Entidad Federativa: "+domicilios.getCatEstados().getDescripcion()+"  " +
							"\n\t\t\t* Delegación o Municipio: "+domicilios.getCatCiudades().getDescripcion()+"  " +
							"\n\t\t\t* Calle:  "+domicilios.getCalle()+" " +
							"\n\t\t\t* NúmeroExterior: "+domicilios.getNumeroExt()+"   Número Interior: "+(domicilios.getNumeroInt()==null?"":domicilios.getNumeroInt())+"  " +
							"\n\t\t\t* Colonia: "+domicilios.getColDesc()+" *CP: "+domicilios.getCp()+"  " +
							"\n\t\t\t* Correo electrónico: "+correo+"  Lada - Teléfono: "+telefono+"  " +
							"" +
							"", t7));				
			}

		   
		   
		   
			datos.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(datos);

			nombreTitularFirma = vwClientesProspecto.getNombreCompletoN();
			
			document.add(tablaFirma(nombreTitularFirma));
			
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
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	
	private Table tablaAceptacionFactura(Long idAccesorio) throws FinanMadridException{ 
		try {
		
			Table table = new Table(2);
		    int H2widths[] = {50,50};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
		    p = new Phrase("Acepto Facturación" ,A8);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    
		    p = new Phrase("Rechazo Facturación" ,A8);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    if(SiafaConstantes.UNO_LONG.equals(idAccesorio)){
			    p = new Phrase("( X )" ,A8);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(cell);
			    
		    	p = new Phrase("(   )",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(cell);
		    }else if(SiafaConstantes.CERO_LONG.equals(idAccesorio)){
			    p = new Phrase("(   )" ,A8);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(cell);
			    
		    	p = new Phrase("( X )",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(cell);
		    }
		  
		    
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Tabla de Clientes Anexo Buro PDF.");
		}
	}
	
	public Table tablaFirma(String nombre) throws FinanMadridException {
		try 
		{
			Phrase p;
			Table table = new Table(1);
			int h2widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(h2widths);
			table.setWidth(100);
			
			p = new Phrase("",t7);
			p.add(new Phrase( "\n"+nombre+"\n" +
					"" +
					"__________________________________________________________" +
					"\nNombre y Firma\n" +
					"" +
					"",t7));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaFirma en Anexo Buro PDF.");
		}
	}
	
	
	public Paragraph tablaNumeracionHojas(String fecha)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,t7n));
			
			Paragraph pp =null;
			pp = new Paragraph(new Phrase(fecha, t7n));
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