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
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operaciones.AvalFisicoMoralDatosSqlFilter;
import finanmadrid.persistencia.pojo.SqlAvalFisicoMoralDatos;

public class AnexoBuroCreditoPDF  extends SiafaAction{
	private ActivaManejador activaManejador;
	ActivacionRecaService activacionRecaManejador; 

	protected Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font nomC = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL);
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	
	@SuppressWarnings("unused")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(request.getParameter("idOper")));
			String tipoPersona = "";
			if(oper.getTPerson() == "S"){
				tipoPersona = "Física";
			}else{
				tipoPersona = "Moral";
			}
			
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(tablaNumeracionHojas(oper));
			document.add(headerLogo());
			Paragraph p1 = new Paragraph("",t7n);
			p1.add(new Phrase("", ef1));
			p1.setAlignment(Element.ALIGN_CENTER);
			
			
			
			p1.add(new Phrase(10, "" +
										  " "+
			"", t7));
			p1.setAlignment(Element.ALIGN_CENTER);
			
			
			p1.add(new Phrase(10, "" + "Anexo 1\n"+
			"", t7n));
				
			p1.add(new Phrase(10, "" +
		    		  "El presente documento ('Anexo 1') forma parte integrante del Contrato de Apertura de Crédito Automotriz celebrado " +
		    		  "por una parte por "+Mensajes.messages.getMessage("general.razon.social")+" y por la otra, la Persona" +
		    		  
		    		  		" "+tipoPersona+" " +
		    		  		
		    		  		"cuyo nombre se indica en el citado contrato. " +
		      		  "\n", t7n));	
			
			p1.add(new Phrase(10, "" +
		    		  "Contrato No. "+oper.getOper().getNumeroContrato()+"                                               Fecha:     "+Parser.shDate(oper.getOperDB().getFechaFirma())+"\n" +
		    		  "", t7));	

			document.add(p1);
			
			document.add(tablaDatosCliente(oper));
			
		    AvalFisicoMoralDatosSqlFilter filterTipoAval = new AvalFisicoMoralDatosSqlFilter(oper.getProsOper().getIdProsOper(),true);
		    filterTipoAval.setUniqueOperation(UniqueOperation.single());
			SqlAvalFisicoMoralDatos tipoAval = (SqlAvalFisicoMoralDatos) getFilterService().getUniqueResultBySqlFilter(filterTipoAval);

			SqlAvalFisicoMoralDatos datosAval = new SqlAvalFisicoMoralDatos();
		    if(tipoAval != null){
			    AvalFisicoMoralDatosSqlFilter filter = new AvalFisicoMoralDatosSqlFilter(oper.getProsOper().getIdProsOper(),tipoAval.getTipoAccesorio(),false);
				filter.setUniqueOperation(UniqueOperation.single());
				datosAval = (SqlAvalFisicoMoralDatos) getFilterService().getUniqueResultBySqlFilter(filter);
		    }
			document.add(tableObligadoSolidario(oper,tipoAval,datosAval));
			document.add(tableEspecificacionesGarantia(oper));
			document.add(tablaFirma(oper,tipoAval,datosAval));
			//Paragraph pReca	 = new Paragraph("",t7n);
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
	
	
	private Table tablaDatosCliente(OperacionBean oper) throws FinanMadridException{ 
		try {

		String domicilioMoral ="";
		String coloniaMoral = "";
		String ciudadMoral = "";
		String cpMoral = "";
		String telefonoMoral = "";
		String numCuentaMoral = "";
		String bancoMoral ="";
		String edoMoral ="";

		String domicilioGeneral ="";
		String coloniaGeneral = "";
		String ciudadGeneral = "";
		String cpGeneral = "";
		String telefonoGeneral = "";		
		String numCuentaGeneral = "";
		String bancoGeneral ="";
		String edoMoralGeneral ="";

			
			if(oper.getSol().getSolFisBean()==null){
				if(!oper.getSol().getSolMorBean().getTitular().getDoms().isEmpty()){
					domicilioMoral=oper.getSol().getSolMorBean().getTitular().getDoms().get(0).getDomicilio();
					coloniaMoral=oper.getSol().getSolMorBean().getTitular().getDoms().get(0).getColDesc();
					cpMoral=oper.getSol().getSolMorBean().getTitular().getDoms().get(0).getCp();

					ciudadMoral=oper.getSol().getSolMorBean().getTitular().getDoms().get(0).getCdDesc();
					edoMoral=oper.getSol().getSolMorBean().getTitular().getDoms().get(0).getEdoDesc();
					telefonoMoral=oper.getSol().getSolMorBean().getTitular().getTels().get(0).getTele();

					numCuentaMoral=oper.getSol().getOperBean().getCot().getNumCuenta();
					bancoMoral=oper.getSol().getOperBean().getCot().getBanco();
				}
			}
			
			domicilioGeneral =oper.getSol().getSolFisBean()!=null?oper.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getDomicilio():domicilioMoral;
			coloniaGeneral = oper.getSol().getSolFisBean()!=null?oper.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getColDesc():coloniaMoral;
			cpGeneral = oper.getSol().getSolFisBean()!=null?oper.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getCp():cpMoral;
			
			ciudadGeneral = oper.getSol().getSolFisBean()!=null?oper.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getCdDesc():ciudadMoral;
			edoMoralGeneral =oper.getSol().getSolFisBean()!=null?oper.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getEdoDesc():edoMoral;
			telefonoGeneral = oper.getSol().getSolFisBean()!=null?oper.getSol().getSolFisBean().getTitularBean().getTipoTel(1):telefonoMoral;
			
			numCuentaGeneral = oper.getSol().getSolFisBean()!=null?oper.getSol().getOperBean().getCot().getNumCuenta():numCuentaMoral;
		    bancoGeneral = oper.getSol().getSolFisBean()!=null?oper.getSol().getOperBean().getCot().getBanco():bancoMoral;

			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
		    p = new Phrase("I.DATOS DEL CLIENTE:" ,A8);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);
		    
		    
		    
		    if(oper.getSol().getSolMorBean() != null){
		    	p = new Phrase("Nombre:"+oper.getTitular()+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tRFC:"+oper.getRFC()+"\nRepresentada en este acto por "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getRepresentanteLegal()+" según poder otorgado ante el Notario "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getNombreNotarioPoderes()+" N° "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getNumNotarioPoderes()+", en escritura pública n° "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getEscrituraPoderes()+", inscrita en el RPP con n° "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getFolioPoderes()+"",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);
		    }else if(oper.getSol().getSolFisBean() != null){
			    p = new Phrase("\nNombre: "+oper.getTitular()+"                           RFC: "+oper.getRFC()+"    \n\n",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);
		    }
		    
		    		    
		    
			    p = new Phrase( "\nDomicilio Particular: "+domicilioGeneral+"     Colonia: "+coloniaGeneral+"          CP: "+cpGeneral+"\n\n",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);
	
			    p = new Phrase( "\nDelegación o Municipio: "+ciudadGeneral +"      Estado: "+edoMoralGeneral+"            Teléfono casa: "+telefonoGeneral+"     \n\n",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);
			    
			    p = new Phrase( "\nDomiciliación en cuenta:    Banco: "+bancoGeneral+"             Cuenta Clabe:"+numCuentaGeneral+" \n",t7);	    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Tabla de Clientes Anexo Buro PDF.");
		}
	}
	
	private Table tableObligadoSolidario(OperacionBean oper,SqlAvalFisicoMoralDatos tipoAval, SqlAvalFisicoMoralDatos datosAval)throws FinanMadridException { 
		try 
		{
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    String numeroInt = "";
		    p = new Phrase( "II.DATOS DEL OBLIGADO SOLIDARIO:" ,A8);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);
		    
		    
//		    AvalFisicoMoralDatosSqlFilter filterTipoAval = new AvalFisicoMoralDatosSqlFilter(oper.getProsOper().getIdProsOper(),true);
//		    filterTipoAval.setUniqueOperation(UniqueOperation.single());
//			SqlAvalFisicoMoralDatos tipoAval = (SqlAvalFisicoMoralDatos) getFilterService().getUniqueResultBySqlFilter(filterTipoAval);

		    if(tipoAval != null){
//		    AvalFisicoMoralDatosSqlFilter filter = new AvalFisicoMoralDatosSqlFilter(oper.getProsOper().getIdProsOper(),tipoAval.getTipoAccesorio(),false);
//			filter.setUniqueOperation(UniqueOperation.single());
//			SqlAvalFisicoMoralDatos datosAval = (SqlAvalFisicoMoralDatos) getFilterService().getUniqueResultBySqlFilter(filter);
			
			
		    p = new Phrase("\nNombre: "+datosAval.getNombre()+"                           RFC: "+datosAval.getRfc()+"    \n\n",t7);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);
		    numeroInt = datosAval.getNumInt()==null?"":datosAval.getNumInt();
		    p = new Phrase( "\nDomicilio Particular: Calle: "+datosAval.getCalle()+"  Número ext: "+datosAval.getNumExt()+"  Número int: "+numeroInt+"   Colonia: "+datosAval.getColonia()+"          CP: "+datosAval.getCodiP()+"\n\n",t7);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);

		    p = new Phrase( "\nDelegación o Municipio: "+datosAval.getCiudad() +"      Estado:"+datosAval.getEstado()+"            Teléfono casa: "+datosAval.getTelefono()+"     \n",t7);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);
		    
		    }
		   else{
				
			    p = new Phrase("\nNombre: "+""+"                           RFC: "+""+"    \n\n",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);

			    p = new Phrase( "\nDomicilio Particular: "+""+"     Colonia: "+""+"          CP: "+""+"\n\n",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);
	
			    p = new Phrase( "\nDelegación o Municipio: "+""+"      Estado:"+""+"            Teléfono casa: "+""+"     \n",t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    table.addCell(cell);

		   }    
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al Regenerar tableEspecificacionesGarantia en Anexo Buro PDF.");
		}
	}
	
	private Table tableEspecificacionesGarantia(OperacionBean oper)throws FinanMadridException { 
		try 
		{
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
		    p = new Phrase( "III.ESPECIFICACIONES DE LA GARANTÍA:" ,A8);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);
		    
		    p = new Phrase( "\nMarca: "+oper.getSol().getOperBean().getVehi().getMarca()+"              Modelo: "+oper.getSol().getOperBean().getVehi().getModelo()+""+"  Año: "+oper.getSol().getOperBean().getVehi().getAnio()+"\n",t7);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);

		    p = new Phrase( "\nNo. Serie: "+oper.getSol().getOperBean().getVehi().getSerie()+"\t\t           No. de Motor: "+oper.getSol().getOperBean().getVehi().getNumMotor()+"  \n\n",t7);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);

		    p = new Phrase( "\nValor Factura: "+oper.getSol().getOperBean().getCot().getValorVehiculo()+"           "+"\n",t7);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		    table.addCell(cell);
		    
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al Regenerar tableEspecificacionesGarantia en Anexo Buro PDF.");
		}
	}
	
	public Table tablaFirma(OperacionBean oper,SqlAvalFisicoMoralDatos tipoAval, SqlAvalFisicoMoralDatos datosAval) throws FinanMadridException {
		try 
		{
			Phrase p;
			Table table = new Table(2);
			int h2widths[] = {50,50};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(h2widths);
			table.setWidth(100);
			
			String nombreAval = "";
			if(tipoAval != null){
				nombreAval = datosAval.getNombre();
			}else{
				nombreAval = "";
			}
			
			
			p = new Phrase("",t7);
			p.add(new Phrase( "\n\n"+oper.getTitular(),t7));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			

			p = new Phrase( "\n\n"+nombreAval, t7);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaFirma en Anexo Buro PDF.");
		}
	}
	
	
	public Paragraph tablaNumeracionHojas(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			
			Paragraph pp =null;
			if("S".equals(oper.getTPerson())){
				pp = new Paragraph(new Phrase("Pag 2-17 ", pagina));
			}else {
				pp = new Paragraph(new Phrase("Pag 2-16 ", pagina));
							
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