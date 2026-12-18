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

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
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

public class ConvenioReestructuraPDF  extends SiafaAction{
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
	
	@SuppressWarnings({ "unused", "unchecked"})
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
				
				
				double importeInteres = (double)Parser.redondear(Parser.redondear(cobranza.getIvaMes(), 2));
			    int pesosInteres = (int)importeInteres;
			    int centsInteres = (int)(Parser.round(importeInteres - pesosInteres) * 100);
			    ConversionNumeroALetra convInteres = new ConversionNumeroALetra();

				double importeIva = (double)Parser.redondear(Parser.redondear(cobranza.getInteresMes(), 2));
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
						   , "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc "
						   ,reestructuradosActualizar.getOperaciones().getProspectoOperaciones().getIdProsOper());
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
			    
						Paragraph p1 = new Paragraph("",t7n);
						p1.add(new Phrase(10, "CONVENIO DE RECONOCIMIENTO DE ADEUDO Y REESTRUCTURA\n\n", pagina));
						p1.setAlignment(Element.ALIGN_CENTER);
						document.add(p1);
				
				
						Paragraph p2 = new Paragraph("",t7n);
						p2.add(new Phrase(10, "" +
						"Convenio de Reconocimiento de Adeudo y Reestructura que celebran por una parte como Acreedor Finanmadrid México, S.A. de C.V. S.O.F.O.M. E.R., a quien en lo sucesivo se le tendrá como “La Acreditante”, representado en este acto por José Manuel Cobo Tellez, y por la otra en su calidad de Deudor "+vwClientesProspecto.getNombreCompletoN()+", a quien en lo sucesivo se le tendrá como “El Acreditado”, y a quienes se les denominará en su conjunto como “Las Partes”, el cual se celebra al tenor de las siguientes Declaraciones y Cláusulas:" +
						"  ", t7));
						p2.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p2);
						
						Paragraph p3 = new Paragraph("",ef1);
						p3.add(new Phrase(10, "" +
						"DECLARACIONES:" +
						"  ", ef1));
						p3.setAlignment(Element.ALIGN_CENTER);
						document.add(p3);
						
						Paragraph p4 = new Paragraph("",ef1);
						p4.add(new Phrase(10, "" +
						"DECLARA LA ACREDITANTE:" +
						"  ", ef1));
						p4.setAlignment(Element.ALIGN_LEFT);
						document.add(p4);
						
						Paragraph p5 = new Paragraph("",t7n);
						p5.add(new Phrase(10, "" +
						"I. Es una sociedad mercantil legalmente, constituida y existente , de acuerdo con las leyes de los Estados Unidos Mexicanos, según escritura pública No. 15,125 de fecha 24 de Enero de 2005, pasada ante la fe del Notario Público No. 212 del Distrito Federal, Lic. Francisco I. Huges Vélez cuyo primer testimonio  quedó inscrito en el Registro Público de la Propiedad y del Comercio del Distrito Federal hoy CDMX bajo el folio mercantil No. 336830 bajo la partida 72517 el 10 de Agosto del 2005, con domicilio principal en Ciudad de México." +
						"  ", t7));
						p5.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p5);

						Paragraph p6 = new Paragraph("",t7n);
						p6.add(new Phrase(10, "" +
						"II. Por escritura 32,851 de fecha 29 de Octubre de 2009 ante el Notario Público no. 215 del Distrito Federal, Lic. Uriel Oliva Sánchez, cuyo primer testimonio quedó inscrito en el Registro Público del Comercio de Tlalnepantla, Estado de México en el folio electrónico mercantil No. 1306*4 el día 22 de Abril de 2010 se hizo constar la protocolización del Acta de Asamblea General Extraordinaria de Accionistas de Finanmadrid México, S.A. de C.V. en donde se resolvió, entre otros asuntos, reformar el artículo 6° de sus estatutos sociales" +
						"  ", t7));
						p6.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p6);

						Paragraph p7 = new Paragraph("",t7n);
						p7.add(new Phrase(10, "" +
						"III. Por escritura 38,626 de fecha 28 de Noviembre de dos mil once, ante el mismo notario que la anterior, cuyo primer testimonio quedó inscrito en el Registro Público de Naucalpan, Estado de México en el folio mercantil electrónico 1306*4 del 20 de febrero del 2012 se hizo constar la protocolización del Acta de Asamblea General Ordinaria de Accionistas de FINANMADRID MÉXICO SOCIEDAD ANONIMA DE CAPITAL VARIABLE en donde se resolvió entre otros asuntos la integración del Consejo de Administración." +
						"  ", t7));
						p7.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p7);

						Paragraph p8 = new Paragraph("",t7n);
						p8.add(new Phrase(10, "" +
						"IV. Por escritura 40,404 de fecha 14 de junio de 2012 ante el mismo notario que anteriores, cuyo testimonio se encuentra pendiente de inscribir en el Registro Público del Comercio de Naucalpan, Estado de México, se hizo constar la protocolización del Acta de Asamblea General de Accionistas de Finanmadrid México S.A. de C.V., en la que, entre otros acuerdos se tomó el de ratificar a los miembros del Consejo de Administración de la Sociedad." +
						"  ", t7));
						p8.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p8);

						Paragraph p9 = new Paragraph("",t7n);
						 p9.add(new Phrase(10, "" +
						"V. Mediante escritura No. 104,639, otorgada ante la fe del Notario Público No. 121 del Distrito Federal Lic. Armando Mastachi Aguario de fecha 04 de octubre de 2012 los accionistas de FINANMADRID MÉXICO S.A. DE C.V. celebraron Asamblea General Extraordinaria de Accionistas en la que, entre otros acuerdos se tomó el de modificar los estatutos sociales con el propósito de modificar su denominación social a “FINANMADRID MÉXICO, S.A. DE C.V.  S.O.F.O.M. E.R. “e incorporar las obligaciones de una S.O.F.O.M.  E.R, la renuncia y nombramiento General, y la revocación y otorgamiento de poderes de Finanmadrid México" +
						"  ", t7));
						 p9.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add( p9);

						Paragraph p10 = new Paragraph("",t7n);
						p10.add(new Phrase(10, "" +
						"VI. Sus representantes gozan de las facultades legales necesarias y suficientes para firmar este contrato en su nombre, ya que estas facultades que no les han sido revocadas ni limitadas en forma alguna." +
						"  ", t7));
						p10.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p10);

						Paragraph p100 = new Paragraph("",t7n);
						p100.add(new Phrase(10, "" +
						"VII. Que dentro de las facultades que la ley le otorga, se encuentra el otorgamiento de créditos para la adquisición de bienes de consumo duradero, en esta caso para la adquisición de vehículos" +
						"  ", t7));
						p100.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p100);
						
						Paragraph p11 = new Paragraph("",t7n);
						p11.add(new Phrase(10, "" +
						"VIII. Que con fecha "+Parser.shDate(operacionesViejo.getFechaFirma())+" se autorizó el otorgamiento de un crédito para la adquisición de un vehículo de la marca "+operacionCliente.getMarca()+", modelo "+operacionCliente.getModelo()+", "+operacionCliente.getAnio() +", no. de serie "+(operacionCliente.getSerie()==null?"":operacionCliente.getSerie())+", a "+vwClientesProspecto.getNombreCompletoN()+", el cual se encuentra registrado bajo el no. de identificación "+operacionesViejo.getNumeroContrato()+", bajo las siguientes condiciones financieras: Por un saldo inicial de "+Parser.toMoneda(importeInsolutoViejo)+" "+"("+(new String(convInsolutoViejo.convertirLetras(pesosInsolutoViejo)+ " PESOS " + (centsInsolutoViejo==0?"00":""+centsInsolutoViejo) + "/100 MN").toUpperCase())+")" +". A la tasa de interés del "+(cotizacionesViejo.getCondicionesTarifa().getTasaBase())+"% anual, con una primera mensualidad de "+Parser.toMoneda(operacionCliente.getMensualidad())+", a un plazo de "+cotizacionesViejo.getPlazo()+" meses, con una comisión por apertura de crédito de "+Parser.toMoneda(vwProsAccesoriosFinanciados.getComisionApertura())+", localizador por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getLocalizador())+", seguro de auto por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getSeguroAuto())+". Seguro de vida por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getSeguroVida())+"  de renovación anual." +
						"  ", t7));
						p11.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p11);
						
						Paragraph p12 = new Paragraph("",t7n);
						p12.add(new Phrase(10, "" +
						"IX. El Acreditado previo a la celebración del presente convenio, reporta el siguiente adeudo: La cantidad de  "+Parser.toMoneda(importeTotal)+" "+"("+(new String(convTotal.convertirLetras(pesosTotal)+ " PESOS " + (centsTotal==0?"00":""+centsTotal) + "/100 MN").toUpperCase())+")"+" " +
						"  ", t7));
						p12.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p12);
						
						Paragraph p122 = new Paragraph("",t7n);
						p122.add(new Phrase(10, "" +
						"X. Por lo anterior y con el fin de dar oportunidad a El Acreditado de reconocer su adeudo y continuar pagando su crédito, de conformidad a las obligaciones contraídas por El Acreditado con La Acreditante es que se celebra el presente Convenio de Reconocimiento de Adeudo y Reestructura." +
						"  ", t7));
						p12.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p122);
						
						document.newPage();
						document.add(headerLogo());
						document.add(tablaNumeracionHojasCaratula("2"));
						
						Paragraph p16 = new Paragraph("",ef1);
						p16.add(new Phrase(10, "" +
						"DECLARA EL ACREDITADO:" +
						"  ", ef1));
						p16.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p16);

						if(SiafaConstantes.UNO_LONG.equals(vwClientesProspecto.getTp())){ 
							Paragraph p17 = new Paragraph("",t7n);
							p17.add(new Phrase(10, "" +
							"I.-  Ser una persona física con capacidad legal para contratar y contratarse." +
							"  ", t7));
							p17.setAlignment(Element.ALIGN_JUSTIFIED);
							document.add(p17);					
						}else if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())) {
							Paragraph p18 = new Paragraph("",t7n);
							p18.add(new Phrase(10, "" +
							"I.- Ser un persona moral, constituida a través de la escritura pública número "+"_____________"+" de fecha "+(infJuridica==null?"":Parser.shDate(infJuridica.getFechaEscrituraPoderes()))+", pasada ante la fe del Notario Público No.- "+(infJuridica == null?"":infJuridica.getNumNotario()) +", de México, inscrita bajo el folio mercantil de personas morales No. "+ (infJuridica==null?"":infJuridica.getFolioMercantil()) +", con fecha _______,  a través de la cual se otorgaron poderes a favor de ____________________________________, con las siguientes facultades : ____________________. " +
							"  ", t7));
							p18.setAlignment(Element.ALIGN_JUSTIFIED);
							document.add(p18);
						}  
						
						Paragraph p19 = new Paragraph("",t7n);
						p19.add(new Phrase(10, "" +
						"II.- Que con fecha "+Parser.shDate(operacionesViejo.getFechaFirma())+" se autorizó el otorgamiento de un crédito para la adquisición de un vehículo de la marca "+operacionCliente.getMarca()+", modelo "+operacionCliente.getModelo()+", "+operacionCliente.getAnio() +", no. de serie "+(operacionCliente.getSerie()==null?"":operacionCliente.getSerie())+", a "+vwClientesProspecto.getNombreCompletoN()+", el cual se encuentra registrado bajo el no. de identificación "+operacionesViejo.getNumeroContrato()+", bajo las siguientes condiciones financieras: Por un saldo inicial de "+Parser.toMoneda(importeInsolutoViejo)+" "+"("+(new String(convInsolutoViejo.convertirLetras(pesosInsolutoViejo)+ " PESOS " +  (centsInsolutoViejo==0?"00":""+centsInsolutoViejo) + "/100 MN").toUpperCase())+")" +". A la tasa de interés del "+(cotizacionesViejo.getCondicionesTarifa().getTasaBase())+"% anual, con una primera mensualidad de "+Parser.toMoneda(operacionCliente.getMensualidad())+", a un plazo de "+cotizacionesViejo.getPlazo()+" meses, con una comisión por apertura de crédito de "+Parser.toMoneda(vwProsAccesoriosFinanciados.getComisionApertura())+", localizador por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getLocalizador())+", seguro de auto por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getSeguroAuto())+". Seguro de vida por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getSeguroVida())+"  de renovación anual." +		
						//"II.- Que con fecha "+Parser.shDate(operacionesNuevo.getFechaFirma())+", celebró un contrato de crédito simple con garantía prendaria con La Acreditante, mismo que quedó registrado bajo el No. de identificación "+operacionesNuevo.getNumeroContrato()+", para la adquisición de un vehículo de la marca "+operacionCliente.getMarca()+", modelo "+operacionCliente.getModelo()+","+operacionCliente.getAnio() +"  , no. de serie "+(operacionCliente.getSerie()==null?"":operacionCliente.getSerie())+", no. de motor "+(operacionCliente.getNumMotor()==null?"":operacionCliente.getNumMotor())+",  , bajo las siguientes condiciones financieras: Por un importe de "+Parser.toMoneda(importeInsolutoConCovid)+" "+"("+(new String(convInsolutoConCovid.convertirLetras(pesosInsolutoConCovid)+ " PESOS " + centsInsolutoConCovid + "/100 MN").toUpperCase())+")" +" ,  a la tasa de interés del 99.99% anual, con una mensualidad de "+Parser.toMoneda(operacionCliente.getMensualidad())+", a un plazo de "+reestructuradosActualizar.getPlazoReestructura()+" meses, con una comisión por apertura de crédito del "+Parser.toMoneda(vwProsAccesoriosFinanciados.getComisionApertura())+", localizador por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getLocalizador())+", seguro de auto por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getSeguroAuto())+", seguro de vida por "+Parser.toMoneda(vwProsAccesoriosFinanciados.getSeguroVida())+" (otros), con fecha de terminación al "+Parser.shDate(reestructuradosActualizar.getFechaVencimiento())+"(el “Contrato de Crédito”)." +
						"  ", t7));
						p19.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p19);

						Paragraph p20 = new Paragraph("",t7n);
						p20.add(new Phrase(10, "" +
						"III.- El Acreditado previo a la celebración del presente convenio, reporta el siguiente adeudo: La cantidad de "+Parser.toMoneda(importeTotal)+" "+"("+(new String(convTotal.convertirLetras(pesosTotal)+ " PESOS " +  (centsTotal==0?"00":""+centsTotal)  + "/100 MN").toUpperCase())+")"+"  " +
						"  ", t7));
						p20.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p20);

						Paragraph p21 = new Paragraph("",t7n);
						p21.add(new Phrase(10, "" +
						"En consecuencia, ambas partes se someten al tenor de las siguientes:" +
						"  ", t7));
						p21.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p21);

						Paragraph p24 = new Paragraph("",ef1);
						p24.add(new Phrase(10, "" +
						"C L A U S U L A S " +
						"  ", ef1));
						p24.setAlignment(Element.ALIGN_CENTER);
						document.add(p24);

						Paragraph p25 = new Paragraph("",t7n);
						p25.add(new Phrase(10, "" +
						"PRIMERA.- Derivado de la suscripción del “Contrato de Crédito”, y al día de firma del presente convenio, “El Acreditado” reconoce adeudar a “La Acreditante”, La cantidad de  "+Parser.toMoneda(importeTotal)+" "+"("+(new String(convTotal.convertirLetras(pesosTotal)+ " PESOS " + (centsTotal==0?"00":""+centsTotal) + "/100 MN").toUpperCase())+")"+", que se integra por los siguientes conceptos:" +
						"  ", t7));
						p25.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p25);

						
						Paragraph p26 = new Paragraph("",t7n);
						p26.add(new Phrase(10, "" +
						"A.- Saldo Insoluto: "+Parser.toMoneda(importeInsoluto)+" "+"("+(new String(convInsoluto.convertirLetras(pesosInsoluto)+ " PESOS " + (centsInsoluto==0?"00":""+centsInsoluto) + "/100 MN").toUpperCase())+")"+"" +
						"  ", t7));
						p26.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p26);

						Paragraph p27 = new Paragraph("",t7n);
						p27.add(new Phrase(10, "" +
						"B.- Interés del periodo:  "+Parser.toMoneda(importeInteres)+" "+"("+(new String(convInteres.convertirLetras(pesosInteres)+ " PESOS " +  (centsInteres==0?"00":""+centsInteres) + "/100 MN").toUpperCase())+")"+" " +
						"  ", t7));
						p27.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p27);
						
						Paragraph p277 = new Paragraph("",t7n);
						p277.add(new Phrase(10, "" +
						"C.- IVA del Interés del periodo: "+Parser.toMoneda(importeIva)+" "+"("+(new String(convIva.convertirLetras(pesosIva)+ " PESOS " +  (centsIva==0?"00":""+centsIva) + "/100 MN").toUpperCase())+")"+" " +
						"  ", t7));
						p277.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p277);
						
						Double covidInteres = 0.0;
						Double covidIva = 0.0;
						covidInteres = (reestructuradosActualizar.getImporteCovidInteres()==null?0.0:reestructuradosActualizar.getImporteCovidInteres());
						covidIva = (reestructuradosActualizar.getImporteCovidIva()==null?0.0:reestructuradosActualizar.getImporteCovidIva());
						Paragraph p278 = new Paragraph("",t7n);
						p278.add(new Phrase(10, "" +
						"D.- Intereses por COVID: "+(Parser.toMoneda(covidInteres+covidIva))+" " +
						"  ", t7));
						p278.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p278);
						
						Paragraph p28 = new Paragraph("",t7n);
						p28.add(new Phrase(10, "" +
						"Por lo que ambas partes de conformidad a lo establecido en el artículo 363 del Código de Comercio, convienen en capitalizar el saldo vencido y saldo insoluto, los intereses vencidos y no pagados, en este acto, sin incluir intereses moratorios e I.V.A." +
						"  ", t7));
						p28.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p28);

						Paragraph p29 = new Paragraph("",t7n);
						p29.add(new Phrase(10, "" +
						"Por lo anterior, “El Acreditado” ” se obliga a pagar a “La Acreditante” la cantidad de "+Parser.toMoneda(importeTotal)+" "+"("+(new String(convTotal.convertirLetras(pesosTotal)+ " PESOS " +  (centsTotal==0?"00":""+centsTotal) + "/100 MN").toUpperCase())+")"+""+"." +
						"  ", t7));
						p29.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p29);

						Paragraph p30 = new Paragraph("",t7n);
						p30.add(new Phrase(10, "" +
						"SEGUNDA.- Esta Reestructura queda expresamente condicionada a que “El Acreditado” continúe cumpliendo puntualmente con todas y cada una de sus obligaciones de pago a partir de la fecha de firma de este convenio, en los términos y conforme a lo establecido en el contrato de crédito referido en las declaraciones de “El Acreditado” inciso II de este instrumento y el nuevo plazo que se otorga a través de este Convenio, en caso contrario quedará sin efecto esta reestructura  y se harán exigibles el Contrato  de Crédito junto con el monto total reconocido y los intereses generados en este convenio a esa fecha y hasta su total cumplimento." +
						"  ", t7));
						p30.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p30);
						
						Paragraph p31 = new Paragraph("",t7n);
						p31.add(new Phrase(10, "" +
						"Esta condonación de intereses moratorios e I.V.A queda expresamente condicionada a que “El Acreditado” continúe cumpliendo puntualmente con todas y cada una de sus obligaciones de pago al menos durante los siguientes tres meses contados a partir de la fecha de firma de este convenio, en los términos y conforme a lo establecido en el contrato de crédito referido en las declaraciones de “El Acreditado” inciso II de este instrumento y el nuevo plazo que se otorga a través de este Convenio, lo que se denomina “pago sostenido”, caso contrario quedará sin efecto esta condonación de interese moratorios e I.V.A. y se harán exigibles el Contrato  de Crédito junto con el monto total reconocido y los intereses generados en este convenio a esa fecha y hasta su total cumplimento." +
						"  ", t7));
						p31.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p31);

						Paragraph p32 = new Paragraph("",t7n);
						p32.add(new Phrase(10, "" +
						"TERCERA.- Las partes están de acuerdo en que el plazo de pago de la cantidad descrita en la cláusula PRIMERA  último párrafo, se ampliará por "+reestructuradosActualizar.getPlazoIncrementado()+" meses más, quedando un nuevo plazo de "+reestructuradosActualizar.getPlazoReestructura()+" meses que corren del día "+Parser.shDate(Parser.obtenerFechaRestandoOsumandoMeses(operacionesNuevo.getFechaFirma(),1))+" al "+Parser.shDate(reestructuradosActualizar.getFechaVencimiento())+" , para que “El Acreditado” tenga oportunidad de continuar pagando dicho adeudo, en los términos y condiciones del Contrato de Crédito, para que una vez firmado el presente convenio, “La Acreditada” solicite a “La Acreditante” a traves del area de atencion a clientes y al telefono 5511031224 su tabla de amortización en la que se establecen los nuevos pagos a su cargo. La fecha de pago se mantiene para los días 1 de cada mes como estipula el contrato inicial. Para el caso de que el día de pago establecido sea inhábil, “Las Partes” convienen de común acuerdo en que, el pago deberá realizarse el día hábil inmediato anterior. Corresponde a éste reconocimiento de adeudo el número "+operacionesNuevo.getNumeroContrato()+". " +
						"\n\nA si mismo su nueva referencia de pago sera: "+operacionesNuevo.getReferenciaUnica()+"", t7));
						p32.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p32);
						
						document.newPage();
						document.add(headerLogo());
						document.add(tablaNumeracionHojasCaratula("3"));
						
						Paragraph p35 = new Paragraph("",t7n);
						p35.add(new Phrase(10, "" +
						"CUARTA.-  “Las Partes” están de acuerdo en que, para el caso de que “El Acreditado” no cumpla con uno o más  obligaciones de pago conforme al Contrato de Crédito y este Convenio o incurra en cualesquiera de las causas de vencimiento anticipado consignadas en el Contrato de Crédito, “El Acreditado” se obliga a hacer entrega en Dación en Pago a “La Acreditante” del bien mueble objeto de la garantía prendaría del contrato y presente convenio, sin necesidad de declaración judicial alguna, nombrándose como nuevo depositaria de la misma a “La Acreditante” por conducto de apoderado legal." +
						"  ", t7));
						p35.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p35);

						Paragraph p36 = new Paragraph("",t7n);
						p36.add(new Phrase(10, "" +
						"QUINTA.- Pagaré. Para garantizar el cumplimiento de todas y cada una de las obligaciones a cargo de “El Acreditado”, este se obliga a suscribir a favor de FINANMADRID un pagaré por la cantidad correspondiente al importe del presente reconocimiento de adeudo y sus intereses ordinarios,  avalado en su caso por un tercero designado por “El Acreditado”" +
						"  ", t7));
						p36.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p36);

						Paragraph p37 = new Paragraph("",t7n);
						p37.add(new Phrase(10, "" +
						"El pagaré se suscribe en los términos y condiciones según título de crédito anexo a este convenio; así mismo “El Acreditado” autoriza a “La Acreditante” a descontar, gravar, ceder o transmitir en cualquier otra forma que establezcan las leyes de los Estados Unidos Mexicanos el Pagaré (Título de Crédito) a que se refiere esta cláusula." +
						"  ", t7));
						p37.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p37);

						Paragraph p38 = new Paragraph("",t7n);
						p38.add(new Phrase(10, "" +
						"SEXTA.- “Las Partes” que interviene en el presente convenio, convienen expresamente en que, en relación al seguro de daños, seguro de vida y desempleo contratado y referido en el Contrato de Crédito, una vez culminada la vigencia de la póliza actual, será obligación a cargo de “El Acreditado” contratar y pagar la renovación de dichos seguros de manera anual, bajo la mismas cobertura originalmente requeridas y contratadas o bien el cliente podrá autorizar a la Acreditante que pague la póliza de seguros con cargo al crédito." +
						"  ", t7));
						p38.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p38);

						Paragraph p39 = new Paragraph("",t7n);
						p39.add(new Phrase(10, "" +
						"Por lo anterior, será obligación y responsabilidad de “El Acreditado”  contratar, reportar y enviar a “El Acreditante” dichas renovaciones  de pólizas de seguros anuales; pues el incumplimiento a los antes establecido por parte de “El Acreditante” se considerará como una responsabilidad individual ,exclusiva y directa de este, no absolviéndolo de tener que pagar a “El Acreditante” el importe de crédito." +
						"  ", t7));
						p39.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p39);

						Paragraph p40 = new Paragraph("",t7n);
						p40.add(new Phrase(10, "" +
						"SÉPTIMA.- Las partes convienen que el presente convenio no constituye una novación a las obligaciones asumidas por las partes en el Contrato de Crédito, por lo que subsiste en todos y cada uno de sus términos, toda vez que mediante el presente convenio solo se modifica el plazo de pago del crédito originalmente pactado, así como lo pactado en la cláusula segunda, tercera, cuarta y quinta  de este convenio, y que con motivo de la ampliación del plazo se ajustan sus pagos mensuales de conformidad a la referida Tabla de amortizaciones señalada en la cláusula tercera de este convenio." +
						"  ", t7));
						p40.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p40);

