package finanmadrid.pdf;

import hildebrando.framework.util.ConversionNumeroALetra;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.Date;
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
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.autorizaciones.DatosProspectoVehiculoSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlCobranza;
import finanmadrid.persistencia.pojo.SqlDatosProspectoVehiculo;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;

public class PagareReestructuraPDF  extends SiafaAction{
	@SuppressWarnings("unused")
	private ActivaManejador activaManejador;
	ActivacionRecaService activacionRecaManejador; 
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;

	protected Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
	protected Font nomC = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD);
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	
	@SuppressWarnings({ "unused", "unchecked" })
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			
			//NUEVO
			Operaciones operacionesNuevo = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", Parser.mkLong(request.getParameter("idProsOper")));					
			FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",Parser.mkLong(request.getParameter("idProsOper")));

			if(operacionesNuevo != null){
				
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion =  (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			    VwClientesProspecto vwClientesProspecto =  (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			    			
				SqlFilter filter = new DatosProspectoVehiculoSqlFilter(operacionesNuevo.getProspectoOperaciones().getIdProsOper());
				filter.setUniqueOperation(UniqueOperation.single());
				SqlDatosProspectoVehiculo operacionCliente = (SqlDatosProspectoVehiculo) getFilterService().getUniqueResultBySqlFilter(filter);
				
				PdfWriter writer = PdfWriter.getInstance(document, baos);
				document.open();
				document.add(headerLogo());
				
				
				//VIEJO
				Operaciones operacionesViejo = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", reestructuradosActualizar.getOperaciones().getIdOper());					
				VwMontoFinanciado vwMontoFinanciadoViejo = (VwMontoFinanciado) siafaManejador.findUniqueByProperties(VwMontoFinanciado.class, "idProsOper = ? ", operacionesViejo.getProspectoOperaciones().getIdProsOper());					
				
				VwProsVehiculoCotizacion vwProsVehiculoCotizacionViejo =  (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ",operacionesViejo.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizacionesViejo =  (Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ",vwProsVehiculoCotizacionViejo.getCotizaciones().getIdCotizacion());
				

				//COMUN
				Double totalComision = (vwProsVehiculoCotizacion.getCotizaciones().getOriginalComisionInteres()==null?0.0:vwProsVehiculoCotizacion.getCotizaciones().getOriginalComisionInteres() ) + (vwProsVehiculoCotizacion.getCotizaciones().getOriginalComisionIva()==null?0.0:vwProsVehiculoCotizacion.getCotizaciones().getOriginalComisionIva());
				VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados =  (VwProsAccesoriosFinanciados) getSiafaManejador().findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",operacionesViejo.getProspectoOperaciones().getIdProsOper());
			    
			    
				Double totalMensualidadesInteres = 0.0;
				List<Amortizaciones> amortizacionL = (List<Amortizaciones>) siafaManejador .findByProperties(Amortizaciones.class, " id.operaciones.idOper = ? ",operacionesViejo.getIdOper());
				for (Amortizaciones elemento : amortizacionL) {
					totalMensualidadesInteres += (elemento.getInteres());
				}
				
				Double totalMensualidadesIva = 0.0;
				for (Amortizaciones elemento : amortizacionL) {
					totalMensualidadesIva += (elemento.getIva());
				}
				
				Double totalMensualidadesConCovid = 0.0;
				for (Amortizaciones elemento : amortizacionL) {
					totalMensualidadesConCovid += (elemento.getIva()+
							elemento.getInteres()
							+elemento.getAmortizacion()
							+(elemento.getExtra()==null?0.0:elemento.getExtra())
							+(reestructuradosActualizar.getImporteCovidInteres()==null?0.0:reestructuradosActualizar.getImporteCovidInteres())
							+(reestructuradosActualizar.getImporteCovidIva()==null?0.0:reestructuradosActualizar.getImporteCovidIva()));
				}
				
				Double importeFinanciarNuevo  = reestructuradosActualizar.getImporteFinanciado();
				Double covid = (reestructuradosActualizar.getImporteCovidInteres()==null?0.0:reestructuradosActualizar.getImporteCovidInteres())
				+(reestructuradosActualizar.getImporteCovidIva()==null?0.0:reestructuradosActualizar.getImporteCovidIva());

				Double importeFinanciarViejo  = vwMontoFinanciadoViejo.getMonto();

				SqlCobranza cobranza = consultaDetalleOperacionManejador.obtenerDatosCobranza(operacionesViejo.getIdOper());
				
				double importeInteres = (double)Parser.redondear(totalMensualidadesInteres);
			    int pesosInteres = (int)importeInteres;
			    int centsInteres = (int)(Parser.round(importeInteres - pesosInteres) * 100);
			    ConversionNumeroALetra convInteres = new ConversionNumeroALetra();

				double importeIva = (double)Parser.redondear(totalMensualidadesIva);
			    int pesosIva = (int)importeIva;
			    int centsIva = (int)(Parser.round(importeIva - pesosIva) * 100);
			    ConversionNumeroALetra convIva = new ConversionNumeroALetra();

				double importeTotal = (double)Parser.redondear((cobranza.getTotalLiquidar()==null?0.0:cobranza.getTotalLiquidar())+covid);
			    int pesosTotal = (int)importeTotal;
			    int centsTotal = (int)(Parser.round(importeTotal - pesosTotal) * 100);
			    ConversionNumeroALetra convTotal = new ConversionNumeroALetra();

				double importeInsoluto = (double)Parser.redondear(importeFinanciarNuevo);
			    int pesosInsoluto = (int)importeInsoluto;
			    int centsInsoluto = (int)(Parser.round(importeInsoluto - pesosInsoluto) * 100);
			    ConversionNumeroALetra convInsoluto = new ConversionNumeroALetra();
				
				double importeInsolutoConCovid = (double)Parser.redondear(importeFinanciarNuevo+covid);
			    int pesosInsolutoConCovid = (int)importeInsolutoConCovid;
			    int centsInsolutoConCovid = (int)(Parser.round(importeInsolutoConCovid - pesosInsolutoConCovid) * 100);
			    ConversionNumeroALetra convInsolutoConCovid = new ConversionNumeroALetra();
			    
			    double importeInsolutoViejo = (double)Parser.redondear(vwMontoFinanciadoViejo.getMonto());
			    int pesosInsolutoViejo = (int)importeInsolutoViejo;
			    int centsInsolutoViejo = (int)(Parser.round(importeInsolutoViejo - pesosInsolutoViejo) * 100);
			    ConversionNumeroALetra convInsolutoViejo = new ConversionNumeroALetra();

				//AVAL
			    String nombreAval =""; 
				   List<VwConsultaAvales> listaAvales = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class
						   , "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",
						   reestructuradosActualizar.getOperaciones().getProspectoOperaciones().getIdProsOper());
		           if(!listaAvales.isEmpty()){
		    		   for (VwConsultaAvales element : listaAvales) {
		    			   nombreAval  = element.getId().getNombre();
		    			   break;
		               }
		           } 
		        //MORAL   
				InfJuridica infJuridica = null;
				if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){ 
					Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (12) and statusActivo = 'S' ", reestructuradosActualizar.getOperaciones().getProspectoOperaciones().getIdProsOper());					
					infJuridica = (InfJuridica) siafaManejador.findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospecto.getId().getIdAccesorio());					
				}
				
				VwProspectosDomicilio domicilio = (VwProspectosDomicilio)siafaManejador.findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ? ",Parser.mkLong(request.getParameter("idProsOper")));


				
				Paragraph p1 = new Paragraph("",pagina);
				p1.add(new Phrase(10, "PAGARÉ ", pagina));
				p1.setAlignment(Element.ALIGN_CENTER);
				document.add(p1);
				
						Paragraph p2 = new Paragraph("",t7n);
						p2.add(new Phrase(10, "  " +
						" "+
						" "+
						"\n"+Parser.toMoneda(importeTotal)+" "+"("+(new String(convTotal.convertirLetras(pesosTotal)+ " PESOS " + (centsTotal==0?"00":""+centsTotal)+ "/100 MN").toUpperCase())+")" +
						" POR VALOR RECIBIDO, yo, "+vwClientesProspecto.getNombreCompletoN()+"  (en lo sucesivo, el “Suscriptor”), por medio de este pagaré prometo y me obligo a pagar incondicionalmente a la orden de FINANMADRID MÉXICO, S.A. DE C.V., SOFOM, E.R. (en lo sucesivo, el “Beneficiario”), sin necesidad de previo requerimiento en las oficinas de este último, ubicadas en Boulevard Manuel Avila Camacho No 50, Piso 4, Col. Lomas de Chapultepec, Miguel Hidalgo, Ciudad de México, CP. 11000, o en cualquier otro lugar en donde se me requiera el pago, la cantidad de "+Parser.toMoneda(importeTotal)+" "+"("+(new String(convTotal.convertirLetras(pesosTotal)+ " PESOS " + (centsTotal==0?"00":""+centsTotal) + "/100 MN").toUpperCase())+")" +", mediante "+reestructuradosActualizar.getPlazoReestructura()+" amortizaciones consecutivas a partir del "+Parser.shDate(Parser.obtenerFechaRestandoOsumandoMeses(reestructuradosActualizar.getFecha(),1))+", los días últimos calendario de cada mes, mes a mes y hasta el "+Parser.shDate(reestructuradosActualizar.getFechaVencimiento())+". " +
						" En caso de incumplimiento de una o más mensualidades, este pagaré podrá darse por vencido anticipadamente por parte de FINANMADRID MÉXICO, S.A. DE C.V., SOFOM, E.R. " +
						" El Suscriptor pagará intereses sobre la suma principal insoluta de este PAGARÉ durante cada Periodo de Intereses (según dicho término se define más adelante), pagaderos en cada Fecha de Pago de Intereses (según dicho término se define más adelante), a una tasa de interés anual igual al "+(cotizacionesViejo.getCondicionesTarifa().getTasaBase()) +"%, que se determine el primer Día Hábil (según dicho término se define más adelante) del Periodo de Intereses de que se trate (la “Tasa de Interés Ordinaria”).  " +
						" El Suscriptor además promete incondicionalmente pagar intereses moratorios sobre el monto principal insoluto de este PAGARÉ, computados desde la fecha en que hubiere incumplido en el pago del monto principal, o de los intereses de este PAGARÉ conforme a lo previsto en el mismo, y hasta la fecha en que el monto principal insoluto de este PAGARÉ sea pagado en su totalidad, sin necesidad de requerimiento o cobro previo, en el lugar previamente señalado,  a una tasa de interés anual del 60%; para calcular los intereses moratorios, la tasa anualizada de interés moratorio aplicable, se dividirá entre 360 (trescientos sesenta) y el cociente se aplicara a los saldos vencidos, resultando así el interés moratorio de cada día, que se ha obligado a pagar “EL SUSCRIPTOR”, dichos intereses moratorios se devengarán diariamente hasta la fecha en que dicha cantidad insoluta sea liquidada en su totalidad por “EL SUSCRIPTOR”.  " +
						" [Todos los intereses bajo este PAGARÉ se calcularán sobre la base de un año de 360 (trescientos sesenta) días, por el número de días naturales que integren el periodo de intereses que se trate, incluyendo el primer y el último de dichos días.][Se tomaría cada Período de Intereses como cálculo]  " +
						" Todos los pagos que deba hacer El Suscriptor conforme a este PAGARÉ, ya sea por concepto de principal, interés, o por cualquier otro concepto, serán efectuados en Pesos, sin deducciones o retenciones por concepto o a cuenta de todos y/o de cualquier impuesto, derecho, contribución, tributo, retención, deducción, carga o cualquier otra responsabilidad fiscal que grave las cantidades pagaderas bajo el presente PAGARÉ en el presente o en el futuro, a la cuenta del Beneficiario o a cualquier otra cuenta que el Beneficiario le indique, a más tardar a las 13:00 horas (hora de la Ciudad de México).  " +
						" Cuando cualquier pago que deba hacerse conforme al presente PAGARÉ venza en una fecha que no sea un Día Hábil, dicho pago se hará en el Día Hábil inmediato anterior. " +
						" Según se usan en este PAGARÉ, los términos que se señalan a continuación tendrán los siguientes significados:  " +
						" “Día Hábil” significa cualquier día del año, excepto sábados, domingos y días festivos, en los que la oficinas de los bancos en la Ciudad de México, estén autorizadas para prestar sus servicios al público para llevar a cabo operaciones bancarias.  " +
						" [“Fecha de Pago de Intereses” significa el día 01 de cada uno de los meses que ocurran durante la vigencia de este PAGARÉ.][  " +
						" “México” significa los Estados Unidos Mexicanos.  " +
						" [“Período de Intereses” significa cada período de aproximadamente un (1) mes con base en el cual se calcularán los intereses que cause la suma principal insoluta de este PAGARÉ; en la inteligencia de que (i) el primer Período de Intereses comenzará en la fecha de suscripción de este PAGARÉ y terminará en la Fecha de Pago de Intereses inmediata siguiente; (ii) cada uno de los Períodos de Intereses siguientes, comenzará el día siguiente al último día del Período de Intereses inmediato anterior y terminará en la Fecha de Pago de Intereses inmediata siguiente; y (iii) cualquier Período de Intereses que esté vigente en una fecha en que deba hacerse un pago de la suma principal de este PAGARÉ, terminará precisamente en dicha fecha.  " +
						" “Pesos” significa la moneda de curso legal en México.  " +
						" Este PAGARÉ se suscribe de conformidad con, y se rige por, las leyes de México. El Suscriptor y el tenedor de este PAGARÉ se someten expresa e irrevocablemente a la jurisdicción de los tribunales competentes de la Ciudad de México, en cualquier acción o procedimiento que surja como consecuencia de o en relación con este PAGARÉ, o para el reconocimiento o ejecución de cualquier sentencia. El Suscriptor y el tenedor de este PAGARÉ, en este acto renuncian a cualquier otra jurisdicción que pudiere corresponderles en razón de sus domicilios presentes o futuros o por cualquier otro motivo.  " +
						" El Suscriptor renuncia expresa e irrevocablemente a cualquier diligencia, demanda, protesto o notificación de cualquier clase. El Suscriptor se obliga a pagar los gastos de cobranza y honorarios razonables de abogados en caso de incumplimiento en el pago oportuno de este PAGARÉ. Para cualquier acción o procedimiento legal en relación con este PAGARÉ, El Suscriptor señala como su domicilio para oír y recibir notificaciones el que aparece bajo su firma en este PAGARE " +
						" "+
						" \nEste PAGARÉ consta de 1 página[s]. " +
						" "+Parser.shDate(new Date())+"" +
						" "+
						" \nEL SUSCRIPTOR " +
						" "+vwClientesProspecto.getNombreCompletoN()+"" +
						" Por su propio derecho. " +
						" \nRFC: "+vwClientesProspecto.getRfc()+"" +
						" \nDomicilio: "+domicilio.getId().getDomicilios().getCalle()+" "+domicilio.getId().getDomicilios().getNumeroExt()+" "+(domicilio.getId().getDomicilios().getNumeroInt()==null?"":domicilio.getId().getDomicilios().getNumeroInt())+" "+domicilio.getId().getDomicilios().getColDesc()+" "+domicilio.getId().getDomicilios().getCp()+" "+domicilio.getId().getDomicilios().getCatCiudades().getDescripcion()+" " +
						" "+
						" \nEl Aval:"+nombreAval+"" +

						"  ", t7));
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
				
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "ConvenioReestructuraPDF.");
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
	    	jpg = Image.getInstance(DataHard.ADDSERV + "logo20181001.gif");
	    	jpg.scalePercent(60);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	public Table tablaFirma() throws FinanMadridException {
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
			
			p = new Phrase("",t7);
			p.add(new Phrase( "\n\nLA ACREDITANTE"+"",t7));
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			p = new Phrase( "\n\nEL ACREDITADO"+"", t7);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			p = new Phrase( "\n\nOBLIGADO SOLIDARIO"+"", t7);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			p = new Phrase( "\n\nOBLIGADO SOLIDARIO"+"", t7);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaFirma en Anexo Buro PDF.");
		}
	}
	
	
	public Paragraph tablaNumeracionHojas()throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp =null;
			pp = new Paragraph(new Phrase("Pag 2-16 ", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}
	public Paragraph tablaNumeracionHojasCaratula(String numero)
	throws FinanMadridException {
try {
	Paragraph para = new Paragraph();
	para.add(new Phrase("", pagina));
	Paragraph pp = new Paragraph(new Phrase("Pag " + numero + "-4 ",
			pagina));
	para.setAlignment(Element.ALIGN_RIGHT);
	para.add(pp);
	return para;

} catch (Exception e) {
	e.printStackTrace();
	throw new FinanMadridException(e, "error.general",
			"Error en tablaNumeracionHojas.");
}
}

	
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}
	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}
	
}