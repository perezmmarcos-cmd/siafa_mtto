package finanmadrid.pdf.apertura;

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
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.apertura.DatosGeneralesApertura2SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatos2Apertura;
import finanmadrid.persistencia.pojo.VwConsultaAvales;

public class FormatoUnicoPepPDF  extends SiafaAction{
	@SuppressWarnings("unused")
	private ActivaManejador activaManejador;
	ActivacionRecaService activacionRecaManejador; 

	protected Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font nomC = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL);
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	
	@SuppressWarnings({ "unused", "unchecked" })
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(headerLogo());
			
			Long idProsOper = Parser.mkLong(request.getParameter("idProsOper"));
			document.add(tablaDatosCliente(idProsOper));
			
			Paragraph p1 = new Paragraph("",t7n);
			p1.add(new Phrase("Todos los espacios deberán ser llenados. En caso de que no sea necesario se pondrá la leyenda  'NO APLICA'.\n", ef1));
			p1.setAlignment(Element.ALIGN_CENTER);
			p1.add(new Phrase(10, "Los datos que se incluyan en el presente formato, deben anotarse sin abreviaturas, completos y exactos, en apego a los documentos presentados y/o a lo reportado por el Cliente." +
			"", t7));
			p1.setAlignment(Element.ALIGN_JUSTIFIED);
			p1.add(new Phrase(10, ""+"", t7n));
			p1.add(new Phrase(10, "" +
		      		  "", t7n));	
			p1.add(new Phrase(10, "" +
		    		  "", t7));	
			document.add(p1);
			
			String Nombre = "";
			String Paterno = "";
			String Materno = "";
			String Genero = "";
			String FechaNacimiento = "";
			String PaisNacimiento = "";
			String Nacionalidad = "";
			String EntidadFederativa = "";
			String Curp = "";
			String Rfc = "";
			String Efirma = "";
			String Identifi = "";
			String Actividad = "";
			String Parentesco = "";
			
			String NumIdentFiscal = "";
			String NumPasaporte = "";
			String FechaVencimiPasap = "";
			String ResidenciaEnPais = "";
			String IdTipoResidencia = "";
			String AntiguedadVivienda = "";
			String DucumMigratorio = "";
			String NumeroDocumMigratorio = "";
			String FechaVencimiFormaMig = "";
			
			String TipoProveedor = "";
			String OtrosTipoProveedor = "";
			String P_exp_titular_si_no = "";
			
			String TipoCalle = "";
			String Calle = "";
			String NoExt = "";
			String NoInt = "";
			String Colonia = "";
			String Ciudad = "";
			String CiudadA = "";
			String Estado = "";
			String Cp = "";
			String Pais = "";
			String AntiguedadViviendaA = "";
			String TipoVivienda = "";
			String TelefonoCelular = "";
			String TelefonoDomicilio = "";
			String TelefonoTrabajo = "";
			String TelefonoTrabajoExt = "";
			String EmailPersonal = "";
			String EmailTrabajo = "";
			
			String NombreCompleto = "";
			String proveedor = "";
			String cliente_politi_expuesto = "";
			String entidad = "";
			String aniosResidencia = "";
			
			String pais_que_asigna = "";
			
			DatosGeneralesApertura2SqlFilter filter = new DatosGeneralesApertura2SqlFilter(idProsOper);
			List <SqlDatos2Apertura> contenidoList= (List <SqlDatos2Apertura>) getFilterService().findBySqlFilter(filter);

			for (SqlDatos2Apertura element : contenidoList) {
				Nombre = element.getNombre();
				Paterno = element.getPaterno();
				Materno = element.getMaterno();
				Genero = element.getGenero();
				FechaNacimiento = Parser.shDate(element.getFechaNacimiento());
				PaisNacimiento = element.getPaisNacimiento();
				Nacionalidad = element.getNacionalidad();
				EntidadFederativa = element.getEntidadFederativa();
				Curp = element.getCurp();
				Rfc = element.getRfc();
				Efirma = element.getEfirma();
				Identifi = element.getIdentifi();
				Actividad = element.getActividad();
				Parentesco = element.getParentesco();

				NumIdentFiscal = element.getNumIdentFiscal();
				PaisNacimiento = element.getPaisNacimiento();
				NumPasaporte = element.getNumPasaporte();
				FechaVencimiPasap = Parser.shDate(element.getFechaVencimiPasap());
				ResidenciaEnPais = element.getResidenciaEnPais();
				IdTipoResidencia = element.getIdTipoResidencia();
				AntiguedadVivienda = element.getAntiguedadVivienda().toString();
				DucumMigratorio = element.getDucumMigratorio();
				NumeroDocumMigratorio = element.getNumeroDocumMigratorio();
				FechaVencimiFormaMig = Parser.shDate(element.getFechaVencimiFormaMig());
				
				TipoProveedor = element.getTipoProveedor();
				OtrosTipoProveedor = element.getOtrosTipoProveedor();
				P_exp_titular_si_no =element.getP_exp_titular_si_no();

				TipoCalle = element.getTipoCalle();
				Calle = element.getCalle();
				NoExt = element.getNoExt();
				NoInt = element.getNoInt();
				Colonia = element.getColonia();
				Ciudad = element.getCiudad();
				CiudadA = element.getCiudad();
				Estado = element.getEstado();
				Cp = element.getCp();
				Pais = element.getPais();
				AntiguedadVivienda = element.getAntiguedadVivienda().toString();
				TipoVivienda = element.getTipoVivienda();
				TelefonoCelular = element.getTelefonoCelular();
				TelefonoDomicilio = element.getTelefonoDomicilio();
				TelefonoTrabajo = element.getTelefonoTrabajo();
				TelefonoTrabajoExt = element.getTelefonoTrabajoExt();
				EmailPersonal = element.getEmailPersonal();
				EmailTrabajo = element.getEmailTrabajo();
				
				NombreCompleto = element.getNombreCompleto();
				cliente_politi_expuesto = element.getCliente_politi_expuesto();
				entidad = element.getEntidad();
				
				aniosResidencia = (element.getAniosResidencia()==null?"":element.getAniosResidencia().toString());
				pais_que_asigna = element.getPais_que_asigna();
				
				
			}
			
			
			document.add(tablaTipoPep(Nombre,Paterno,Materno,Genero,FechaNacimiento,PaisNacimiento,Nacionalidad,EntidadFederativa,Curp,Rfc,Efirma,Identifi,Actividad,Parentesco));
			document.add(tablaExtranjero(NumIdentFiscal,pais_que_asigna,NumPasaporte,FechaVencimiPasap,ResidenciaEnPais,IdTipoResidencia,aniosResidencia,DucumMigratorio,NumeroDocumMigratorio,FechaVencimiFormaMig));
			document.add(tablaProveedorRecursos(TipoProveedor,OtrosTipoProveedor,P_exp_titular_si_no,cliente_politi_expuesto,entidad));
			document.add(tablaDomicilio(TipoCalle,Calle,NoExt,NoInt,Colonia,Ciudad,CiudadA,Estado,Cp,Pais,AntiguedadVivienda,TipoVivienda,TelefonoCelular,TelefonoDomicilio,TelefonoTrabajo,TelefonoTrabajoExt,EmailPersonal,EmailTrabajo));
			
			document.newPage();
			document.add(headerLogo());
			document.add(tablaFirma(idProsOper,NombreCompleto));
			document.add(tablaProteccionDatos(idProsOper,NombreCompleto));
  	        document.add(obtenerRecaTabla(obtenerRecaSolicitud(idProsOper)));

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
	    	jpg = Image.getInstance(DataHard.ADDSERV + "peps_20240109.png");
	    	jpg.scalePercent(47);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	

	private Table tablaDomicilio(
			String TipoCalle,
			String Calle,
			String NoExt,
			String NoInt,
			String Colonia,
			String Ciudad,
			String CiudadA,
			String Estado,
			String Cp,
			String Pais,
			String AntiguedadVivienda,
			String TipoVivienda,
			String TelefonoCelular,
			String TelefonoDomicilio,
			String TelefonoTrabajo,
			String TelefonoTrabajoExt,
			String EmailPersonal,
			String EmailTrabajo
	
	) throws FinanMadridException{ 
		try {

			Table table = new Table(3);
		    int H2widths[] = {10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
				
			      p = new Phrase(8, "Domicilio", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Calle, Avenida o Vía", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "No. Exterior", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
	
			      p = new Phrase(8, "No. Interior", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  


			      p = new Phrase(8, TipoCalle+" "+Calle, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+NoExt, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+(NoInt==null?"":NoInt), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "Colonia o Urbanización o Equivalente", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));			      
			      cell.setColspan(1);
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Delegación o Municipio o Equivalente", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, "Ciudad o Población", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			     
			      p = new Phrase(8, ""+Colonia, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Ciudad, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+CiudadA, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	    
			      
			      

			      
			      p = new Phrase(8, "Entidad Federativa o Equivalente", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Código Postal", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, "País", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, ""+Estado, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Cp, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			      
			      p = new Phrase(8, ""+Pais, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			      
			      
			      
			      
			      
			      
			      
			      p = new Phrase(8, "Años de Residencia en el Domicilio", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, "Tipo de Vivienda", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, ""+AntiguedadVivienda, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	  
		    
			      p = new Phrase(8, TipoVivienda, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      table.addCell(cell);	
			      
			      
			      
			      p = new Phrase(8, "Teléfono Domicilio", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, "Teléfono Móvil / Celular", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, "Teléfono Oficina", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, ""+(TelefonoCelular==null?"":TelefonoCelular), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	 
			      
			      
			      p = new Phrase(8, ""+(TelefonoDomicilio==null?"":TelefonoDomicilio), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	 
			      
			      
			      p = new Phrase(8, ""+(TelefonoTrabajo==null?"":TelefonoTrabajo)+" "+(TelefonoTrabajoExt==null?"":TelefonoTrabajoExt), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	 
			      
			      
			      
			      p = new Phrase(8, "Correo Electrónico Personal", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, "Correo Electrónico Laboral", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, ""+(EmailPersonal==null?"":EmailPersonal), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	 
			      
			      
			      p = new Phrase(8, ""+(EmailTrabajo==null?"":EmailTrabajo), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);	 
			      
			      
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private Table tablaDatosCliente(Long idProsOper) throws FinanMadridException{ 
		try {

			Table table = new Table(4);
		    int H2widths[] = {10, 10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
		    
		    
		    DatosGeneralesApertura2SqlFilter filter = new DatosGeneralesApertura2SqlFilter(idProsOper);
			List <SqlDatos2Apertura> contenidoList= (List <SqlDatos2Apertura>) getFilterService().findBySqlFilter(filter);

			for (SqlDatos2Apertura element : contenidoList) {
				
			      p = new Phrase(8, "Número de Solicitud", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Asesor", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Oficina", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Fecha", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, ""+element.getIdProsOper(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      	      
			      p = new Phrase(8, element.getAsesor(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      
			      p = new Phrase(8, element.getOficina(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Parser.lnDate(element.getFecha_entrada()), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      table.addCell(cell);
			      return table; 
			}
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
		

	private Table tablaTipoPep(
					String Nombre,
					String Paterno,
					String Materno,
					String Genero,
					String FechaNacimiento,
					String PaisNacimiento,
					String Nacionalidad,
					String EntidadFederativa,
					String Curp,
					String Rfc,
					String Efirma,
					String Identifi,
					String Actividad,
					String Parentesco
	
	) throws FinanMadridException{ 
		try {

			Table table = new Table(4);
		    int H2widths[] = {10, 10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
		          p = new Phrase(8, "Persona a Identificar       Relacionada con el Solicitante  [X] Relacionada con el Obligado Solidario [  ]", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(4);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "PEP   [X]  Propietario Real   [  ]  Proveedor de Recursos (PF/PFAE)   [  ]", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(4);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
			      
			      
			      p = new Phrase(8, "Nombre(s)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Apellido Paterno", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
	
			      p = new Phrase(8, "Apellido Materno", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);			    	  


			      p = new Phrase(8, ""+Nombre, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Paterno, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Materno, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);

			      
			      
			      
		    	  p = new Phrase(8, "Genero", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, "Fecha de Nacimiento", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "País de Nacimiento", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		

			      p = new Phrase(8, Genero, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);		

			      
			      p = new Phrase(8, ""+FechaNacimiento, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);

			      p = new Phrase(8, ""+PaisNacimiento, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);


			      
			      
			      p = new Phrase(8, "Nacionalidad", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Entidad Federativa o Equivalente de Nacimiento", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "CURP", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);		

			      p = new Phrase(8, ""+Nacionalidad, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+EntidadFederativa, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);

			      p = new Phrase(8, ""+Curp, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      
			      
			      
			      p = new Phrase(8, "RFC con Homoclave", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		

			      p = new Phrase(8, "e.firma (antes FIEL)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);

			      p = new Phrase(8, "Identificación Oficial Presentada", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Rfc, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Efirma, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Identifi, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      

			      
			      
			      p = new Phrase(8, "Ocupación, Profesión, Actividad o Giro del Negocio al que se dedica", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Parentesco o Relación que Guarda con el Solicitante", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+(Actividad==null?"":Actividad), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+(Parentesco==null?"":Parentesco), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);			      
			      
			      return table; 
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	private Table tablaExtranjero(
			String NumIdentFiscal,
			String PaisNacimiento,
			String NumPasaporte,
			String FechaVencimiPasap,
			String ResidenciaEnPais,
			String IdTipoResidencia,
			String AntiguedadVivienda,
			String DucumMigratorio,
			String NumeroDocumMigratorio,
			String FechaVencimiFormaMig		
	
	
	) throws FinanMadridException{ 
		try {

			Table table = new Table(4);
		    int H2widths[] = {10, 10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    

				
			      p = new Phrase(8, "Tratándose de Persona a Identificar que sea Extranjero", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(4);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
				
			      p = new Phrase(8, "No. de Identificación Fiscal", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "País o Países que lo Asignaron", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
	
			      p = new Phrase(8, "No. de Pasaporte", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		

			      p = new Phrase(8, "Fecha de Vencimiento de Pasaporte", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		

			      

			      p = new Phrase(8, ""+(NumIdentFiscal==null?"":NumIdentFiscal), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+(PaisNacimiento==null?"":PaisNacimiento), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+(NumPasaporte==null?"":NumPasaporte), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+(FechaVencimiPasap==null?"":FechaVencimiPasap), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      
			      
			      
			      
			      
			      p = new Phrase(8, "¿Cuenta con Residencia en el País?", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		

			      
			      p = new Phrase(8, "Si Cuenta con Residencia ¿Qué Tipo?", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Años de Residencia en el País", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);		
			      
			      if("SI".equals(ResidenciaEnPais)){
				      p = new Phrase(8, "SI", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(1);
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "NO", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(1);
				      table.addCell(cell);
			      }
			      
			      
			      if("1".equals(IdTipoResidencia)){
				      p = new Phrase(8, "Permanente", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(2);
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "Temporal", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(2);
				      table.addCell(cell);
			      }
			      
			      p = new Phrase(8, ""+(AntiguedadVivienda==null?"":AntiguedadVivienda), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      
			      
			      
			      
			      
			      p = new Phrase(8, "Documento de Calidad Migratoria Presentado", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      
			      p = new Phrase(8, "No.  de Documento de Calidad Migratoria", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Fecha de Vencimiento o Expedición (sólo aplicable a Forma Migratoria No Inmigrante)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);	
			      
			      
			  	  p = new Phrase(8, (DucumMigratorio==null?"":DucumMigratorio), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
	
			      
			      
			      p = new Phrase(8, ""+(NumeroDocumMigratorio==null?"":NumeroDocumMigratorio), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+(FechaVencimiFormaMig==null?"":FechaVencimiFormaMig), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);	  
			      
			      return table; 
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	
	private Table tablaProveedorRecursos(
			String TipoProveedor,
			String OtrosTipoProveedor,
			String P_exp_titular_si_no,
			String cliente_politi_expuesto,
			String entidad
	) throws FinanMadridException{ 
		try {

			Table table = new Table(3);
		    int H2widths[] = {10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    

			      p = new Phrase(8, "Información Complementaria", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
				
			      p = new Phrase(8, "Llenar sólo si la Persona a Identificar se Trata de un Proveedor de Recursos PF o PFAE", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(3);
			      table.addCell(cell);
				
			      p = new Phrase(8, "¿Tipo de Proveedor de Recursos", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
				  p = new Phrase(8, "Especificar, en el caso de Otros", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      table.addCell(cell);
		     
			      p = new Phrase(8, "", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
				 
				 
			      
			      
				  p = new Phrase(8, "Llenar sólo si la Persona a Identificar se Trata de una Persona Políticamente Expuesta (PEP)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "Puesto o Cargo Público que Desempeñó o Desempeña", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));			      
			      cell.setColspan(1);
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Entidad, Institución, Secretaría, Empresa o Equivalente ", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, ""+(cliente_politi_expuesto==null?"":cliente_politi_expuesto), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, entidad, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			   			      
			      return table; 

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private Table tablaFirma(Long idProsOper, String NombreCompleto) throws FinanMadridException{ 
		try {

			Table table = new Table(2);
		    int H2widths[] = {10,10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			      p = new Phrase(8, "Nombre y Firma del Solicitante", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "\n"+NombreCompleto, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      table.addCell(cell);	  
			      
				  List<VwConsultaAvales> vwAvalesProspectolist = (List<VwConsultaAvales>) getSiafaManejador().findByProperties(VwConsultaAvales.class, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
				  for (VwConsultaAvales elemento : vwAvalesProspectolist) {
				      p = new Phrase(8, "Nombre y Firma del Obligado Solidario", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      cell.setColspan(2);
				      table.addCell(cell);		
					  
					  p = new Phrase(8, "\n"+elemento.getId().getNombre(), t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(2);
				      table.addCell(cell);	  
				}
			      
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	

	private Table tablaProteccionDatos(Long idProsOper, String NombreCompleto) throws FinanMadridException{ 
		try {

			Table table = new Table(2);
		    int H2widths[] = {10,10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			      p = new Phrase(8, "Estimado Solicitante o Cliente (en adelante el “Titular”): "+
			    		  " Le informamos que en su carácter de 'Titular' de los datos personales que son o serán compartidos con nosotros y en cumplimiento del artículo 15 de la Ley Federal de Protección de Datos Personales en Posesión de los Particulares; pusimos a su disposición el Aviso de Privacidad e hicimos de su conocimiento que FINANMADRID MEXICO SA DE CV SOFOM ER, con domicilio en Calzada Mariano Escobedo N° 595, Col Polanco V Sección, Miguel Hidalgo, Ciudad de Mexico, código postal 11560, tratará sus datos personales, no siendo estos sensibles por definición de la propia Ley de acuerdo a las Finalidades Primarias y Secundarias descritas."+
							" El Aviso de Privacidad se encuentra ubicado, para su consulta en la página de internet www.finanmadrid.com.mx. De igual forma, las modificaciones que en cualquier momento se hagan al Aviso de Privacidad, serán publicadas en la mencionada página de internet."+
							" El Consentimiento del Aviso de Privacidad será expreso cuando la voluntad del Titular se manifieste verbalmente, por escrito, por medios electrónicos, ópticos o por cualquier otra tecnología, o por signos inequívocos."+
							" Se entenderá que el titular consiente tácitamente el tratamiento de sus datos, cuando habiéndose puesto a su disposición el aviso de privacidad, no manifieste su oposición."+
							" \n" +
							""+NombreCompleto+"\n\n" +
							" Nombre y Firma del Solicitante o Cliente" +
							"" +
							"", t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);		
			    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	   private String obtenerRecaSolicitud(Long idProsOper)throws FinanMadridException{
	    	try {
	    		return activacionRecaManejador.obtenerRECA(idProsOper);
	    	} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en obtenerRecaSolicitud.");
			}
	    }
		
	    public Table obtenerRecaTabla(String reca)throws FinanMadridException{
	    	  try {
	    	    	Table table = new Table(1);
	    		      int H2widths[] = {100};
	    		      Cell cell;
	    		      Phrase p;
	    		      table.setPadding(1);
	    		      table.setSpacing(0);
	    		      table.setWidths(H2widths);
	    		      table.setWidth(100);
	    		      
	    		      p = new Phrase(8, "RECA: "+reca, t7);
	    		      cell = new Cell(p);
	    		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    		      cell.setBackgroundColor(new Color(192, 192, 192));
	    		      table.addCell(cell);
	    		      
	    		      return table;
	    		} catch (Exception e) {
	    			e.printStackTrace();
	    			throw new FinanMadridException(e, "error.general", "Error en obtenerRecaTabla.");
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