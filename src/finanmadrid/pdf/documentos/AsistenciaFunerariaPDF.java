package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lowagie.text.Cell;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionados;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import hildebrando.framework.logging.Logger;

public class AsistenciaFunerariaPDF extends SiafaBaseAction{
	ActivaManejador activaManejador; 
	
	public ActivaManejador getActivaManejador() {
		return activaManejador;
	}

	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	private Font T7n, titulo;
	private int falla;
	 
	private void creaFuentes() {
		try{
			titulo = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
			T7n = FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
		} catch (Exception e) {
			Logger.log(Logger.ERROR,"error al inicializar fuentes" + e.toString());
			falla++;
	    }
	}
	
	/**
	 * tabla izquierda
	 * @param amor
	 * @return
	 */
	private Table tablaContratante(Date fechaNacimiento, String nombre, List<FmatfTSeguroAccFusionados> fmatfTSeguroAccFusionadosLista,boolean banderaActivoFusion) {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(70);
			table.setAlignment(Element.ALIGN_CENTER);
			
						
			cell = new Cell(new Phrase("Contratante y RFC", T7n));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R. \n FME050125MS0 ", T7n));
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Nombre del usuario ", T7n));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(nombre, T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Fecha de nacimiento: "+ (fechaNacimiento==null?"":Parser.shDate(fechaNacimiento)), T7n));
//			cell = new Cell(new Phrase("Fecha de nacimiento: "+ (fechaNacimiento==null?"":Parser.calcularEdad(fechaNacimiento))+" años", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			if(banderaActivoFusion) {
				if(!fmatfTSeguroAccFusionadosLista.isEmpty()) {
	                cell = new Cell(new Phrase("", T7n));
	                cell.setColspan(1);
	                cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	                table.addCell(cell);
				}else {
					cell = new Cell(new Phrase("Contribución del usuario al pago: $343.36 pesos por año", T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);
				}	
			}else {
				cell = new Cell(new Phrase("Contribución del usuario al pago: $343.36 pesos por año", T7n));
				cell.setColspan(1);
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell);
			}
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaContratante " + e.toString());
			falla++;
			return null;
		}
	}

	/**
	 * tabla derecha
	 * @param amor
	 * @return
	 */
	private Table tablaNumeroCertificado(String contrato, Date fechaFirma,Long plazo,List<FmatfTSeguroAccFusionados> fmatfTSeguroAccFusionadosLista, List<Amortizaciones> amortizacioneslList,boolean banderaActivoFusion) {
		try {
			Table table = new Table(2);
			int H6widths[] = {50, 50 };
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(30);
			table.setAlignment(Element.ALIGN_CENTER);
			

			cell = new Cell(new Phrase("No. certificado:", T7n));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(contrato, T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			
			
			cell = new Cell(new Phrase("Versión", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("INICIAL", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Fecha de Expedición", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(Parser.shDate(fechaFirma), T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Vigencia inicial certificado", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			if(banderaActivoFusion) {
				if(!fmatfTSeguroAccFusionadosLista.isEmpty()) {
	                cell = new Cell(new Phrase(""+plazo+" meses", T7n));
	                cell.setColspan(1);
	                cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	                table.addCell(cell);
				}else {
					cell = new Cell(new Phrase("12 meses", T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);
				}	
			}else {
				cell = new Cell(new Phrase("12 meses", T7n));
				cell.setColspan(1);
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell);
			}
			
						
			cell = new Cell(new Phrase("Desde las 12 hrs del ", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(Parser.shDate(fechaFirma), T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Vigencia Final certificado", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			if(banderaActivoFusion) {
				if(!fmatfTSeguroAccFusionadosLista.isEmpty()) {
					Date fechaVigencia = null;
					if(!amortizacioneslList.isEmpty()) {
						for (Amortizaciones element : amortizacioneslList) {
							fechaVigencia = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFin(),1);
							break;
						}
					}
					cell = new Cell(new Phrase(Parser.shDate(fechaVigencia), T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);				
				}else {
					cell = new Cell(new Phrase(Parser.shDate(Parser.addDaysToDate(fechaFirma, 365)), T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);
				}	
			}else {
				cell = new Cell(new Phrase(Parser.shDate(Parser.addDaysToDate(fechaFirma, 365)), T7n));
				cell.setColspan(1);
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell);
			}
			
			cell = new Cell(new Phrase("Vigencia de asistencia", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Desde las 12 hrs del  ", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(Parser.shDate(fechaFirma), T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("Hasta las 12 hrs del  ", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			if(banderaActivoFusion) {
				if(!fmatfTSeguroAccFusionadosLista.isEmpty()) {
					Date fechaVigencia = null;
					if(!amortizacioneslList.isEmpty()) {
						for (Amortizaciones element : amortizacioneslList) {
							fechaVigencia = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFin(),1);
							break;
						}
					}
					cell = new Cell(new Phrase(Parser.shDate(fechaVigencia), T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);			
				}else {
					cell = new Cell(new Phrase(Parser.shDate(Parser.addDaysToDate(fechaFirma, 365)), T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);
				}	
			}else {
				cell = new Cell(new Phrase(Parser.shDate(Parser.addDaysToDate(fechaFirma, 365)), T7n));
				cell.setColspan(1);
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell);
			}
			
						
			cell = new Cell(new Phrase("Duración", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			if(banderaActivoFusion) {
				if(!fmatfTSeguroAccFusionadosLista.isEmpty()) {
					
					cell = new Cell(new Phrase(""+plazo+" meses", T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);

				}else {
					cell = new Cell(new Phrase("12 meses", T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					table.addCell(cell);
				}	
			}else {
				cell = new Cell(new Phrase("12 meses", T7n));
				cell.setColspan(1);
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				table.addCell(cell);
			}
			
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaNumeroCertificado " + e.toString());
			falla++;
			return null;
		}
	}
	
	
	/**
	 * izquierda
	 * @return
	 */
	private Table tablaDetallesCobertura() {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(70);
			table.setAlignment(Element.ALIGN_CENTER);
			
			cell = new Cell(new Phrase("Detalle de Coberturas", T7n));
			cell.setColspan(1);
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("+ Asesoría y coordinación vía telefónica 24/7 \n"
										+ "+ Recolección del cuerpo \n"
										+ "+ Ataúd para velación / Servicio de embalsamado \n"
										+ "+ Arreglo estético del cuerpo \n"
										+ "+ Sala de Velación \n"
										+ "+ Servicio a domicilio, si así lo requieren \n"
										+ "+ Servicio de cremación y Urna / Ataúd Básico \n"
										+ "+ Traslado en carroza para inhumación \n"
										+ "+ Asesoría para la gestión de Trámites \n", T7n));
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setColspan(1);
			table.addCell(cell);
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaDetallesCobertura " + e.toString());
			falla++;
			return null;
		}
	}
	
	/**
	 * derecha
	 * @return
	 */
	private Table tablaAvisoPrivacidad() {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(30);
			table.setAlignment(Element.ALIGN_CENTER);
			
			cell = new Cell(new Phrase("Aviso de privacidad", T7n));
			cell.setColspan(1);
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
					
			cell = new Cell(new Phrase("SSIST hace de su conocimiento que sus datos personales incluso los sensibles y los patrimoniales o financieros recabados con motivo de la relación jurídica que tengamos celebrada o que en su caso se celebre se trataran para todos los fines vinculados con dicha relación tales como identificación, operación, administración, análisis, ofrecimiento y promoción de bienes, productos y servicios y/o prospección comercial, así como para cumplir las obligaciones derivadas de tal relación y otros fines compatibles o análogos.\r\n"
					+ "Esta asistencia es operada por SSIST S.A. de C.V. para clientes CIBanco, por ello, es responsabilidad de dicha empresa el cumplimiento de los términos y condiciones de los servicios antes mencionado. Para más información o dudas sobre el producto y coberturas favor de comunicarse al teléfono: 55 4164 4620.\r\n"
					+ "", T7n));
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setColspan(1);
			table.addCell(cell);
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaAvisoPrivacidad " + e.toString());
			falla++;
			return null;
		}
	}
	
	/**
	 * 
	 * @return
	 */
	private Table tablaTitulo() {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(100);
			table.setAlignment(Element.ALIGN_CENTER);

			cell = new Cell(new Phrase("CERTIFICADO DE ASISTENCIA FUNERARIA\n\n\n", titulo));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaEntregaCertificados " + e.toString());
			falla++;
			return null;
		}
	}
	
	
	/**
	 * lineas unicas
	 * @return
	 */
	private Table tablaEntregaCertificados(List<FmatfTSeguroAccFusionados> fmatfTSeguroAccFusionadosLista, boolean banderaActivoFusion) {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(100);
			table.setAlignment(Element.ALIGN_CENTER);
			
			if(banderaActivoFusion) {
				if(!fmatfTSeguroAccFusionadosLista.isEmpty()) {
					cell = new Cell(new Phrase("La presente asistencia tiene renovación de cobertura automática.\r\n"
							+ "La asistencia funeraria aplicara para el conductor del vehículo y a consecuencia de un accidente automovilístico o derivado de un robo total o parcial de la unidad. \r\n"
							+ "", T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
					table.addCell(cell);				
				}else {
					cell = new Cell(new Phrase("La presente asistencia tiene renovación de cobertura automática, hasta en tanto el cliente notifique con 10 días de anticipación de finalizar su vigencia. \r\n"
							+ "En el entendido de que el costo o el pago de esta asistencia se cobrará por el medio contratado en igualdad de condiciones.\r\n"
							+ "La asistencia funeraria aplicara para el conductor del vehículo y a consecuencia de un accidente automovilístico o derivado de un robo total o parcial de la unidad. \r\n"
							+ "", T7n));
					cell.setColspan(1);
					cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
					table.addCell(cell);
				}	
			}else {
				cell = new Cell(new Phrase("La presente asistencia tiene renovación de cobertura automática, hasta en tanto el cliente notifique con 10 días de anticipación de finalizar su vigencia. \r\n"
						+ "En el entendido de que el costo o el pago de esta asistencia se cobrará por el medio contratado en igualdad de condiciones.\r\n"
						+ "La asistencia funeraria aplicara para el conductor del vehículo y a consecuencia de un accidente automovilístico o derivado de un robo total o parcial de la unidad. \r\n"
						+ "", T7n));
				cell.setColspan(1);
				cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				table.addCell(cell);
			}
			

			
			cell = new Cell(new Phrase("ENTREGA DE CERTIFICADOS", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			
			cell = new Cell(new Phrase("SSIST expedirá y enviará los Certificados Individuales al CONTRATANTE para que este los entregue a los usuarios; En todos los casos, el usuario podrá solicitar a la SSIST la Asistencia correspondiente.\r\n"
					+ "Producto operado por SSIST. \r\n"
					+ "", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			table.addCell(cell);

			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaEntregaCertificados " + e.toString());
			falla++;
			return null;
		}
	}
	
	/**
	 * juntar tabla izquierda y derecha en horizontal
	 * @param bean
	 * @return
	 */
	private Table estructuraSubtablas(String nombre, Date fechaNacimiento, String numeroContrato, Date fechaFirma,Long plazo,Long idProsOper, Long idOper,List<FmatfTSeguroAccFusionados> fmatfTSeguroAccFusionadosLista,List<Amortizaciones> amortizacioneslList,boolean banderaActivoFusion) {
		try {
			Table table = new Table(3);
			int H6widths[] = { 49,1,49 };
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);
			table.insertTable(tablaContratante(fechaNacimiento,nombre,fmatfTSeguroAccFusionadosLista,banderaActivoFusion));
			table.insertTable(new Table(1));
			table.insertTable(tablaNumeroCertificado(numeroContrato,fechaFirma,plazo,fmatfTSeguroAccFusionadosLista,amortizacioneslList,banderaActivoFusion));
			
			table.insertTable(tablaDetallesCobertura());
			table.insertTable(new Table(1));
			table.insertTable(tablaAvisoPrivacidad());
		
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear estructuraSubtablas " + e.toString());
			falla++;
			return null;
		}
	}

	/**
	 * firmas de personas
	 * @param bean
	 * @return
	 */
	public Table tablaFirmas(String nombre){
		try {
			Table table = new Table(2);
			int H6widths[] = {50, 50 };
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(70);
			table.setAlignment(Element.ALIGN_CENTER);

			cell = new Cell(new Phrase(nombre+"\n\n\n Firma del Cliente", T7n));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);
			
			cell = new Cell(new Phrase("FINANMADRID MÉXICO S.A. DE C.V. S.O.F.O.M., E.R. \n\n\n  Firma del Contratante", T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaFirmas " + e.toString());
			falla++;
			return null;
		}
	}

	/**
	 * gestor de llamados a metodos
	 * @param req
	 * @param res
	 */
	public void generaRelacion(HttpServletRequest req, HttpServletResponse res) {
	    creaFuentes();
	    try{
	        falla=0;
	        Document document = new Document();
	        ByteArrayOutputStream baos = new ByteArrayOutputStream();
	        PdfWriter.getInstance(document, baos);
	        
			Operaciones operaciones =(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ?", Parser.mkLong(req.getParameter("idOper")));
			VwClientesProspecto vwClientesProspecto =(VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			Fisicas fisicas =(Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ?", vwClientesProspecto.getIdPersona());
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones =(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

			Date fechaNacimiento = null;
			if(fisicas != null) {
				if(fisicas.getFechaNacimiento() != null) {
					fechaNacimiento = fisicas.getFechaNacimiento();
				}				
			}
			
			CatParametros aplicaFusionSeguroVida = (CatParametros) siafaManejador.findUniqueByProperty("descripcion", "FUSION_VIDA_FUNERARIO", CatParametros.class);
			boolean banderaActivoFusion = false;
			
			if(aplicaFusionSeguroVida!=null && "ACTIVO".equals(aplicaFusionSeguroVida.getValor())) {
				banderaActivoFusion= true;
			}
			
			List<FmatfTSeguroAccFusionados> fmatfTSeguroAccFusionadosLista = (List<FmatfTSeguroAccFusionados>) siafaManejador.findByProperties(FmatfTSeguroAccFusionados.class, "id.idProsOper = ? and id.idAccesorioFinanciado = 14 ",operaciones.getProspectoOperaciones().getIdProsOper());
			List<Amortizaciones> amortizacioneslList = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? order by id.numeroRecibo desc ",operaciones.getIdOper());
		    document.open();
	        document.add(tablaTitulo());
	        document.add(estructuraSubtablas(vwClientesProspecto.getNombreCompletoN(),fechaNacimiento,operaciones.getNumeroContrato(),operaciones.getFechaFirma(),cotizaciones.getPlazo(),operaciones.getProspectoOperaciones().getIdProsOper(),operaciones.getIdOper(),fmatfTSeguroAccFusionadosLista,amortizacioneslList,banderaActivoFusion));
	        document.add(tablaEntregaCertificados(fmatfTSeguroAccFusionadosLista,banderaActivoFusion));
	        document.add(tablaFirmas(vwClientesProspecto.getNombreCompletoN()));
	        
	        if(document!=null)
	           document.close();
	        if(falla==0){
	          res.setContentType("application/pdf");
	          res.setContentLength(baos.size());
	          ServletOutputStream out = res.getOutputStream();
	          baos.writeTo(out);
	          out.flush();
	        }else {
	            res.sendRedirect("errorPage.jsp");
	    	}
	        
	    } catch (IllegalStateException ie) {
	    	Logger.log(Logger.ERROR,"En relrep1  : " + ie.toString());
	    	ie.printStackTrace();
	    	try{
	            res.sendRedirect("errorPage.jsp");
	    	} catch(Exception e){
	             Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	    	}
	    } catch (DocumentException de) {
	       Logger.log(Logger.ERROR,"Error  : " + de + de.getMessage());
	       de.printStackTrace();
	       try{
	            res.sendRedirect("errorPage.jsp");
	       } catch(Exception e){
	            Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	       }
	    } catch (Exception ex) {
	    	Logger.log(Logger.ERROR,"Error EXC : " + ex + ex.getMessage());
	    	ex.printStackTrace();
	    	try{
	    		res.sendRedirect("errorPage.jsp");
	    	} catch(Exception e){
	            Logger.log(Logger.ERROR,"ERROR  al intentar redireccioner a la pagina de Error : " + e.toString());
	        }
	    }
	}



	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		
	    generaRelacion(request, response);
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		
	}

	
}