//						Paragraph p41 = new Paragraph("",t7n);
//						p41.add(new Phrase(10, "" +
//						"Las partes convienen que el presente convenio no constituye una novación a las obligaciones asumidas por las partes en el Contrato de Crédito, por lo que subsiste en todos y cada uno de sus términos, toda vez que mediante el presente convenio solo se modifica el plazo de pago del crédito originalmente pactado, así como lo pactado en la cláusula segunda, tercera, cuarta y quinta  de este convenio, y que con motivo de la ampliación del plazo se ajustan sus pagos mensuales de conformidad a la referida Tabla de amortizaciones señalada en la cláusula tercera de este convenio. " +
//						"  ", t7));
//						p41.setAlignment(Element.ALIGN_JUSTIFIED);
//						document.add(p41);

						Paragraph p42 = new Paragraph("",t7n);
						p42.add(new Phrase(10, "" +
						"Por lo tanto, se hace constar que el presente convenio forma parte integrante del Contrato de Crédito, el cual subsiste en todas sus partes.\nPor lo anterior, El Acreditado” manifiesta su conformidad en que se haga reserva expresa de la garantía prendaria otorgada en el Contrato de Crédito.   " +
						"  ", t7));
						p42.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p42);

						Paragraph p43 = new Paragraph("",t7n);
						p43.add(new Phrase(10, "" +
						"OCTAVA.- “Las Partes” que intervienen en el presente convenio, manifiestan expresamente que el mismo no está afectado por ningún tipo de vicio en su consentimiento, que afecte la voluntad de “Las Partes” para su firma.  " +
						"  ", t7));
						p43.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p43);

						Paragraph p44 = new Paragraph("",t7n);
						p44.add(new Phrase(10, "" +
						"NOVENA.- Para la interpretación y cumplimiento del presente convenio y del contrato de crédito origen, las partes se someterán a la Jurisdicción y competencia de los Tribunales competentes en la Ciudad de México renunciando expresamente a cualquier jurisdicción diversa que pudiera corresponderles por sus domicilios presentes o futuros; manifestando las partes de manera expresa que el presente convenio no constituye un contrato de adhesión; firmándose a "+Parser.shDate(new Date())+""  +
						"  ", t7));
						p44.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p44);
						
				
						Paragraph p45 = new Paragraph("",t7n);
						p45.add(new Phrase(10, "" +
						"\n________________________                               ______________________"+
						"\n"+""+"    		                                                                    "+vwClientesProspecto.getNombreCompletoN()+
						
						"\n	       LA ACREDITANTE                                             EL ACREDITADO" +
						
						"\n\n\n"+nombreAval+""+
						"\n________________________ "+
						"\n	      OBLIGADO SOLIDARIO      " +
						
						
						"  ", t7));
						p45.setAlignment(Element.ALIGN_JUSTIFIED);
						document.add(p45);
						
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
	Paragraph pp = new Paragraph(new Phrase("Pag " + numero + "-3 ",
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