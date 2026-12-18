package finanmadrid.pdf.apertura;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FormatNumber;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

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

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.beans.apertura.solicitud.OperaBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.apertura.solicitud.fisica.PersonaBean;
import finanmadrid.beans.apertura.solicitud.moral.MoralBean;
import finanmadrid.beans.apertura.solicitud.moral.RefComercialBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.VehiculoUsadoNuevo;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.InfJuridicaExt;
import finanmadrid.persistencia.ext.pojo.RefBancariasExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;
import finanmadrid.persistencia.ext.pojo.VariantesExtraExt;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.AccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectoProveedor;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

public class SolicitudOperacionPDF extends SiafaAction 
{
	private ActivacionRecaService activacionRecaManejador; 
	private Cat2015Service catManejador;

	protected Font A6, A8, A6n, A8n ,A88, bol, ABlanco, AAzul;
	protected int falla = 0;
	protected int parTamano = 8, parTamano8 = parTamano-2, parTamano7 = parTamano-3;
	protected Cell cell;
	protected Paragraph p1, p2;
	protected Phrase pr;
	protected Chunk ch;
	protected String tipoCliente;
	protected String tipoAval;
	
	
	public String obtenerLugarNacimiento(Long idProsOper)throws FinanMadridException{
		String lugarNacimiento ="";
		Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? " +
				"and id.catAccesorios.tipoAccesorio = 4 and  id.catRoles.idRol = 1 and statusActivo = 'S' ", idProsOper);
		if(prospecto!= null){
			ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
			if(prospectosFisicos != null){
				CatEstados catEstados = (CatEstados) getSiafaManejador().findUniqueByProperties(CatEstados.class, "cveEstado = ? ", prospectosFisicos.getCatEstados().getCveEstado());
				lugarNacimiento = 	catEstados.getDescripcion();
			}
		}
		return lugarNacimiento;
	}
	
	public String obtenerLugarNacimientoAval(Long idProsFisico)throws FinanMadridException{
		String lugarNacimiento ="";
			ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", idProsFisico);
			if(prospectosFisicos != null){
				CatEstados catEstados = (CatEstados) getSiafaManejador().findUniqueByProperties(CatEstados.class, "cveEstado = ? ", prospectosFisicos.getCatEstados().getCveEstado());
				lugarNacimiento = 	catEstados.getDescripcion();
			}
		return lugarNacimiento;
	}
	
	protected String getFNow()
	{
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
		return sFormat.format(Calendar.getInstance().getTime());
	}
	  
	protected void creaFuentes(HttpServletRequest _req) 
	{
		try 
	    {			
			A88 = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
		    A6 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	    	A8 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	    	A6n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	    	A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	    	bol = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	    	ABlanco = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0xFF, 0xFF, 0xFF));
	    	AAzul = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(99, 33, 33));
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "error al inicializar fuentes" + e.toString());
	    }
	}
	  
	protected Paragraph tablaEncabezado(HttpServletRequest req)throws FinanMadridException {
		try{
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_CENTER);
	    	Image jpg;
	    	Chunk ch;
	    	jpg = Image.getInstance(DataHard.ADDSERV + "solicitud_fisica_20240109.png");
	    	jpg.scalePercent(47);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}

	protected Paragraph tablaEncabezadoReestructurado(HttpServletRequest req)throws FinanMadridException {
		try{
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_CENTER);
	    	Image jpg;
	    	Chunk ch;
	    	jpg = Image.getInstance(DataHard.ADDSERV + "solicitud_fisica_reestructurada_20240109.png");
	    	jpg.scalePercent(47);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	protected Paragraph tablaEncabezadoMorales()throws FinanMadridException {
			try{
				Paragraph para = new Paragraph();
				para.add("");
				para.setAlignment(Element.ALIGN_CENTER);
		    	Image jpg;
		    	Chunk ch;
		    	jpg = Image.getInstance(DataHard.ADDSERV + "solicitud_moral_20240109.png");
		    	jpg.scalePercent(47);
		    	ch = new Chunk(jpg, 0, -5);
		    	para.add(ch);
		    	return para;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
			}
	}
	
	protected Paragraph tablaEncabezadoAval(HttpServletRequest req)throws FinanMadridException {
		try{
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_CENTER);
	    	Image jpg;
	    	Chunk ch;
	    	jpg = Image.getInstance(DataHard.ADDSERV + "solicitud_fisica_aval_20240109.png");
	    	jpg.scalePercent(47);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	public Table tablaDatPrescriptor(OperaBean datos)throws FinanMadridException{
		try 
	    {
	      Table table = new Table(4);
	      int H2widths[] = {10, 15, 5,5};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "Oficina", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "Asesor", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "Fecha (dd/mm/aa)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, datos.getDatosNivel(1), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      	      
	      p = new Phrase(8, datos.getDatosNivel(2), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, datos.getProsOper().getFechaEntrada(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatPrescriptor.");
		}
	}

	
	public Table tablaInfoVehiculoAvalFisicoMoral(OperaBean operaBean)throws FinanMadridException{
		try{
			Table table = new Table(4);
		      int H2widths[] = {10,10,10,10};

		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);
		      //-------------------------------
		      p = new Phrase(8, "DATOS DEL CRÉDITO", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(99, 00, 00));
		      cell.setColspan(4);
		      table.addCell(cell);
		      //------------------------
		      p = new Phrase(8, "Monto", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      p = new Phrase(8, "Tasas de interés", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      p = new Phrase(8, "Plazo", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      p = new Phrase(8, "Comisión", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      p = new Phrase(8,Parser.toFmtMoneda(operaBean.getMontoFinan())+"" , A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8,((operaBean.getCot().getCot().getCondicionesTarifa()==null)?0.0:operaBean.getCot().getCot().getCondicionesTarifa().getTasaBase())+"" , A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      p = new Phrase(8, operaBean.getCot().getPlazo() , A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      p = new Phrase(8, operaBean.getAccTp(4).getMonto() , A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      //---------
		      p = new Phrase(8, "DATOS DEL BIEN A ADQUIRIR", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(99, 00, 00));
		      table.addCell(cell);
		      //--------------------
		      p = new Phrase(8, "Marca y Modelo", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      p = new Phrase(8, "Vehiculo", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      p = new Phrase(8, "Valor Factura", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);
		      p = new Phrase(8, operaBean.getVehi().getMarca()+" "+operaBean.getVehi().getModelo(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(8,obtenerNuevoOusado(operaBean.getProsOper().getProsOper().getIdProsOper())+"" , A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      p = new Phrase(8, operaBean.getCot().getValorVehiculo() , A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);
		      return table;
		      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaInfoVehiculoAvalFisicoMoral.");
		}
		
	}
	
	
	protected Table tablaDatOperacionFisicas(Long idProsOper,Long idPersona,
			String Nombre_proveedor,
			String Usado,
			String Anio,
			String Marca,
			String Modelo,
			String Tarifa,
			String Plazo,
			String Valor_vehiculo,
			String Enganche,
			String P_exp_titular_si_no,
			String Cliente_politi_expuesto,
			String P_exp_socio_si_no,
			String Razon_tercero,
			String Prop_clientes_terceros,
			String Origen_recursos,
			String Nombre,
			String nombreVendedor,
			String proveedor,
			
			String entidadPldApertura
	
	)throws FinanMadridException{
	    try 
	    {
	    	Table table = new Table(4);
	    	int H2widths[] = {10,10,10,10};

	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	
			FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)
			siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);

	        if(reestructuradosActualizar != null){
	        	//-------------------------------
		    	p = new Phrase(8, "V. Datos Generales del Crédito a reestructurar / renovar y Garantía ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(99, 00, 00));
		    	cell.setColspan(4);
		    	table.addCell(cell);
		    	//------------------------

		    	p = new Phrase(8, "Número de crédito a reestructurar / renovar: "+reestructuradosActualizar.getOperaciones().getNumeroContrato(), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);

		    	
		    	p = new Phrase(8, "Monto a reestructurar / renovar : "+(reestructuradosActualizar.getImporteFinanciado()==null?"":Parser.toMoneda(reestructuradosActualizar.getImporteFinanciado())), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Plazo de reestructura (meses) : "+(Plazo==null?"":Plazo), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Tipo de garantía : "+("Prendaria"==null?"":"Prendaria"), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);


		    	p = new Phrase(8, "Marca: "+Marca+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Modelo: "+Modelo+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Año : "+Anio, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Valor Factura: "+Valor_vehiculo+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

	        	  
	    	}else{  	
	    		//-------------------------------
		    	p = new Phrase(8, "V.	Datos Generales de Garantía y Agencia o Proveedor ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(99, 00, 00));
		    	cell.setColspan(4);
		    	table.addCell(cell);
		    	//------------------------

		    	p = new Phrase(8, "Nombre o Razón Social de la Agencia o Proveedor: "+proveedor, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);

		    	
		    	p = new Phrase(8, "Nombre Vendedor : "+(nombreVendedor==null?"":nombreVendedor), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);

		    	
		    	
		    	p = new Phrase(8, Usado, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	
		    	p = new Phrase(8, "Año : "+Anio, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	
		    	p = new Phrase(8, "Marca: "+Marca+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);


		    	p = new Phrase(8, "Modelo: "+Modelo+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	

		    	
		    	p = new Phrase(8, "Tipo de Plan: "+Tarifa, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Plazo (meses): "+Plazo+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Valor Factura: "+Valor_vehiculo+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, Enganche, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
            }
			
		
		    	
		    	
		    	
		    	
		    	p = new Phrase(8, "VI.	Información Adicional del Solicitante –Persona Políticamente Expuesta y Persona Políticamente Expuesta Relacionada (PEP) ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
		        cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);

		    	p = new Phrase(8, "¿Usted es Persona Políticamente Expuesta (1) o ha tenido ese carácter durante el año inmediato anterior? "+P_exp_titular_si_no, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "En caso de que el Solicitante dé una respuesta afirmativa, deberá proporcionar la información que a continuación se requiere", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Cargo o Puesto: "+Cliente_politi_expuesto, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Entidad, Institución, Secretaría, Empresa u Org. Internacional:"+(entidadPldApertura==null?"":entidadPldApertura), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);	    	
		    	
		    	p = new Phrase(8, "¿Es usted socio, asociado, cónyuge o familiar consanguíneo o por afinidad hasta en segundo grado de una Persona Políticamente Expuesta (1) o que haya tenido este carácter durante el año inmediato anterior? "+P_exp_socio_si_no, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		    	
		    	p = new Phrase(8, "(1) Referirse a la definición de Persona Políticamente Expuesta en la Sección de Definiciones En caso de que el Solicitante tenga relación con una Persona Políticamente Expuesta, deberá llenar el Formato Único de Identificación. ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		    	
		    	p = new Phrase(8, "VII.	Información Adicional del Solicitante – Propietario Real de los Recursos y Proveedor de Recursos ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);		    	
		    	
		    	p = new Phrase(8, "¿Los recursos son propiedad del Solicitante o pertenecen a un Tercero?: ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);		    	

		    	p = new Phrase(8, "¿El Cliente tiene un Proveedor de Recursos?: ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);	
		    	
		    	
		    	p = new Phrase(8, (Prop_clientes_terceros), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);		    	

		    	p = new Phrase(8, (Prop_clientes_terceros.equals("PROPIEDAD_DE_TERCEROS")?"SI":"NO"), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);		    	

		    	
		    	p = new Phrase(8, "En caso de que los recursos pertenezcan a un Tercero, deberá llenar el Formato Único de Identificación por cada Propietario Real que tenga. ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		    	
		    	p = new Phrase(8, "En caso de que el Solicitante reporte Proveedor de Recursos, si éste último es Persona Física o Física con Actividad Empresarial, deberá llenar el Formato Único de Identificación; en caso de que sea una Persona Moral deberá llenar el Formato Único de Proveedor de Recursos. ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "VIII.	Origen de los Recursos con los que Pretende Pagar el Crédito. ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);	    	
		    	
		    	
		    	p = new Phrase(8, "Elegir la opción o las opciones según corresponda ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);	

		    	p = new Phrase(8, "Propios ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "Terceros (Parentesco, Familiaridad, etc.) ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "Venta de Activos, Arrendamiento ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);	
		    	
		    	
		    	
		    	p = new Phrase(8, "Herencia, Donativos y Premios ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "Honorarios ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "Otro, Especificar: "+Origen_recursos, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);		    	
		    	
		    	
		    	
		    	p = new Phrase(8, "Inversiones, Intereses, Dividendos, Valores ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "Remesas del Extranjero ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);	
		    	
		    	
		    	p = new Phrase(8, "Si lo recursos con lo que pretende pagar el crédito, provienen del extranjero, especificar el país: ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		    	
		    	p = new Phrase(8, "(*) En caso de que no se proporcione teléfono móvil / celular y/o correo electrónico, el Solicitante reconoce y acepta que FINANMADRID NO estará en posibilidad de enviarle las notificaciones correspondientes de las contrataciones de nuevos productos u operaciones que se realicen en la(s) cuenta(s) y/o contrato(s) a su nombre. ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);			    	
		    	
		    	p = new Phrase(8, Nombre, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
		    	table.addCell(cell);	
				
	    	
	    	return table;
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
	    }
	}
	  
	
	protected Table tablaDatOperacionFisicasAval(Long idProsOper,Long idPersona,
			String P_exp_aval_si_no,
			String Cargo_asocia_expuesto_aval,		
			String nombreAval,
			String P_exp_socio_aval_si_no
			
	)throws FinanMadridException{
	    try 
	    {
	    	Table table = new Table(4);
	    	int H2widths[] = {10,10,10,10};

	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	//-------------------------------
	    	
	    
				p = new Phrase(8, "III.	Información Adicional del Solicitante –Persona Políticamente Expuesta y Persona Políticamente Expuesta Relacionada (PEP) ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
		        cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);

		    	p = new Phrase(8, "¿Usted es Persona Políticamente Expuesta (1) o ha tenido ese carácter durante el año inmediato anterior?: "+(P_exp_aval_si_no==null?"":P_exp_aval_si_no), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "En caso de que el Solicitante dé una respuesta afirmativa, deberá proporcionar la información que a continuación se requiere", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Cargo o Puesto: "+(Cargo_asocia_expuesto_aval==null?"":Cargo_asocia_expuesto_aval), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Entidad, Institución, Secretaría, Empresa u Org. Internacional", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);	    	
		    	
		    	p = new Phrase(8, "¿Es usted socio, asociado, cónyuge o familiar consanguíneo o por afinidad hasta en segundo grado de una Persona Políticamente Expuesta (1) o que haya tenido este carácter durante el año inmediato anterior? :"+(P_exp_socio_aval_si_no==null?"":P_exp_socio_aval_si_no), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		    	
		    	p = new Phrase(8, "(1) Referirse a la definición de Persona Políticamente Expuesta en la Sección de Definiciones En caso de que el Solicitante tenga relación con una Persona Políticamente Expuesta, deberá llenar el Formato Único de Identificación. ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		    	
		    
		    	p = new Phrase(8, nombreAval+"\n\n"+"Nombre y Firma", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
		    	table.addCell(cell);		
				
	    	
	    	return table;
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
	    }
	}
	  
	
	
	
	
	
	
	protected Table tablaEstimadoSolicitante(Long idProsOper,Long idPersona, String NombreFirma)throws FinanMadridException{
	    try 
	    {
	    	Table table = new Table(4);
	    	int H2widths[] = {10,10,10,10};

	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	//-------------------------------
	    	
	 			p = new Phrase(8, "PROTECCIÓN DE DATOS ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "Estimado Solicitante o Cliente (en adelante el “Titular”): "+
		    			" Le informamos que en su carácter de 'Titular' de los datos personales que son o serán compartidos con nosotros y en cumplimiento del artículo 15 de la Ley Federal de Protección de Datos Personales en Posesión de los Particulares; pusimos a su disposición el Aviso de Privacidad e hicimos de su conocimiento que FINANMADRID MEXICO SA DE CV SOFOM ER, con domicilio en Calzada Mariano Escobedo N° 595, Col Polanco V Sección, Miguel Hidalgo, Ciudad de Mexico, código postal 11560, tratará sus datos personales, no siendo estos sensibles por definición de la propia Ley de acuerdo a las Finalidades Primarias y Secundarias descritas."+
						" El Aviso de Privacidad se encuentra ubicado, para su consulta en la página de internet www.finanmadrid.com.mx. De igual forma, las modificaciones que en cualquier momento se hagan al Aviso de Privacidad, serán publicadas en la mencionada página de internet."+
						" El Consentimiento del Aviso de Privacidad será expreso cuando la voluntad del Titular se manifieste verbalmente, por escrito, por medios electrónicos, ópticos o por cualquier otra tecnología, o por signos inequívocos."+
						" Se entenderá que el titular consiente tácitamente el tratamiento de sus datos, cuando habiéndose puesto a su disposición el aviso de privacidad, no manifieste su oposición."+
						" ", A6n);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				cell.setColspan(3);
				table.addCell(cell);	
				
				
				p = new Phrase(8, ""+NombreFirma+"\n\n\nNombre y Firma", A6n);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);	
		
	    	return table;
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
	    }
	}
	
	
	protected Table tablaEstimadoSolicitanteAval(Long idProsOper,Long idPersona, String nombreAval)throws FinanMadridException{
	    try 
	    {
	    	Table table = new Table(4);
	    	int H2widths[] = {10,10,10,10};

	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	//-------------------------------
	    		
		    	p = new Phrase(8, "PROTECCIÓN DE DATOS ", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);	
		    	
		    	p = new Phrase(8, "Estimado Solicitante o Cliente (en adelante el “Titular”): "+
		    			" Le informamos que en su carácter de 'Titular' de los datos personales que son o serán compartidos con nosotros y en cumplimiento del artículo 15 de la Ley Federal de Protección de Datos Personales en Posesión de los Particulares; pusimos a su disposición el Aviso de Privacidad e hicimos de su conocimiento que FINANMADRID MEXICO SA DE CV SOFOM ER, con domicilio en Calzada Mariano Escobedo N° 595, Col Polanco V Sección, Miguel Hidalgo, Ciudad de Mexico, código postal 11560, tratará sus datos personales, no siendo estos sensibles por definición de la propia Ley de acuerdo a las Finalidades Primarias y Secundarias descritas."+
						" El Aviso de Privacidad se encuentra ubicado, para su consulta en la página de internet www.finanmadrid.com.mx. De igual forma, las modificaciones que en cualquier momento se hagan al Aviso de Privacidad, serán publicadas en la mencionada página de internet."+
						" El Consentimiento del Aviso de Privacidad será expreso cuando la voluntad del Titular se manifieste verbalmente, por escrito, por medios electrónicos, ópticos o por cualquier otra tecnología, o por signos inequívocos."+
						" Se entenderá que el titular consiente tácitamente el tratamiento de sus datos, cuando habiéndose puesto a su disposición el aviso de privacidad, no manifieste su oposición."+
						" ", A6n);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				cell.setColspan(3);
				table.addCell(cell);	
				
				
				p = new Phrase(8, "\n"+nombreAval+"\n\n\nNombre y Firma", A6n);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);					
				
			


	    	
	    	
	    	
	    	return table;
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
	    }
	}
	
	
	
	protected Table tablaAceptacionUsoInfo(Long idProsOper, Long idPersona, String nombreFirma)throws FinanMadridException{
	    try 
	    {
	    	Table table = new Table(4);
	    	int H2widths[] = {10,10,10,10};

	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	//-------------------------------
				p = new Phrase(8, "ACEPTACIÓN DE USO DE INFORMACIÓN CON FINES DE MERCADEO "+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);
		    	
		    	
		      
		    	p = new Phrase(8, "Otorgo mi autorización para que la información que le he proporcionado a FINANMADRID MEXICO SA DE CV SOFOM ER pueda ser utilizada con fines mercadológicos o publicitarios, esta autorización podrá ser modificada a solicitud de 'El Cliente' a través del número telefónico 55 1100 2400 ó al teléfono sin costo 800 388 8080, o los canales que ponga a su disposición 'FINANMADRID'.", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, ""+nombreFirma+"\n\n\nNombre y Firma", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	
		    	p = new Phrase(8, "PROCEDENCIA DE RECURSOS "+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);
		    	
		    	
		    	p = new Phrase(8, "Declaro bajo protesta de decir verdad que la información aquí asentada es cierta y que el origen de los fondos en los productos y servicios depositados en FINANMADRID MEXICO SA DE CV SOFOM ER.  proceden de fuentes lícitas; así mismo conozco que el permitir a un tercero el uso de la cuenta sin haberlo declarado, u ocultando o falseando información, o actuando como prestanombres de un tercero, puede dar lugar a que hagan uso indebido de la cuenta, lo que a su vez podría llegar a constituir la comisión de un delito.", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "\n"+nombreFirma+"\n\n\nNombre y Firma", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "AUTORIZACIÓN PARA CONSULTA DE BURÓ"+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);
		    	
		    	
		    	p = new Phrase(8, "Por este medio autorizo expresamente a FINANMADRID MEXICO SA DE CV SOFOM ER, para que por conducto de sus funcionarios facultados lleve a cabo investigaciones sobre mi comportamiento crediticio, en las Sociedades de Información Crediticia que estime conveniente. Así mismo, declaro que conozco la naturaleza y alcance de la información que se solicitará, del uso que FINANMADRID MEXICO SA DE CV SOFOM ER, hará de tal información y de que ésta podrá realizar consultas periódicas sobre mi historial, consintiendo que esta autorización se encuentre vigente por un período de 3 años contados a partir de su expedición y en todo caso, durante el tiempo que se mantenga la relación jurídica. Estoy de acuerdo y acepto que este documento quede bajo propiedad de FINANMADRID MEXICO SA DE CV SOFOM ER y/o Sociedad de Información Crediticia consultada, para efectos de control y cumplimiento del artículo 28 de la Ley para Regular a Las Sociedades de Información Crediticia; mismo que señala que las Sociedades sólo podrán proporcionar información a un Usuario, cuando éste cuente con la autorización expresa del Cliente mediante su firma autógrafa.", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);
		    	

		    	p = new Phrase(8, ""+nombreFirma+"\n\n"+"Nombre y Firma", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	
		    	p = new Phrase(8, "DEFINICIONES : "+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);	    	
		    	
		    	
		    	p = new Phrase(8, "Entendiendo como Persona Políticamente Expuesta (PEP), a aquel individuo que desempeña o ha desempeñado funciones públicas destacadas en un país extranjero o en territorio nacional, considerando entre otros, a los jefes de estado o de gobierno, líderes políticos, funcionarios gubernamentales, judiciales o militares de alta jerarquía, altos ejecutivos de empresas estatales o funcionarios o miembros importantes de partidos políticos y organizaciones internacionales; entendidas como aquellas entidades establecidas mediante acuerdos políticos oficiales entre estados, los cuales tienen el estatus de tratados internacionales; cuya existencia es reconocida por la ley en sus respectivos estados miembros y no son tratadas como unidades institucionales residentes de los países en los que están ubicadas. Se asimilan a las Personas Políticamente Expuestas el cónyuge, la concubina, el concubinario y las personas con las que mantengan parentesco por consanguinidad o afinidad hasta el segundo grado, así como las personas morales con las que la Persona Políticamente Expuesta mantenga vínculos patrimoniales. Al respecto, se continuará considerando Personas Políticamente Expuestas nacionales a aquellas personas que hubiesen sido catalogadas con tal carácter, durante el año siguiente a aquel en que hubiesen dejado su encargo. Sin perjuicio de lo anterior, en los casos en que una persona deje de reunir las características requeridas para ser considerada como Persona Políticamente Expuesta nacional, dentro del año inmediato anterior a la fecha en que pretenda iniciar una nueva relación comercial con alguna Entidad, esta última deberá catalogarla como tal, durante el año siguiente a aquel en que se haya abierto la cuenta o celebrado el contrato correspondiente ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);	    	
		    	
		    	p = new Phrase(8, " Entendiendo como Propietario Real, a aquella persona que, por medio de otra o de cualquier acto o mecanismo, obtiene los beneficios derivados de una cuenta, contrato u Operación y es quien, en última instancia, ejerce los derechos de uso, disfrute, aprovechamiento o disposición de los recursos, esto es, como el verdadero dueño de los recursos. El término Propietario Real también comprende a aquella persona o grupo de personas que ejerzan el Control sobre una persona moral, así como, en su caso, a las personas que puedan instruir o determinar, para beneficio económico propio, los actos susceptibles de realizarse a través de fideicomisos, mandatos o comisiones. ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		     	
		    	p = new Phrase(8, " Entendiendo como Proveedor de Recursos, a aquella persona que, sin ser el titular de una cuenta abierta en una Entidad, aporta recursos a esta de manera regular sin obtener los beneficios económicos derivados de esa cuenta u Operación."+
									"Se exceptúa la identificación de Proveedores de Recursos en los siguientes casos:"+
									"•	Cuando los recursos provengan del pago nómina o sean resultado de una relación laboral o por el pago de bienes y servicios derivados de una relación comercial."+
									"•	Cuando los recursos sean originados por dependencias de la Administración Pública Federal, de la Ciudad de México o de cualquier entidad federativa o municipio al amparo de programas de apoyo en beneficio de determinados sectores de la población."+
									" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    

	    	 	
	    	
	    	return table;
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
	    }
	}
	
	
	protected Table tablaAceptacionUsoInfoAval(Long idProsOper, Long idPersona, String nombreAval)throws FinanMadridException{
	    try 
	    {
	    	Table table = new Table(4);
	    	int H2widths[] = {10,10,10,10};

	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	//-------------------------------
	    	
				p = new Phrase(8, "ACEPTACIÓN DE USO DE INFORMACIÓN CON FINES DE MERCADEO "+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);
		    	
		    	
		      
		    	p = new Phrase(8, "Otorgo mi autorización para que la información que le he proporcionado a FINANMADRID MEXICO SA DE CV SOFOM ER pueda ser utilizada con fines mercadológicos o publicitarios, esta autorización podrá ser modificada a solicitud de “El Cliente” a través del número telefónico 01-55-1100-2400 ó al teléfono sin costo 01-800-388-8080, o los canales que ponga a su disposición “FINANMADRID”.", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "\n"+nombreAval+"\n\n\nNombre y Firma", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	
		    	p = new Phrase(8, "PROCEDENCIA DE RECURSOS "+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);
		    	
		    	
		    	p = new Phrase(8, "Declaro bajo protesta de decir verdad que la información aquí asentada es cierta y que el origen de los fondos en los productos y servicios depositados en FINANMADRID MEXICO SA DE CV SOFOM ER.  proceden de fuentes lícitas; así mismo conozco que el permitir a un tercero el uso de la cuenta sin haberlo declarado, u ocultando o falseando información, o actuando como prestanombres de un tercero, puede dar lugar a que hagan uso indebido de la cuenta, lo que a su vez podría llegar a constituir la comisión de un delito.", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "\n"+nombreAval+"\n\n\nNombre y Firma", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "AUTORIZACIÓN PARA CONSULTA DE BURÓ"+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Por este medio autorizo expresamente a FINANMADRID MEXICO SA DE CV SOFOM ER, para que por conducto de sus funcionarios facultados lleve a cabo investigaciones sobre mi comportamiento crediticio, en las Sociedades de Información Crediticia que estime conveniente. Así mismo, declaro que conozco la naturaleza y alcance de la información que se solicitará, del uso que FINANMADRID MEXICO SA DE CV SOFOM ER, hará de tal información y de que ésta podrá realizar consultas periódicas sobre mi historial, consintiendo que esta autorización se encuentre vigente por un período de 3 años contados a partir de su expedición y en todo caso, durante el tiempo que se mantenga la relación jurídica. Estoy de acuerdo y acepto que este documento quede bajo propiedad de FINANMADRID MEXICO SA DE CV SOFOM ER y/o Sociedad de Información Crediticia consultada, para efectos de control y cumplimiento del artículo 28 de la Ley para Regular a Las Sociedades de Información Crediticia; mismo que señala que las Sociedades sólo podrán proporcionar información a un Usuario, cuando éste cuente con la autorización expresa del Cliente mediante su firma autógrafa.", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);
		    	/*
		    	p = new Phrase(8, "AUTORIZACION: "+"", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	*/
		    	p = new Phrase(8, ""+nombreAval+"\n\n"+"Nombre y Firma", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	/*
		    	p = new Phrase(8, "FECHA DE CONSULTA: "+"", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "FOLIO DE CONSULTA: "+"", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	*/
		    	p = new Phrase(8, "DEFINICIONES : "+"", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
				cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);	    	
		    	
		    	
		    	p = new Phrase(8, "Entendiendo como Persona Políticamente Expuesta (PEP), a aquel individuo que desempeña o ha desempeñado funciones públicas destacadas en un país extranjero o en territorio nacional, considerando entre otros, a los jefes de estado o de gobierno, líderes políticos, funcionarios gubernamentales, judiciales o militares de alta jerarquía, altos ejecutivos de empresas estatales o funcionarios o miembros importantes de partidos políticos y organizaciones internacionales; entendidas como aquellas entidades establecidas mediante acuerdos políticos oficiales entre estados, los cuales tienen el estatus de tratados internacionales; cuya existencia es reconocida por la ley en sus respectivos estados miembros y no son tratadas como unidades institucionales residentes de los países en los que están ubicadas. Se asimilan a las Personas Políticamente Expuestas el cónyuge, la concubina, el concubinario y las personas con las que mantengan parentesco por consanguinidad o afinidad hasta el segundo grado, así como las personas morales con las que la Persona Políticamente Expuesta mantenga vínculos patrimoniales. Al respecto, se continuará considerando Personas Políticamente Expuestas nacionales a aquellas personas que hubiesen sido catalogadas con tal carácter, durante el año siguiente a aquel en que hubiesen dejado su encargo. Sin perjuicio de lo anterior, en los casos en que una persona deje de reunir las características requeridas para ser considerada como Persona Políticamente Expuesta nacional, dentro del año inmediato anterior a la fecha en que pretenda iniciar una nueva relación comercial con alguna Entidad, esta última deberá catalogarla como tal, durante el año siguiente a aquel en que se haya abierto la cuenta o celebrado el contrato correspondiente ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);	    	
		    	
		    	p = new Phrase(8, " ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		     	
		    	p = new Phrase(8, " ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(4);
		    	table.addCell(cell);		    	
		    	return table;
			
	    	
	    } catch (Exception e) {
	    	e.printStackTrace();
	    	throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
	    }
	}
	
	
	
	
	
	protected Table tablaDatOperacionAvalMoral(OperaBean operaBean,String nombreAval)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(4);
	      int H2widths[] = {10,10,10,10};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      //-------------------------------
	      p = new Phrase(8, "DATOS DE LA OPERACIÓN", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      cell.setColspan(4);
	      table.addCell(cell);
	      //------------------------
	      VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaBean.getProsOper().getProsOper().getIdProsOper());
	      Cotizaciones cotizaciones =(Cotizaciones)getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
	      CondicionesTarifa condicionesTarifa =(CondicionesTarifa)getSiafaManejador().findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
	      CatTarifas catTarifas =(CatTarifas)getSiafaManejador().findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", condicionesTarifa.getCatTarifas().getCveTarifa());
	      
	      String nombreProveedor="";
		  VwProspectoProveedor vwProspectoProveedor =(VwProspectoProveedor)getSiafaManejador().findUniqueByProperties(VwProspectoProveedor.class, "id.prospectoOperaciones.idProsOper = ? and id.catOpcionesAccesorios.idOpcionAccesorio = 1 ", operaBean.getProsOper().getProsOper().getIdProsOper());
		  if(vwProspectoProveedor!= null){
		  if(vwProspectoProveedor.getCatProveedores()!= null){
  		      CatProveedores catProveedores =(CatProveedores)getSiafaManejador().findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", vwProspectoProveedor.getCatProveedores().getIdProveedor());
  		      nombreProveedor= catProveedores.getNombre();
  	      }
	    }
	      p = new Phrase(8, "Proveedor:"+nombreProveedor, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      String vendedor = "";
	      vendedor =cotizaciones.getVendedor();
	      if(vendedor == null){
	    	  vendedor = "";
	      }
	      p = new Phrase(8, "Vendedor: "+vendedor, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "MARCA: "+operaBean.getVehi().getMarca()+"\t\t\t\t", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "SUBMARCA: "+operaBean.getVehi().getModelo()+", "+obtenerNuevoOusado(operaBean.getProsOper().getProsOper().getIdProsOper())+"\t\t\t\t", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "MODELO (año): "+operaBean.getVehi().getAnio()+"\t\t\t\t", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Precio de venta y Tarifa: ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Enganche: ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Plazo: ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "I.V.A.: ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(1);
	      table.addCell(cell);
	      String tarifa = "";
	      tarifa = catTarifas.getNombre();
	      
	      p = new Phrase(8,operaBean.getCot().getValorVehiculo()+"\t,"+tarifa , A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(1);
	      table.addCell(cell);	      
	      
	      p = new Phrase(8,operaBean.getCot().getEnganche() + " (" + operaBean.getCot().getEnganchePer() + " %)"+"" , A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(1);
	      table.addCell(cell);	      
	      
	      p = new Phrase(8,operaBean.getCot().getPlazo()+"" , A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      
	      p = new Phrase(8,((operaBean.getCot().getCot().getCatIva()==null)?0.0:operaBean.getCot().getCot().getCatIva().getValor())+"" , A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "CONCEPTOS A FINANCIAR:", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      cell.setColspan(4);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Seguro de auto : "+operaBean.getAccTp(1).getMonto()+"      Financiado:   ( )Si   ( )No\nComisión por apertura de crédito :  "+operaBean.getAccTp(4).getMonto()+"    Financiado:          ( )Si         ( )No\nOtros (especificar): Seguro de vida:    "+operaBean.getAccTp(4).getMonto()+" , Seguro de Auto: "+operaBean.getAccTp(4).getMonto()+"  ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Localizador :   "+operaBean.getAccTp(5).getMonto()+"        Financiado:  ( )Si   ( )No\nAccesorios :       "+operaBean.getAccTp(7).getMonto()+"          Financiado:        ( )Si     ( )No\nGarantía extendida :  "+operaBean.getAccTp(6).getMonto()+"    Financiado:        ( )Si     ( )No\nTotal a Financiar : "+operaBean.getMontoFinan()+"   Mensualidad con intereses  "+operaBean.getCot().getMensualidad()+"              ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      //---------
	      p = new Phrase(8, "DECLARACIONES DEL OBLIGADO SOLIDARIO", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      table.addCell(cell);
	      //---------
	      p = new Phrase(8, "1.  Declaro bajo protesta de decir verdad, reconociendo información y documentacion que he proporcionado a " +
	      					""+Mensajes.messages.getMessage("general.razon.social")+", integramente firmada relacionada con el otorgamiento de este crédito, " +
	      					"es veráz, exacta y fiel, reflejando fehacientemente mi situación financiera, económica, contable, legal y " +
	      					"administrativa y que conozco el alcance y contenido legal del artículo 98 de la Ley General de Organizaciones " +
	      					"y Actividades Auxiliares de Crédito, relativo a las penas en las que incurren quienes proporcionan información " +
	      					"falsa, de cualquier tipo, para obtener financiamientos de entidades del Sistema Financiero Mexicano.\n" +
	      					
	      					"2.  Acepto expresamente que "+Mensajes.messages.getMessage("general.razon.social")+", no contrae ninguna obligación derivada " +
	      					"de la entrega y recepción de ésta solicitud, y lo autorizo para que la conserve independientemente de la resolución " +
	      					"final que adopte respecto del crédito solicitado.\n"+
	      					
	      					"3. En caso de cambio de domicilio para notificaciones, me comprometo a informar " +
	      					"a "+Mensajes.messages.getMessage("general.razon.social")+", en un término de cinco días hábiles contados a partir de la fecha " +
	      					"de dicho cambio, en el entendido de que de no hacerlo así, las notificaciones que se realicen en el domicilio " +
	      					"señalado en este documento serán plenamente validas.\n"+
	      					
	      					"4. Manifiesto que la información y/o documentos de identificación otorgados en copia fotostática " +
	      					"son verídicos y autorizo a "+Mensajes.messages.getMessage("general.razon.social")+", a que corrobore lo anterior de estimarlo " +
	      					"conveniente.\n"+
	      					
	      					"5.  Autorizo expresamente "+Mensajes.messages.getMessage("general.razon.social")+", a que comparta mi información y/o datos y/o " +
	      					"documentos con cualquiera de las entidades que formen parte directa o " +
	      					"indirectamente de "+Mensajes.messages.getMessage("general.razon.social")+" y/o aquellas respecto de las cuales dichas entidades " +
	      					"sean de manera directa o indirecta accionistas mayoritarios, para efectos de contratar, en su caso, cualquier " +
	      					"producto o servicio financiero con alguna de dichas entidades o con motivo de la relación que se mantiene o se " +
	      					"llegue a mantener con las mismas, la autorización que se otorga no implica la aceptación para que esta " +
	      					"información, datos y documentación se utilice por terceros distintos de las entidades antes mencionadas. Acepto que he leído y conozco el aviso de privacidad.\n"+
	      					
	      					"Estimado cliente con base en lo dispuesto por la Ley Federal de Protección de Datos Personales en Posesión de Particulares, " +
	      					""+Mensajes.messages.getMessage("general.razon.social")+", hace de su conocimiento que los Datos Personales y/o Datos Sensibles, " +
	      					"que usted proporcione para la contratación de servicios financieros, serán tratados para fines de identificación, " +
	      					"operación, administración, estadísticos y de comercialización, y estarán debidamente resguardados. " +
	      					"Para mayor información favor de consultar nuestro Aviso de Privacidad de Datos Personales, " +
	      					"publicado en la página de Internet www.finanmadrid.com.mx\n"+
	      					
	      		" ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);

	      p = new Phrase(8, "Nombre y Firma Obligado Solidario", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Firma", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(1);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      table.addCell(cell);
	     
	      p = new Phrase(8, nombreAval, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "\n\n\n\n\n\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);
	      return table;

	    } catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacionAvalMoral.");
		}
	}
	
	protected Phrase tableHDom()throws FinanMadridException{
	    try 
	    {
	    	return new Phrase(10, "DOMICILIACION BANCARIA (Cuenta de cheques, Ahorro o Nómina)", A6n);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tableHDom.");
		}
	}

	protected Table tableDom(OperaBean oper)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(3);
	      int H2widths[] = {5,10,10};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "BANCO",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "CUENTA CLABE (18 Dígitos)",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, oper.getCot().getDomiciliado(),A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      
	      p = new Phrase(8, oper.getCot().getBanco(),A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      
	      p = new Phrase(8, oper.getCot().getNumCuenta(),A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      
	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tableDom.");
		}
	}
	  
	protected Table tablaDomiciliosMoral(OperaBean oper)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(2);
	      int H2widths[] = {15,10};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      	      
	      p = new Phrase(8, "BANCO",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "CUENTA CLABE (18 Dígitos)",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, oper.getCot().getBanco(),A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      
	      p = new Phrase(8, oper.getCot().getNumCuenta(),A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      
	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDomiciliosMoral.");
		}
	}
	  
	
	protected Table tablaDatosConstitucion(InfJuridicaExt infJuridica)throws FinanMadridException{
		    try {
		        Table table = new Table(4);
		        int H2widths[] = {10, 10, 10,10};

		        Cell cell;
		        Phrase p;
		        table.setPadding(1);
		        table.setSpacing(0);
		        table.setWidths(H2widths);
		        table.setWidth(100);

		        p = new Phrase(8, "DATOS DE CONSTITUCIÓN",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(99, 33, 33));
		        cell.setColspan(4);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Fecha de la escritura Pública (d/m/aa)",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Escritura Pública No. (acta Constitutiva)",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Folio Mercantil",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Número de Notario",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
			    p = new Phrase(8, infJuridica.getFechaEscrituraPublica(), A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(cell);
			    
		        p = new Phrase(8, infJuridica.getEscrituraPublica(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	        
		        p = new Phrase(8, infJuridica.getFolioMercantil(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		      
		        p = new Phrase(8, infJuridica.getNumNotario(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Nombre completo del notario: "+infJuridica.getNombreNotario(),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(4);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
//		        p = new Phrase(8, "DATOS DE REPRESENTANTE LEGAL",ABlanco);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        cell.setBackgroundColor(new Color(99, 33, 33));
//		        cell.setColspan(4);
//		        table.addCell(cell);
//		        
//		        p = new Phrase(8, "Nombre (Apellido paterno,Materno,Nombre(s)): "+infJuridica.getRepresentanteLegal(),A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//		        cell.setColspan(2);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
//		        
//		        p = new Phrase(8, "RFC: "+infJuridica.getRfcRepresentanteLegal(),A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//		        cell.setColspan(1);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
//		        
//		        p = new Phrase(8, "No.Escritura Pública de Poderes: "+infJuridica.getEscrituraPoderes(),A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//		        cell.setColspan(1);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
//		        
//		        
//		        
//		        p = new Phrase(8, "Fecha de la escritura Pública (d/m/aa)",A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
//
//		        p = new Phrase(8, "Folio Mercantil",A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
//
//		        p = new Phrase(8, "Nombre completo del Notario",A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
//		        
//		        p = new Phrase(8, "Número de Notario",A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
//		        
//			    p = new Phrase(8, infJuridica.getFechaEscrituraPoderes(), A6n);
//			    cell = new Cell(p);
//			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			    table.addCell(cell);
//			    
//		        p = new Phrase(8, infJuridica.getEscrituraPoderes(), A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        table.addCell(cell);
//	        
//		        p = new Phrase(8, infJuridica.getNombreNotario(), A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        table.addCell(cell);
//		      
//		        p = new Phrase(8, infJuridica.getNumNotario(), A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		        table.addCell(cell);
		        
//		        p = new Phrase(8, "Nombre completo del notario: "+infJuridica.getNombreNotarioPoderes(),A6n);
//		        cell = new Cell(p);
//		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//		        cell.setColspan(4);
//		        cell.setBackgroundColor(new Color(192, 192, 192));
//		        table.addCell(cell);
		        
		        return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tablaDatosConstitucion.");
			}

	}
	        
	
	protected Table tablaDatosRepresentanteLegal(InfJuridicaExt infJuridica)throws FinanMadridException{
		    try {
		        Table table = new Table(4);
		        int H2widths[] = {10, 10, 10,10};

		        Cell cell;
		        Phrase p;
		        table.setPadding(1);
		        table.setSpacing(0);
		        table.setWidths(H2widths);
		        table.setWidth(100);

		        p = new Phrase(8, "DATOS DEL REPRESENTANTE LEGAL",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(99, 33, 33));
		        cell.setColspan(4);
		        table.addCell(cell);
	
		        p = new Phrase(8, "Nombre (Apellido paterno,Materno,Nombre(s))",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "R.F.C.",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "No.Escritura Pública de Poderes",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, infJuridica.getRepresentanteLegal(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
	        
		        p = new Phrase(8, infJuridica.getRfcRepresentanteLegal(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		      
		        p = new Phrase(8, infJuridica.getEscrituraPoderes(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "De Fecha",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "No. De Folio",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Nombre completo del Notario",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Número de Notario",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
			    p = new Phrase(8, infJuridica.getFechaEscrituraPoderes(), A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(cell);
			    
		        p = new Phrase(8, infJuridica.getFolioPoderes(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	        
		        p = new Phrase(8, infJuridica.getNombreNotarioPoderes(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		      
		        p = new Phrase(8, infJuridica.getNumNotarioPoderes(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		        
		        return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tablaDatosRepresentanteLegal.");
			}

	}
	
	@SuppressWarnings("unchecked")
	protected Table tablaDatosAccionistas(Long idProsOper,String capitalSocial)throws FinanMadridException{
		    try {
		        Table table = new Table(5);
		        int H2widths[] = {10, 10, 10,10,10};

		        Cell cell;
		        Phrase p;
		        table.setPadding(1);
		        table.setSpacing(0);
		        table.setWidths(H2widths);
		        table.setWidth(100);

		        int index = 0;
		        List<Prospecto> prospecto = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11 and id.catAccesorios.tipoAccesorio = 23 and statusActivo = 'S' ", idProsOper);
		        if(!prospecto.isEmpty()){
		        
			        p = new Phrase(8, "ACCIONISTAS",ABlanco);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			        cell.setBackgroundColor(new Color(99, 33, 33));
			        cell.setColspan(5);
			        table.addCell(cell);

		        String nombreAccionista = "";
		        String rfcAccionista = "";
		        for (Prospecto elemento : prospecto) {
		        
		        FmatfTProspectosAccionistas accionistas = (FmatfTProspectosAccionistas) getSiafaManejador().findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", elemento.getId().getIdAccesorio());
			    
		        if(TipoPersona.FISICA.getId().equals(elemento.getId().getCatPersonas().getTipoPersona())){
			        Fisicas fisicas = (Fisicas) getSiafaManejador().findUniqueByProperties(Fisicas.class, "idPersona = ? ", elemento.getId().getIdPersona());
			        nombreAccionista = fisicas.getNombreCompletoN();
			        rfcAccionista = fisicas.getRfc();
		        }else if(TipoPersona.MORAL.getId().equals(elemento.getId().getCatPersonas().getTipoPersona())){
			        Morales morales = (Morales) getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", elemento.getId().getIdPersona());
			        nombreAccionista = morales.getRazonSocial();
			        rfcAccionista = morales.getRfc();
		        }
		        
		        
		        p = new Phrase(8, (index+1)+".- Nombre (Apellido paterno,Materno,Nombre(s))",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "R.F.C.",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Participación",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, nombreAccionista, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
	        
		        p = new Phrase(8, rfcAccionista, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        table.addCell(cell);
		      
		        p = new Phrase(8, capitalSocial+"", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, ((accionistas.getParticipacionPorcentaje()==null)?0:accionistas.getParticipacionPorcentaje())+"%", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Ocupa o ha ocupado durante los últimos 6 años un cargo en la Función Pública: ",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(3);
		        table.addCell(cell);
		        
		        p = new Phrase(8, ((accionistas.getCargoPublico()==null)?"Si( ) No(X)":"Si(X) No( )"),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Cargo o Puesto: "+((accionistas.getCargoPublico()==null)?"":accionistas.getCargoPublico()),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        index++;
		        }
		    }
		        return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tablaDatosAccionistas.");
			}

	}
	
	protected Phrase tituloJuridicoMorales()throws FinanMadridException{
		    try 
		    {
		    	return new Phrase(10, "DATOS JURIDICIOS DE LA PERSONA MORAL", A6n);
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tituloJuridicoMorales.");
			}
	}

	protected Table tableTotal(OperaBean oper)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(6);
	      int H2widths[] = {5,5,5,5,5,5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "TOTAL A FINANCIAR", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, oper.getToFinan(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);	      

	      p = new Phrase(8, "MENSUALIDAD", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, oper.getCot().getMensualidad(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "PLAZO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, oper.getCot().getPlazo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      return table;

	    } catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tableTotal.");
		}
	}

	
	
	public Table avalesSolicitudMorales(AvalBean soBean, String nombreTitular,String rfcTitular)throws FinanMadridException{
		try {
			
		      Table table = new Table(6);
		      int H2widths[] = {10,10,10,10,10,10};
		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);

		      PersonaBean avaFis = soBean.getFis();
	
		      p = new Phrase(8, "DATOS DEL OBLIGADO SOLIDARIO", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      cell.setColspan(6);
		      table.addCell(cell);

		        p = new Phrase(8, "NOMBRE (Apellido Paterno, Apellido Materno, Nombre(s))",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(4);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		      
		        p = new Phrase(8, "Sexo ",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		      p = new Phrase(8, avaFis.getFis().getNamePaternoPrimero(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);

		      p = new Phrase(8, avaFis.getPFis().getSexo(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Lugar de Nacimiento: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Fecha de Nacimiento: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		        
		      p = new Phrase(8, avaFis.getPFis().getDescNac()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);
		    
		      p = new Phrase(8, avaFis.getFis().getFNacio()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);

		      p = new Phrase(8, "Edad: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Clave CURP: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "R.F.C.: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getFis().getEdad()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getPFis().getCurp()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getFis().getFis().getRfc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Nacionalidad (Forma Migratoria): ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Estado Civil ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Dependientes económicos: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Grado máximo de estudios: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getPFis().getNacionDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getPFis().getEdoCiv()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      Long dependientes = 0L;
		      if(avaFis.getPFis().getPFis() != null){
		    	  if(avaFis.getPFis().getPFis()!=null){
		    		  dependientes = avaFis.getPFis().getPFis().getDependientes();
		    	  }
		      }
		      
		      p = new Phrase(8, ((dependientes==null)?0L+"":dependientes)+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      String estudios = "";
		      if(avaFis.getPFis().getPFis() != null){
		    	  if(avaFis.getPFis().getPFis().getCatEstudios()!=null){
		    		  estudios = avaFis.getPFis().getPFis().getCatEstudios().getDescripcion();
		    	  }
		      }
		      
		      p = new Phrase(8, ((estudios==null)?"":estudios)+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		     
		      p = new Phrase(8, "Domicilio Particular (Calle No.): ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Colonia: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("S").getDomicilio()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("S").getColDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Delegación o Municipio: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Entidad Federativa: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("S").getCdDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("S").getEdoDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		     
		      p = new Phrase(8, "Código Postal: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Años de Residencia: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Teléfono de Casa: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Número de Teléfono Celular: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("S").getDom().getCp()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("S").getAniosResidencia()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getTipoTel(1)+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getTipoTel(0)+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		     
		      p = new Phrase(8, "Correo Electrónico: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "La casa en donde habita es: : ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Especifique: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getPFis().getCorreo()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getPFis().getSitVive(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "En caso de tener menos de un año en el Domicilio actual, indicar Domicilio anterior.", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(6);
		      table.addCell(cell);

		      p = new Phrase(8, "Domicilio Particular (Calle No.): ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Colonia: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("N").getDomicilio()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("N").getColDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);	
		      
		      p = new Phrase(8, "Delegación o Municipio: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Entidad Federativa: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Código Postal: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("N").getCdDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);		      

		      p = new Phrase(8, avaFis.getDomStatus("N").getEdoDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getDomStatus("N").getCp()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		
		      p = new Phrase(8, "DATOS DEL EMPLEO DEL OBLIGADO SOLIDARIO", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      cell.setColspan(6);
		      table.addCell(cell);
		   
		      p = new Phrase(8, "Empresa o lugar donde presta sus servicios: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Pública[  ]\nPrivada[  ]: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Ramo: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getNombre()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getActividad()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		   
		      p = new Phrase(8, "Actividades de la Empresa: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Contrato (eventual o planta): ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getGiro()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getTpContra()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, "Domicilio de la Empresa: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Colonia: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "C.P.: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getDomicilio()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getColDesc()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getCp()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);

		      p = new Phrase(8, "Delegación o Municipio: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Entidad Federativa: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getCdDesc()+"",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getEdoDesc()+"",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, "Puesto: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Actividad: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getPuesto()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getActividad()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);		      

		      p = new Phrase(8, "Fecha de Ingreso: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Antigüedad (meses): ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Teléfono (lada): ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Extensión: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getPFis().getFIniContra()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getEmp().getAniosLaborados()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);

		      String ladTrabajo ="";
		      String telTrabajo = "";
		      String telExt = "";
		      ladTrabajo = avaFis.getEmpStatus("S").getTels().get(0).getTel().getLada();
		      telTrabajo = avaFis.getEmpStatus("S").getTels().get(0).getTel().getTelefono();
		      telTrabajo = ladTrabajo+" "+telTrabajo;
		      telExt = avaFis.getEmpStatus("S").getTelInx(0,0);
		      if(telExt.length() > 20){
		    	  telExt = avaFis.getEmpStatus("S").getTelInx(0,0).substring(20);
		      }
		      else{
		    	  telExt = "";
		      }
		      
		      p = new Phrase(8, telTrabajo+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, telExt+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Correo Electrónico: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Página web web de la empresa: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Fax: ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getEmail(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getPaginaWeb(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      String fax = "";
		      List<TelefonosExt> list = new ArrayList<TelefonosExt>();
		      TelefonosExt telFax = new TelefonosExt();
		      list = avaFis.getEmpStatus("S").getTels();
		      
		      for(int i=0; i < list.size(); i++){
		    	  if(list.get(i).getTel().getCatTipoTelefonos().getDescripcion().equals("FAX")){
			    	  telFax = avaFis.getEmpStatus("S").getTels().get(1);
			    	  fax = telFax.getTele();
		    	  }
//		    	  else{
//		    		  fax = "";
//		    	  }
		      }
		      
		      p = new Phrase(8, fax+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, "Antigüedad Laboral Total (meses): ",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(6);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      Long aniosTrabajados = avaFis.getPFis().getMesesTrabajando();
		      //aniosTrabajados = aniosTrabajados*12;
		      
		      p = new Phrase(8, aniosTrabajados.toString(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(6);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "¿Ocupa o ha ocupado durante los los últimos 6 años algún cargo en la Función Pública?", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, avaFis.getPFis().getCargoPublicoSN(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, "Entidad / Puesto: "+avaFis.getPFis().getCargoPublico(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, " ", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(6);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "SITUACIÓN ECONÓMICA DEL OBLIGADO SOLIDARIO", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      cell.setColspan(6);
		      table.addCell(cell);

		      p = new Phrase(8, "Ingresos Mensuales", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Concepto", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Egresos Mensuales", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Ingresos Fijos\nIngresos variables\nOtros ingresos\nIngresos netos conyuge\nTotal de ingresos\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, avaFis.getInfEcono().getIngresoFijo()+"\n"+avaFis.getInfEcono().getIngresoBienRaiz()+"\n"+avaFis.getInfEcono().getOtroIngreso()+"\n"+"\n"+avaFis.getInfEcono().getTotalIngresos()+"\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);		      
		      
		      p = new Phrase(8, "\n"+avaFis.getInfEcono().getIngresoBienRaizConcepto()+"\n"+avaFis.getInfEcono().getIngresoOtroConcepto()+"\n\n"+"Valor del Patrimonio: "+avaFis.getInfEcono().getPatrimonio(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);		      
		      
		      p = new Phrase(8, "Egresos Fijos\nEgresos Variables\nRenta / Hipoteca\nTotal de Egresos\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);		      
		      
		      p = new Phrase(8, avaFis.getInfEcono().getEgresoFijo()+"\n"+avaFis.getInfEcono().getEgresoBienRaiz()+"\n\n"+avaFis.getInfEcono().getTotalEngresos()+"\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Vehiculo Propio: "+soBean.getFis().getInfEcono().getVehiculoSn(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, soBean.getFis().getInfEcono().getVehiculoModelo()+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Nombre  Obligado Solidario", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(4);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Firma", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      table.addCell(cell);
		      String nombreAval = "";
		      if(avaFis.getFis()!=null){
		    	  nombreAval = avaFis.getFis().getNamePaternoPrimero();
		      }
		      p = new Phrase(8, (nombreAval==null)?"":nombreAval+"\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(4);
			  table.addCell(cell);
		      
			  p = new Phrase(8, "\n\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
			  table.addCell(cell);
			  return table;

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en avalesSolicitudFisicos.");
		}
	}
	
	
	
	@SuppressWarnings("unchecked")
	protected Table avalesSolicitudFisicos(AvalBean soBean, String nombreTitular,String rfcTitular,Long idProsOper,Long idPersonaAval)throws FinanMadridException{
		try {
			  
			  Table table = new Table(6);
		      int H2widths[] = {10,10,10,10,10,10};
		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);

		      PersonaBean avaFis = soBean.getFis();
		      
		      p = new Phrase(8, "DATOS GENERALES DEL OBLIGADO SOLIDARIO", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      cell.setColspan(6);
		      table.addCell(cell);

		      ///////////////////////////////////////////////////////
		      
		        p = new Phrase(8, "Nombre (s)*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Apellido Paterno*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Apellido Materno",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Sexo*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, avaFis.getFis().getNombre(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, avaFis.getFis().getPaterno(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getFis().getMaterno(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8,avaFis.getPFis().getSexo() , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Lugar de Nacimiento",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Nacionalidad", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Tipo de vivienda", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Fecha de Nacimiento*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Estado Civil*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        String lugarNacimiento = "";
		        lugarNacimiento = obtenerLugarNacimientoAval(soBean.getFis().getPFis().getPFis().getIdProsFisico());
		        
		        p = new Phrase(8, (lugarNacimiento == null)?"":lugarNacimiento, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);

		        p = new Phrase(8, (avaFis.getPFis().getNacionDesc()), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getPFis().getSitVive(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getFis().getFNacio(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8,avaFis.getPFis().getEdoCiv(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "EDAD*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "R.F.C.*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "CURP", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(1);
		        table.addCell(cell);

		        p = new Phrase(8, "Teléfono Fijo (con clave lada)*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Teléfono Celular*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Parentesco con titular", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8,avaFis.getFis().getAge()+"" , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        table.addCell(cell);

		        p = new Phrase(8, avaFis.getFis().getFis().getRfc() , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8,avaFis.getPFis().getPFis().getCurp() , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(1);
		        table.addCell(cell);

				p = new Phrase(8,   avaFis.getTipoTel(1), A6n);
		        cell = new Cell(p);
		        cell.setColspan(1);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getTipoTel(0), A6n);
		        cell = new Cell(p);
		        cell.setColspan(1);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        table.addCell(cell);
		        
		        
		        
				Prospecto prosREfe = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 17 and statusActivo = 'S' and id.idPersona = ? ", idProsOper,idPersonaAval);
				RefPersonales RefPersonales = (RefPersonales) getSiafaManejador().findUniqueByProperties(RefPersonales.class, "idRefPersonales = ?  ", prosREfe.getId().getIdAccesorio());
				CatParentescos catParentescos = (CatParentescos) getSiafaManejador().findUniqueByProperties(CatParentescos.class, "cveParentesco = ?  ", RefPersonales.getCatParentescos().getCveParentesco());
				
		        
		        p = new Phrase(8, catParentescos.getDescripcion(), A6n);
		        cell = new Cell(p);
		        cell.setColspan(1);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "CORREO ELECTRONICO Y REDES SOCIALES", ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(99, 33, 33));		        
		        cell.setColspan(6);
		        table.addCell(cell);
		 
		        p = new Phrase(8, "Correo electrónico ", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(2);
		        table.addCell(cell);
		 
		       p = new Phrase(8, "Facebook:", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Twitter:", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        
		        p = new Phrase(8, avaFis.getPFis().getPFis().getCorreo(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "|", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "|", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        ////////////////////////////////////////////////////////////////////////////////Domicilio del Obligado Solidario
		        
		  	    p = new Phrase(8, "DOMICILIO DEL OBLIGADO SOLIDARIO",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(6);
			    cell.setBackgroundColor(new Color(99, 33, 33));
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "Domicilio Particular (Calle, Número exterior e interior)*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Colonia*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "C.P.*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getDomStatus("S").getDomicilio(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, avaFis.getDomStatus("S").getColDesc(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getDomStatus("S").getCp(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "Delegación o Municipio",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "Ciudad*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Entidad Federativa", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Arraigo*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getDomStatus("S").getCdDesc(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        String ciudad = "";
		        if("CIUDAD DE MEXICO".equals(avaFis.getDomStatus("S").getEdoDesc())){
		        	ciudad = "CDMX";
		        }else{
		        	ciudad = avaFis.getDomStatus("S").getCdDesc();
		        }	
		        
		        p = new Phrase(8, ciudad, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getDomStatus("S").getEdoDesc(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, avaFis.getDomStatus("S").getAniosResidencia()+" AÑOS "+avaFis.getDomStatus("S").getMesesResidencia()+" MESES", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        ///////////////////////////////////////////////////////
		        
			      //List<Prospecto> prospectoDomicilio = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S'  order by id.idPersona asc ", idProsOper);
			      
			      //for (Prospecto prospecto : prospectoDomicilio) {
				///	  idPersonaAval = prospecto.getId().getIdPersona();
				  //}
			      //////////////////////
			      Long idAccesorioEm = 0L;  
				  String EmpleoNombre = "";
				  String EmpleoAntiguedad = "";
				  String EmpleoPuesto = "";
				  Long idPersonaTelefonoDomiciio = 0L;
				  
				  String domicilioA = "";
				  String telefonosA = "";
				  
			      List<Prospecto> prospectoEmpleo = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'N' and id.idPersona = ?  order by id.idPersona asc ", idProsOper,idPersonaAval);
			      if(!prospectoEmpleo.isEmpty()){
			    	     for (Prospecto prospecto : prospectoEmpleo) {
					    	  idAccesorioEm = prospecto.getId().getIdAccesorio();
						  }
						  Empleos Empl = (Empleos) getSiafaManejador().findUniqueByProperties(Empleos.class, "idEmpleo = ?  ", idAccesorioEm);
						  EmpleoNombre = Empl.getNombre();
						  EmpleoAntiguedad = Empl.getAniosLaborados()+" Años "+Empl.getMesesLaborados()+" Meses";
						  EmpleoPuesto = Empl.getPuesto();
						  idPersonaTelefonoDomiciio = idAccesorioEm;
						  ////////////////////////////////////////
					      Long idAccesorio = 0L;  
					      List<Prospecto> prospectoDomicilioTitular = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'N'  and id.idPersona = ?  order by id.idPersona asc ", idProsOper,idPersonaTelefonoDomiciio);
					      
					      for (Prospecto prospecto : prospectoDomicilioTitular) {
							  idAccesorio = prospecto.getId().getIdAccesorio();
						  }
						  Domicilios domi = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", idAccesorio);
						  
						  domicilioA = domi.getCalle()+" "+(domi.getNumeroExt()==null?"":domi.getNumeroExt())+" "+(domi.getNumeroInt()==null?"":domi.getNumeroInt());
					      //////////////////////
					      Long idAccesorioTe = 0L;  
					      List<Prospecto> prospectoTelefono = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio = 2 and statusActivo = 'N'  and id.idPersona = ?  order by id.idPersona asc ", idProsOper,idPersonaTelefonoDomiciio);
					      
					      for (Prospecto prospecto : prospectoTelefono) {
					    	  idAccesorioTe = prospecto.getId().getIdAccesorio();
						  }
						  Telefonos tel = (Telefonos) getSiafaManejador().findUniqueByProperties(Telefonos.class, "idTelefono = ?  ", idAccesorioTe);
						  
						  telefonosA =   ((tel.getLada()==null)?"":tel.getLada())+" "+((tel.getTelefono()==null)?"":tel.getTelefono())+" "+(tel.getExtension()==null?"":tel.getExtension());

			      }
			 
				  
				  
				  
				  
		        //aval
		        p = new Phrase(8, "DOMICILIO ANTERIOR (si tiene menos de un año en el domicilio actual)",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(6);
			    cell.setBackgroundColor(new Color(99, 33, 33));
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "Domicilio Particular (Calle, Número exterior e interior)*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Colonia*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "C.P.*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        
		        Long idAccesorioAvalDomicAnterior = 0L; 
		        Domicilios domiAvalAnterior = null; 
		        String domicilioAnteriorIndep ="";
			      List<Prospecto> prospectoDomicilioAvalAnterior = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'N'  and id.idPersona = ?  order by id.idPersona asc ", idProsOper,idPersonaAval);
			      
			      if(!prospectoDomicilioAvalAnterior.isEmpty()){
				      for (Prospecto prospecto : prospectoDomicilioAvalAnterior) {
				    	  idAccesorioAvalDomicAnterior = prospecto.getId().getIdAccesorio();
					  }
					  domiAvalAnterior = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", idAccesorioAvalDomicAnterior);
					  //String domicilioAnterior = "";
					 
					  domicilioAnteriorIndep = (domiAvalAnterior.getCalle()==null?"":domiAvalAnterior.getCalle())+" "+(domiAvalAnterior.getNumeroExt()==null?"":domiAvalAnterior.getNumeroExt())
					  +" "+(domiAvalAnterior.getNumeroInt()==null?"":domiAvalAnterior.getNumeroInt());
					  			    	  
			      }
			      

				  
				  
		        p = new Phrase(8, domicilioAnteriorIndep, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, ((domiAvalAnterior==null?"":domiAvalAnterior.getColDesc())), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, ((domiAvalAnterior==null?"":domiAvalAnterior.getCp())), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Delegación o Municipio",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "Ciudad*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Entidad Federativa", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Arraigo*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, ((domiAvalAnterior==null?"":domiAvalAnterior.getCatCiudades().getDescripcion())), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        String domiAvalAnteriorCiudad = "";
		        if(domiAvalAnterior!=null){
			        if(domiAvalAnterior.getCatCiudades() != null){
			        	if(domiAvalAnterior.getCatEstados() != null){
					        if("CIUDAD DE MEXICO".equals(domiAvalAnterior.getCatEstados().getDescripcion())){
					        	domiAvalAnteriorCiudad = "CDMX";
					        }else{
					        	domiAvalAnteriorCiudad = domiAvalAnterior.getCatCiudades().getDescripcion();
					        }	
			        	}
			        }		        	
		        }

		     
		        
		        p = new Phrase(8, domiAvalAnteriorCiudad, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, ((domiAvalAnterior==null?"":domiAvalAnterior.getCatEstados().getDescripcion())), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        String anios = "";
		        String meses = "";
		        
		        if(domiAvalAnterior!=null){
			        if(domiAvalAnterior.getAniosResidencia()!=null){
			        	anios = domiAvalAnterior.getAniosResidencia()+" Años";
			        }
		        }
		        
		        if(domiAvalAnterior!= null){
			        if(domiAvalAnterior.getMesesResidencia()!=null){
			        	meses = domiAvalAnterior.getMesesResidencia()+" Meses";
			        }
		        }
		        
		        p = new Phrase(8, "", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "DATOS DEL EMPLEO DEL OBLIGADO SOLIDARIO",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(6);
			    cell.setBackgroundColor(new Color(99, 33, 33));
		        table.addCell(cell);
		        
		          p = new Phrase(8, "Ocupación*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
				  p = new Phrase(8, "Actividad (Independiente)*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
				  p = new Phrase(8, "Tipo de empleo (Empleado)*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
				  p = new Phrase(8, "Puesto*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, avaFis.getPFis().getProfesion(), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getGiro(), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      String tipoEmpleo = "";
			      if("FIJO".equals(avaFis.getEmpStatus("S").getEmp().getTpContra())){
			    	  tipoEmpleo = "PLANTA";
			      }else if("OTROS".equals(avaFis.getEmpStatus("S").getEmp().getTpContra())){
			    	  tipoEmpleo = "OTROS";
			      }else if("INDEPENDIENTE".equals(avaFis.getEmpStatus("S").getEmp().getTpContra())){
			    	  tipoEmpleo = "INDEPENDIENTE";
			      }else if("TEMPORAL".equals(avaFis.getEmpStatus("S").getEmp().getTpContra())){
			    	  tipoEmpleo = "EVENTUAL";
			      }
			      
			      p = new Phrase(8, tipoEmpleo, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getPuesto(), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Nombre de la Empresa donde labora*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Actividad de la empresa*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Correo Electrónico*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Antigüedad*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getNombre(), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getActividad(), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getEmail(), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, avaFis.getEmpStatus("S").getEmp().getPuestoAniosMeses(), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			        p = new Phrase(8, "Domicilio (Calle, Número exterior e interior)*",A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);

			        p = new Phrase(8, "Colonia*", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, "C.P.*", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getDomicilio(), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

			        p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getColDesc(), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getCp(), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, "Delegación o Municipio*",A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);

			        p = new Phrase(8, "Ciudad*", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, "Estado*", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, "Teléfono (con clave Lada)* Ext.", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getCdDesc(), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getCdDesc(), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, avaFis.getEmpStatus("S").getDom().getEdoDesc(), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        table.addCell(cell);
			        
			        p = new Phrase(8, avaFis.getEmpStatus("S").getTels().get(0).getTel().getLada()+" "+avaFis.getEmpStatus("S").getTels().get(0).getTel().getTelefono()+" "+avaFis.getEmpStatus("S").getTels().get(0).getTel().getExtension(), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        table.addCell(cell);
			      
			        //aval
			      p = new Phrase(8, "EMPLEO ANTERIOR (si tiene menos de un año en el empleo actual).", ABlanco);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(6);
			      cell.setBackgroundColor(new Color(99, 33, 33));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Domicilio (Calle, Número exterior e interior)*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Nombre de la empresa*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Antigüedad*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
		      
			      p = new Phrase(8, domicilioA, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, EmpleoNombre, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, EmpleoAntiguedad, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Puesto que desempeñaba*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Nombre del Jefe Inmediato", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Teléfono (con clave Lada)** Ext.", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, EmpleoPuesto, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, (avaFis.getEmpStatus("S").getEmp().getEmp().getNombreJefeInmediato()==null?"":avaFis.getEmpStatus("S").getEmp().getEmp().getNombreJefeInmediato()), A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, telefonosA, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
		      
			      	
			      /////////////////////
			      
				    p = new Phrase(8, "SITUACIÓN ECONÓMICA DEL OBLIGADO SOLIDARIO", ABlanco);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				    cell.setBackgroundColor(new Color(99, 00, 00));
				    cell.setColspan(6);
				    table.addCell(cell);
				    
				    

				    Double ingresoNetoConyuge = 0.0;
				    Prospecto prospectoConyuge = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 4 and id.catAccesorios.tipoAccesorio = 6 and statusActivo = 'S' ", idProsOper);
				    if(prospectoConyuge!= null){
				    	InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) getSiafaManejador().findUniqueByProperties(InfEconomicaFisica.class, "idIef = ? ", prospectoConyuge.getId().getIdAccesorio());
				    	if(infEconomicaFisica.getIngresoBienRaiz() != null){
				    		ingresoNetoConyuge+=infEconomicaFisica.getIngresoBienRaiz();
				    	}
				    	if(infEconomicaFisica.getIngresoFijo() != null){
				    		ingresoNetoConyuge+=infEconomicaFisica.getIngresoFijo();
				    	}
				    	if(infEconomicaFisica.getOtroIngreso() != null){
				    		ingresoNetoConyuge+=infEconomicaFisica.getOtroIngreso();
				    	}
				    }
				    Double totalIngresosMensuales = 0.0;
				    Double totalIngresosFijo = 0.0;
				    Double totalIngresosOtros = 0.0;
				    String otrosConceptos = "";
				    Double totalVariable = 0.0;
					    
				    if(avaFis.getInfEcono() != null){
				    	if(avaFis.getInfEcono().getInfEconFis() != null){
				    		if(avaFis.getInfEcono().getInfEconFis().getIngresoBienRaiz()!= null){
				    			totalIngresosMensuales += avaFis.getInfEcono().getInfEconFis().getIngresoBienRaiz();
				    			totalVariable =avaFis.getInfEcono().getInfEconFis().getIngresoBienRaiz();
				    			
				    		}
				    		
				    		if(avaFis.getInfEcono().getInfEconFis().getIngresoBienRaizConcepto()!= null){
				    			otrosConceptos =avaFis.getInfEcono().getInfEconFis().getIngresoBienRaizConcepto();
				    		}
				    		
				    		
				    		if(otrosConceptos !=null){
				    			otrosConceptos = "";
				    		}
				    		
				    		if(avaFis.getInfEcono().getInfEconFis().getIngresoFijo()!= null){
				    			totalIngresosMensuales += avaFis.getInfEcono().getInfEconFis().getIngresoFijo();
				    			totalIngresosFijo = avaFis.getInfEcono().getInfEconFis().getIngresoFijo();
				    			
				    		}
				    		if(avaFis.getInfEcono().getInfEconFis().getOtroIngreso()!= null){
				    			totalIngresosMensuales += avaFis.getInfEcono().getInfEconFis().getOtroIngreso();
				    			totalIngresosOtros = avaFis.getInfEcono().getInfEconFis().getOtroIngreso();
				    			
				    		}
				    		if(ingresoNetoConyuge!= null){
				    			totalIngresosMensuales += ingresoNetoConyuge;
				    		}
//				    		if(avaFis.getInfEcono().getInfEconFis().getIngresoOtroConcepto()!= null){
//				    			otrosConceptos = avaFis.getInfEcono().getInfEconFis().getIngresoOtroConcepto();
//				    			
//				    		}

				    		
				    	}
				    }
				    
				    
				   
				    p = new Phrase(8, "Ingresos mensuales (netos)*: "+Parser.toMoneda(totalIngresosFijo), A6n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				    cell.setColspan(2);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);

				    p = new Phrase(8, "Otros Ingresos: "+Parser.toMoneda(totalVariable), A6n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				    cell.setColspan(2);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);

				    p = new Phrase(8, "Especifique: "+otrosConceptos, A6n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				    cell.setColspan(2);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);

			     
				    ///////////////////////////////////////////////////////////////////////////////////Información Complementaria del Obligado Solidario*
					p = new Phrase(8, "Referencias de crédito", A6n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				    cell.setColspan(6);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);
					
					
					p = new Phrase(8, "Banco: ", A6n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				    cell.setColspan(2);
				    table.addCell(cell);
				    
				    p = new Phrase(8, "Tipo de crédito: ", A6n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				    cell.setColspan(2);
				    table.addCell(cell);
				    
				    p = new Phrase(8, "Número de crédito: ", A6n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				    cell.setColspan(2);
				    table.addCell(cell);
				    
				    
				    
				    p = new Phrase(8, "INFORMACIÓN COMPLEMENTARIA DEL OBLIGADO SOLIDARIO*", ABlanco);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	cell.setColspan(6);
			    	cell.setBackgroundColor(new Color(99, 00, 00));
			    	table.addCell(cell);

			    	String origenRecursosAval = "";
			    	String PolitiExpAvalSINO = "";
			    	String PoliticamenteExpuestoAval = "";
			    	String PolitiExpSocioAvalSINO = "";
			    	String NombreAsociadoPoliticExpAval = "";
			    	
					List<FmatfTPldApertura> fmatfTPldAperturaLista =(List<FmatfTPldApertura>)siafaManejador.findByProperties(FmatfTPldApertura.class , "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(!fmatfTPldAperturaLista.isEmpty()){
						for (FmatfTPldApertura element : fmatfTPldAperturaLista) {
							
							origenRecursosAval = element.getFmatfTPldOrigenRecursoAval().getDescripcion();
							
							PolitiExpAvalSINO = element.getPolitiExpAvalSINO();
							PoliticamenteExpuestoAval = element.getAsociadoPoliticamenteExpuestoAval();
							
							PolitiExpSocioAvalSINO = element.getPolitiExpSocioAvalSINO();
							NombreAsociadoPoliticExpAval = element.getNombreAsociadoPoliticExpAval();
						}
					}
			    	
					
			    	p = new Phrase(8, "Origen de los recursos: "+origenRecursosAval, A6n);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    	cell.setColspan(6);
			    	table.addCell(cell);
					
					p = new Phrase(8, "¿El obligado solidario es, o ha sido durante el último año una persona políticamente expuesta nacional o extranjera?"+PolitiExpAvalSINO+", Indica puesto o razón por la cuál tiene tal carácter: "+(PoliticamenteExpuestoAval==null?"":PoliticamenteExpuestoAval), A6n);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    	cell.setColspan(3);
			    	table.addCell(cell);

			    	p = new Phrase(8, "¿El obligado solidario es socio, asociado, cónyuge o familiar consanguíneo o por afinidad hasta en segundo grado de una persona políticamente expuesta nacional o extranjera, o que haya tenido este carácter? "+PolitiExpSocioAvalSINO+", Indicar nombre y cargo de la persona políticamente expuesta de la cual es socio, asociado o familiar y en su caso: "+(NombreAsociadoPoliticExpAval==null?"":NombreAsociadoPoliticExpAval), A6n);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    	cell.setColspan(3);
			    	table.addCell(cell);

			  return table;

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en avalesSolicitudFisicos.");
		}
	}
	
	
	
	
	protected Table declaracionObligadoSolidarioEnMorales(String nombreTitular, OperaBean bean,AvalBean element)throws FinanMadridException{
		try {

		  Table table = new Table(6);
		  int H2widths[] = {10,10,10,10,10,10};
		  Cell cell;
		  Phrase p;
		  table.setPadding(1);
		  table.setSpacing(0);
		  table.setWidths(H2widths);
		  table.setWidth(100);
	      
     	  p = new Phrase(8, "DECLARACIONES DEL OBLIGADO SOLIDARIO", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(6);
	      cell.setBackgroundColor(new Color(99, 33, 33));
	      table.addCell(cell);
		  
		  p = new Phrase(8, "1.  Declaro bajo protesta de decir verdad, reconociendo información y documentacion que he proporcionado a " +
	      		"CI Banco integramente firmada relacionada con el otorgamiento de este crédito, es veráz, exacta y fiel, reflejando " +
	      		"fehacientemente mi situación financiera, económica, contable, legal y administrativa y que conozco el alcance y contenido " +
	      		"legal del artículo 112 de la ley de instituciones de crédito, relativo a las penas en las que incurren quienes proporcionan " +
	      		"información falsa, de cualquier tipo, para obtener financiamientos de entidades del Sistema Financiero Mexicano.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);

	      p = new Phrase(8, "2.  Acepto expresamente que "+Mensajes.messages.getMessage("general.razon.social")+" no contrae ninguna obligación derivada de la entrega y " +
	      		"recepción de ésta solicitud, y lo autorizo para que la conserve independientemente de la resolución final que adopte respecto " +
	      		"del crédito solicitado.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);

	      p = new Phrase(8, "3. En caso de cambio de domicilio para notificaciones, me comprometo a informar a "+Mensajes.messages.getMessage("general.razon.social")+" " +
	      		"en un término de cinco días hábiles contados a partir de la fecha de dicho cambio, en el entendido de que de no hacerlo así, " +
	      		"las notificaciones que se realicen en el domicilio señalado en este documento serán plenamente validas.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);

	      p = new Phrase(8, "4. Manifiesto que la información y/o documentos de identificación otorgados en copia fotostática son verídicos y autorizo a "+Mensajes.messages.getMessage("general.razon.social")+" " +
	      		"a que corrobore lo anterior de estimarlo conveniente.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);

	      p = new Phrase(8, "5.  Autorizo expresamente "+Mensajes.messages.getMessage("general.razon.social")+" a que comparta mi información y/o datos y/o documentos " +
	      		"con cualquiera de las entidades que formen parte directa o indirectamente de "+Mensajes.messages.getMessage("general.razon.social")+" y/o aquellas respecto " +
	      		"de las cuales dichas entidades sean de manera directa o indirecta accionistas mayoritarios, para efectos de contratar, en su" +
	      		" caso, cualquier producto o servicio financiero con alguna de dichas entidades o con motivo de la relación que se mantiene " +
	      		"o se llegue a mantener con las mismas, la autorización que se otorga no implica la aceptación para que esta información, " +
	      		"datos y documentación se utilice por terceros distintos de las entidades antes mencionadas. Acepto que he leído y conozco el aviso de privacidad.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);
	      
	      Double cat = bean.getCot().getCot().getCat();
	      String catCadena = "";
	      
	      Long idPoliza = null;
	      if (bean.getProsOper().getProsOper().getFmatfTCatTipoPoliza() != null){
	    	  idPoliza = bean.getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza();
	      }

	      
	      
			String tipoPoliza = "";
			Double importeSeguroVida = 0.0;
			Double importeSeguroAuto = 0.0;
			boolean seguroExterno = false;
			boolean seguroGratis = false;
			
			List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) siafaManejador.findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",bean.getProsOper().getProsOper().getIdProsOper());
			if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
				for (VwProsAccesoriosFinanciados element_ : vwProsAccesoriosFinanciadosLista) {
						importeSeguroVida = element_.getSeguroVida();
						importeSeguroAuto = element_.getSeguroAuto();
						Double seguroExternoMonto = element_.getOtrosGastos();
						if(seguroExternoMonto > 0.0){
							seguroExterno = true;
						}else{
							seguroExterno = false;
						}
						
						
				}
			}
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", bean.getProsOper().getProsOper().getIdProsOper());
			FmatfTCatTipoPoliza fmatfTCatTipoPoliza = (FmatfTCatTipoPoliza) siafaManejador.findUniqueByProperties(FmatfTCatTipoPoliza.class, "idTipoPoliza = ? ", prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());
			tipoPoliza = fmatfTCatTipoPoliza.getDescripcion();

			if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
				seguroGratis = true;
			}else{
				seguroGratis = false;
			}
	      
			
			boolean seguroContado = false;
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",bean.getProsOper().getProsOper().getIdProsOper());
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());

			if(!residenciaMovtosCotizacionList.isEmpty()){
				seguroContado = true;
			}else{
				seguroContado = false;
			}
	      
    	  if (cat == null || cat == 0) {
				FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",bean.getProsOper().getProsOper().getIdProsOper());
				if(reestructuradosActualizar != null){
			   		  cat = catManejador.mkCatOpGenerico(bean.getCot().getCot().getIdCotizacion(), new Date(),reestructuradosActualizar,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
		    		  cat = FormatNumber.porcentaje(cat, 1);
				
				}else{
			   		  cat = catManejador.mkCatOpGenerico(bean.getCot().getCot().getIdCotizacion(), new Date(),null,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
		    		  cat = FormatNumber.porcentaje(cat, 1);
		 		}
    		  
    	  }
	      catCadena = cat+"%";
	      
	      p = new Phrase(8, ""+"", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);
	 
	      p = new Phrase(8, "CUMPLIMIENTO (OBLIGADO SOLIDARIO)", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(6);
	      cell.setBackgroundColor(new Color(99, 33, 33));
	      table.addCell(cell);

	      p = new Phrase(8, "Origen de los recursos ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);
	      
	    	String desc = "",
	    			detalle =""; 

	    	if(element.getFis()!=null){
		    	if (element.getFis().getInfEcono()!= null){
		    		if(element.getFis().getInfEcono().getInfEconFis()!=null){
		    			if(element.getFis().getInfEcono().getInfEconFis().getDescripcionOrigenRecursos()!=null){
		    				desc =element.getFis().getInfEcono().getInfEconFis().getDescripcionOrigenRecursos();	
		    			}
		    			
		    			if(element.getFis().getInfEcono().getInfEconFis().getDetalleOrigenOtros()!=null )
		    				detalle =  "   :"+element.getFis().getInfEcono().getInfEconFis().getDetalleOrigenOtros();
		    		}
		    	}	    		

	    	}

	      
	    	desc = desc +detalle;
	    	p = new Phrase(8, desc , A6n);
	    	
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(5);
	      table.addCell(cell);
	      p = new Phrase(8, "Especifique", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
		  
		  p = new Phrase(8, "¿El obligado solidario es, o ha sido durante el último año una persona políticamente expuesta nacional o extranjera?", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);
	    
	      p = new Phrase(8, "¿El obligado solidario es socio, asociado, cónyuge o familiar consanguíneo o por afinidad hasta en segundo grado de una persona políticamente expuesta nacional o extranjera, o que haya tenido este carácter?", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "[  ]No\n[  ]Si, Indica puesto o razón por la cuál tiene tal carácter:", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
		  table.addCell(cell);
	      
		  p = new Phrase(8, "[  ]No\n[  ]Si, Indicar nombre y cargo de la persona políticamente expuesta de la cual es socio,  asociado o familiar y en su caso:", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
		  table.addCell(cell);
	      
		  p = new Phrase(8, "Estimado cliente con base en lo dispuesto por la Ley Federal de Protección de Datos " +
		  		"Personales en Posesión de Particulares, "+Mensajes.messages.getMessage("general.razon.social")+", hace de su conocimiento que los " +
		  		"Datos Personales y/o Datos Sensibles, que usted proporcione para la contratación de servicios financieros, " +
		  		"serán tratados para fines de identificación, operación, administración, estadísticos y de comercialización, " +
		  		"y estarán debidamente resguardados. Para mayor información favor de consultar nuestro Aviso de " +
		  		"Privacidad de Datos Personales, publicado en la página de Internet www.finanmadrid.com.mx", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);
	   
			if(element.getFis()!=null){
			      p = new Phrase(8, "Nombre Obligado Solidario", ABlanco);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(4);
			      cell.setBackgroundColor(new Color(99, 33, 33));
				  table.addCell(cell);				
			}else{
			      p = new Phrase(8, "Nombre del Apoderado Legal", ABlanco);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(4);
			      cell.setBackgroundColor(new Color(99, 33, 33));
				  table.addCell(cell);
				  
			}


		  p = new Phrase(8, "Firma", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(99, 33, 33));
		  table.addCell(cell);
		  
		  if(element.getFis()!=null){
			  p = new Phrase(8, nombreTitular, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(4);
			  table.addCell(cell);
		  }else{
			  p = new Phrase(8, element.getMora().getInfJuridica().getRepresentanteLegal(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(4);
			  table.addCell(cell);
		  }
		  
		  p = new Phrase(8, "\n\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
		  table.addCell(cell);
		  return table;
	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en declaracionObligadoSolidario.");
		}
}
	
//	@SuppressWarnings("unchecked")
//	protected Table declaracionObligadoSolidario(String nombreTitular, OperaBean bean,SolicitudOperacionBean soBean)throws FinanMadridException{
//		try {
//
//		  Table table = new Table(6);
//		  int H2widths[] = {10,10,10,10,10,10};
//		  Cell cell;
//		  Phrase p;
//		  table.setPadding(1);
//		  table.setSpacing(0);
//		  table.setWidths(H2widths);
//		  table.setWidth(100);
//		  
//		  
//		    ConsultaTotalAperturaSqlFilter filter = new ConsultaTotalAperturaSqlFilter(idProsOper,AperturaConstantes.Rol.TITULAR.getId());
//			List <ConsultaTotalApertura> contenidoList= (List <ConsultaTotalApertura>) getFilterService().findBySqlFilter(filter);
//	    	
//			for (ConsultaTotalApertura elemento : contenidoList) {
//				  p = new Phrase(8, "DECLARACIONES DEL SOLICITANTE Y DEL OBLIGADO SOLIDARIO", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(6);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//			      table.addCell(cell);
//				  
//				  p = new Phrase(8, "1.  Declaro bajo protesta de decir verdad, reconociendo información y documentacion que he proporcionado a " +
//			      		"CI Banco integramente firmada relacionada con el otorgamiento de este crédito, es veráz, exacta y fiel, reflejando " +
//			      		"fehacientemente mi situación financiera, económica, contable, legal y administrativa y que conozco el alcance y contenido " +
//			      		"legal del artículo 112 de la ley de instituciones de crédito, relativo a las penas en las que incurren quienes proporcionan " +
//			      		"información falsa, de cualquier tipo, para obtener financiamientos de entidades del Sistema Financiero Mexicano.", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//			      cell.setColspan(6);
//			      table.addCell(cell);
//
//			      p = new Phrase(8, "2.  Acepto expresamente que "+Mensajes.messages.getMessage("general.razon.social")+" no contrae ninguna obligación derivada de la entrega y " +
//			      		"recepción de ésta solicitud, y lo autorizo para que la conserve independientemente de la resolución final que adopte respecto " +
//			      		"del crédito solicitado.", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//			      cell.setColspan(6);
//			      table.addCell(cell);
//
//			      p = new Phrase(8, "3. En caso de cambio de domicilio para notificaciones, me comprometo a informar a "+Mensajes.messages.getMessage("general.razon.social")+" " +
//			      		"en un término de cinco días hábiles contados a partir de la fecha de dicho cambio, en el entendido de que de no hacerlo así, " +
//			      		"las notificaciones que se realicen en el domicilio señalado en este documento serán plenamente validas.", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//			      cell.setColspan(6);
//			      table.addCell(cell);
//
//			      p = new Phrase(8, "4. Manifiesto que la información y/o documentos de identificación otorgados en copia fotostática son verídicos y autorizo a "+Mensajes.messages.getMessage("general.razon.social")+" " +
//			      		"a que corrobore lo anterior de estimarlo conveniente.", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//			      cell.setColspan(6);
//			      table.addCell(cell);
//
//			      p = new Phrase(8, "5.  Autorizo expresamente "+Mensajes.messages.getMessage("general.razon.social")+" a que comparta mi información y/o datos y/o documentos " +
//			      		"con cualquiera de las entidades que formen parte directa o indirectamente de "+Mensajes.messages.getMessage("general.razon.social")+" y/o aquellas respecto " +
//			      		"de las cuales dichas entidades sean de manera directa o indirecta accionistas mayoritarios, para efectos de contratar, en su" +
//			      		" caso, cualquier producto o servicio financiero con alguna de dichas entidades o con motivo de la relación que se mantiene " +
//			      		"o se llegue a mantener con las mismas, la autorización que se otorga no implica la aceptación para que esta información, " +
//			      		"datos y documentación se utilice por terceros distintos de las entidades antes mencionadas. Acepto que he leído y conozco el aviso de privacidad.", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//			      cell.setColspan(6);
//			      table.addCell(cell);
//			      
//			      Double cat = bean.getCot().getCot().getCat();
//			      String catCadena = "";
//			      
//			      Long idPoliza = null;
//			      if (bean.getProsOper().getProsOper().getFmatfTCatTipoPoliza() != null){
//			    	  idPoliza = bean.getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza();
//			      }
//
//			      
//		    	  if (cat == null || cat == 0) {
//		    		  cat = catManejador.mkCatOpGenerico(bean.getCot().getCot().getIdCotizacion(), new Date());
//		    		  cat = FormatNumber.porcentaje(cat, 1);
//		    	  }
//			      catCadena = cat+"%";
//			      
////			      p = new Phrase(8, "CAT informativo:"+catCadena, A6n);
////			      cell = new Cell(p);
////			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
////			      cell.setColspan(6);
////			      table.addCell(cell);
//			      
//			      p = new Phrase(8, "\n"+elemento.getNombre()+" "+elemento.getPaterno()+""+elemento.getMaterno()+"\n\n\nNombre y Firma del Solicitante", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//				  table.addCell(cell);
//
//				  p = new Phrase(8, "Nombre(s) y Firma(s) del/los Obligado(s) Solidario(s) ", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//				  table.addCell(cell);
//			      
//				  p = new Phrase(8, nombreTitular, A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//				  table.addCell(cell);
//			      
//				 String nombresAval = ""; 
//				if(!soBean.getAvales().isEmpty()){
//					  for (AvalBean element : soBean.getAvales()) {
//						  nombresAval +=  element.getNombreCompleto()+"\t\t\t\t\t";
//					  }
//				}
//				  
//				  
//				  p = new Phrase(8, nombresAval+"\n\n\n\n", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//				  table.addCell(cell);
//			      
//			      p = new Phrase(8, "AVISO DE PRIVACIDAD", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(6);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//			      table.addCell(cell);
//
//			      p = new Phrase(8, "FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R. con domicilio en Boulevard Manuel Ávila Camacho No. 50 Piso 4, Col. Lomas de Chapultepec, Delegación Miguel Hidalgo, C.P. 11000, México, Ciudad de México, es el responsable del uso y protección de sus datos personales, los cuales serán tratados para realizar el análisis de su solicitud de crédito automotriz. Para mayor información sobre tratamiento de sus datos personales, puede consultar nuestro Aviso de Privacidad Integral en la página web www.finanmadrid.com.mx\n\n", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//			      cell.setColspan(6);
//			      table.addCell(cell);
//			      
//			      
//			      p = new Phrase(8, "\n"+elemento.getNombre()+" "+elemento.getPaterno()+""+elemento.getMaterno()+"\n\n\nNombre y Firma del Solicitante", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//				  table.addCell(cell);
//
//				  p = new Phrase(8, "Nombre(s) y Firma(s) del/los Obligado(s) Solidario(s)", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//				  table.addCell(cell);
//			      
//				  p = new Phrase(8, nombreTitular, A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//				  table.addCell(cell);
//			      
//				  p = new Phrase(8, nombresAval+"\n\n\n\n", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//				  table.addCell(cell);
//			      
//			      
//			      p = new Phrase(8, "AUTORIZACIÓN PARA CONSULTA DE BURÓ DE CRÉDITO", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(6);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//			      table.addCell(cell);
//				  
//			      
//		  	      List<Prospecto> prospectoBuro = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 11 " +
//		  	      		" and id.catPersonas.tipoPersona = 1 and statusActivo='S' order by id.idAccesorio desc ", bean.getProsOper().getProsOper().getIdProsOper());
//		  	    
//			      String numeroBuro = "";
//			      String fechaBuro = "";
//		  	      
//			      if(!prospectoBuro.isEmpty()){
//			  	      for (Prospecto element : prospectoBuro) {
//			    			BurosAutenticados burosAutenticados = (BurosAutenticados) getSiafaManejador().findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? and numControlBc is not null ", element.getId().getIdAccesorio());
//			    			if(burosAutenticados!=null){
//			    				numeroBuro = burosAutenticados.getNumControlBc().toString();
//			    				fechaBuro =  Parser.shDate(burosAutenticados.getFechaAutenticacion());
//			    				break;
//			    			}
//			    	      }	    	  
//			      }
//
//		  	      
//		  	      
//				  p = new Phrase(8, "Por este medio autorizo expresamente a FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R. , para que por conducto de sus funcionarios facultados lleve a cabo investigaciones para verificar mi identidad y los datos generales proporcionados en esta solicitud, así como mi comportamiento crediticio, en las fuentes de Información Crediticia que estime pertinente."+
//						  			"Así mismo, declaro que conozco la naturaleza y alcance de la información que se solicitará, del uso que FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R., hará de tal información y de que ésta podrá realizar consultas periódicas sobre mi historial, consintiendo que esta autorización se encuentre vigente por un período de 3 años contados a partir de su expedición y en todo caso, durante el tiempo que se mantenga la relación jurídica.\n" +
//						  			"" +
//						  			"Estoy de acuerdo y acepto que este documento quede bajo propiedad de FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R. y/o Sociedad de Información Crediticia consultada, para efectos de control y cumplimiento del artículo 28 de la Ley para Regular a Las Sociedades de Información Crediticia; mismo que señala que las Sociedades sólo podrán proporcionar información a un Usuario, cuando éste cuente con la autorización expresa del Cliente mediante su firma autógrafa." +
//						  			
//						  			"\n\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFolio de Consulta a Buró de Crédito:"+numeroBuro+"\t\t\t\t\t\tFecha de Consulta a Buró de Crédito:"+fechaBuro+"   " +
//						  			"" +
//						  			"" +
//						  			"" +
//						  			"" +
//						  			"" +
//						  			
//						  			
//						  			
//						  			"", A6n);
//		          cell = new Cell(p);
//		          
//		          
//			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//			      cell.setColspan(6);
//			      table.addCell(cell);
//			   
//			      p = new Phrase(8, "\n"+elemento.getNombre()+" "+elemento.getPaterno()+""+elemento.getMaterno()+"\n\n\nNombre y Firma del Solicitante", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//				  table.addCell(cell);
//
//				  p = new Phrase(8, "Nombre(s) y Firma(s) del/los Obligado(s) Solidario(s)", ABlanco);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//			      cell.setBackgroundColor(new Color(99, 33, 33));
//				  table.addCell(cell);
//			      
//				  p = new Phrase(8, nombreTitular, A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//				  table.addCell(cell);
//			      
//				  p = new Phrase(8, nombresAval+"\n\n\n\n", A6n);
//			      cell = new Cell(p);
//			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			      cell.setColspan(3);
//				  table.addCell(cell);
//				  return table;
//				
//			}
//		  
//     	
//	
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "Error en declaracionObligadoSolidario.");
//		}
//}
	
	protected Table referenciasPersonalesObligadoSolidario()throws FinanMadridException{
		try {
		  Table table = new Table(6);
		  int H2widths[] = {10,10,10,10,10,10};
		  Cell cell;
		  Phrase p;
		  table.setPadding(1);
		  table.setSpacing(0);
		  table.setWidths(H2widths);
		  table.setWidth(100);
	      
     	  p = new Phrase(8, "REFERENCIAS PERSONALES DEL OBLIGADO SOLIDARIO", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(6);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      table.addCell(cell);

		      p = new Phrase(8, "Nombre", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Domicilio", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Teléfono", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
			  table.addCell(cell);
			  
		      p = new Phrase(8, "\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
			  table.addCell(cell);
			  
		      p = new Phrase(8, "\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
			  table.addCell(cell);
			  return table;
	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en referenciasPersonalesObligadoSolidario.");
		}
	}
	
	protected Table tablaDatosProfesionalesEconMoral(PersonaBean person)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "PROFESION", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PUESTO DESEMPEÑADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "NOMBRE DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getPFis().getProfesion(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getPuesto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getNombre(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);


	      p = new Phrase(8, "DOMICILIO LABORAL (Calle, N° Exterior, N° Interior)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "COLONIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getDomicilio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getColDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "DELEGACION O MUNICIPIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "CODIGO POSTAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getCdDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getEdoDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getCp(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "TELEFONO (Incluir lada)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "FAX", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "TIPO CONTRATO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "E-MAIL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getTelInx(0,0), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getTelInx(100,5), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getTpContra(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getEmail(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "PAGINA WEB", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "ANTIGUEDAD (empleo actual)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD (empleos anteriores)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getPaginaWeb(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getPFis().getFIniContra(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getPFis().getFIniLabora(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "GIRO DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ACTIVIDAD PRINCIPAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getActividad(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getGiro(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "INGRESOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "ENGRESOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "FIJOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getIngresoFijo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "FIJOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getEgresoFijo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, "VARIABLES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getIngresoBienRaiz(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getIngresoBienRaizConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "RENTA/HIPOTECA MENSUAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getEgresoBienRaiz(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, "OTROS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getOtroIngreso(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getIngresoOtroConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "VALOR DEL PATRIMONIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(parTamano7, person.getInfEcono().getPatrimonio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getPatrimonioConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "VEHICULO PROPIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(parTamano7, person.getInfEcono().getVehiculoSn(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getVehiculoModelo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosProfesionalesEconMoral.");
		}

	}
//

	protected Table tablaReferenciasBancariasMorales(RefBancariasExt refBank)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(4);
	      int H2widths[] = {15, 15, 15, 15};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

//	      p = new Phrase(10, "REFERENCIAS BANCARIAS", ABlanco);
//	      cell = new Cell(p);
//	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//	      cell.setBackgroundColor(new Color(99, 00, 00));
//	      cell.setColspan(4);
//	      table.addCell(cell);
	      
	      p = new Phrase(8, "Institución o Empresa:"+refBank.getBanco()+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t   Instrumento (crédito/ inversión):"+"", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(3);
	      table.addCell(cell);
	      p = new Phrase(8, "NUMERO DE CUENTA:"+refBank.getNumCuenta(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Referencia 1", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "MES 1", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "MES 2", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "MES 3", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "INGRESOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getDepositoUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getDepositoPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getDepositoAntMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, "EGRESOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getRetiroUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getRetiroPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getRetiroAntMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, "SALDO PROMEDIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getPromedioUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getPromedioPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getPromedioAntMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasBancarias.");
		}
	}
	
	
	
	protected Table tablaReferenciasBancarias(Long idProsOper,Long idPersona,
			String Banco,
			String Tipo_banco,
			String Cuenta_banco
	
	)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(6);
	      int H2widths[] = {15, 15, 15, 15, 15, 15};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

			      p = new Phrase(10, "IV.	Referencias Bancarias y Comerciales del Solicitante", ABlanco);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(99, 00, 00));
			      cell.setColspan(6);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Nombre de la Institución:", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);

			      p = new Phrase(8, "Tipo de Cuenta:", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "No. de Cuenta", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Nombre de la Institución o Empresa", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Tipo de Crédito", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "No. de Crédito", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Banco, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);

			      p = new Phrase(8, Tipo_banco, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);

			      p = new Phrase(8, Cuenta_banco, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);

			      p = new Phrase(8, "", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);

			      p = new Phrase(8, "", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);

			      p = new Phrase(8, "", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      table.addCell(cell);
				
	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasBancarias.");
		}
	}
	
	

	protected Table tablaReferenciasBancariasAval(RefBancariasExt refBank)throws FinanMadridException{
	    try 
	    {
	      Table table = new Table(6);
	      int H2widths[] = {15, 15, 15, 15, 15, 15};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "IV.	Referencias Bancarias y Comerciales del Solicitante", ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      cell.setColspan(6);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Nombre de la Institución:", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "Tipo de Cuenta:", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "No. de Cuenta", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "Nombre de la Institución o Empresa", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Tipo de Crédito", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "No. de Crédito", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, refBank.getDepositoUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getDepositoPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getDepositoAntMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getRetiroUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getRetiroUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, refBank.getRetiroPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);


	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasBancarias.");
		}
	}
	
	
	protected Phrase tablaTituloRefereBanacaTitular(String person)throws FinanMadridException{
	    try 
	    {
	    	return new Phrase(10, "REFERENCIAS BANCARIAS DEL " + person, A6n);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaTituloRefereBanacaTitular.");
		}
	}

	protected Table tablaDatosProfesionalesEconomicosTitular(Long idProsOper,Long idPersona,
			String Empleado_finan,
			String Empresa,
			String Giro,
			String Puesto,
			String Puesto2,
			String Anios_laborados,
			String Tipo_empleo,
			String Tipo_calle_empl,
			String Numero_ext_empl,
			String Numero_int_empl,
			String Colonia_empl,
			String Ciudad_empl,
			String Colonia_empl2,
			String Estado_empl,
			String Cp_empl,
			String Telefono_empleo_tit,
			String actividad,
			String correo_empleo,
			String pagina
	
									)throws FinanMadridException{
	    try 
	    {
	    	
	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      
	          
		      p = new Phrase(8, "Información de la Actividad Actual del Solicitante", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(6);
		      cell.setBackgroundColor(new Color(99, 33, 33));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "¿Cliente Trabaja en CIGrupo?*", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
			  p = new Phrase(8, "¿En Cuál Empresa? (sólo en el caso de qué trabaje en CIGrupo)", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
			  p = new Phrase(8, "Empresa en la que Labora (en caso de que no labore en CIGrupo)", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      
		      p = new Phrase(8, Empleado_finan, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, ("NO".equals(Empleado_finan)?"":"CIGrupo"), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, ("SI".equals(Empleado_finan)?"":Empresa), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      /////////////////////////////////////////////////////////////////////////	
		      
		      
		      p = new Phrase(8, "Actividad de la Empresa", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Puesto o Cargo que Desempeña", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		     
		      
		      p = new Phrase(8, Giro, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Puesto, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);
		      
		      
		      /////////////////////////////////////////////////////////////////////////	

		      
		      p = new Phrase(8, "Giro de la Empresa", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Tiempo en la Actividad Actual ", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Tipo de Empleo", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, actividad, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Anios_laborados+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Tipo_empleo, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      
		      //////////////////////////////////////////////////////////////////////////
		      
		      p = new Phrase(8, "Calle, Avenida o Vía", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "No. Exterior", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "No. Interior", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, Tipo_calle_empl, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Numero_ext_empl+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Numero_int_empl, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      
		      //////////////////////////////////////////////////////////////////////////
		      
		      p = new Phrase(8, "Colonia o Urbanización o Equivalente", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Delegación o Municipio o Equivalente", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Ciudad o Población", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, Colonia_empl, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Ciudad_empl, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Ciudad_empl, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      
		      //////////////////////////////////////////////////////////////////////////
		      p = new Phrase(8, "Entidad Federativa o Equivalente", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Código Postal", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "País", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, Estado_empl, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Cp_empl, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "MÉXICO", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      
		      //////////////////////////////////////////////////////////////////////////
		      p = new Phrase(8, "Teléfono ", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Correo Electrónico Laboral", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "Pagina web", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      
		      p = new Phrase(8, Telefono_empleo_tit, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(3);
		      table.addCell(cell);
		      
		      p = new Phrase(8, correo_empleo, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		     
		      p = new Phrase(8, pagina, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);	
	      
	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosProfesionalesEconomicosTitular.");
		}

	}

	protected Table tablaDatosProfesionalesEconomicosAval(Long idProsOper, Long idPersona,
			String Empleado_finan,
			String Empresa,
			String Giro,
			String Puesto,
			String Puesto2,
			String Anios_laborados,
			String Tipo_empleo,
			String Tipo_calle_empl,
			String Numero_ext_empl,
			String Numero_int_empl,
			String Colonia_empl,
			String Ciudad_empl,
			String Colonia_empl2,
			String Estado_empl,
			String Cp_empl,
			String Telefono_empleo_tit,
			String actividad,
			String correo,
			String pagina
	
	)throws FinanMadridException{
	    try 
	    {
	    	
	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      
				p = new Phrase(8, "Información de la Actividad Actual del Solicitante", ABlanco);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(6);
			      cell.setBackgroundColor(new Color(99, 33, 33));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "¿Cliente Trabaja en CIGrupo?*", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
				  p = new Phrase(8, "¿En Cuál Empresa? (sólo en el caso de qué trabaje en CIGrupo)", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
				  p = new Phrase(8, "Empresa en la que Labora (en caso de que no labore en CIGrupo)", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, Empleado_finan, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Empresa, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);

			      /////////////////////////////////////////////////////////////////////////	
			      
			      
			      p = new Phrase(8, "Actividad de la Empresa", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Puesto o Cargo que Desempeña", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			     
			      
			      p = new Phrase(8, Giro, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Puesto, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      table.addCell(cell);
			      
			      
			      /////////////////////////////////////////////////////////////////////////	

			      
			      p = new Phrase(8, "Giro de la Empresa", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Tiempo en la Actividad Actual ", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Tipo de Empleo", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, actividad, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Anios_laborados, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Tipo_empleo, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);

			      
			      //////////////////////////////////////////////////////////////////////////
			      
			      p = new Phrase(8, "Calle, Avenida o Vía", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "No. Exterior", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "No. Interior", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Tipo_calle_empl, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Numero_ext_empl+"", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Numero_int_empl, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);

			      
			      //////////////////////////////////////////////////////////////////////////
			      
			      p = new Phrase(8, "Colonia o Urbanización o Equivalente", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Delegación o Municipio o Equivalente", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Ciudad o Población", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Colonia_empl, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Ciudad_empl, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Ciudad_empl, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);

			      
			      //////////////////////////////////////////////////////////////////////////
			      p = new Phrase(8, "Entidad Federativa o Equivalente", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Código Postal", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "País", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Estado_empl, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Cp_empl, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "MÉXICO", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);

			      
			      //////////////////////////////////////////////////////////////////////////
			      p = new Phrase(8, "Teléfono ", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Correo Electrónico Laboral", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Pagina web", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Telefono_empleo_tit, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      table.addCell(cell);
			      
			      p = new Phrase(8, correo, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);

			      p = new Phrase(8, pagina, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			 //////////////////////////////////////////////////////////////////////////
	      
	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosProfesionalesEconomicosAval.");
		}

	}
	
	
	
	protected Table tablaActividadAnteriorTitular(Long idProsOper, Long idPersona,
											String Empresa_anterior,
											String Tipo_calle_ante_emple,
											String Numero_ext_ante_emple,
											String Numero_int_ante_emple,
											String Colonia_ante_emple,
											String Ciudad_ante_emple,
											String Colonia_ante_emple2,
											String Estado_ante_emple,
											String Cp_ante_emple,
											String Pais_ante_emple
					
	
	)throws FinanMadridException{
	    try 
	    {
	    	
	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      
			      p = new Phrase(8, "Información de la Actividad Anterior del Solicitante (Solo en caso de que el Solicitante tenga menos de un año en la actividad reportada)", ABlanco);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(6);
			      cell.setBackgroundColor(new Color(99, 33, 33));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Denominación o Razón Social de la Empresa en la que laboró", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(6);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Empresa_anterior, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(6);
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "Calle, Avenida o Vía", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "No. Exterior", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "No. Interior", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Tipo_calle_ante_emple , A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Numero_ext_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Numero_int_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "Colonia o Urbanización o Equivalente", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Delegación o Municipio o Equivalente", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Ciudad o Población", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, Colonia_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Ciudad_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Colonia_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "Entidad Federativa o Equivalente", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Código Postal", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "País", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, Estado_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);	
			      table.addCell(cell);
			      
			      p = new Phrase(8, Cp_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Cp_ante_emple, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      
			      //////////////////////////////////////////////////////////////////////////
	      
	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosProfesionalesEconomicosTitular.");
		}

	}

	
	
	
	
	protected Table tablaSituacionEconomicaTitular (Long idProsOper, Long idPersona,
																	String Ingreso_fijo,
																	String Ingreso_bien_raiz,
																	String Otro_ingreso,
																	String Ingreso_fijo2,
																	String Patrimonio_concepto,
																	String Patrimonio
	
	
	)throws FinanMadridException{
		try 
	    {

			Table table = new Table(6);
			int H2widths[] = {5, 5, 5, 5, 5, 5};

			Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    	 ////////////////////////////////////////////////////////////
			    p = new Phrase(8, "II.	Situación Económica del Solicitante (en Moneda Nacional)", ABlanco);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(99, 00, 00));
			    cell.setColspan(6);
			    table.addCell(cell);
			    		    
			   
			    p = new Phrase(8, "Ingreso Mensual Comprobable: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    table.addCell(cell);

			    p = new Phrase(8, "Ingresos Variables Mensuales Comprobables: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(8, "Otros Ingresos No Comprobables: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);
			    
			    p = new Phrase(8, "Total de Ingresos Mensuales Comprobables: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);


			      p = new Phrase(8, Ingreso_fijo+"", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Ingreso_bien_raiz+"", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Otro_ingreso, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Ingreso_fijo2, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			    
			      ////////////////////////////////////////////////////////////////////////
			      
			    p = new Phrase(8, "Relación de Bienes (valor en pesos) ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(6);
			    table.addCell(cell);
			      
			      p = new Phrase(8,"" , A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      table.addCell(cell);
			      
			      p = new Phrase(8, "", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      table.addCell(cell);
			      
	
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaSituacionEconomicaSolicitante.");
		}
	}
	
	
	
	
	protected Table tablaSituacionEconomicaAval(Long idProsOper, Long idPersona,
			String Ingreso_fij,
			String Ingreso_bien_raiz,
			String Otro_ingreso,
			String Ingreso_fijo2,
			String Patrimonio_concepto,
			String Patrimonio
	
	)throws FinanMadridException{
		try 
	    {

			Table table = new Table(6);
			int H2widths[] = {5, 5, 5, 5, 5, 5};

			Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);

			    p = new Phrase(8, "II.	Situación Económica del Solicitante (en Moneda Nacional)", ABlanco);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(99, 00, 00));
			    cell.setColspan(6);
			    table.addCell(cell);
			    		    
			   
			    p = new Phrase(8, "Ingreso Mensual Comprobable: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    table.addCell(cell);

			    p = new Phrase(8, "Ingresos Variables Mensuales Comprobables: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(8, "Otros Ingresos No Comprobables: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);
			    
			    p = new Phrase(8, "Total de Ingresos Mensuales Comprobables: ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);


			      p = new Phrase(8, Ingreso_fij+"", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Ingreso_bien_raiz+"", A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Otro_ingreso, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Ingreso_fijo2, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);
			    
			      ////////////////////////////////////////////////////////////////////////
			      
			    p = new Phrase(8, "Relación de Bienes (valor en pesos) ", A6n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(6);
			    table.addCell(cell);
			    
			    p = new Phrase(8, Patrimonio, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Patrimonio_concepto, A6n);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(3);
			      table.addCell(cell);
			    
			      ////////////////////////////////////////////////////////////////////////
		    
		    
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaSituacionEconomicaSolicitante.");
		}
	}
	
	
 	protected Phrase tablaTituloDatosProfesionalesEcono(String person)throws FinanMadridException{
	    try 
	    {
	    	return new Paragraph(new Phrase(10, "DATOS PROFESIONALES Y ECONOMICOS DEL " + person + 
	    		" (Mencionar datos económicos en Moneda Nacional)", A6n));
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaTituloDatosProfesionalesEcono.");
		}
	}


	private Phrase tablaTituloAvales(int inx)throws FinanMadridException {
	    try 
	    {
	      return new Phrase(10, "DATOS PERSONALES DEL AVAL " + inx, A6n);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaTituloAvales.");
		}
	  }

	    @SuppressWarnings("unchecked")
		protected Table tablaDatosPersonalesMorales(String avalMoral, MoralBean moral, Long idProsOper )throws FinanMadridException{
	      try {
	        Table table = new Table(5);
	        int H2widths[] = {5, 5, 10, 5, 5};

	        Cell cell;
	        Phrase p;
	        table.setPadding(1);
	        table.setSpacing(0);
	        table.setWidths(H2widths);
	        table.setWidth(100);
	        
	        
	        p = new Phrase(parTamano8, (avalMoral==null)?"DATOS DEL SOLICITANTE":avalMoral,ABlanco);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setColspan(5);
	        cell.setBackgroundColor(new Color(99, 33, 33));
	        table.addCell(cell);
	        

	        p = new Phrase(parTamano8, "RAZON SOCIAL",A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(3);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "R.F.C.", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, moral.getMoral().getRazonsocial(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(3);
	        table.addCell(cell);

	        p = new Phrase(parTamano8, moral.getMoral().getRfc(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        table.addCell(cell);
	        //
	    	List<Prospecto> ProspectoLista =(List<Prospecto>)
	    	siafaManejador.findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 17 and statusActivo = 'S'  ", 
	    			idProsOper);
			
	    	
	    	String relacionParentesco = ""; 
	    	if(!ProspectoLista.isEmpty()){
		    	for (Prospecto elemento : ProspectoLista) {
		    		RefPersonales refPersonaless = (RefPersonales) getSiafaManejador().findUniqueByProperties(RefPersonales.class, "idRefPersonales = ? ", elemento.getId().getIdAccesorio());
		    		CatParentescos catParentescos = (CatParentescos) getSiafaManejador().findUniqueByProperties(CatParentescos.class, "cveParentesco = ? ", refPersonaless.getCatParentescos().getCveParentesco());
		    		relacionParentesco = catParentescos.getDescripcion();
				}	
	    	}
	    	
	    	if(avalMoral!=null){
		        p = new Phrase(parTamano8, "Relación con el obligado Solidario: "+relacionParentesco, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(5);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
	    		
	    	}else {
	    	     p = new Phrase(parTamano8, "Relación con el obligado Solidario: "+relacionParentesco, A6n);
	 	        cell = new Cell(p);
	 	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	 	        cell.setColspan(5);
	 	        cell.setBackgroundColor(new Color(192, 192, 192));
	 	        table.addCell(cell); 		
	    	}
	   
	        
	        p = new Phrase(parTamano8, "DOMICILIO (Calle, N° Exterior, N° Interior)",A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(4);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "COLONIA", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);
	        
	        p = new Phrase(parTamano8, moral.getDomStatus("S").getDomicilio(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(4);
	        table.addCell(cell);

	        p = new Phrase(parTamano8,moral.getDomStatus("S").getColDesc() , A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "DELEGACION O MUNICIPIO", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "CODIGO POSTAL", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "ENTIDAD FEDERATIVA", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, moral.getDomStatus("S").getCdDesc(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        table.addCell(cell);

	        p = new Phrase(parTamano8,moral.getDomStatus("S").getCp(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        table.addCell(cell);

	        p = new Phrase(parTamano8, moral.getDomStatus("S").getEdoDesc(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "TELEFONOS (Incluir lada)", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "FAX", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(parTamano8, "EMAIL", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);
	        	      
	        p = new Phrase(parTamano8, "Página web", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);
	      
	        
	        p = new Phrase(parTamano7, moral.getTipoTel(2), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(parTamano7, moral.getTipoTel(2), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);
	        
	        p = new Phrase(parTamano7, moral.getTipoTel(5), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(parTamano8, moral.getProsMoral().getCorreo(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(parTamano8, moral.getProsMoral().getPaginaWeb(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);
	        return table;

	      	} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tablaDatosPersonalesMorales");
			}
	}
	    
	protected Table tablaInformacionEconomicaMoral(MoralBean moral)throws FinanMadridException{
		    try 
		    {
		        Table table = new Table(6);
		        int H2widths[] = {5,5,5,5,5,5};

		        Cell cell;
		        Phrase p;
		        table.setPadding(1);
		        table.setSpacing(0);
		        table.setWidths(H2widths);
		        table.setWidth(100);
		        
		        p = new Phrase(8, "INFORMACIÓN ECONOMICA",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setBackgroundColor(new Color(99, 33, 33));
		        cell.setColspan(6);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "FACTURACION ULTIMO MES",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "FACTURACION ULTIMO EJERCICIO",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "UTILIDAD ULTIMO EJERCICIO",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, moral.getInfEcon().getFacturacionUltimoMes(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, moral.getInfEcon().getFacturacionUltimoEjercicio(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, moral.getInfEcon().getUtilidadUltimoEjercicio(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        
		        
		        
		        p = new Phrase(parTamano7, "ACTIVO",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
				cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "PASIVO",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
				cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Capital Social",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
				cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(parTamano7, "Circulante:\n\n "+moral.getInfEcon().getActivoCirculanteExt()+"\n\nFijo: "+moral.getInfEcon().getFijoExt(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);	        
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Total Activo:\n\n "+moral.getInfEcon().getActivo(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);	        
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Pasivo C.P:\n\n "+moral.getInfEcon().getPasivoCortoPlazoExt()+"\n\nPasivo L.P: "+moral.getInfEcon().getPasivoLargoPlazoExt(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);	        
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Total Pasivo:\n\n "+moral.getInfEcon().getTotalPasivo(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);	        
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Capital Social:\n\n "+moral.getInfEcon().getCapitalSocial(), A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);	 
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Deudores:\n\n "+moral.getInfEcon().getDeudores(),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Acreedores:\n\n "+moral.getInfEcon().getAcredores(),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Proveedores:\n\n "+moral.getInfEcon().getProveedoresExt(),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "No Empleados:\n\n "+moral.getInfEcon().getNumEmpleados(),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
		        
		        p = new Phrase(parTamano7, "Capital Contable:\n\n "+moral.getInfEcon().getCapitalContable(),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(parTamano7, "Giro de la empresa:\n\n "+moral.getInfEcon().getGiro(),A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(6);
		        table.addCell(cell);
		        return table;
		        
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tablaInformacionEconomicaMoral");
			}
	}
	  
	protected Table tablaFirmas(SolicitudOperacionBean bean)throws FinanMadridException{
	      try {
	        Table table = new Table(2);
	        int H2widths[] = {10,10};
	        Cell cell;
	        Phrase p;
	        table.setPadding(1);
	        table.setSpacing(0);
	        table.setBorder(0);
	        table.setWidths(H2widths);
	        table.setWidth(100);
	        List<String> signs = bean.mkSigns();
	        
	        for(String sign : signs)
	        {
	      	  p = new Phrase(15, "\n\n\n\n________________________________ \n" + sign, A6n);
	            cell = new Cell(p);
	            cell.setBorderWidth(0);
	            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	            table.addCell(cell);
	        }

	        return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tablaFirmas.");
			}
	}
	
	
	protected Paragraph tablaPiePagina()throws FinanMadridException {
	    try 
	    {
	    	Paragraph para = new Paragraph();
			para.setAlignment(Element.ALIGN_JUSTIFIED);
	    	para.add(new Phrase(9," \n\n\n\n\n\n\n\n\n"+Mensajes.messages.getMessage("general.razon.social")+" ", bol));
	    	para.add(new Phrase(10, ", hace de su conocimiento que los datos personales recabados, se tratarán para \n "+
					"todos los fines vinculados con la relacion juridica celebrada. Consulte el aviso integro en \n "+
					"http://www.finanmadrid.com.mx", A6n));
	    	return para;
	    	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaPiePagina.");
		}
	}
	

		protected Table tableExtPay(OperaBean bean)throws FinanMadridException{
	    	try 
		    {
		        Table table = new Table(3);
		        int H2widths[] = {5,5,5};

		        Cell cell;
		        Phrase p;
		        table.setPadding(1);
		        table.setSpacing(0);
		        table.setWidths(H2widths);
		        table.setWidth(100);
		        
		        p = new Phrase(parTamano8, "Mensualidad", A6n);
	            cell = new Cell(p);
	            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell.setBackgroundColor(new Color(192, 192, 192));
	            table.addCell(cell);
	            
	            p = new Phrase(parTamano8, "Fecha", A6n);
	            cell = new Cell(p);
	            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell.setBackgroundColor(new Color(192, 192, 192));
	            table.addCell(cell);
	            
	            p = new Phrase(parTamano8, "Pago extraorinario", A6n);
	            cell = new Cell(p);
	            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	            cell.setBackgroundColor(new Color(192, 192, 192));
	            table.addCell(cell);
	            
		        for(int i=0; i<bean.getExtPays().size();i++)
		        {
		        	VariantesExtraExt varExt = (VariantesExtraExt) bean.getExtPays().get(i);
		      	  	p = new Phrase(parTamano8, varExt.getMensualidad().toString(), A6n);
		            cell = new Cell(p);
		            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		            table.addCell(cell);
		            
		            p = new Phrase(parTamano8, varExt.getFechaPago(), A6n);
		            cell = new Cell(p);
		            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		            table.addCell(cell);
		            
		            p = new Phrase(parTamano8, varExt.getImportePago(), A6n);
		            cell = new Cell(p);
		            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		            table.addCell(cell);
		        }

		        return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tableExtPay.");
			}
	}

		protected Table tableConfia(OperaBean bean)throws FinanMadridException{
	    	try 
		    {
		        Table table = new Table(3);
		        int H2widths[] = {5,5,5};

		        Cell cell;
		        Phrase p;
		        table.setPadding(1);
		        table.setSpacing(0);
		        table.setWidths(H2widths);
		        table.setWidth(100);
		        
		        p = new Phrase(parTamano8, "Gastos de investigación", A6n);
	            cell = new Cell(p);
	            cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	            cell.setBackgroundColor(new Color(192, 192, 192));
	            table.addCell(cell);
	            
                p = new Phrase(parTamano8, bean.getVarConfia().getImporteEmision(), A6n);
	            cell = new Cell(p);
	            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	            table.addCell(cell);
	        
		        return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tableConfia.");
			}
	}

	protected Phrase tableHExtPay()throws FinanMadridException{
		    try 
		    {
		    	return new Phrase(10, "PAGOS EXTRAORDINARIOS", A6n);
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tableHExtPay.");
			}
	}
	
	
	
	protected Table tablaDatOperacion(OperaBean operaBean)throws FinanMadridException {
	    try 
	    {
	      Table table = new Table(3);
	      int H2widths[] = {10,10,10};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "PROVEEDOR",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "VENDEDOR", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, operaBean.getNomProvAcc(1), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, operaBean.getCot().getVendedor(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "TARIFA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD AUTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "FECHA FACTURA (Solo en Seminuevos)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);	    	  
	      
	      p = new Phrase(8, operaBean.getCot().getCot().getCondicionesTarifa()!= null ? operaBean.getCot().getCot().getCondicionesTarifa().getCatTarifas().getNombre():"" , A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(parTamano7, operaBean.getVehi().getAnio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	        p = new Phrase(parTamano7, operaBean.getVehi().getFechaFactura(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "MARCA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "MODELO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "Tipo: ", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, operaBean.getVehi().getMarca(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, operaBean.getVehi().getModelo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(parTamano7, obtenerNuevoOusado(operaBean.getProsOper().getProsOper().getIdProsOper()), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "PRECIO DE VENTA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ENGANCHE", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "COMISION DE APERTURA (Financiada)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(parTamano7, operaBean.getCot().getValorVehiculo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, operaBean.getCot().getEnganche() + " (" + operaBean.getCot().getEnganchePer() + " %)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(parTamano7, operaBean.getAccTp(4).getMonto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      return table;
	    } catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
		}

	}
	
	
    @SuppressWarnings("unchecked")
	protected Table datosTitularRelacionAval(String nombreTitular,String rfc,Long idProsOper)throws FinanMadridException{
    	
    	try {
    		Table table = new Table(6);
    	    int H2widths[] = {10,10,10,10,10,10};
    	    Cell cell;
    	    Phrase p;
    	    table.setPadding(1);
    	    table.setSpacing(0);
    	    table.setWidths(H2widths);
    	    table.setWidth(100);

    	    p = new Phrase(8, "DATOS DEL SOLICITANTE", ABlanco);
    	    cell = new Cell(p);
    	    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    	    cell.setBackgroundColor(new Color(99, 00, 00));
    	    cell.setColspan(6);
    	    table.addCell(cell);

    	    p = new Phrase(8, "Razón social: "+nombreTitular+"", A6n);
    	    cell = new Cell(p);
    	    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	    cell.setBackgroundColor(new Color(192, 192, 192));
    	    cell.setColspan(4);
    	    table.addCell(cell);
    	   
    	    p = new Phrase(8, "RFC: "+rfc+"", A6n);
    	    cell = new Cell(p);
    	    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	    cell.setBackgroundColor(new Color(192, 192, 192));
      	    cell.setColspan(2);
    	    table.addCell(cell);
    	   
    	    
    	    
	    	List<Prospecto> ProspectoLista =(List<Prospecto>)
	    	siafaManejador.findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 17 and statusActivo = 'S'  ", 
	    			idProsOper);
			
	    	
	    	String relacionParentesco = ""; 
	    	if(!ProspectoLista.isEmpty()){
		    	for (Prospecto elemento : ProspectoLista) {
		    		RefPersonales refPersonaless = (RefPersonales) getSiafaManejador().findUniqueByProperties(RefPersonales.class, "idRefPersonales = ? ", elemento.getId().getIdAccesorio());
		    		CatParentescos catParentescos = (CatParentescos) getSiafaManejador().findUniqueByProperties(CatParentescos.class, "cveParentesco = ? ", refPersonaless.getCatParentescos().getCveParentesco());
		    		relacionParentesco = catParentescos.getDescripcion();
				}	
	    	}          
    	    
    	    p = new Phrase(8, "Relación con el Titular: "+relacionParentesco+"", A6n);
    	    cell = new Cell(p);
    	    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    	    cell.setColspan(6);
    	    table.addCell(cell);
    	    
    	    return table; 
    	    
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en datosTitularRelacionAval.");
		}
    }
	
	
    public Table tablaReferenciasComercialesMoralObligadoSolidario(int inx)throws FinanMadridException{
	    try {
			Table table = new Table(4);
			int H2widths[] = {10,10,10,10};
			
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			if(inx==1){
			  p = new Phrase(8, "REFERENCIAS COMERCIALES DEL OBLIGADO SOLIDARIO", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(4);
			  cell.setBackgroundColor(new Color(99, 33, 33));
			  table.addCell(cell);
	    	}
			  p = new Phrase(8, "Referencia "+inx+". Nombre o Razón Social ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Relación Comercial ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Años de conocerlo ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Teléfono (incluir lada) ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8,"\n" , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			
			  p = new Phrase(8,"\n" , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"\n" , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"\n" , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);

			  p = new Phrase(8, "Domicilio (Calle, No. Exterior, No. Interior) ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Colonia		 ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "\n", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "\n", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			
			p = new Phrase(8, "Codigo Postal", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
			p = new Phrase(8, "Delagación o Municipio", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
			p = new Phrase(8, "Estado", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
		  p = new Phrase(8,"\n" , A6n);
		  cell = new Cell(p);
		  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		  cell.setColspan(1);
		  table.addCell(cell);
		  
		  p = new Phrase(8,"\n" , A6n);
		  cell = new Cell(p);
		  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		  cell.setColspan(2);
		  table.addCell(cell);
		
		  p = new Phrase(8,"\n" , A6n);
		  cell = new Cell(p);
		  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		  cell.setColspan(1);
		  table.addCell(cell);
		      
	        return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasComercialesMoralObligadoSolidario.");
		}

    }
    
    
    
    public Table tablaReferenciasComercialesMoralTitulo()throws FinanMadridException{
    	try {
			Table table = new Table(4);
			int H2widths[] = {10,10,10,10};
			
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
		    p = new Phrase(8, "REFERENCIAS COMERCIALES DEL OBLIGADO SOLIDARIO", ABlanco);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(4);
		    cell.setBackgroundColor(new Color(99, 33, 33));
		    table.addCell(cell);
		    
			p = new Phrase(8, " No hay referncias comerciales del obligado solidario ", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
			return table;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasComercialesMoralTitulo.");
		}
    }
    
    
    public Table tablaReferenciasComercialesMoral(RefComercialBean refComer, int inx)throws FinanMadridException{
	    try {
			Table table = new Table(4);
			int H2widths[] = {10,10,10,10};
			
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			if(inx==1){
			  p = new Phrase(8, "REFERENCIAS COMERCIALES", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(4);
			  cell.setBackgroundColor(new Color(99, 33, 33));
			  table.addCell(cell);
	    	}
			  p = new Phrase(8, "Referencia "+inx+". Nombre o Razón Social ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Relación Comercial ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Años de conocerlo ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Teléfono (incluir lada) ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8,refComer.getRefComer().getRazonSocial() , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			
			  p = new Phrase(8,refComer.getRefComer().getRelacion() , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,"" , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8,refComer.getTipoTel(2) , A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);

			  p = new Phrase(8, "Domicilio (Calle, No. Exterior, No. Interior) ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, "Colonia		 ", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			
			  p = new Phrase(8, refComer.getDomStatus("S").getDomicilio(), A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8, refComer.getDomStatus("S").getColDesc(), A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			
			p = new Phrase(8, "Codigo Postal", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
			p = new Phrase(8, "Delagación o Municipio", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
			p = new Phrase(8, "Estado", A6n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(192, 192, 192));
			table.addCell(cell);
			
		  p = new Phrase(8,refComer.getDomStatus("S").getCp() , A6n);
		  cell = new Cell(p);
		  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		  cell.setColspan(1);
		  table.addCell(cell);
		  
		  p = new Phrase(8,refComer.getDomStatus("S").getCdDesc() , A6n);
		  cell = new Cell(p);
		  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		  cell.setColspan(2);
		  table.addCell(cell);
		
		  p = new Phrase(8,refComer.getDomStatus("S").getEdoDesc() , A6n);
		  cell = new Cell(p);
		  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		  cell.setColspan(1);
		  table.addCell(cell);
		      
	        return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasComercialesMoral.");
		}

    }
    
	
    public Table datosEconomicosObligadoSolidario(MoralBean person)throws FinanMadridException{
    	
    	try {
			
  	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	
    	  p = new Phrase(8, "DATOS ECONÓMICOS DEL OBLIGADO SOLIDARIO", ABlanco);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setBackgroundColor(new Color(99, 00, 00));
  	      cell.setColspan(6);
  	      table.addCell(cell);
  	      p = new Phrase(8, "Ingresos Mensuales", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(2);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      table.addCell(cell);

  	      p = new Phrase(8, "Concepto", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(2);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      table.addCell(cell);

  	      p = new Phrase(8, "Egresos Mensuales", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(2);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      table.addCell(cell);

  	      p = new Phrase(8, "Ingresos Fijos "+""+"\nIngresos Variables "+""+"\nOtros ingresos "+""+""+"\nTotal de Ingresos "+""+" ", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setColspan(2);
  	      table.addCell(cell);

  	      p = new Phrase(8, ""+""+"\n"+""+"\n  "+""+"\n"+""+"\n"+"", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setColspan(2);
  	      table.addCell(cell);

  	      p = new Phrase(8, "Egresos Fijos "+""+"\nEgresos Variables "+""+"\nRenta / Hipoteca "+""+"\nTotal de Egresos "+""+" ", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setColspan(2);
  	      table.addCell(cell);
  	      p = new Phrase(8, "Vehiculo Propio: "+"", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setColspan(3);
  	      table.addCell(cell);
  	      
  	      p = new Phrase(8, "Valor del Patrimonio: "+"", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setColspan(3);
  	      table.addCell(cell);
  	      
    	  return table;	
    		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en datosEconomicosObligadoSolidario.");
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
  		      
  		      p = new Phrase(8, "RECA: "+reca, A6n);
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
    
    
    public Table tituloDatosPersonalesTitular()throws FinanMadridException{
        try {
          Table table = new Table(1);
          int H2widths[] = {100};
          Cell cell;
          Phrase p;
          table.setPadding(1);
          table.setSpacing(0);
          table.setBorder(0);
          table.setWidths(H2widths);
          table.setWidth(100);
          
          p = new Phrase(10, "DATOS GENERALES DEL SOLICITANTE", ABlanco);
          cell = new Cell(p);
          cell.setHorizontalAlignment(Element.ALIGN_CENTER);
          cell.setBackgroundColor(new Color(99, 00, 00));
          table.addCell(cell);
          return table;
        
    	} catch (Exception e) {
    		e.printStackTrace();
    		throw new FinanMadridException(e, "error.general", "Error en tituloDatosPersonalesTitular.");
    	}
      }
    
    
    public Table tituloDatosPersonalesAval()throws FinanMadridException{
        try {
          Table table = new Table(1);
          int H2widths[] = {100};
          Cell cell;
          Phrase p;
          table.setPadding(1);
          table.setSpacing(0);
          table.setBorder(0);
          table.setWidths(H2widths);
          table.setWidth(100);
          
          p = new Phrase(10, "DATOS GENERALES DEL SOLICITANTE AVAL", ABlanco);
          cell = new Cell(p);
          cell.setHorizontalAlignment(Element.ALIGN_CENTER);
          cell.setBackgroundColor(new Color(99, 00, 00));
          table.addCell(cell);
          return table;
        
    	} catch (Exception e) {
    		e.printStackTrace();
    		throw new FinanMadridException(e, "error.general", "Error en tituloDatosPersonalesTitular.");
    	}
      }
    
    
	private String obtenerNuevoOusado(Long idProsOper)throws FinanMadridException{
		try {
			String vehiculoUsado = "";
			if(idProsOper!= null){
				VwProsVehiculoCotizacion vwProVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
				if(vwProVehiculoCotizacion!= null){
					Vehiculos vehiculos = (Vehiculos) getSiafaManejador().findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProVehiculoCotizacion.getVehiculos().getIdVehiculo());
					if(VehiculoUsadoNuevo.USADO.getDescripcion().equals(vehiculos.getUsado())){
						vehiculoUsado = "Nuevo ( ) Seminuevo(X)";
					}else if(VehiculoUsadoNuevo.NUEVO.getDescripcion().equals(vehiculos.getUsado())){
						vehiculoUsado = "Nuevo (X) Seminuevo( )";
					}
				}
			}
			return vehiculoUsado;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerNuevoOusado.");
		}
		
	}

		public void obtenerSolicitudInvalda(HttpServletRequest req, Document document)throws FinanMadridException{
			try {
				document.newPage();
				document.add(tablaSinCotizacion());
				
	          } catch (Exception e) {
	                e.printStackTrace();
	                throw new FinanMadridException(e, "error.general", "Error al generar soliciyud en obtenerSolicitudInvalda.");
	          }
		}
	
	   public Table tablaSinCotizacion()throws FinanMadridException {
	          try {
	                Table table = new Table(6);
	                int H2widths[] = {16,16,16,16,16,16};
	                Cell cell;
	                Phrase p;
	                table.setPadding(1);
	                table.setSpacing(0);
	                table.setWidths(H2widths);
	                table.setWidth(100);
	                
	                  p = new Phrase(8, "La solicitud no se puede generar si no cuenta con Cotización", ABlanco);
	                  cell = new Cell(p);
	                  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	                  cell.setBackgroundColor(new Color(99, 00, 00));
	                  cell.setColspan(6);
	                  table.addCell(cell);
	                  
	                  return table;
	                  
	          } catch (Exception e) {
	                e.printStackTrace();
	                throw new FinanMadridException(e, "error.general", "Error al generar solicitud en tablaSinCotizacion .");
	          }
	     }
	      
	      
	   public Table tablaDatOperacionMorales(OperaBean operaBean,String nombreTitular, Long tipoPersona, PersonaBean personaBean,MoralBean moral )throws FinanMadridException{
		    try 
		    {
		    	Table table = new Table(5);
		    	int H2widths[] = {10,10,10,10,10};

		    	Cell cell;
		    	Phrase p;
		    	table.setPadding(1);
		    	table.setSpacing(0);
		    	table.setWidths(H2widths);
		    	table.setWidth(100);
		    	//-------------------------------
		    	p = new Phrase(8, "Datos de la operación del Vehículo", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(99, 00, 00));
		    	cell.setColspan(5);
		    	table.addCell(cell);
		    	//------------------------
		    	String nombreProveedor = "";
		    	VwProspectoProveedor vwProspectoProveedor =(VwProspectoProveedor)getSiafaManejador().findUniqueByProperties(VwProspectoProveedor.class, "id.prospectoOperaciones.idProsOper = ? and id.catOpcionesAccesorios.idOpcionAccesorio = 1 ", operaBean.getProsOper().getProsOper().getIdProsOper());
		    	if(vwProspectoProveedor!=null){
		    		if(vwProspectoProveedor.getCatProveedores()!=null){
		    			CatProveedores catProveedores =(CatProveedores)getSiafaManejador().findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", vwProspectoProveedor.getCatProveedores().getIdProveedor());
		    			nombreProveedor=catProveedores.getNombre();
		    		}
		    	}
		    	p = new Phrase(8, "Proveedor: "+nombreProveedor, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);
		    	String vendedor = "";
		    	VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaBean.getProsOper().getProsOper().getIdProsOper());
		    	Cotizaciones cotizaciones = null;
		    	if(vwProsVehiculoCotizacion !=null){
		    		cotizaciones =(Cotizaciones)getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		    		vendedor =cotizaciones.getVendedor();
		    	}
		    	if(vendedor == null){
		    		vendedor = "";
		    	}
		      
		    	p = new Phrase(8, "Vendedor: "+vendedor, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);

		    	/////////////////////////
		    	
		    	
		    	p = new Phrase(8, "Marca: "+operaBean.getVehi().getMarca()+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Submarca: "+operaBean.getVehi().getModelo()+"     "+obtenerNuevoOusado(operaBean.getProsOper().getProsOper().getIdProsOper())+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Modelo (año): "+operaBean.getVehi().getAnio()+" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	/////////////////////////

		    	p = new Phrase(8, "Precio de Venta", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setBackgroundColor(new Color(192, 192, 192));
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Tarifa", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setBackgroundColor(new Color(192, 192, 192));
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Enganche", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(192, 192, 192));
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Plazo (meses)", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(192, 192, 192));
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "I.V.A.", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(192, 192, 192));
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, Parser.toMoneda(operaBean.getCot().getCot().getValorVehiculo())+"             ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, ""+((operaBean.getCot().getCot().getCondicionesTarifa()==null)?0.0:operaBean.getCot().getCot().getCondicionesTarifa().getTasaBase()), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, operaBean.getCot().getEnganchePer()+"% "+Parser.toMoneda(operaBean.getCot().getCot().getEnganche())+"", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, operaBean.getCot().getPlazo()+"", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, operaBean.getCot().getCot().getCatIva().getValor()*100+" %", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	/////////////////////////////////////////////////////////
		    	/*VERIFICAR SI SE METEN TODOS LOS ACESORIOS MPM*/
		    	AccesoriosFinanciadosSqlFilter filter = new AccesoriosFinanciadosSqlFilter(operaBean.getProsOper().getProsOper().getIdProsOper());
		    	filter.setUniqueOperation(UniqueOperation.single());
		    	SqlAccesorios accesorios = (SqlAccesorios) getFilterService().getUniqueResultBySqlFilter(filter);
		    	Double totalAcccesorios = 0.0;
		    	if(accesorios !=null){
		    		totalAcccesorios=accesorios.getAccesorios()+accesorios.getGarantiaExtendida()+accesorios.getLocalizador()+accesorios.getSeguroVida()+accesorios.getSeguroAuto();
		    	}

		    	Iterator it = operaBean.getCot().getCot().getResidenciaMovtosCotizacions().iterator();
		    	String financiadoSeguroAuto = "Si ( ) No ( )";
		    	String financiadoLocalizador = "Si ( ) No ( )";
		    	String financiadoOtros = "Si ( ) No ( )";
		    	String financiadoAccesorios = "Si ( ) No ( )";
		    	String financiadoSeguroVida = "Si ( ) No ( )";
		    	String financiadoGarantiaExt = "Si ( ) No ( )";
		    	String financiadoBeneficia = "Si ( ) No ( )";
		    	String financiadoEstetica = "Si ( ) No ( )";
		    	
		    	while (it.hasNext()){
		    		ResidenciaMovtosCotizacion rmv = (ResidenciaMovtosCotizacion) it.next();
		    		
		    		if(rmv.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
		    			if(rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Seguro de vida")){
		    				financiadoSeguroVida = "Si (X) No ( )";
		    			}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Seguro de auto")){
		    				financiadoSeguroAuto = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Comision apertura")){
			    			financiadoOtros = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Localizador")){
			    			financiadoLocalizador = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Garantia extendida")){
			    			financiadoGarantiaExt = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Accesorios")){
			    			financiadoAccesorios = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Seguro Especial")){
			    			financiadoSeguroAuto = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Asistencia Integral")){
			    			financiadoBeneficia = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Garantia Estetica")){
			    			financiadoEstetica = "Si (X) No ( )";
			    		}
		    			
		    		}else{
		    			if(rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Seguro de vida")){
		    				financiadoSeguroVida = "Si ( ) No (X)";
		    			}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Seguro de auto")){
		    				financiadoSeguroAuto = "Si ( ) No (X)";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Comision apertura")){
			    			financiadoOtros = "Si ( ) No (X)";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Localizador")){
			    			financiadoLocalizador = "Si ( ) No (X)";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Garantia extendida")){
			    			financiadoGarantiaExt = "Si ( ) No (X)";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Accesorios")){
			    			financiadoAccesorios = "Si ( ) No (X)";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Seguro Especial")){
			    			financiadoSeguroAuto = "Si ( ) No (X)";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Asistencia Integral")){
			    			financiadoBeneficia = "Si (X) No ( )";
			    		}else if (rmv.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion().equals("Garantia Estetica")){
			    			financiadoEstetica = "Si (X) No ( )";
			    		}
		    		}
		    		
		    	}
		    	/////////////////////////
		    	p = new Phrase(8, "OTROS CONCEPTOS A FINANCIAR", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(99, 00, 00));
		    	cell.setColspan(5);
		    	table.addCell(cell);
		    	/////////////////////////
		    	p = new Phrase(8, accesorios.getSeguroAuto()==0.0?"Seguro de auto: "+Parser.toMoneda(accesorios.getSeguroEspecial()):"Seguro de auto: "+Parser.toMoneda(accesorios.getSeguroAuto()), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);

		    	Double seguroAuto = 0.0;
		    	Double seguroExterno = 0.0;
		        VwProsVehiculoCotizacion vw =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaBean.getProsOper().getProsOper().getIdProsOper());
			    ResidenciaMovtosCotizacion residenciaMovtosCotizacionA =(ResidenciaMovtosCotizacion)getSiafaManejador().findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio in (3) and  catFormaLiquidacion.idFormaLiquidacion = 1 and id.cotizaciones.idCotizacion = ?  ", vw.getCotizaciones().getIdCotizacion());
			    if(residenciaMovtosCotizacionA!=null){
				    if(residenciaMovtosCotizacionA.getMonto()!=null){
				    	seguroAuto = residenciaMovtosCotizacionA.getMonto();
				    	financiadoSeguroAuto = "Si (X) No ( )";
				    }
			    }
			    ResidenciaMovtosCotizacion residenciaMovtosCotizacionB =(ResidenciaMovtosCotizacion)getSiafaManejador().findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio in (8) and  catFormaLiquidacion.idFormaLiquidacion = 1 and id.cotizaciones.idCotizacion = ?  ", vw.getCotizaciones().getIdCotizacion());
			    if(residenciaMovtosCotizacionB!=null){
				    if(residenciaMovtosCotizacionB.getMonto()!=null){
				    	seguroExterno = residenciaMovtosCotizacionB.getMonto();
				    	financiadoSeguroAuto = "Si (X) No ( )";
				    }
			    }
		    	Double seguroAutoNoFinanciado = 0.0;
		    	Double seguroExternoNoFinanciado = 0.0;
		        VwProsVehiculoCotizacion vwNoFinanciado =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaBean.getProsOper().getProsOper().getIdProsOper());
			    ResidenciaMovtosCotizacion residenciaMovtosCotizacionANoFinanciado =(ResidenciaMovtosCotizacion)getSiafaManejador().findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio in (3) and  catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ?  ", vwNoFinanciado.getCotizaciones().getIdCotizacion());
			    if(residenciaMovtosCotizacionANoFinanciado!=null){
				    if(residenciaMovtosCotizacionANoFinanciado.getMonto()!=null){
				    	seguroAutoNoFinanciado = residenciaMovtosCotizacionANoFinanciado.getMonto();
				    	financiadoSeguroAuto = "Si ( ) No (X)";
				    }
		        }
			    ResidenciaMovtosCotizacion residenciaMovtosCotizacionBNoFinanciado =(ResidenciaMovtosCotizacion)getSiafaManejador().findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio in (8) and  catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ?  ", vwNoFinanciado.getCotizaciones().getIdCotizacion());
			    if(residenciaMovtosCotizacionBNoFinanciado!=null){
				    if(residenciaMovtosCotizacionBNoFinanciado.getMonto()!=null){
				    	seguroExternoNoFinanciado = residenciaMovtosCotizacionBNoFinanciado.getMonto();
				    	financiadoSeguroAuto = "Si ( ) No (X)";
				    }
			    }
		    	
		    	
		    	
		    	p = new Phrase(8, "Financiado: "+financiadoSeguroAuto, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Localizador: "+Parser.toMoneda(accesorios.getLocalizador()), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Financiado: "+financiadoLocalizador, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	
		    	//////////////////////
		    	p = new Phrase(8, "Comisión por Apertura: "+Parser.toMoneda(accesorios.getComisionApertura() + accesorios.getIvaComisionApertura()), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Financiado: "+financiadoOtros, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Accesorios: "+Parser.toMoneda(accesorios.getAccesorios()), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Financiado: "+financiadoAccesorios, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	/////////////////////
		    	p = new Phrase(8, "Otros: "+Parser.toMoneda(accesorios.getAsistenciaIntegral()+accesorios.getGarantiaEstetica()
		    			+accesorios.getPlusKey()+accesorios.getCeroDeducible()+accesorios.getLlantaRin()+accesorios.getAsistenciaFuneraria()
		    			+accesorios.getCarCover()
		    			), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Financiado: "+financiadoSeguroVida, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	p = new Phrase(8, "Garantía Extendida: "+Parser.toMoneda(accesorios.getGarantiaExtendida()), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Financiado: "+financiadoGarantiaExt, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(1);
		    	table.addCell(cell);
		    	
		    	Double totalFinanciar =
		    		operaBean.getCot().getCot().getValorVehiculo() - operaBean.getCot().getCot().getEnganche() + 
		    		accesorios.getAccesorios() + 
		    		accesorios.getGarantiaExtendida() + 
		    		accesorios.getLocalizador() + seguroAuto + seguroExterno + 
		    		accesorios.getSeguroVida() + 
		    		accesorios.getComisionApertura()+ 
		    		accesorios.getIvaComisionApertura();
   				totalFinanciar = totalFinanciar +accesorios.getAsistenciaIntegral()+accesorios.getGarantiaEstetica()
   						+accesorios.getPlusKey()+accesorios.getCeroDeducible()+accesorios.getLlantaRin()+ accesorios.getAsistenciaFuneraria()
   						+accesorios.getCarCover(); 

   				Double totalFinanciarNO =
   					operaBean.getCot().getCot().getValorVehiculo() - operaBean.getCot().getCot().getEnganche() + 
   					accesorios.getAccesorios() + 
   					accesorios.getGarantiaExtendida() + 
   					accesorios.getLocalizador() + 
   					accesorios.getSeguroVida() + 
   					accesorios.getComisionApertura()+ 
   					accesorios.getIvaComisionApertura();
	       		totalFinanciarNO = totalFinanciarNO +accesorios.getAsistenciaIntegral()+accesorios.getGarantiaEstetica()
	       				+accesorios.getPlusKey()+accesorios.getCeroDeducible()+accesorios.getLlantaRin()+ accesorios.getAsistenciaFuneraria()+accesorios.getCarCover();  
	       		
		    	if(financiadoSeguroAuto.equals("Si (X) No ( )")){
		    		p = new Phrase(8, "Total a financiar: "+Parser.toMoneda(totalFinanciar), A6n);
		    		cell = new Cell(p);
		    		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    		cell.setColspan(2);
		    		table.addCell(cell);    		
		    	}
		    	
		    	////////////////////////
		    	else if(financiadoSeguroAuto.equals("Si ( ) No (X)")){

			    	p = new Phrase(8, "Total a financiar: "+Parser.toMoneda(totalFinanciarNO), A6n);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    	cell.setColspan(3);
			    	table.addCell(cell);	

		    	}else if(financiadoSeguroAuto.equals("Si ( ) No ( )")){
			    	p = new Phrase(8, "Total a financiar: "+Parser.toMoneda(totalFinanciarNO), A6n);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    	cell.setColspan(3);
			    	table.addCell(cell);	
		    		
		    	}
		    		
		    	p = new Phrase(8, "Mensualidades con intereses: "+operaBean.getCot().getMensualidad(), A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(3);
		    	table.addCell(cell);


		    	p = new Phrase(8, "DATOS DE DOMICILIACIÓN", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setBackgroundColor(new Color(99, 00, 00));
		    	cell.setColspan(5);
		    	table.addCell(cell);
		    	//--------------------
		    	//--------------------
		    	//--------------------
		    	//--------------------
		    	p = new Phrase(8, "Banco:", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(3);
		    	table.addCell(cell);

		    	p = new Phrase(8, "Cuenta Clabe:", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(2);
		    	table.addCell(cell);

		    	String nombreBancoDomi = "";
		    	String numeroCuentaDomi = "";

		    	if(operaBean.getCot() != null){
		    		if(operaBean.getCot().getBanco() != null){
		    			if(operaBean.getCot().getCot() != null){
		    				if(operaBean.getCot().getCot().getNumCuenta() != null){
		    					nombreBancoDomi   = operaBean.getCot().getBanco();
		    					numeroCuentaDomi  = operaBean.getCot().getCot().getNumCuenta();

		    				}}}}
		    	p = new Phrase(8,nombreBancoDomi+"" , A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(3);
		    	table.addCell(cell);

		    	p = new Phrase(8, numeroCuentaDomi , A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(2);
		    	table.addCell(cell);

		    	//---------
		    	p = new Phrase(8, "DECLARACIONES DEL SOLICITANTE", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(5);
		    	cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);

		    	//	      AmortizacionManejador handler = new AmortizacionManejador();
		    	//CatManejador catManejador  = new CatManejador();
		    	double cat= 0.0;
		    	String catCadena = "";
		    	//	      Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", operaBean.getProsOper().getProsOper().getIdProsOper());
		    	if(cotizaciones != null && cotizaciones.getCat() != null) {
		    		cat = cotizaciones.getCat();	    	  
		    	}

		    	Long idPoliza = null;
		    	if (vwProsVehiculoCotizacion.getProspectoOperaciones().getFmatfTCatTipoPoliza() != null){
		    		idPoliza = vwProsVehiculoCotizacion.getProspectoOperaciones().getFmatfTCatTipoPoliza().getIdTipoPoliza();
		    	}

		    	if (cat == 0) {
		    		
		    		
					String tipoPoliza = "";
					Double importeSeguroVida = 0.0;
					Double importeSeguroAuto = 0.0;
					boolean seguroExternoA = false;
					boolean seguroGratis = false;
					
					List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) siafaManejador.findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",operaBean.getProsOper().getProsOper().getIdProsOper());
					if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
						for (VwProsAccesoriosFinanciados element_ : vwProsAccesoriosFinanciadosLista) {
								importeSeguroVida = element_.getSeguroVida();
								importeSeguroAuto = element_.getSeguroAuto();
								
								Double seguroExternoMonto = element_.getOtrosGastos();
								if(seguroExternoMonto > 0.0){
									seguroExternoA = true;
								}else{
									seguroExternoA = false;
								}
								
						}
					}
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", operaBean.getProsOper().getProsOper().getIdProsOper());
					FmatfTCatTipoPoliza fmatfTCatTipoPoliza = (FmatfTCatTipoPoliza) siafaManejador.findUniqueByProperties(FmatfTCatTipoPoliza.class, "idTipoPoliza = ? ", prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());
					tipoPoliza = fmatfTCatTipoPoliza.getDescripcion();
					
					if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
						seguroGratis = true;
					}else{
						seguroGratis = false;
					}
		    		
					
					boolean seguroContado = false;
					VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",operaBean.getProsOper().getProsOper().getIdProsOper());
					List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());

					if(!residenciaMovtosCotizacionList.isEmpty()){
						seguroContado = true;
					}else{
						seguroContado = false;
					}
					
//		    		cat = catManejador.mkCatOp(idPoliza, vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(), new Date());
					FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaBean.getProsOper().getProsOper().getIdProsOper());
					if(reestructuradosActualizar != null){
		
			    		cat = catManejador.mkCatOpGenerico(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(), new Date(),reestructuradosActualizar,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExternoA,seguroGratis,seguroContado);
			    		cat = FormatNumber.porcentaje(cat, 1);
					}else{
			    		cat = catManejador.mkCatOpGenerico(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(), new Date(),null,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExternoA,seguroGratis,seguroContado);
			    		cat = FormatNumber.porcentaje(cat, 1);
						
					}
		    	}

		    	catCadena = cat+"%";
		    	//---------
		    	p = new Phrase(8, "1.  Declaro bajo protesta de decir verdad, reconociendo información y documentacion que he proporcionado a "+Mensajes.messages.getMessage("general.razon.social")+", " +
		    			"			integramente firmada relacionada con el otorgamiento de este crédito, es veráz, exacta y fiel, reflejando fehacientemente mi situación " +
		    			"financiera, económica, contable, legal y administrativa y que conozco el alcance y contenido legal del artículo 98 de la Ley General de Organizaciones y " +
		    			"Actividades Auxiliares de Crédito, relativo a las penas en las que incurren quienes proporcionan información falsa, de cualquier tipo, para obtener " +
		    			"financiamientos de entidades del Sistema Financiero Mexicano.\n" +
		    			"2.  Acepto expresamente que "+Mensajes.messages.getMessage("general.razon.social")+", no contrae ninguna obligación derivada de la entrega y recepción de ésta solicitud, y lo autorizo " +
		    			"para que la conserve independientemente de la resolución final que adopte respecto del crédito solicitado.\n" +
		    			"3. En caso de cambio de domicilio para notificaciones, me comprometo a informar a "+Mensajes.messages.getMessage("general.razon.social")+" en un término de cinco días hábiles contados a partir" +
		    			" de la fecha de dicho cambio, en el entendido de que de no hacerlo así, las notificaciones que se realicen en el domicilio señalado en este documento " +
		    			"serán plenamente validas.\n" +
		    			"4. Manifiesto que la información y/o documentos de identificación otorgados en copia fotostática son verídicos y autorizo a "+Mensajes.messages.getMessage("general.razon.social")+" a " +
		    			"que corrobore lo anterior de estimarlo conveniente.\n" +
		    			"5.  Autorizo expresamente "+Mensajes.messages.getMessage("general.razon.social")+", a que comparta mi información y/o datos y/o documentos con cualquiera de las entidades que formen " +
		    			"parte directa o indirectamente de "+Mensajes.messages.getMessage("general.razon.social")+" y/o aquellas respecto de las cuales dichas entidades sean de manera directa o indirecta accionistas " +
		    			"mayoritarios, para efectos de contratar, en su caso, cualquier producto o servicio financiero con alguna de dichas entidades o con motivo de la relación que se " +
		    			"mantiene o se llegue a mantener con las mismas, la autorización que se otorga no implica la aceptación para que esta información, datos y documentación se utilice " +
		    			"por terceros distintos de las entidades antes mencionadas. Acepto que he leído y conozco el aviso de privacidad.\n" +

		      		""+
		      		" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(5);
		    	table.addCell(cell);
		    	
		    	
		    	p = new Phrase(8, "Estimado cliente con base en lo dispuesto por la Ley Federal de Protección de Datos " +
		    			"Personales en Posesión de Particulares, "+Mensajes.messages.getMessage("general.razon.social")+", hace de su conocimiento que los " +
		    			"Datos Personales y/o Datos Sensibles, que usted proporcione para la contratación de servicios financieros, " +
		    			"serán tratados para fines de identificación, operación, administración, estadísticos y de comercialización, y " +
		    			"estarán debidamente resguardados. Para mayor información favor de consultar nuestro Aviso de Privacidad de Datos " +
		    			"Personales, publicado en la página de Internet www.finanmadrid.com.mx" +
		    			" ", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(5);
		    	table.addCell(cell);

		    	if(tipoPersona.equals(1L)){
		    		p = new Phrase(8, "Nombre completo del solicitante", ABlanco);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	cell.setColspan(3);
			    	cell.setBackgroundColor(new Color(99, 00, 00));
			    	table.addCell(cell);
		    	}else{
		    		p = new Phrase(8, "Nombre del apoderado legal", ABlanco);
			    	cell = new Cell(p);
			    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	cell.setColspan(3);
			    	cell.setBackgroundColor(new Color(99, 00, 00));
			    	table.addCell(cell);
		    	}
		    	
		    	

		    	p = new Phrase(8, "Firma", ABlanco);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(2);
		    	cell.setBackgroundColor(new Color(99, 00, 00));
		    	table.addCell(cell);

		    	p = new Phrase(8, nombreTitular, A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    	cell.setColspan(3);
		    	table.addCell(cell);

		    	p = new Phrase(8, "\n\n\n", A6n);
		    	cell = new Cell(p);
		    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    	cell.setColspan(2);
		    	table.addCell(cell);
		    	return table;

		    } catch (Exception e) {
		    	e.printStackTrace();
		    	throw new FinanMadridException(e, "error.general", "Error en tablaDatOperacion.");
		    }
		}
	   
	   
	   
	   
	   


	   public Table tablaDatosPersonalesAval(Long idProsOper, Long idPersona,
	   		String Nombre,
	   		String Paterno,
	   		String Materno,
	   		String Genero,
	   		String FechaNacimiento,
	   		String Edad,
	   		String Nacionalidad,
	   		String Nacionalidad2,
	   		String Estado,
	   		String Curp,
	   		String Rfc,
	   		String Efirma,
	   		String Tipo,
	   		String Estado_civil,
	   		String Num_ident_fiscal,
	   		String Pais_asignado,
	   		String Num_pasaporte,
	   		String Fecha_vencimi_pasap,
	   		String Residencia_en_pais,
	   		String Tipo_residencia,
	   		String Anios_residencia_extran,
	   		String Documento_migratorio,
	   		String Numero_docum_migratorio,
	   		String Fecha_vencimi_forma_mig,
	   		String Tipo_calle,
	   		String Numero_ext,
	   		String Numero_int,
	   		String Colonia,
	   		String Ciudad,
	   		String Estado2,
	   		String Cp,
	   		String Anios_residencia,
	   		String Tipo_domicilio,
	   		String Telefono_titular_casa,
	   		String Telefono_titular_celular,
	   		String Correo,
	   		String Tipo_calle_ante,
	   		String Numero_ext_ante,
	   		String Numero_int_ante,
	   		String Colonia_ante,
	   		String Ciudad_ante,
	   		String Estado_ante,
	   		String Cp_ante,
	   		String Pais

	   			

	   )throws FinanMadridException{
	         try {
	           Table table = new Table(6);
	           int H2widths[] = {5, 5, 5, 5, 5, 5};

	           Cell cell;
	           Phrase p;
	           table.setPadding(1);
	           table.setSpacing(0);
	           table.setWidths(H2widths);
	           table.setWidth(100);
	           ///////////////////////////////////////////////
	   			p = new Phrase(8, "Nombre (s)*",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Apellido Paterno*",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Apellido Materno",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        //////////////////////////////////////////////////
	   	        
	   	        p = new Phrase(8, Nombre, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);

	   	        p = new Phrase(8, Paterno, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Materno, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        

	   	        /////////////////////////////////////////////////
	   	        p = new Phrase(8, "Genero*",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "Fecha de Nacimiento*", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "EDAD*", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "Pais de Nacimiento",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        
	   			p = new Phrase(8,Genero , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, FechaNacimiento+"", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8,Edad+"" , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        table.addCell(cell);
	   	        
	   	        
	   			p = new Phrase(8, Nacionalidad, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        table.addCell(cell);
	   	        
	   	        ////////////////////////////////////////////////////////
	   	        
	   	        p = new Phrase(8, "Nacionalidad", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "Entidad Federativa  o Equivalente de Nacimiento*", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "CURP", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   			p = new Phrase(8, Nacionalidad2, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Estado2, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8,Curp , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        
	   	        //////////////////////////////////////////
	   	        
	   	        p = new Phrase(8, "RFC con Homoclave", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "e.firma (antes FIEL)", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Identificación Oficial Presentada", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        
	   	        p = new Phrase(8, Rfc , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Efirma , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Tipo , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        /////////////////////////////////////////////////////////////////////////////
	   	        
	   	        p = new Phrase(8, "Estado Civil/Régimen Matrimonial ", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(6);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Estado_civil, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(6);
	   	        table.addCell(cell);
	   	        
	   	        ////////////////////////////////////////
	   	  	    p = new Phrase(8, "TRATANDOSE DE SOLICITANTE EXTRANJERO",ABlanco);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	   	        cell.setColspan(6);
	   	        cell.setBackgroundColor(new Color(99, 00, 00));
	   	        table.addCell(cell);
	   	        
	   	        
	   	        p = new Phrase(8, "No. de Identificación Fiscal", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "País o Países que lo Asignaron", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "No. de Pasaporte", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Fecha de Vencimiento de Pasaporte", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Num_ident_fiscal , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);

	   	        p = new Phrase(8, Pais_asignado , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);

	   	        p = new Phrase(8, Num_pasaporte, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        table.addCell(cell);

	   	        p = new Phrase(8, Fecha_vencimi_pasap+"" , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        table.addCell(cell);

	   	        ////////////////////////////////////////
	   	        p = new Phrase(8, "¿Cuenta con Residencia en el País?", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "Si Cuenta con Residencia ¿Qué Tipo?", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Años de Residencia en el País", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Residencia_en_pais , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);

	   	        p = new Phrase(8, Tipo_residencia , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);

	   	        p = new Phrase(8, Anios_residencia_extran+"" , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        ////////////////////////////////////////

	   	        p = new Phrase(8, "Documento de Calidad Migratoria Presentado", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "No.  de Documento de Calidad Migratoria", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Fecha de Vencimiento o Expedición (sólo aplicable a Forma Migratoria No Inmigrante)", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        
	   	        p = new Phrase(8, Documento_migratorio , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Numero_docum_migratorio , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Fecha_vencimi_forma_mig+"" , A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        
	   	        ////////////////////////////////////////
	   	  	    
	   	        p = new Phrase(8, "DOMICILIO ACTUAL DEL SOLICITANTE",ABlanco);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	   	        cell.setColspan(6);
	   	        cell.setBackgroundColor(new Color(99, 00, 00));
	   	        table.addCell(cell);
	   	        ////////////////////////////////////////

	   	        
	   	  	    p = new Phrase(8, "Calle, Avenida o Vía",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	                	
	   	  	    p = new Phrase(8, "No. Exterior",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	  	    p = new Phrase(8, "No. Interior",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	                	
	   	        p = new Phrase(8, Tipo_calle, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Numero_ext+"", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Numero_int, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        ////////////////////////////////////////

	   	        p = new Phrase(8, "Colonia o Urbanización o Equivalente", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	  	    p = new Phrase(8, "Delegación o Municipio o Equivalente",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	  	    p = new Phrase(8, "Entidad Federativa o Equivalente",A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);        
	   	                
	   	        p = new Phrase(8, Colonia, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Ciudad, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Estado, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        ///////////////////////////////////////
	   	        p = new Phrase(8, "C.P.*", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, "País", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Tiempo de Residencia ", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, "Tipo de Vivienda ", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        
	   	        
	   	        p = new Phrase(8, Cp, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);

	   	        
	   	        p = new Phrase(8, "MÉXICO", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Anios_residencia, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        table.addCell(cell);
	   	        
	   	        p = new Phrase(8, Tipo_domicilio, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(1);
	   	        table.addCell(cell);
	   	        
	   	        
	   	        

	   	        p = new Phrase(8, "Teléfono Domicilio Particular ", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);
	   	        

	   	        p = new Phrase(8, "Teléfono Móvil / Celular * ", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);


	   	        p = new Phrase(8, "Correo Electrónico Personal* ", A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        cell.setBackgroundColor(new Color(192, 192, 192));
	   	        table.addCell(cell);

	   	        p = new Phrase(8, Telefono_titular_casa, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        
	   	        p = new Phrase(8, Telefono_titular_celular, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        
	   	        p = new Phrase(8, Correo, A6n);
	   	        cell = new Cell(p);
	   	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	   	        cell.setColspan(2);
	   	        table.addCell(cell);
	   	        
	   	        ///////////////////////////////////////
	   	    
	           return table;
	     	} catch (Exception e) {
	     		e.printStackTrace();
	     		throw new FinanMadridException(e, "error.general", "Error en tablaDatosPersonalesTitular.");
	     	}

	       }
	     
	    
		public Table tablaDatosCliente(Long idProsOper,Long idPersona,
				String IdProsOper,
				String Asesor,
				String Oficina,
				String Fecha_entrada) throws FinanMadridException{ 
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
			    
			    	
				      p = new Phrase(8, "Número de Solicitud", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);

				      p = new Phrase(8, "Asesor", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);

				      p = new Phrase(8, "Oficina", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
				      
				      p = new Phrase(8, "Fecha", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);

				      p = new Phrase(8, IdProsOper+"", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				      table.addCell(cell);
				      	      
				      p = new Phrase(8, Asesor, A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				      table.addCell(cell);
				      
				      p = new Phrase(8, Oficina, A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      table.addCell(cell);
				      
				      p = new Phrase(8, ""+Fecha_entrada, A8);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      table.addCell(cell);
				
			    return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
			}
		}
		
		public Table tablaDatosClienteReestructurado(Long idProsOper,Long idPersona,
				String IdProsOper,
				String Asesor,
				String Oficina,
				String Fecha_entrada) throws FinanMadridException{ 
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
			    
			    	
				      p = new Phrase(8, "Número de Solicitud", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);

				      p = new Phrase(8, "Asesor", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);

				      p = new Phrase(8, "Oficina", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
				      
				      p = new Phrase(8, "Fecha", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);

				      p = new Phrase(8, IdProsOper+"", A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				      table.addCell(cell);
				      	      
					  CatParametros catParametros2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.NOMBRE_COBRANZA_TRAMITADOR_REESTRUCTURAS);
						
				      p = new Phrase(8, catParametros2.getValor(), A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				      table.addCell(cell);
				      
				      p = new Phrase(8, Oficina, A6n);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      table.addCell(cell);
				      
				      p = new Phrase(8, ""+Fecha_entrada, A8);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      table.addCell(cell);
				
			    return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
			}
		}
	   
	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}

	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}
   
}


