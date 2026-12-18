package finanmadrid.pdf.documentos;

import hildebrando.framework.util.FechaUtil;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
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
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosSolicitanteVO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.EstudioCreditoForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.autorizaciones.DatosProspectoVehiculoSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.observaciones.ConsultaObservacionesSqlFilter;
import finanmadrid.persistencia.filters.solicitud.AccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatTiposBanxico;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.NvoScoringOperacion;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.ScoringOperacion;
import finanmadrid.persistencia.pojo.ScoringPerfil;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.SqlDatosProspectoVehiculo;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;

public class EstudioCreditoPDF extends SiafaAction {
	private static Log log = LogFactory.getLog(EstudioCreditoPDF.class);
	private ScoringService scoringManejador;
	private NvoScoringService nvoScoringManejador;
	private CalificarService calificarManejador;
	
	private Font A8 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font A8n = FontFactory.getFont(FontFactory.TIMES, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	private Font ABlanco = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0xFF, 0xFF, 0xFF));
	private Font ATitulo = FontFactory.getFont(FontFactory.TIMES, 10, Font.BOLD, new Color(0x00, 0x00, 0x00));

	/**
	 * Inicio de la generación del Estudio de Credito
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		try {
			EstudioCreditoForm estudioCreditoForm = (EstudioCreditoForm) form;
			log.info(obtenerUsuario(request.getSession()).getUsuario() + ": Iniciando generación de EstudioCreditoPDF con solicitud:" + estudioCreditoForm.getIdProsOper());
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			@SuppressWarnings("unused")
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.add(headerLogo());

			ConsultaObservacionesSqlFilter sqlFilter = new ConsultaObservacionesSqlFilter(estudioCreditoForm.getIdProsOper());
			List<ObservacionOperaciones> obsOperaciones = (List<ObservacionOperaciones>) getFilterService().findBySqlFilter(sqlFilter);
			
			
			String comentarioAnalista = "";
			String usuarioAnalista = "";

			for (ObservacionOperaciones element : obsOperaciones) {
				if (element.getObservacion().length() >= 39) {
					comentarioAnalista = element.getObservacion().substring(0, 39);
					if ("LA SOLICITUD SE CALIFICO COMO: APROBADO".equals(comentarioAnalista)) {
						usuarioAnalista = element.getUsuario();
					}
				}
			}

			consultarScoring(estudioCreditoForm, estudioCreditoForm.getIdProsOper());
			consultarScoringNvo(estudioCreditoForm, estudioCreditoForm.getIdProsOper());
			
			if (!usuarioAnalista.equals("")) {
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",
						estudioCreditoForm.getIdProsOper());
				CatStatusOperacion catStatusOperacion = (CatStatusOperacion) getSiafaManejador().findUniqueByProperties(CatStatusOperacion.class, "cveStatus = ? ",
						prospectoOperaciones.getCatStatusOperacion().getCveStatus());

				Paragraph p1 = new Paragraph("Caratula de Estudio de Crédito ", ATitulo);
				p1.add(new Phrase("", ATitulo));
				p1.setAlignment(Element.ALIGN_CENTER);
				document.add(p1);

				Paragraph p2 = new Paragraph("Resultado del Estudio de Crédito                                No. Solicitud " + estudioCreditoForm.getIdProsOper() + " ", ATitulo);
				p2.add(new Phrase("", ATitulo));
				p2.setAlignment(Element.ALIGN_LEFT);
				document.add(p2);

				AccesoriosFinanciadosSqlFilter filter = new AccesoriosFinanciadosSqlFilter(estudioCreditoForm.getIdProsOper());
				filter.setUniqueOperation(UniqueOperation.single());
				SqlAccesorios accesorios = (SqlAccesorios) getFilterService().getUniqueResultBySqlFilter(filter);

				DatosProspectoVehiculoSqlFilter datosProspectoVehiculoSqlFilter = new DatosProspectoVehiculoSqlFilter(estudioCreditoForm.getIdProsOper());
				datosProspectoVehiculoSqlFilter.setUniqueOperation(UniqueOperation.single());
				SqlDatosProspectoVehiculo datosVehiculo = (SqlDatosProspectoVehiculo) getFilterService().getUniqueResultBySqlFilter(datosProspectoVehiculoSqlFilter);

				if (TipoPersona.FISICA.getId().equals(datosVehiculo.getTipoPersona())) {
					document.add(tablaResultadoEstudioFisicas(obsOperaciones, datosVehiculo, accesorios, estudioCreditoForm.getIdProsOper(), estudioCreditoForm));
					document.add(tablaResultadoConclusionAnalista(obsOperaciones,  obtenerConclusion(catStatusOperacion.getCveStatus())));
				} else {
					document.add(tablaResultadoEstudioMorales(obsOperaciones, datosVehiculo, accesorios, estudioCreditoForm.getIdProsOper(), estudioCreditoForm));
					document.add(tablaResultadoConclusionAnalista(obsOperaciones,  obtenerConclusion(catStatusOperacion.getCveStatus())));
				}
				ArrayList<String> lista= calificarManejador.obtenerDescExcepciones(estudioCreditoForm.getIdProsOper());
				if(lista.size() >0)
					document.add( construirTablaExcepciones(lista));

			} else {
				document.add(tablaSinObservaciones());
			}

			if (document != null) {
				document.close();
			}
			response.setContentType("application/pdf");
			response.setContentLength(baos.size());
			ServletOutputStream out = response.getOutputStream();
			baos.writeTo(out);
			out.flush();

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar init en Estudio Credito PDF.");
		}
		return null;
	}

	/**
	 * 
	 * @param estatus
	 * @return
	 * @throws FinanMadridException
	 */
	private String obtenerConclusion(Long estatus) throws FinanMadridException {
		try {
			if (estatus.equals(16L) || estatus.equals(5L)) {
				return "Aprobado()   Rechazado(X)";
			} else {
				return "Aprobado(X)   Rechazado()";
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al obtenerConclusion de Estudio de Credito.");
		}
	}

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	private Paragraph headerLogo() throws FinanMadridException {
		try {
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
			throw new FinanMadridException(e, "error.general", "Error al generar headerLogo de Estudio Credito PDF.");
		}
	}

	/**
	 * 
	 * @param obsOperaciones
	 * @param datosVehiculo
	 * @param accesorios
	 * @param idProsOper
	 * @param estudioCreditoForm
	 * @param conclusion
	 * @return
	 * @throws FinanMadridException
	 */
	private Table tablaResultadoEstudioFisicas(List<ObservacionOperaciones> obsOperaciones, SqlDatosProspectoVehiculo datosVehiculo, SqlAccesorios accesorios, Long idProsOper,
			EstudioCreditoForm estudioCreditoForm) throws FinanMadridException {
		try {
 			Table table = new Table(4);
			int H2widths[] = { 25, 25, 25, 25 };
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			String observaciones= "";
			String refPersonales = "";
			String refLaborales = "";
			String refAvales = "";
			String refEstudio = "";
			
			String comentarioAutorizacion = "";
			if (!obsOperaciones.isEmpty()) {

				for (ObservacionOperaciones element : obsOperaciones) {
					if (element.getObservacion().length() >= 39) {
						comentarioAutorizacion = element.getObservacion().substring(0, 39);
						if ("LA SOLICITUD SE CALIFICO COMO: APROBADO".equals(comentarioAutorizacion)) {
							observaciones = element.getObservacion();
							refPersonales = element.getReferenciasPersonales();
							refLaborales = element.getReferenciasLaborales();
							refAvales = element.getReferenciasAval();
							refEstudio = element.getResultadoEstudioSocio();
						}
					}
				}

			}
			
			ScoringPerfil titular = null;
			if(estudioCreditoForm.getTitular()!=null){
				construirDatosPersonalesInterviniente(estudioCreditoForm.getTitular(), table);
			}else{
				
				for (ScoringPerfil perfil : estudioCreditoForm.getPerfilesList()) {
					if (Rol.TITULAR.getIdLong().equals(perfil.getRol().getIdRol())) {
						titular = perfil;
						break;
					}
				}
				construirDatosPersonalesInterviniente(titular, table);	
			}
			
			
			p = new Phrase(8, "Valor Total del Vehículo", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Importe Total a Financiar", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Mensualidad", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Plazo", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(datosVehiculo.getValorVehiculo()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);
			VwMontoFinanciado vwMontoFinanciado = (VwMontoFinanciado) getSiafaManejador().findUniqueByProperties(VwMontoFinanciado.class, "idProsOper = ? ", idProsOper);

			p = new Phrase(8, Str.toMoneda(vwMontoFinanciado.getMonto()), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(datosVehiculo.getMensualidad()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, datosVehiculo.getPlazo() + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "\n", A8);
			cell = new Cell(p);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			p = new Phrase(8, "Datos del Vehiculo a Adquirir", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Tipo: " + datosVehiculo.getTipoVehiculo() + "    Marca: " + datosVehiculo.getMarca() + "    Modelo: " + datosVehiculo.getModelo() + "    AÑO: "
					+ datosVehiculo.getAnio(), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);

			
			if(estudioCreditoForm.getTitular()!=null){
				construirScoringInterviniente(estudioCreditoForm.getTitular(), table, idProsOper);
				if(estudioCreditoForm.getMejorAval()!=null){
					construirDatosPersonalesInterviniente(estudioCreditoForm.getMejorAval(), table);
					construirScoringInterviniente(estudioCreditoForm.getMejorAval(), table, idProsOper);
				}

				
				construirScoringOperacion(estudioCreditoForm.getScoringOperacionNvo(), table,idProsOper );					
			}else{
				construirScoringInterviniente(titular, table, idProsOper);
				
				for (ScoringPerfil perfil : estudioCreditoForm.getPerfilesList()) {
					if (Rol.AVAL.getIdLong().equals(perfil.getRol().getIdRol())) {
						construirDatosPersonalesInterviniente(perfil, table);
						construirScoringInterviniente(perfil, table, idProsOper);
					}
				}
				
				construirScoringOperacion(estudioCreditoForm.getScoringOperacion(), table,idProsOper);	
			}
			
			

			p = new Phrase(8, "\n", ABlanco);
			cell = new Cell(p);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);
			
			p = new Phrase(8, "\n", ABlanco);
			cell = new Cell(p);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);
			
			p = new Phrase(8, "\n", ABlanco);
			cell = new Cell(p);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			p = new Phrase(8, "Observaciones", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			if (observaciones == null) {
				observaciones = "";
			}
			p = new Phrase(8, observaciones, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);
			
			p = new Phrase(8, "Resultado del Estudio Socioeconómico (en su caso)", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			if (refEstudio == null) {
				refEstudio = "";
			}
			p = new Phrase(8, ("_" + refEstudio), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, "Resultado de la confirmación de referencias personales", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			if (refPersonales == null) {
				refPersonales = "";
			}
			p = new Phrase(8, "_" + refPersonales + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, "Resultado de la confirmación de referencias laborales", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			if (refLaborales == null) {
				refLaborales = "";
			}
			p = new Phrase(8, "_" + refLaborales + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, "Resultado de la confirmación con el Obligado Solidario", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			if (refAvales == null) {
				refAvales = "";
			}
			p = new Phrase(8, "_" + refAvales + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);

			return table;
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaResultadoEstudioFisicas de Estudio Credito PDF.");
		}
	}

	private Table tablaResultadoConclusionAnalista(List<ObservacionOperaciones> obsOperaciones, String conclusion) throws FinanMadridException {
		try {
 			Table table = new Table(4);
			int H2widths[] = { 14, 25, 25, 37 };
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			String usuario = "";
			String fechaObservacion="";
			String perfilUsuario="";
			
			String comentarioAutorizacion = "";
			if (!obsOperaciones.isEmpty()) {
				for (ObservacionOperaciones element : obsOperaciones) {
					if (element.getObservacion().length() >= 39) {
						comentarioAutorizacion = element.getObservacion().substring(0, 39);
						if ("LA SOLICITUD SE CALIFICO COMO: APROBADO".equals(comentarioAutorizacion)) {
							usuario = element.getUsuario();
							fechaObservacion  = FechaUtil.getFechaFormateada(element.getFechaObservacion(), "dd/MM/yyyy");
						}
					}
				}
			}
			
			p = new Phrase(8, "CONCLUSIÓN:  ", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);
			
			p = new Phrase(8, conclusion , A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "Nombre Analista de Crédito:  ", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);
			
			
			p = new Phrase(8, obtenerNombreAnalista(usuario) , A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "FECHA:  ", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);
			
			p = new Phrase(8, fechaObservacion, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);
			
			perfilUsuario = obtenerPerfilUsuario(usuario);
			p = new Phrase(8, "Usuario:  ", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);
			
			p = new Phrase(8, usuario  , A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);
			
			p = new Phrase(8, "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);
			
			p = new Phrase(8, "Perfil:  ", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);
			
			p = new Phrase(8, perfilUsuario , A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			return table;
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaResultadoEstudioFisicas de Estudio Credito PDF.");
		}
	}
	private void construirDatosPersonalesInterviniente(DatosSolicitanteVO scoringPerfil, Table table) throws FinanMadridException {
		try {
			Phrase p = null;
			Cell cell = null;
			
			String rol = "Cliente";
			if (Rol.AVAL.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				rol = "Obligado Solidario";
				
				p = new Phrase(2, "\n", ABlanco);
				cell = new Cell(p);
				cell.setColspan(4);
				cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
				table.addCell(cell);
			}
			
			p = new Phrase(8, "Nombre completo del "+rol, ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(99, 00, 00));
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, scoringPerfil.getNombreCompleto(), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al construir datos personales de interviniente");
		}
	}
	private void construirDatosPersonalesInterviniente(ScoringPerfil scoringPerfil, Table table) throws FinanMadridException {
		try {
			Phrase p = null;
			Cell cell = null;
			
			String rol = "Cliente";
			if (Rol.AVAL.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				rol = "Obligado Solidario";
				
				p = new Phrase(2, "\n", ABlanco);
				cell = new Cell(p);
				cell.setColspan(4);
				cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
				table.addCell(cell);
			}
			
			p = new Phrase(8, "Nombre completo del "+rol, ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(99, 00, 00));
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, scoringPerfil.getSolicitante().getNombreCompletoN(), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(4);
			table.addCell(cell);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al construir datos personales de interviniente");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private void construirScoringInterviniente(DatosSolicitanteVO scoringPerfil, Table table, Long idProsOper) throws FinanMadridException {
		try {
			
			String rol = "Cliente";
			if (Rol.AVAL.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				rol = "Obligado Solidario";
			}
			
			Phrase p = new Phrase(8, "Capacidad de pago", ABlanco);
			Cell cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			
			
			if (Rol.TITULAR.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				p = new Phrase(8, "Dictamen CI SCORE "+rol, ABlanco);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				cell.setBackgroundColor(new Color(99, 00, 00));
				table.addCell(cell);
				
				p = new Phrase(8, "Dictamen Variable de Credito "+rol, ABlanco);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				cell.setBackgroundColor(new Color(99, 00, 00));
				table.addCell(cell);
			
			}else if (Rol.AVAL.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				
				p = new Phrase(8, "Dictamen Variable de Credito "+rol, ABlanco);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(2);
				cell.setBackgroundColor(new Color(99, 00, 00));
				table.addCell(cell);
				
			}
			
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) 
			siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);


			if (scoringPerfil != null) {
				if(scoringPerfil.getCapacidadPago() != null)
					if(scoringPerfil.getCapacidadPago()<= 0.0)
						scoringPerfil.setCapacidadPago(0.0);
				p = new Phrase(8, (scoringPerfil.getCapacidadPago() == null ? "" : scoringPerfil.getCapacidadPago().toString()), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(2);
				table.addCell(cell);
				
				
				
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
				Cotizaciones cotizaciones = 
					(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				CondicionesTarifa condicionesTarifa = 
					(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
				List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class
						, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());

				
				if (Rol.TITULAR.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
					
					if(!relTarifaVarianteList.isEmpty()){
						p = new Phrase(8, ("NA"), A8);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(1);
						table.addCell(cell);
							
					}else{
						p = new Phrase(8, (fmatFtScoringTripartito.getDictamenCiScoreTitular() == null ? "" : fmatFtScoringTripartito.getDictamenCiScoreTitular()), A8);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(1);
						table.addCell(cell);
							
					}
					
					
					

					p = new Phrase(8, (fmatFtScoringTripartito.getScoringVariablesCreditoTitular() == null ? "" : fmatFtScoringTripartito.getScoringVariablesCreditoTitular()), A8);
					cell = new Cell(p);
					cell.setHorizontalAlignment(Element.ALIGN_CENTER);
					cell.setColspan(1);
					table.addCell(cell);
					
					
				}else if (Rol.AVAL.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				
					
					if(!relTarifaVarianteList.isEmpty()){
						p = new Phrase(8, ("NA"), A8);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(2);
						table.addCell(cell);
							
					}else{
						p = new Phrase(8, (fmatFtScoringTripartito.getScoringVariablesCreditoAval() == null ? "" : fmatFtScoringTripartito.getScoringVariablesCreditoAval()), A8);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(2);
						table.addCell(cell);
							
					}
				
					
					
				}
				

				
				
				
			} else {
				p = new Phrase(8, "------", A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(2);
				table.addCell(cell);

				p = new Phrase(8, "------", A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);

				p = new Phrase(8, "------", A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al construir datos Scoring en Estudio de Credito");
		}
	}
	private void construirScoringInterviniente(ScoringPerfil scoringPerfil, Table table, Long idProsOper) throws FinanMadridException {
		try {
			
			String rol = "Cliente";
			if (Rol.AVAL.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				rol = "Obligado Solidario";
			}
			
			Phrase p = new Phrase(8, "Scoring Buro de Crédito", ABlanco);
			Cell cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Modelo de Decisión "+rol, ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Balance de Caja", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			if (scoringPerfil != null) {
				p = new Phrase(8, (scoringPerfil.getDictamenBuroCredito() == null ? "" : scoringPerfil.getDictamenBuroCredito().getDescripcion()), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);

				p = new Phrase(8, scoringPerfil.getDictamenPerfil() == null ? "" : scoringPerfil.getDictamenPerfil().getDescripcion(), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);

				p = new Phrase(8, (scoringPerfil.getRatioCobertura() == null ? 0.0 : Parser.round(scoringPerfil.getRatioCobertura())) + "  "
						+ ((scoringPerfil.getDictamenBalanceCaja() == null) ? "" : scoringPerfil.getDictamenBalanceCaja().getDescripcion()), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(2);
				table.addCell(cell);
			} else {
				p = new Phrase(8, "------", A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);

				p = new Phrase(8, "------", A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(1);
				table.addCell(cell);

				p = new Phrase(8, "------", A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(2);
				table.addCell(cell);

			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al construir datos Scoring en Estudio de Credito");
		}
	}
	
	@SuppressWarnings("unchecked")
	private void construirScoringOperacion(ScoringOperacion scoringOperacion, Table table, Long idProsOper) throws FinanMadridException {
		try {
			Phrase p = null;
			Cell cell = null;
			
			p = new Phrase(8, "DICTAMEN FINAL DE LA OPERACIÓN", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(99, 00, 00));
			cell.setColspan(4);
			table.addCell(cell);

			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) 
			siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);

			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CondicionesTarifa condicionesTarifa = 
				(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
			List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class
					, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());

			if(!relTarifaVarianteList.isEmpty()){
				p = new Phrase(8, ("NA"), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(4);
				table.addCell(cell);
				
			}else{
				
				p = new Phrase(8, (fmatFtScoringTripartito.getFmatftCatDictamenTripartito()==null?"":fmatFtScoringTripartito.getFmatftCatDictamenTripartito().getDescripcion()), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(4);
				table.addCell(cell);
			}	

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al construir datos personales de interviniente");
		}
	}
	@SuppressWarnings("unchecked")
	private void construirScoringOperacion(NvoScoringOperacion scoringOperacion, Table table,Long idProsOper) throws FinanMadridException {
		try {
			Phrase p = null;
			Cell cell = null;
			
			p = new Phrase(8, "DICTAMEN FINAL DE LA OPERACIÓN", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(99, 00, 00));
			cell.setColspan(4);
			table.addCell(cell);

			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) 
			siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);

			
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CondicionesTarifa condicionesTarifa = 
				(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
			List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class
					, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());

			if(!relTarifaVarianteList.isEmpty()){
				p = new Phrase(8,  ("NA"), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(4);
				table.addCell(cell);
				
			}else{
				p = new Phrase(8,  (fmatFtScoringTripartito.getFmatftCatDictamenTripartito()==null?"":fmatFtScoringTripartito.getFmatftCatDictamenTripartito().getDescripcion()), A8);
				cell = new Cell(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setColspan(4);
				table.addCell(cell);
				
			}	
			

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al construir datos personales de interviniente");
		}
	}	
	private Table construirTablaExcepciones(ArrayList<String> listaDescripciones) throws FinanMadridException {
			Table table ;
		int H2widths[] = { 25, 25, 25, 25 };
		
		try {
			table = new Table(4);
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			Phrase p = new Phrase(8, "Motivos de Excepción", ABlanco);
			Cell cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Perfil de Autorización", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);
			
			String descPerfil =listaDescripciones.get(listaDescripciones.size()-1);
			int indice= 0;
			for(String descripcion:listaDescripciones){
				if(indice==0){
					p = new Phrase(8, descripcion, A8);
					cell = new Cell(p);
					cell.setHorizontalAlignment(Element.ALIGN_CENTER);
					cell.setColspan(2);
					table.addCell(cell);

					p = new Phrase(8, descPerfil, A8);
					cell = new Cell(p);
//					cell.setBorder(Cell.NO_BORDER);
					cell.setHorizontalAlignment(Element.ALIGN_CENTER);
					cell.setColspan(2);
					table.addCell(cell);
				}else{
					if(indice+1 < listaDescripciones.size()){
						p = new Phrase(8, descripcion, A8);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(2);
						table.addCell(cell);

						p = new Phrase(8, " ", A8);
						cell = new Cell(p);
						cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						cell.setColspan(2);
						table.addCell(cell);	
					}
				}
					
				indice ++;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al construir datos Excepciones");
		}
		return table;
	}

	/**
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerNombreAnalista(String usuario) throws FinanMadridException {
		try {
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", usuario);
			RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) getSiafaManejador().findUniqueByProperties(RelUsuarioNivel.class, "catUsuarios.idUsuario = ? ", catUsuarios.getIdUsuario());
			DatosPerNiveles datosPerNiveles = (DatosPerNiveles) getSiafaManejador().findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ? ", relUsuarioNivel.getIdDatosPerNivel());
			return datosPerNiveles.getNombreCompletoN();

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar obtenerNombreAnalista de Estudio Credito PDF.");
		}
	}
	public String obtenerPerfilUsuario(String usuario){
		String perfil = "";
		List<RelUsuarioPerfiles> relUsuarios = (List<RelUsuarioPerfiles>) siafaManejador.findByProperty("id.catUsuarios.usuario", usuario, RelUsuarioPerfiles.class);
		for(RelUsuarioPerfiles rel:relUsuarios){
			perfil =rel.getId().getCatPerfiles().getDescripcion();
		}
		return perfil;
	}

	/**
	 * 
	 * @param obsOperaciones
	 * @param datosVehiculo
	 * @param accesorios
	 * @param idProsOper
	 * @param estudioCreditoForm
	 * @param conclusion
	 * @return
	 * @throws FinanMadridException
	 */
	private Table tablaResultadoEstudioMorales(List<ObservacionOperaciones> obsOperaciones, SqlDatosProspectoVehiculo datosVehiculo, SqlAccesorios accesorios, Long idProsOper,
			EstudioCreditoForm estudioCreditoForm) throws FinanMadridException {

		try {
			Table table = new Table(6);
			int H2widths[] = { 16, 16, 16, 16, 16, 16 };
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);

			Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class,
					"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 15 and statusActivo = 'S' ", idProsOper);
			InfEconomicaMoral infEconomicaMoral = (InfEconomicaMoral) getSiafaManejador().findUniqueByProperties(InfEconomicaMoral.class, "idIem = ?  ", prospecto.getId().getIdAccesorio());
			CatClavesBanxico catClavesBanxico = (CatClavesBanxico) getSiafaManejador().findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ?  ",
					infEconomicaMoral.getCatClavesBanxico().getCveClaveBanxico());
			CatTiposBanxico catTiposBanxico = (CatTiposBanxico) getSiafaManejador().findUniqueByProperties(CatTiposBanxico.class, "cveTipoBanxico = ?  ",
					catClavesBanxico.getCatTiposBanxico().getCveTipoBanxico());

			String observaciones = "";
			String resultadoEstudioSocioeconomico = "";
			String resultadoReferenciasLaborales = "";
			String resultadoObligadoSolidario = "";
			String resultadoBuroCredito = "";
			String resultadoValidacionTelefonica = "";
			String resultadoReferenciasPersonales = "";
//			String usuario = "";
			String comentarioAutorizacion = "";
			if (!obsOperaciones.isEmpty()) {

				for (ObservacionOperaciones element : obsOperaciones) {
					if (element.getObservacion().length() >= 39) {
						comentarioAutorizacion = element.getObservacion().substring(0, 39);
						if ("LA SOLICITUD SE CALIFICO COMO: APROBADO".equals(comentarioAutorizacion)) {

							observaciones = element.getObservacion();
							resultadoEstudioSocioeconomico = element.getResultadoEstudioSocio();
							resultadoReferenciasLaborales = element.getReferenciasLaborales();
							resultadoObligadoSolidario = element.getReferenciasAval();
							resultadoBuroCredito = element.getResultadoBuroMoral();
							resultadoValidacionTelefonica = element.getResultadoTelefonicoMoral();
							resultadoReferenciasPersonales = element.getReferenciasPersonales();
//							usuario = element.getUsuario();
						}
					}
				}

			}

			p = new Phrase(8, "Nombre de la Empresa", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(99, 00, 00));
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, "RFC", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(99, 00, 00));
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, datosVehiculo.getNombre(), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(4);
			table.addCell(cell);

			p = new Phrase(8, datosVehiculo.getRfc(), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, "Actividad de la Empresa", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, catTiposBanxico.getTipoBanxico(), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Valor Total del Vehículo", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Importe Total a Financiar", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Mensualidad", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Plazo (meses)", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(datosVehiculo.getValorVehiculo()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			VwMontoFinanciado vwMontoFinanciado = (VwMontoFinanciado) getSiafaManejador().findUniqueByProperties(VwMontoFinanciado.class, "idProsOper = ? ", idProsOper);

			p = new Phrase(8, Str.toMoneda(vwMontoFinanciado.getMonto()), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(datosVehiculo.getMensualidad()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, datosVehiculo.getPlazo() + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "\n", A8);
			cell = new Cell(p);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			p = new Phrase(8, "Datos del Vehiculo a Adquirir", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Tipo: " + datosVehiculo.getTipoVehiculo() + "    Marca: " + datosVehiculo.getMarca() + "    Modelo: " + datosVehiculo.getModelo() + "    AÑO: "
					+ datosVehiculo.getAnio(), A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);
			
			p = new Phrase(8, "INFORMACIÓN ECONOMICA\n", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "FACTURACIÓN\n", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Facturación ultimo ejercicio", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Facturación último mes", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Utilidad Neta Último Ejercicio", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getFacturacionUltimoEjercicio()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getFacturacionUltimoMes()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getUtilidadUltimoEjercicio()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, "Activo\n", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Total Circulante", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Total  Fijo", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Total Deudores", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "SUMA EL ACTIVO: ", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getActivoCirculante()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getActivoFijo()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getDeudores()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda((infEconomicaMoral.getActivo())) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "Pasivo\n", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Total Corto Plazo", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Total Largo Plazo", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Total Acredores", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "SUMA EL PASIVO", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getPasivoCortoPlazo()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getPasivoLargoPlazo()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getAcredores()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getPasivo()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(1);
			table.addCell(cell);

			p = new Phrase(8, "Capital\n", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Capital Social", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Capital Contable", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, "Activo = Pasivo + Capital Contable", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			cell.setBackgroundColor(new Color(99, 00, 00));
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getCapitalSocial()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getCapitalContable()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			
			p = new Phrase(8, Str.toMoneda(infEconomicaMoral.getPasivo() + infEconomicaMoral.getCapitalContable()) + "", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(2);
			table.addCell(cell);

			p = new Phrase(8, "RAZONES FINANCIERAS\n", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "UTILIDAD OPERATIVA SOSTENIDA ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			double utilidadOperativaAct= (infEconomicaMoral.getUtilidadOperativaActual()==null?0.0:infEconomicaMoral.getUtilidadOperativaActual());
			double utilidadOperativaAnt= (infEconomicaMoral.getUtilidadOperativaAnterior()==null?0.0:infEconomicaMoral.getUtilidadOperativaAnterior());
			double cociente =0.0;
			
			if(utilidadOperativaAnt!=0){
				cociente= (utilidadOperativaAct/utilidadOperativaAnt)-1;
				cociente = cociente*100;
			}
			DecimalFormat df1 = new DecimalFormat("#.##");
			df1.setRoundingMode(RoundingMode.CEILING);				
		    
			p = new Phrase(8,df1.format(cociente) + "%" , A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "APALANCAMIENTO FINANCIERO", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);
			
			Double preliminar =(infEconomicaMoral.getBancosCortoPlazo()==null?0.0:infEconomicaMoral.getBancosCortoPlazo())+
					(infEconomicaMoral.getFilialesCortoPlazo()==null?0.0:infEconomicaMoral.getFilialesCortoPlazo())+
					(infEconomicaMoral.getBancosLargoPlazo()==null?0.0:infEconomicaMoral.getBancosLargoPlazo())+
					(infEconomicaMoral.getFilialesLargoPlazo()==null?0.0:infEconomicaMoral.getFilialesLargoPlazo());
			
			
			if(infEconomicaMoral.getEbitda() == null ||infEconomicaMoral.getEbitda() ==0)
				p = new Phrase(8, "0" , A8);
			else {
				DecimalFormat df = new DecimalFormat("#.00");
				preliminar =preliminar/infEconomicaMoral.getEbitda();
				
				p = new Phrase(8, df.format(preliminar), A8);
			}
				

			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "LIQUIDEZ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if(infEconomicaMoral.getPasivoCortoPlazo()==0)
				p = new Phrase(8,"0", A8);
			else{
				DecimalFormat df = new DecimalFormat("#.00");
				p = new Phrase(8,new Double(df.format( infEconomicaMoral.getActivoCirculante()/infEconomicaMoral.getPasivoCortoPlazo())).toString(), A8);
			}
				
			
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);
			
			p = new Phrase(8, "", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			p = new Phrase(8, "Observaciones", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if (observaciones == null) {
				observaciones = "";
			}
			p = new Phrase(8, observaciones, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Resultado del Estudio Socioeconomico ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if (resultadoEstudioSocioeconomico == null) {
				resultadoEstudioSocioeconomico = "";
			}
			p = new Phrase(8, "_" + resultadoEstudioSocioeconomico, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Referencias Comerciales ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if (resultadoReferenciasPersonales == null) {
				resultadoReferenciasPersonales = "";
			}
			p = new Phrase(8, "_" + resultadoReferenciasPersonales, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Referencias Laborales ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if (resultadoReferenciasLaborales == null) {
				resultadoReferenciasLaborales = "";
			}
			p = new Phrase(8, "_" + resultadoReferenciasLaborales, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Referencias Laborales del Oblligado Solidario ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if (resultadoObligadoSolidario == null) {
				resultadoObligadoSolidario = "";
			}
			p = new Phrase(8, "_" + resultadoObligadoSolidario, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Resultado del buro de Crédito ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if (resultadoBuroCredito == null) {
				resultadoBuroCredito = "";
			}
			p = new Phrase(8, "_" + resultadoBuroCredito, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

			p = new Phrase(8, "Resultado verificaciones telefónicas ", A8n);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
			table.addCell(cell);

			if (resultadoValidacionTelefonica == null) {
				resultadoValidacionTelefonica = "";
			}
			p = new Phrase(8, "_" + resultadoValidacionTelefonica, A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(6);
			table.addCell(cell);

//			p = new Phrase(8, "CONCLUSIÓN", A8n);
//			cell = new Cell(p);
//			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			cell.setColspan(3);
//			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
//			table.addCell(cell);
//
//			p = new Phrase(8, "Nombre y Firma Analista de Crédito", A8n);
//			cell = new Cell(p);
//			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			cell.setColspan(3);
//			cell.setBackgroundColor(new Color(0xCC, 0xCC, 0xCC));
//			table.addCell(cell);
//
//			p = new Phrase(8, conclusion, A8);
//			cell = new Cell(p);
//			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			cell.setColspan(3);
//			table.addCell(cell);
//
//			p = new Phrase(8, "" + obtenerNombreAnalista(usuario) + "  " + usuario, A8);
//			cell = new Cell(p);
//			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//			cell.setColspan(3);
//			table.addCell(cell);

			p = new Phrase(8, "\n\n\n", A8);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			cell.setColspan(3);
			table.addCell(cell);

			return table;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaResultadoEstudioMorales de Estudio Credito PDF.");
		}
	}

	/**
	 * Seteo de Scoring a la Forma del Estudio de Credito
	 * 
	 * @param estudioCreditoForm
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void consultarScoring(final EstudioCreditoForm estudioCreditoForm, final Long idProsOper) throws FinanMadridException {
		try {
			ScoringOperacion scoringOperacion = scoringManejador.consultarScoring(idProsOper);
			estudioCreditoForm.setScoringOperacion(scoringOperacion);
			estudioCreditoForm.setPerfilesList((List<ScoringPerfil>) getSiafaManejador().findByProperty("scoringOperacion.prospectoOperaciones.idProsOper", idProsOper, ScoringPerfil.class));
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al consultar consultarScoring de Estudio Credito PDF.");
		}

	}
	/**
	 * Seteo de Scoring a la Forma del Estudio de Credito
	 * 
	 * @param estudioCreditoForm
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void consultarScoringNvo(final EstudioCreditoForm estudioCreditoForm, final Long idProsOper) throws FinanMadridException {
		try {
			NvoScoringOperacion nvoSscoringOperacion =nvoScoringManejador.buscarDatosDictamenOp(idProsOper);
			
			DatosSolicitanteVO titular = null;
			DatosSolicitanteVO mejorAval = null;
			if(nvoSscoringOperacion !=null){
				titular = nvoScoringManejador.buscarDatosDictamenInd(nvoSscoringOperacion, Rol.TITULAR.getIdLong());
				mejorAval = nvoScoringManejador.buscarDatosDictamenInd(nvoSscoringOperacion, Rol.AVAL.getIdLong());
					
				estudioCreditoForm.setScoringOperacionNvo(nvoSscoringOperacion);	
				estudioCreditoForm.setTitular(titular);
				estudioCreditoForm.setMejorAval(mejorAval);	
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al consultar consultarScoring de Estudio Credito PDF.");
		}

	}
	/**
	 * Tabla para determinar cuando no hay observaciones por parte del analista
	 * del credito ta
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	private Table tablaSinObservaciones() throws FinanMadridException {

		try {
			Table table = new Table(6);
			int H2widths[] = { 16, 16, 16, 16, 16, 16 };
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);

			p = new Phrase(8, "El Estudio de Credito no se genera debido a falta de capura de observaciones para su calificación", ABlanco);
			cell = new Cell(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(new Color(99, 00, 00));
			cell.setColspan(6);
			table.addCell(cell);

			return table;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaSinObservaciones de Estudio Credito PDF.");
		}
	}

	public void setScoringManejador(ScoringService scoringManejador) {
		this.scoringManejador = scoringManejador;
	}

	public void setNvoScoringManejador(NvoScoringService nvoScoringManejador) {
		this.nvoScoringManejador = nvoScoringManejador;
	}

	public void setCalificarManejador(CalificarService calificarManejador) {
		this.calificarManejador = calificarManejador;
	}

}