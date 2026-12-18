package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.AccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtBitMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatfTSeguroExterno;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FormatNumber;

public class ContratoCIBancoMoralesPDF extends SiafaAction {
	private ActivaManejador activaManejador;
	private ActivacionRecaService activacionRecaManejador;
	private Cat2015Service catManejador;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	private AmortizacionService amortizacionManejador;

	protected int falla;
	protected Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12,
			Font.BOLD, new Color(0x00, 0x00, 0x00));
	protected Font a11nn = FontFactory.getFont(FontFactory.TIMES_BOLD, 5,
			Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
	protected Font a11c = FontFactory.getFont(FontFactory.TIMES, 9,
			Font.ITALIC, new Color(0x00, 0x00, 0x00));
	protected Font t5n = FontFactory.getFont(FontFactory.TIMES_BOLD, 9,
			Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.TIMES_BOLD, 9,
			Font.UNDERLINE);
	protected Font t6 = FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
			Font.NORMAL, new Color(0x00, 0x00, 0x00));
	public Font a10 = FontFactory.getFont(FontFactory.HELVETICA, 9,
			Font.NORMAL, new Color(0x00, 0x00, 0x00));
	public Font a10n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD,
			new Color(0x00, 0x00, 0x00));
	public Font t9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD,
			new Color(0x00, 0x00, 0x00));
	public Font a11 = FontFactory.getFont(FontFactory.HELVETICA, 9,
			Font.NORMAL, new Color(0x00, 0x00, 0x00));
	public Font a11n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD,
			new Color(0x00, 0x00, 0x00));

	public ActionForward init(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException {
		Document document = new Document();
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(request
				.getParameter("idOper")));
		AccesoriosFinanciadosSqlFilter filter = new AccesoriosFinanciadosSqlFilter(
				oper.getProsOper().getIdProsOper());
		filter.setUniqueOperation(UniqueOperation.single());
		SqlAccesorios accesorios = (SqlAccesorios) getFilterService()
				.getUniqueResultBySqlFilter(filter);
		falla = 0;
		try {

			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();

			document.add(headerLogoCaratula());
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(oper.getOperDB().getFechaFirma());

			matrix(document, oper, writer, calendar, accesorios);

			if (document != null) {
				document.close();
			}
			if (falla == 0) {
				response.setContentType("application/pdf");
				response.setContentLength(baos.size());
				ServletOutputStream out = response.getOutputStream();
				baos.writeTo(out);
				out.flush();
			} else {
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general",
					"Error al Generar Contrato PDF.");
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	protected void matrix(Document document, OperacionBean oper,
			PdfWriter writer, Calendar calendar, SqlAccesorios accesorios)
			throws Exception {

		@SuppressWarnings("unused")
		String tipoPersona = "";
		String porcentajeApertura = "";
		if (oper.getOper().getIdProsOper() != null) {
			List<Prospecto> prospecto = (List<Prospecto>) getSiafaManejador()
					.findByProperties(
							Prospecto.class,
							"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ",
							new Long(oper.getOper().getIdProsOper()));
			if (!prospecto.isEmpty()) {
				tipoPersona = TipoPersona.FISICA.getDescripcion();
			} else {
				tipoPersona = TipoPersona.MORAL.getDescripcion();
			}

			VwProsVehiculoCotizacion vw = (VwProsVehiculoCotizacion) getSiafaManejador()
					.findUniqueByProperty("idProsOper",
							new Long(oper.getOper().getIdProsOper()),
							VwProsVehiculoCotizacion.class);
			Double pApertura = vw.getCotizaciones().getCondicionesTarifa()
					.getComisionApertura();
			if (vw.getCotizaciones().getCatIva().getCveIva() != 5) {
				porcentajeApertura = pApertura.toString() + "% ";

			} else {
				porcentajeApertura = pApertura.toString() + "% ";

			}
		}

		Paragraph p1 = new Paragraph("" + " ", a11);
		p1.add(new Phrase("", ef1));
		document.add(p1);
		Phrase pr = new Phrase(0, "");
		document.add(pr);
		document.add(tablaNumeracionHojasCaratula("3"));
		Paragraph p2 = new Paragraph("", a11);
		p2.add(new Phrase("", a11));
		document.add(p2);
		document.add(tablaCatTasaMonto(oper, porcentajeApertura));

		document.newPage();
		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("4"));
		inicioDatosContrato0(document, writer, calendar, oper);

		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("5"));
		inicioDatosContrato1(document, writer, calendar, oper);

		inicioDatosContrato2(document, writer, calendar, oper);

		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("6"));
		inicioDatosContrato3(document, writer, calendar, oper);

		document.newPage();
		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("7"));
		inicioDatosContrato4(document, writer, calendar, oper);

		document.newPage();
		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("8"));
		inicioDatosContrato5(document, writer, calendar, oper);

		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("9"));
		inicioDatosContrato6(document, writer, calendar, oper);

		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("10"));
		inicioDatosContrato7(document, writer, calendar, oper);
		inicioDatosContrato8(document, writer, calendar, oper);

		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("11"));
		inicioDatosContrato8_1(document, writer, calendar, oper);
		inicioDatosContrato8_2(document, writer, calendar, oper);

		document.newPage();
		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("12"));
		inicioDatosContrato8_22(document, writer, calendar, oper);
		inicioDatosContrato9_1(document, writer, calendar, oper);

		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("13"));
		inicioDatosContrato9_11(document, writer, calendar, oper);
		inicioDatosContrato9_12(document, writer, calendar, oper);
		
		document.newPage();
		document.add(headerLogo());
		document.add(tablaNumeracionHojasCaratula("14"));
		inicioDatosContrato10(document, writer, calendar, oper);
	}

	private Paragraph inicioDatosContrato0(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr;
		ct.add(new Phrase("", a11));

		Phrase pr1, pr2;
		Long tipoPersona = 0L;

		try {

			ct = new Paragraph(new Phrase("" + "" + " ", a11));

			document.add(ct);
			pr2 = new Phrase(10, "", a11);
			pr2.add(new Phrase(10, " " + "", a11));
			ct.add(pr2);

			pr1 = new Phrase(10, " ", a11);
			pr1.add(new Phrase(10, "" + "", a11));

			ct.add(pr1);
			pr = new Phrase(10, "", a11n);

			ct.add(pr);
			pr = new Phrase(
					10,
					""
							+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tCONTRATO DE APERTURA DE CREDITO AUTOMOTRIZ CON GARANTIA PRENDARIA\n"
							+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tPERSONA MORAL\n\n"
							+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"
							+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"
							+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t	"
							+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tNúmero de contrato: "
							+ oper.getOper().getNumeroContrato() + "\n\n", a11n);

			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			pr
					.add(new Phrase(
							10,
							"\n"
									+

									" "
									+

									" I.	FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R., como acreditante, a quien en lo sucesivo se designara “FINANMADRID”, representado por su representante legal, quien firma el presente instrumento.\n\n"
									+

									" II.	A las personas que se señalan en “LA SOLICITUD” y “EL ANEXO 1” de este instrumento y quienes firman como acreditada a quien se designará como “EL CLIENTE”, a la persona que se señala en “LA SOLICITUD” y “EL ANEXO 1”, de este instrumento y quien firma como “EL OBLIGADO SOLIDARIO” a quien se designará como “EL OBLIGADO SOLIDARIO” y conjuntamente con “FINANMADRID” como “las partes” al tenor de las siguientes declaraciones  y cláusulas:\n\n"
									+ "\n", a11));
			ct.add(pr);
			pr = new Phrase(10, "", a11);
			pr.add(new Phrase(10, " ", a11));

			if (TipoPersona.FISICA.getId().equals(tipoPersona)) {
				pr.add(new Phrase(10, "" + " " + "\n", a11));
			}

			pr = new Phrase(10, "DECLARACIONES\n\n"
					+ " I. Declara “EL CLIENTE” que:\n\n" + "" + "", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ ""
									+ ""
									+

									" I) Es persona Moral constituida legalmente bajo la Leyes Mexicanas, cuyos DATOS GENERALES se encuentran detallados en “LA SOLICITUD” y “EL ANEXO 1”.\n\n"
									+ " Declara bajo protesta de decir verdad que su(s) representante(s) cuenta(n) con la capacidad y facultades suficientes para acudir en su nombre y representación a la celebración y ejecución del presente contrato, mismas que no les han sido revocadas ni en forma alguna modificadas.\n\n"
									+ " II) La información y documentación que ha entregado a “FINANMADRID” reflejan adecuadamente y en forma veraz, exacta y fiel, su situación financiera, económica, contable, legal y administrativa, y que conoce el alcance y contenido legal del artículo 98 (noventa y ocho) de la Ley General de Organizaciones y Actividades Auxiliares de Crédito, relativo a las penas en las que incurren quienes proporcionan información falsa, de cualquier tipo, para obtener financiamientos de entidades del Sistema Financiero Mexicano y con conocimiento que en consideración a la misma, “FINANMADRID” autorizó la celebración de este contrato.\n\n"
									+ " III) Los recursos económicos que utilizará para pagar el presente adeudo no son ni serán de procedencia ilícita, así como que actúa para efectos del presente contrato a nombre y cuenta propia y no por cuenta y orden de un tercero.\n\n"
									+ " IV) Previamente a la celebración del presente Contrato, “FINANMADRID” le hizo del conocimiento el contenido del presente instrumento y de los demás documentos a suscribir, los cargos, la comisión por apertura de crédito y en su caso, los descuentos o bonificaciones a que tenga derecho, así como el Costo Anual Total, en adelante “CAT”, correspondiente al presente crédito.\n\n"
									+ " V) Que es su voluntad expresa obligarse en los términos de este Contrato y acepta que la información proporcionada por él está sujeta a la revisión, evaluación y verificación que efectúe “FINANMADRID”.\n\n"
									+ " " + " " + " " + "", a11));
			ct.add(pr);

			pr = new Phrase(
					10,
					"II. Declara “FINANMADRID” a través de su representante legal que:\n",
					a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Es una Sociedad Anónima debidamente constituida conforme a las leyes mexicanas como Sociedad Financiera de Objeto Múltiple Entidad Regulada, que para su constitución y operación no requiere de autorización por parte de la Secretaria de Hacienda y Crédito Público, por lo que cuenta con las facultades necesarias para la celebración y cumplimiento de este contrato."
									+

									"	Sus representantes cuentan con las facultades suficientes para acudir en su nombre y representación a la celebración y ejecución del presente contrato, mismas que no les han sido revocadas ni en forma alguna  modificadas."
									+

									"	El presente crédito se autorizó de acuerdo a las disposiciones legales y financieras vigentes para las Organizaciones Auxiliares de Crédito y considerando las declaraciones de “EL CLIENTE”."
									+

									"	Que su domicilio está ubicado en Boulevard Manuel Ávila Camacho No.50, Piso 4, Col. Lomas de Chapultepec, Miguel Hidalgo México, Ciudad de México, C.P. 11000."
									+

									"	Que su página de Internet es: www.finanmadrid.com.mx. "
									+ "	\n\n" +

									"", a11));

			ct.add(pr);
			pr = new Phrase(10, "", a11);

			pr.add(new Phrase(10, "" + "  " + "", a11));

			pr.add(new Phrase(10, "" + "" + "", a11));

			pr.add(new Phrase(10, "" + "" + "", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
			return ct;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}
		return ct;

	}

	private Paragraph inicioDatosContrato1(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr;
		ct.add(new Phrase("", a11));

		Long tipoPersona = 0L;

		try {

			pr = new Phrase(10,
					"III.- Declara “EL OBLIGADO SOLIDARIO” que:\n\n", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" “EL OBLIGADO SOLIDARIO” cuyos Datos Generales se encuentran detallados en “LA SOLICITUD” y “EL ANEXO 1”, declara bajo protesta de decir verdad que cuenta con la capacidad y facultades suficientes para celebrar este Contrato."
									+

									" Que la información y documentación que ha proporcionado a “FINANMADRID” íntegramente firmada, relacionada con el otorgamiento de este crédito, es veraz, exacta y fiel, reflejando fehacientemente su situación financiera, económica, contable, legal y administrativa, y que conoce el alcance y contenido legal del artículo 98 (noventa y ocho) de la Ley General de Organizaciones y Actividades Auxiliares de Crédito, relativo a las penas en las que incurren quienes proporcionan información falsa, de cualquier tipo, para obtener financiamientos de entidades del Sistema Financiero Mexicano."
									+

									" Que es su voluntad expresa de obligarse en los términos de este Contrato, fungiendo como “OBLIGADO SOLIDARIO” de todas y cada una de las obligaciones asumidas por “EL CLIENTE”, lo anterior en términos de la legislación aplicable en la materia y de lo establecido en este Contrato."
									+ " Por lo anterior, “LAS PARTES” se sujetan a lo que estipulan las siguientes:\n"
									+

									" ", a11));
			ct.add(pr);

			if (TipoPersona.FISICA.getId().equals(tipoPersona)) {
				pr = new Phrase(10, "", a11n);
				pr.add(new Phrase(10, "" + "" + "", a11n));
			}

			if (TipoPersona.FISICA.getId().equals(tipoPersona)) {

				pr = new Phrase(10, "", a11n);
				pr.add(new Phrase(10, "" + "", a11n));
			}

			pr = new Phrase(
					10,
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tCLAUSULAS\n\n",
					a11n);
			ct.add(pr);
			pr = new Phrase(10, "PRIMERA.- Definiciones.", a11n);

			pr.add(new Phrase(
							10,
							""
									+ "Las partes acuerdan que para efectos del presente Contrato, los términos que enseguida se refieren, tendrán el siguiente significado:\n"
									+ "", a11));
			ct.add(pr);

			pr = new Phrase(10, "1.Anexo 1: ", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ ""
									+ " Documento generado por “FINANMADRID” y firmado por “EL CLIENTE” y “EL OBLIGADO SOLIDARIO”, en el que se establecen en forma específica los datos generales de “EL CLIENTE”, y “EL OBLIGADO SOLIDARIO”  y las especificaciones de la garantía. Este documento forma parte integrante del presente Contrato.	"
									+ " \n" + "", a11));
			ct.add(pr);

			pr = new Phrase(10, "2. Carátula:", a11n);

			pr
					.add(new Phrase(
							10,
							  " Cuadro informativo generado por "+
				    		  " “FINANMADRID” y firmado por “EL CLIENTE”, en la que se "+
				    		  " establecen los elementos esenciales de la operación que "+
				    		  " permita a “EL CLIENTE” comparar los servicios del mismo "+
				    		  " tipo ofrecido por diversas Entidades, entre otros datos, "+
				    		  " monto, plazo, tasa y forma de pago del crédito otorgado por "+
				    		  " “FINANMADRID”, así como el cálculo del CAT y el monto "+
				    		  " de los cargos, comisiones y/o gastos que se generarán por "+
				    		  " el otorgamiento de dicho crédito, y en su caso los "+
				    		  " descuentos o bonificaciones a que tenga derecho. Este "+
				    		  " documento forma parte integrante del presente Contrato"+
							  "\n"
									+ "", a11));
			ct.add(pr);

			pr = new Phrase(10, "3.Costo Anual Total (CAT): ", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ " El costo de financiamiento expresado en términos porcentuales anuales que para fines informativos y de comparación, incorpora la totalidad de los costos y gastos inherentes a los créditos.\n"
									+ "", a11));
			ct.add(pr);

			pr = new Phrase(10, "4.Monto de Crédito:", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ " Límite de crédito autorizado por “FINANMADRID” para ser otorgado a “EL CLIENTE”..\n"
									+ "", a11));
			ct.add(pr);

			pr = new Phrase(10, "5.Obligado Solidario:", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Es la persona cuyos datos aparecen en “LA SOLICITUD”, y el “ANEXO 1”, la cual en términos del artículo 4 de la Ley General de Títulos y Operaciones de Crédito, el cual señala que en las operaciones de crédito reglamentadas por dicha Ley, se presume que los codeudores se obligan solidariamente con “EL CLIENTE” como titular del presente Contrato de Crédito Simple. Cualquier referencia a “EL CLIENTE” en el presente Contrato se entenderá también al Obligado Solidario, salvo que  se especifique lo contrario. Adicionalmente, se podrá hacer referencia de forma específica a “EL CLIENTE” y “EL OBLIGADO SOLIDARIO”. "
									+

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "\n6.Saldo Insoluto:", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ " Monto del Crédito principal pendiente de amortizar, indicado como saldo inicial en la Tabla de Amortización.\n"
									+ "", a11));
			ct.add(pr);

			pr = new Phrase(10, "7.Solicitud de Crédito:", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ " Es el documento generado por “FINANMADRID” y firmado por “EL CLIENTE” y “EL OBLIGADO SOLIDARIO” que contiene sus datos de identificación personal, laboral y financiera en términos del artículo 95 de la Ley General de Organizaciones y Actividades Auxiliares de Crédito, el cual menciona los criterios que las instituciones de crédito deberán observar respecto de: el adecuado conocimiento de sus clientes y usuarios, para lo cual aquellas deberán considerar los antecedentes, "
									+
									
									
									" condiciones específicas, actividad económica o profesional y las plazas en que operen; y la información y documentación que dichas instituciones deben  recabar, para la apertura de cuentas o celebración de contratos relativos a las operaciones y servicios que ellas presten y que acredite plenamente la identidad  de sus clientes; y sus disposiciones generales emitidas por la Comisión Nacional Bancaria y de Valores a fin de que sirva como medida para prevenir  y detectar actos, omisiones u operaciones que pudieran favorecer, prestar ayuda, auxilio o cooperación de cualquier especie para la comisión del delito de  lavado de dinero y terrorismo. Este documento forma parte integrante del presente Contrato. "


									+"", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato2(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(10, "", a11n);

		ct.add(new Phrase("", a11));

		try {

			pr
					.add(new Phrase(
							10,
							""

									+ "", a11));
			ct.add(pr);

			pr = new Phrase(10, "8.Tabla de Amortizaciones:", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Documento entregado a “EL CLIENTE” al momento de la disposición del crédito que refleja entre otros conceptos, el monto del crédito, el saldo insoluto, plazo del crédito, número de pagos, fecha de cada uno de los pagos, desglose de pago a capital, pago de intereses e Impuesto al Valor Agregado (IVA) cuando aplique, periodicidad de pago. Este documento forma parte integrante del presente Contrato. Mismo que deberá ser firmado por “EL CLIENTE”. "
									+

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "\nSEGUNDA.- Importe y Objeto Del Contrato.",
					a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" El objeto del presente Contrato es el otorgamiento de un crédito,  en adelante “EL CREDITO”, por lo que “FINANMADRID” abre a “EL CLIENTE” un Crédito Simple , hasta por la cantidad que se señala en “LA SOLICITUD” y “LA CARATULA” del presente  instrumento.\n"
									+

									" Todos los datos de identificación, características, modalidades, y demás elementos constitutivos de “EL CREDITO”, son los que se  especifican en el “ANEXO 1” y en “la “CARATULA” la cual forma parte integrante del presente Contrato.\n"
									+

									" Dentro del límite de “EL CREDITO” no quedan comprendidos los intereses, e intereses moratorios, que “EL CLIENTE” debe cubrir " +
									"" +
									"" +
								
									
									
//									"con motivo del otorgamiento de “EL CREDITO” por parte de “FINANMADRID”."
									//+

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "", a11n);

			pr.add(new Phrase(
							10,
							""
									+

									""
									+

									"", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato3(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr;
		ct.add(new Phrase("con motivo del otorgamiento de “EL CREDITO” por parte de “FINANMADRID”.", a11));

		try {

			pr = new Phrase(10, "\nTERCERA.- Destino.", a11n);

			pr.add(new Phrase(
							10,
							""
									+

									" “EL CLIENTE” se obliga a destinar el importe de “EL CREDITO” precisamente a la adquisición del bien que se describe en el “ANEXO 1” del presente instrumento y en su caso al pago de las primas del contrato de póliza de seguro que ampare el valor total del (los) bien(es) que se adquiera(n) con el importe de “EL CREDITO” y que deban pagarse de conformidad con este instrumento.\n"
									+

									"", a11));
			ct.add(pr);	
			
			
	pr = new Phrase(10, "", a11);
	pr.add(new Phrase(
					10,
					""
							+


							" Todas las demás cantidades que deban pagarse como consecuencia de la adquisición del(los) bien(es) anterior(es), tales como, derechos e impuestos deberán ser pagadas por “EL CLIENTE” con recursos propios. “FINANMADRID” no asume ninguna responsabilidad en relación con el(los) bien(es) descrito(s) en ésta cláusula ni con su compra-venta.\n"
							+

							"", a11));
	ct.add(pr);

	pr = new Phrase(10, "CUARTA.- Plazo del Contrato.", a11n);

	pr
			.add(new Phrase(
					10,
					""
							+ " El plazo del Contrato será por el periodo en meses mencionado en la “CARATULA” y en la Tabla de Amortización del presente Contrato. No obstante lo anterior, el presente Contrato seguirá surtiendo sus efectos legales mientras existan saldos insolutos a cargo de “EL CLIENTE”.\n"
							+ "", a11));
	ct.add(pr);

	pr = new Phrase(10, "QUINTA.- Domiciliación.", a11n);

	pr
			.add(new Phrase(
					10,
					""
							+

							" Declara “EL CLIENTE” que es titular de la(s) cuenta(s) de depósito de dinero a la vista mencionada en la “LA SOLICITUD”, para la domiciliación del pago de su crédito. En caso de que “EL CLIENTE” no tenga una cuenta bancaria para domiciliar los pagos de su crédito, podrá solicitar a “FINANMADRID” un número de cuenta referenciado para depositar en directo el pago de su crédito. "
							+ "\n" +

							"", a11));
	ct.add(pr);

	pr = new Phrase(10, "SEXTA.- Disposiciones del Crédito.", a11n);

	pr
			.add(new Phrase(
					10,
					""
							+

							" “EL CLIENTE”, dispondrá de “EL CREDITO” en una  exhibición del importe del crédito otorgado, dentro de los 7 (siete) días naturales siguientes a la firma del presente Contrato y una vez que “FINANMADRID” le  confirme la autorización del mismo por medio del asesor de ventas de “FINANMADRID” con quien realizó este trámite.\n"
							+ "“EL CLIENTE” podrá disponer de “EL CREDITO” en los términos siguientes:\n"
							+

							"“EL CLIENTE” autoriza a “FINANMADRID” a pagar en directo a la Agencia Automotriz, al proveedor del localizador satelital, así como a la Compañía de Seguros respectivamente, para la adquisición del bien que se describe en el “ANEXO 1” así como del pago de las primas de seguros y demás gastos descritas en el mismo anexo."
							+ "\n", a11));
	ct.add(pr);
			
			
			pr = new Phrase(10, "SEPTIMA.- Pago del Principal.", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" “EL CLIENTE” pagará a “FINANMADRID” el saldo insoluto de  “EL CREDITO” mediante amortizaciones sucesivas, precisamente en cada una de las fechas de pago, las cuales se describen en la tabla de amortizaciones que se agrega a este instrumento, misma que deberá estar debidamente firmada por “EL CLIENTE”, y “EL OBLIGADO SOLIDARIO” forma parte integrante del presente contrato.\n"
									+ "  "
									+ " El importe de cada una de las cantidades que por concepto de suerte	principal deberá pagar “EL CLIENTE” a “FINANMADRID”, se calculará en	la misma forma y términos durante toda la vigencia de “El CRÉDITO”. Sin  perjuicio  de lo anterior, “FINANMADRID” entrega a “EL  CLIENTE” una tabla de amortizaciones, en que se especifican las fechas de vencimiento e importes de cada uno de los  pagos que por concepto de capital deberá realizar “EL CLIENTE”, conforme de esta Cláusula.\n"
									+ "  "
									+ " En caso de que cualquier fecha de pago del principal fuese un día que no sea “DIA HABIL”, el pago se realizará el “DIA HABIL” inmediato siguiente.\n"
									+

									" El bien adquirido con el monto de “EL CREDITO”, será destinado para uso declarado en la solicitud, por lo que “FINANMADRID” podrá dar por vencido anticipadamente este contrato, en caso de que “EL CLIENTE” lo destine a otros fines.\n"
									+

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "OCTAVA.- Pagaré.", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Para garantizar el cumplimiento de todas y cada una de las obligaciones a cargo de “EL CLIENTE” este se obliga a suscribir a favor de “FINANMADRID” un PAGARÉ, por la cantidad correspondiente al importe del crédito y sus intereses ordinarios, de acuerdo a la tabla de amortizaciones, avalado en su caso, por un "
									+ "tercero designado por “EL CLIENTE”.\n"
									+

									" El pagaré se suscribirá en los términos y condiciones previstas en el modelo que se ajunta como “Anexo 4”. Asimismo “EL CLIENTE” autoriza a “FINANMADRID” a descontar, gravar, ceder o transmitir en cualquier otra forma que establezcan las leyes de los Estados Unidos Mexicanos el   pagaré (título de crédito) a que se refiere esta  cláusula.\n"
									+

									"" +

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "NOVENA. - Pago de Intereses Ordinarios." + "",
					a11n);
			ct.add(pr);

			pr = new Phrase(
					10,
					""
							+

							" “EL CLIENTE” se obliga a pagar a  “FINANMADRID” durante la vigencia  del presente contrato, intereses "
							+ "ordinarios que se causen de forma mensual sobre la suerte	 principal insoluta de “EL CREDITO”, "
							+ "mediante el número de pagos, el plazo, y con la periodicidad estipulados en la tabla de amortización del "
							+ "presente Contrato y de la forma indicada en la Cláusula Sexta, que se calcularán a una tasa anualizada fija que "
							+ "esta señala en “LA CARATULA”."
							+ ""
							+ "\n“EL CLIENTE” podrá consultar saldos, fechas de pago y todo lo referente al crédito otorgado por “FINANMADRID” vía telefónica al número de atención a clientes en la Ciudad de México y área metropolitana al teléfono 1100-2400, ó desde cualquier Estado de la República al 01- 800-388-80-80."
							+ "\nEl horario de este servicio se comunicará a través de la página: www.finanmadrid.com.mx."
							+ "\nEn el supuesto de que cualquier fecha de pago de intereses fuese un día que no sea “DIA HABIL”  dicho pago se hará en el “DIA HABIL” inmediato posterior."
							+ "\nPara efectos del presente contrato “DIA HABIL” significa, cualquier día en el cual las oficinas principales de las instituciones de crédito del país en la Ciudad de México, estén abiertas  al público para	la realización de operaciones bancarias, excepto sábados, domingos o días festivos“FECHA DE PAGO DE INTERESES” significa, el último día de cada “PERIODO DE INTERESES”. "
							+ "\n“PERIODO DE INTERESES” significa cada periodo comprendido entre cada una de las “FECHAS DE PAGO DE INTERESES” " +
									"" +
									"" +
									"" +
									"" +
									"" +
									"" +
									"" +
									"" +
									"" +


							"", a11);
			ct.add(pr);

			pr.add(new Phrase(10, "\n" +

			"", a11));

			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato4(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr;

		try {
			
			pr = new Phrase(10, "\n", a11);
			pr.add(new Phrase(
							10,
							""
							
							+"previstas en la mencionada tabla de amortizaciones."
							+ "\nPara calcular los intereses ordinarios de cada “PERIODO DE INTERESES”, la tasa anualizada de interés aplicable "
							+ "se dividirá entre 360 (TRESCIENTOS SESENTA) y el resultado se multiplicará por el número de los días naturales que "
							+ "integren el “PERIODO DE INTERESES” de que se trate. La tasa resultante se multiplicará por el saldo insoluto "
							+ "de “EL CREDITO” y el "
							
									+
									"producto será la cantidad que por concepto de intereses deberá pagar “EL CLIENTE” "
									+ "a “FINANMADRID” en cada “FECHA DE PAGO DE INTERESES”. Para el cálculo de los días que integran "
									+ "el “PERIODO DE INTERES” se tomará como base el cálculo de los días comerciales del  año,  esto es, se "
									+ "tomarán meses de 30 días."
									+
									"\nLas partes convienen que el pago de intereses correspondientes, no podrá exigirse por adelantado, "
									+ "únicamente por periodos vencidos.\n" +									

									"", a11));
			ct.add(pr);
			
			
			pr = new Phrase(10, "DECIMA. - Intereses Moratorios" + "", a11n);
			ct.add(pr);

			pr = new Phrase(
					10,
					""
							+

							"  En caso de que “EL CLIENTE” no pague puntualmente alguna cantidad que debe cubrir en favor de “FINANMADRID” conforme al presente Contrato, dicha cantidad devengara intereses moratorios desde la fecha de su vencimiento hasta que se pague totalmente, los intereses que se devengaran diariamente, que se pagaran a la vista y conforme a una tasa anual del 60% (sesenta por ciento)."
							+ "\nPara calcular los intereses moratorios, la tasa anualizada de interés moratorio aplicable se dividirá entre "
							+ "360 (TRESCIENTOS SESENTA) y el cociente se aplicará a los saldos vencidos, resultando así el interés moratorio de "
							+ "cada día, que se ha obligado a pagar “EL CLIENTE” en términos de este Contrato."
							+ "\n" + "" + "" +

							"", a11);
			ct.add(pr);

			pr = new Phrase(10, "DECIMA PRIMERA. - Comisión." + "", a11n);
			ct.add(pr);

			// pr.add(new Phrase(10, "" +
			//			       
			// "", a11));
			//			      
			// ct.add(pr);
			//			   
			// pr = new Phrase(10, ""+
			// ""
			// , a11n);
			//			     
			// pr.add(new Phrase(10, "" +
			// "", a11n));
			// ct.add(pr);

			pr = new Phrase(
					10,
					""
							+

							" “EL CLIENTE” se obliga a pagar a “FINANMADRID” una comisión por apertura de “EL CREDITO”, por única vez, que es la cantidad que resulte de multiplicar el porcentaje que se señala  en el “Anexo de Comisiones” y en “LA CARATULA” por  el importe del vehículo a financiar, por única vez, que es la cantidad que resulte de multiplicar el porcentaje que se señala (en el anexo de comisiones y “LA CARATULA”) por el importe del crédito, esta comisión en su caso, que podrá ser financiada sumándola a     “EL   CREDITO” otorgado.\n"
							+

							" Así mismo, “LAS PARTES” acuerdan que “FINANMADRID” no establecerá nuevas comisiones ni modificará las ya existentes, según lo especificado en el Anexo de Comisiones que forma parte del presente contrato así como tampoco modificará la tasa de interés establecida, salvo en caso de reestructuración, previo consentimiento de “EL CLIENTE”.\n"
							+

							"", a11);
			ct.add(pr);

			pr = new Phrase(
					10,
					"DECIMA SEGUNDA.- Lugar y Forma de Pago, y Fechas de Acreditamiento.",
					a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Como quedó establecido en “LA CARATULA” y en la tabla de amortización como “Anexo 2”, los pagos que deba efectuar “EL CLIENTE” en favor de “FINANMADRID” al amparo de este contrato, por   capital, intereses, comisiones y   demás consecuencias legales, los hará en las fechas convenidas en días y horas hábiles, sin necesidad de previo requerimiento. Dichos pagos serán efectuados en cualquiera las cuentas bancarias que “FINAMADRID” ponga a disposición de “EL CLIENTE” para los efectos mencionados.\n"
									+

									" Las partes convienen que “EL CLIENTE” deberá efectuar los pagos correspondientes a favor de “FINANMADRID”, a más tardar en la fecha límite de pago, señalada en “LA CARATULA” del presente Contrato; los pagos efectuados, se acreditarán de conformidad con lo siguiente:\n"
									+

									" 1.	Los pagos que se efectúen en efectivo o con cheques en donde “FINANMADRID” tenga cuenta bancaria, se aplicarán en el mismo día de su  recepción.\n"
									+

									" 2.	Los pagos que se efectúen con cheques a cargo de otros bancos distintos en donde “FINANMADRID” tenga cuenta bancaria, se aplicarán al segundo día hábil bancario siguiente. Los cheques se recibirán salvo buen cobro.\n"
									+

									" 3.	Los pagos que se efectúen mediante el servicio de “domiciliación”, en los términos de las disposiciones normativas aplicables se aplicarán en la Fecha Límite de Pago del Crédito. Para efectuar los pagos de acuerdo con el servicio de “domiciliación”, “EL CLIENTE” deberá autorizar a “FINANMADRID” los cargos de los recursos correspondientes, en un documento por separado al presente contrato, de acuerdo con los formatos que para tal efecto ha dado a conocer el Banco de México y que se encuentran a disposición de “EL CLIENTE” en la página de Internet de “FINANMADRID”, liberando a “FINANMADRID” de cualquier responsabilidad en caso de no proporcionar dicha autorización en los términos antes indicados y de conformidad con las características del servicio de “domiciliación”. “EL CLIENTE” podrá cancelar en cualquier momento el servicio de “domiciliación” debiendo presentar a “FINANMADRID” los formatos que para tal efecto ha dado a conocer el Banco de México y que se encuentran a disposición de “EL CLIENTE” en la página de Internet de “FINANMADRID”, La citada cancelación surtirá efectos a más tardar a los 10 (diez) días hábiles siguientes a aquel en que “FINANMADRID” reciba la solicitud, o en plazo que señalen las disposiciones normativas vigentes, por lo que a partir de esa fecha, “FINANMADRID” dejará de realizar el cargo a la cuenta que “EL CLIENTE” proporcionó por tal  concepto. Durante el tiempo que “EL CLIENTE” haga uso del servicio de domiciliación, y en base al contenido de esta Claúsula, estará obligado a mantener en la cuenta de retiro los días 1° de cada mes los recursos completos para amortizar el importe correspondiente a las mensualidades que se vayan devengando mes con mes.\n"
									+

									" 4.	“EL CLIENTE” podrá efectuar los pagos correspondientes, mediante transferencias electrónicas de fondos, su pago se aplicará de conformidad con lo siguiente: (i) a través del sistema de pagos electrónicos interbancarios (SPEI), se acreditará el mismo día; (ii) dentro del mismo banco, se acreditará el mismo día, y (iii) otro banco se acreditará a más tardar el día hábil bancario siguiente. "
									+

									//" En caso de que la fecha límite de pago coincida con un día inhábil bancario, “EL CLIENTE” podrá efectuar el pago sin cargo alguno, el día hábil bancario siguiente.\n"
									///+

									"", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato5(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr;

		ct.add(new Phrase("", a11));

		try {
			
			
			pr = new Phrase(10, "\n", a11);
			pr.add(new Phrase(
							10,
							" En caso de que la fecha límite de pago coincida con un día inhábil bancario, “EL CLIENTE” podrá efectuar el pago sin cargo alguno, el día hábil bancario siguiente.\n"
									+"", a11));
			ct.add(pr);
			
			

			pr = new Phrase(10, "DECIMA TERCERA.- Estado de Cuenta.", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" “FINANMADRID” elaborará un  estado de cuenta mensual, el cual enviará al “CLIENTE” gratuitamente de acuerdo a lo acordado en la Carátula del presente “CONTRATO”, y dentro de los 10 (diez) días siguientes a la fecha de corte (la fecha de corte se entenderá como el día 1 de cada mes ) que corresponda, el cual reflejará la aplicación de las cantidades recibidas de éste y el monto a pagar que incluirá intereses, impuestos, capital y en su caso otros accesorios, así como la fecha de su próximo pago.\n"
									+

									" “EL CLIENTE” podrá modificar a su elección la forma en que “FINANMADRID” haga de su conocimiento su Estado de Cuenta, mediante el envío de un correo electrónico solicitando el cambio a la siguiente dirección: atencionaclientes@finanmadrid.com.mx.\n"
									+

									" “EL CLIENTE” contará con 90 (noventa) días naturales posteriores a la fecha del estado de cuenta del crédito, para presentar cualquier aclaración o inconformidad con el mismo. La solicitud respectiva podrá presentarse en cualquiera de las oficinas de “FINANMADRID”, o bien, en la Unidad Especializada de Atención a Usuarios, mediante escrito, correo electrónico o cualquier otro medio por el que se pueda comprobar fehacientemente su recepción, obteniendo “EL CLIENTE” el acuse respectivo a efecto de que “FINANMADRID” proceda a hacer la aclaración correspondiente conforme a las disposiciones legales aplicables dentro de  un plazo máximo de 45 (cuarenta y cinco) días y entregara al Cliente el dictamen correspondiente.\n"
									+

									" En caso de que “EL CLIENTE” no presente su inconformidad en el tiempo antes indicado, se tendrá como íntegramente aceptadas las cifras contenidas en el estado de cuenta.\n"
									+

									" El procedimiento de aclaración, antes citado, es sin perjuicio del derecho de “EL CLIENTE” de acudir ante la Comisión Nacional para la Protección y Defensa de los Usuarios de Servicios Financieros o ante la autoridad jurisdiccional correspondiente conforme a las disposiciones legales aplicables; sin embargo, el procedimiento previsto en la presente cláusula, quedará sin efectos a partir de que “EL CLIENTE” presente su demanda ante la autoridad jurisdiccional o conduzca su reclamación ante la Comisión Nacional para la Protección y Defensa de los Usuarios de Servicios Financieros.\n"
									+

									" “EL CLIENTE” podrá consultar la fecha de corte en dicho estado de cuenta.\n"
									+


									" Si “EL CLIENTE” no recibe el estado de cuenta mensual a más tardar 5 (cinco) días naturales antes de la fecha límite de pago, deberá solicitar a “FINANMADRID” el importe a pagar vía correo electrónico a atencionaclientes@finanmadrid.com.mx con domicilio en: Boulevard Manuel Ávila Camacho No.50, Piso 4, Col. Lomas de Chapultepec, Miguel Hidalgo, Ciudad de México, C.P. 11000, o vía telefónica al número teléfono 1100-2400 y del interior al 01-800- 388-80-80 o lo podrá hacer directamente en las oficinas de “FINANMADRID” que presenten dicho servicio a nivel  nacional.\n"
									+

									" Si “EL CLIENTE” no recibe el estado de cuenta, no quedará eximido del pago de la mensualidad de “EL CREDITO”,  el cual se deberá hacer conforme a los importes y fechas establecidos en el contrato y sus anexos.\n"
									+ " “FINANMADRID” pone a disposición de “EL CLIENTE” los siguientes medios de atención a “EL CLIENTE”:\n"
									+ " atencionaclientes@finanmadrid.com.mx con domicilio en: Boulevard Manuel Ávila Camacho No.50, Piso 4, Col. Lomas de Chapultepec, Miguel Hidalgo, Ciudad de México, C.P. 11000, o vía telefónica al número teléfono 1100-2400 y del interior al 01-800- 388-80-80 o lo podrá hacer directamente en las oficinas de “FINANMADRID” que presenten dicho servicio a nivel  nacional."
									+

									// " El procedimiento de aclaración, antes citado, es sin perjuicio del derecho de “EL CLIENTE” de acudir ante la Comisión Nacional para la Protección y Defensa de los Usuarios de Servicios Financieros o ante la autoridad jurisdiccional correspondiente conforma a las disposiciones legales aplicables; sin embargo, el procedimiento previsto en la presente cláusula, quedará sin efectos a partir de que “EL CLIENTE” presente su demanda ante la autoridad jurisdiccional o conduzca su reclamación ante la Comisión Nacional para la Protección y Defensa de los Usuarios de Servicios Financieros. "+

									"\n" +

									"", a11));
			ct.add(pr);

			pr = new Phrase(10,
					"DECIMA CUARTA.- Pagos Anticipados y Pagos Adelantados.",
					a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" “FINANMADRID” acepta que siempre que “EL CLIENTE” se encuentre al corriente en sus obligaciones establecidas a su cargo en el presente Contrato,  podrá hacer pagos anticipados o bien pagos adelantados sin penalización alguna, sujetándose a lo dispuesto en la presente cláusula.\n"
									+

									" a) Pago Anticipado Parcial .- “FINANMADRID” aceptará Pagos Anticipados Parciales del Crédito, siempre que i) “EL CLIENTE” se encuentre al corriente en los pagos exigibles de conformidad con este Contrato y ii) el importe del Pago Anticipado Parcial sea por una cantidad igual o mayor al pago que “EL CLIENTE” deba realizar en el periodo que corresponda.   La cantidad que “EL CLIENTE” entregue como Pago Anticipado Parcial del crédito, se aplicará directamente al capital vigente del crédito, pudiendo "
									+

									" “EL CLIENTE” elegir entre reducir el importe de las amortizaciones manteniéndose el plazo del crédito contratado o mantener el importe de sus amortizaciones mensuales reduciendo el plazo de vigencia del contrato. Al realizarse un Pago Anticipado Parcial el importe de las amortizaciones pendientes que se reflejan en la Tabla de Amortización pudiere variar en función del ajuste que, conforme al presente Contrato, deba realizarse en el cálculo de intereses y/o en el IVA (Impuesto al Valor Agregado) aplicable a los mismos; en este supuesto “FINANMADRID” pondrá, a disposición de “EL CLIENTE”, la nueva Tabla de Amortización."
									+

									"\n" + "" +

									" b) Pago Anticipado Total.- Cuando “EL CLIENTE” desee realizar un Pago Anticipado Total, deberá de comunicarse al Centro de Atención Telefónica de “FINANMADRID” a fin de solicitar el saldo total pendiente por cubrir de su crédito,  “FINANMADRID” dará a conocer a “EL CLIENTE” el importe total del saldo adeudado el mismo día y será aplicable únicamente para realizar el pago ese mismo día en que se realice la solicitud de Pago Anticipado Total.  Una vez efectuado a entera satisfacción de “FINANMADRID” el pago total del crédito, ésta pondrá a disposición de “EL CLIENTE”, el estado de cuenta o documento en el que conste el fin de la relación contractual, la cancelación de los derechos y obligaciones y la inexistencia de adeudos derivados del presente Contrato.\n"
									+

									" c) Pagos Adelantados.- Cuando “EL CLIENTE” lo solicite, “FINANMADRID” recibirá pagos que aún no sean exigibles, con el fin de " +
									"" +
									"" +
									"" +

									
									"", a11));
			ct.add(pr);

			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato6(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(10, "", a11n);
		ct.add(new Phrase("", a11));

		try {

			pr
					.add(new Phrase(
							10,
							""
									+

												"" +
									" " +
									"aplicarlos hasta donde alcance a cubrir, para pago de la(s) amortización(es) inmediata(s) siguiente(s), de conformidad con lo previsto en este Contrato y en la fecha límite de pago establecido.  Cuando el importe del pago sea superior al que deba cubrirse en el periodo que se trate, “EL CLIENTE” deberá suscribir y entregar a “FINANMADRID” un escrito que contenga su firma " +


									" autógrafa en el que se incluya el siguiente texto:\n"
									+

									" “EL CLIENTE autoriza que los recursos que se entregan en exceso a mis obligaciones exigibles, no se apliquen para el Pago Anticipado del principal, sino que se utilicen para cubrir por adelantado los (x) pagos periódicos inmediatos siguientes del crédito”.\n"
									+

									" En caso de que el importe del pago recibido sea inferior al pago exigible “EL CLIENTE” se obliga a pagar el saldo insoluto pendiente en la fecha límite de pago correspondiente."
									+

									" Las partes acuerdan que las cantidades entregadas en exceso de ninguna forma serán consideradas como saldos a favor de “EL CLIENTE” en tanto exista un saldo insoluto pendiente de cubrir. Asimismo, ninguna cantidad entregada en exceso por “EL CLIENTE” generará intereses a su favor.\n"
									+

									"", a11));

			pr.add(new Phrase(10, "" + " ", a11));

			pr.add(new Phrase(10, "" +

			"", a11));

			pr.add(new Phrase(10, "" + "", a11));

			pr.add(new Phrase(10, "" +

			"", a11));
			ct.add(pr);

			pr = new Phrase(10, "DECIMA QUINTA.- Obligaciones. ", a11n);

			pr
					.add(new Phrase(
							10,
							"“EL CLIENTE” está obligado a cumplir durante la vigencia de este Contrato ó mientras exista saldo insoluto derivado del crédito otorgado, las obligaciones siguientes:\n"
									+

									" I.	Mantener y conservar en condiciones eficientes de servicio el bien objeto  de la prenda.\n"
									+

									"	II.	 Contratar y mantener vigente el seguro que ampare el bien materia de la garantía prendaria prevista en este Contrato, en los términos y condiciones de este instrumento, por una suma asegurada suficiente para cubrir el importe del “EL CREDITO” y sus accesorios; con el objeto de que con el importe de la indemnización a que se tenga derecho en caso de siniestro, se cubra a “FINANMADRID” “EL CREDITO” concedido y sus accesorios.\n "
									+ " III. Permitir que “FINANMADRID” efectúe, previo aviso a “EL CLIENTE” inspecciones de(los) bienes materia  de la garantía prendaria prevista  en este  contrato.\n"
									+

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "DECIMA SEXTA.- Garantía Prendaria.", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ " En garantía del pago exacto	y oportuno de todas y cada una  de las cantidades que por  concepto de suma principal, intereses y demás accesorios adeude “EL CLIENTE” a “FINANMADRID” conforme a “EL CREDITO”, así como en garantía del  cumplimiento exacto y oportuno de todas y cada una de las obligaciones que le deriven a “EL CLIENTE”, conforme a este instrumento, “EL CLIENTE” en este acto constituye “PRENDA EN PRIMER LUGAR” sobre el (los) bien (es) que adquiera con los recursos de “EL CREDITO” materia de este Contrato y que se describen en la(s) factura(s)  que “EL CLIENTE” entrega a “FINANMADRID”.\n"
									+ "", a11));

			pr.add(new Phrase(10, "" +

			"", a11));
			ct.add(pr);

			pr = new Phrase(10, "", a11n);

			pr.add(new Phrase(10, "" +

			"", a11));
			ct.add(pr);
			pr = new Phrase(10, "DECIMA SEPTIMA.- Depositario. ", a11n);

			pr
					.add(new Phrase(
							10,
							"“LAS PARTES” convienen que el (los) bien (es)  materia  de la prenda, amparado(s) por la(s) factura(s) original(es), quedará(n) en poder de “EL CLIENTE” y a disposición de “FINANMADRID”.\n"
									+

									"  “EL OBLIGADO SOLIDARIO” se considerará para fines de responsabilidad civil  y penal como Depositario Judicial del(los) bien(es) materia de la prenda, aceptando el desempeño de dicho cargo a título gratuito. El depositario designado por “LAS PARTES” firma(n) el  presente Contrato como constancia y aceptación del cargo conferido y señala(n) como domicilio para la "
									+ "" +

									"conservación, guarda y custodia de los bienes materia de la prenda, con efectos civiles y  penales a que hubiere lugar, el que  en este instrumento ha(n) señalado como su domicilio. “FINANMADRID” tendrá derecho a revocar el nombramiento de depositario, bastando para ello simple comunicación dirigida al depositario, nombrando a otro en su lugar. En tal caso el anterior depositario, deberá entregar de inmediato al nuevo depositario nombrado, el(los) bien(es) que constituye(n) la prenda.\n"
									+

									" En caso de que el Contrato no cuente con “OBLIGADO SOLIDARIO” o éste no sea una persona física, se designará una persona física relacionada con “EL CLIENTE” para cumplir como Depositario del bien objeto del Contrato."
									+ " Además de las obligaciones establecidas en la Ley, el depositado designado por “LAS PARTES” deberá:\n"
									+

									" a) Conservar y custodiar en su poder el(los) bien(es) materia "
									+ " de garantía.\n"
									+ " b) Entregar a requerimiento de “FINANMADRID” el(los) "
									+ " bien(es) que integran la garantía.\n"
									+ " c) Responsabilizarse de que el(los) bienes materia de "
									+ " garantía, no sean dados en garantía para cualquier otro "
									+ " crédito, otorgado por terceros.\n"
									+

									" d) “EL CLIENTE” se compromete a avisar por escrito a "
									+ " “FINANMADRID” con tres días de anticipación, el traslado "
									+ " definitivo o por más de tres meses del (los) bien(es) dados "
									+ " en prenda, mismo que no podrá realizar sin la autorización "
									+ " por escrito de “FINANMADRID”.\n" +
									
									"", a11));
			ct.add(pr);
			
			pr = new Phrase(10, "DECIMA OCTAVA.- “OBLIGADO SOLIDARIO” ", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" La persona cuyo nombre y datos generales aparecen en este Contrato, “LA CARATULA”, “Anexo de Comisiones”, “La Solicitud  de Crédito del Obligado Solidario” y en el “ANEXO 1” en su carácter de “OBLIGADO SOLIDARIO”, expresa su consentimiento con los términos y condiciones del mismo, constituyéndose en “OBLIGADO SOLIDARIO” en el cumplimiento de las obligaciones contraídas por “EL CLIENTE” frente a “FINANMADRID”, en los términos de los artículos 1987 (menciona que, además de la mancomunidad, habrá solidaridad activa, cuando dos o más acreedores tienen derecho para exigir, cada uno  de por sí, el cumplimiento total de la obligación; y solidaridad pasiva cuando dos o más deudores reporten la obligación de prestar, cada uno de por sí, en su totalidad, la prestación debida) y 1989 (menciona que cada uno de los acreedores o todos juntos pueden exigir de todos los deudores solidarios o de cualquiera de ellos, el pago total o parcial de la deuda. Si reclaman todo de uno de los  deudores y resultare insolvente, pueden reclamarlo de los demás o de cualquiera de ellos. Si hubiesen reclamado sólo parte, o de otro modo hubiesen consentido en la división de la deuda, respecto de alguno o algunos " +
									"" +
									

									"", a11));
			ct.add(pr);
			
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato7(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(10, "", a11n);
		ct.add(new Phrase("", a11));

		try {

			pr
					.add(new Phrase(
							10,
							""+
							"de los deudores, podrán reclamar el todo de los demás obligados, con deducción de la parte del deudor o deudores libertados de la solidaridad) del Código Civil para el Ciudad de México y sus correlativos de los demás códigos civiles de las entidades federativas de los Estados  Unidos Mexicanos.\n"+
									"", a11));
			ct.add(pr);


			pr = new Phrase(10, "DECIMA NOVENA.- Seguros. ", a11n);

			pr
					.add(new Phrase(
							10,
							"“EL CLIENTE” se obliga frente a “FINANMADRID” a asegurar con cobertura amplia, a partir de la firma del presente Contrato y hasta la fecha de terminación del mismo, el vehículo adquirido y que se otorga en garantía del presente Crédito:  \n"
									+

									" 1.	Con la compañía de seguros que libremente elija “EL CLIENTE” y que se indica en la Carátula del presente Contrato, el seguro deberá tener cobertura de daños y deberá mantenerse vigente hasta la fecha de terminación del Contrato por cualquiera de las causas que se establecen en el mismo.  “FINANMADRID” hace del conocimiento de “EL CLIENTE” que tiene el derecho innegable de contratar el seguro de daños con cualesquiera otro tercero independiente. “EL CLIENTE” se obliga a mantener vigentes el seguro por todo el plazo del Crédito, para lo cual deberá entregar a “FINANMADRID” una copia de la póliza correspondiente, en donde deberá constar: (i) la vigencia del seguro por todo el plazo del Crédito; (ii) el pago total de la póliza, (iii) el endoso de Beneficiario Preferente en favor de “FINANMADRID”; (iv) la aceptación por parte de la Aseguradora de que la póliza y el correspondiente endoso, no podrán ser cancelados, modificados, revocados o terminados, sin la autorización previa y por escrito de “FINANMADRID”. (v) lo anterior “EL CLIENTE”  deberá notificarlo a “FINANMADRID”  5 (cinco) días naturales antes de la fecha en que venza la vigencia de la póliza del periodo inmediato anterior. “EL CLIENTE” acepta desde ahora que la administración de la póliza de seguro será su responsabilidad. En caso de  que “EL CLIENTE”  no realice la notificación correspondiente de acuerdo a esta cláusula, “EL CLIENTE” autoriza a “FINANMADRID”, para que con cargo al Crédito lleve a cabo el pago de la prima de la póliza de seguro con la compañía de seguros, así como los gastos de administración que se generen por dicho pago, a partir de la fecha de fin de vigencia de la póliza del seguro, realizando la renovación por un mínimo de doce meses a partir de la fecha de contratación de la renovación de la póliza del seguro."
									+

									"  " + "" +

									"", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato8(Document document, PdfWriter writer,
			Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(10, " ", a11);
		;
		ct.add(new Phrase("", a11));

		try {

			pr
					.add(new Phrase(
							10,
							""
									+


									" 2.	Con las Compañías de Seguros que “FINANMADRID” ponga a su elección, en dicho supuesto el seguro deberá mantenerse igualmente vigente por todo el plazo del Crédito, o hasta la fecha en que se termine o liquide en forma anticipada. En el supuesto en que “EL CLIENTE” elija contratar el seguro con las Compañías de Seguros ofrecidas por “FINANMADRID” el referido seguro, será con cargo al Crédito, para lo cual el “FINANMADRID” entregará al CLIENTE una copia de la póliza correspondiente, en donde constará: (i) la vigencia del seguro por todo el plazo del Crédito; (ii) el endoso de Beneficiario Preferente en favor de “FINANMADRID”; (iii) la aceptación por parte de la Aseguradora de que la póliza y el correspondiente endoso, no podrán ser cancelados, modificados, revocados o terminados, sin la autorización previa y por escrito de “FINANMADRID”, por lo anterior, “EL CLIENTE” autoriza a “FINANMADRID”, para que con cargo al mismo lleve a cabo los pagos de la prima de la póliza de seguro con la compañía de seguros, así como los gastos de administración que se generen por dichos pagos, a partir de la fecha de la disposición del crédito, para el seguro correspondiente a los primeros doce meses de vigencia del crédito, y para los meses posteriores el cargo se realizará en el mes inmediato anterior a la fecha de fin de vigencia de la póliza del seguro, realizando la renovación por un mínimo de doce meses a partir de la fecha de contratación de la renovación de la póliza del seguro.\n"
									+

									"En caso de incumplimiento del presente Contrato, o del pago puntual de las mensualidades o de la prima del seguro, “FINANMADRID” podrá cancelar las pólizas contratadas por medio de “FINANMADRID”, quedando sin efectos la cobertura de dicha póliza.\n"
									+

									" El importe de la prima de los seguros, serán financiados por  “FINANMADRID”; importe que se sumará anualmente al saldo del crédito y se pagará mensualmente por parte de “EL CLIENTE” en los términos de esta cláusula. Los términos y condiciones tanto del seguro de daños se entregarán a solicitud de  “EL CLIENTE”.\n"
									+

									" En caso de que “EL CLIENTE” liquide anticipadamente su crédito, antes de que “FINANMADRID” cargue las primas de los "
									+ " seguros correspondientes a la siguiente anualidad de su póliza, éste manifiesta su conformidad de acuerdo al Anexo “Consentimiento de Seguros Crédito Automotriz”, que forma parte integral de este Contrato, en que el seguro estará vigente hasta la anterior anualidad cargada a su crédito por “FINANMADRID”."
									+ ""
									+ ""
									+ "\nSi la liquidación anticipada del crédito se efectúa con posterioridad al cargo de las primas, y por lo tanto el seguro tiene una vigencia hasta la siguiente anualidad, en el momento de la liquidación anticipada total se cancela la obligación por parte de “EL CLIENTE” de mantener la póliza vigente. “FINANMADRID” comunicará a la Aseguradora que deja de ser beneficiario preferente de dicho seguro a partir de la fecha de la liquidación total del crédito.\n"
									+

									" En caso de pérdida total, el importe que pague el seguro, se aplicará al crédito hasta donde alcance de acuerdo a lo estipulado en esta cláusula; si hay diferencia en contra, “EL CLIENTE” deberá pagarla en los términos pactados en este Contrato; en caso de que exista saldo a favor,  “FINANMADRID” lo depositará en la cuenta de “EL CLIENTE” o en su caso, entregará el cheque de caja correspondiente. Sin perjuicio de lo anterior, “EL CLIENTE” deberá pagar las mensualidades que correspondan desde la fecha del siniestro hasta la fecha en que la compañía de seguros efectúe la liquidación correspondiente.\n"
									+

									" Desde el momento de la firma del presente contrato “FINANMADRID” ha informado a “EL CLIENTE” que en caso de que se presente alguno de los siniestros cubiertos con los seguros que se establecen en la presente cláusula, “EL CLIENTE” y/o los " +
									"" +
									"" +
									"" +
									"" +
									""+

									"", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato8_1(Document document,
			PdfWriter writer, Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(10, " ", a11);
		;
		ct.add(new Phrase("", a11));

		try {

			pr.add(new Phrase(10, "" +

					"Beneficiarios, según el caso, deberán presentar la solicitud de pago o cobertura del siniestro directamente con la Compañía de Seguros correspondiente. “EL CLIENTE” manifiesta su consentimiento en que las Compañías Aseguradoras cuyos datos aparecen en la Carátula de este Contrato y que otorgan las coberturas señaladas podrán modificarse o sustituirse en cuyo " +

					"supuesto “FINANMADRID” únicamente notificará la denominación de las nuevas Compañías Aseguradoras que otorgarán las coberturas.\n"
					
			+" ", a11));

			pr.add(new Phrase(10, "" +

			"", a11));
			ct.add(pr);
			pr = new Phrase(
					10,
					"VIGESIMA.- Accesorios, servicios y otros conceptos a financiar.",
					a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" A solicitud de ”EL CLIENTE”, “FINANMADRID” podrá financiar el costo de la extensión del plazo original de la garantía del automóvil (“Garantía Extendida”) y/o el costo de los accesorios que sean vendidos o instalados en la Agencia Automotriz indicada en la Información Complementaria que forma parte integrante del Contrato (“Accesorios”). El importe que  “FINANMADRID” financiará para "
									+ "" + "" +
									"" + "", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato8_2(Document document,PdfWriter writer, Calendar calendar, OperacionBean oper) {
		
		
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(10, " ", a11);;
		ct.add(new Phrase(
						""
								+ ""
								+ "el pago de la “Garantía Extendida” y/o “Accesorios”, no podrá exceder del 10% del valor expresado en la factura del automóvil, de tal forma que, si el importe que debe pagarse por concepto de la “Garantía Extendida” y/o “Accesorios”, es superior al mencionado 10% “EL CLIENTE” deberá pagar la diferencia directamente al distribuidor de tal servicio. La cantidad que “FINANMADRID” destinará para el pago de la “Garantía Extendida” y/o de “Accesorios”, se sumará al capital y se financiará con la misma tasa de interés y plazo convenidos de este contrato. “EL CLIENTE” autoriza expresamente a “FINANMADRID” para que el costo de la “Garantía Extendida” y/o “Accesorios”, se pague directamente por “FINANMADRID” al proveedor del servicio a través de la distribuidora de automóviles. De conformidad con lo establecido en el párrafo anterior, si con posterioridad a la firma de este contrato “EL CLIENTE” desea realizar alguna adición, cancelación, devolución o en general alguna modificación a la “Garantía Extendida” y/o “Accesorios”, deberá realizarlo directamente con el distribuidor o proveedor del servicio de “Garantía Extendida” y/o “Accesorios” que corresponda, ya que “FINANMADRID” única y exclusivamente financia el costo de este concepto. “EL CLIENTE” está de acuerdo en que podrá asegurar los Accesorios, seguro que será adicional y diferente al seguro de daños que se señala en esta cláusula. “EL CLIENTE” deberá pagar el costo de la prima correspondiente o solicitar a “FINANMADRID” su financiamiento.\n"
								+ "Así mismo, podrán incluirse en el financiamiento, cualquier otro “Accesorio” de cualquier otro tipo o servicio, relacionado con el bien objeto de este Contrato.\n"
								+ "", a11));
		ct.add(new Phrase("", a11));

		try {
			ct.add(pr);
			
			pr = new Phrase(10, "VIGESIMA PRIMERA.- Impuestos.", a11n);

			pr.add(new Phrase(
							10,
							""
								+
									" “EL CLIENTE” pagará a “FINANMADRID” todas las sumas de principal, intereses y otras sumas pagaderas conforme al presente contrato, que grave dichas cantidades en la actualidad o en el futuro, pagaderos en cualquier jurisdicción en México. Los impuestos, derechos, o cualquier otra obligación de naturaleza fiscal que se genere con motivo del presente contrato, serán a cargo de la parte que lo cause de conformidad con la legislación fiscal   mexicana aplicable.\n"
									+

									"", a11));
			ct.add(pr);

			
			
			
			
			pr = new Phrase(10, "VIGESIMA SEGUNDA.- Causas de Vencimiento Anticipado.", a11n);

			pr.add(new Phrase(
							10,
	
			" “FINANMADRID” tendrá derecho para dar por vencido anticipadamente el plazo del contrato así como la cancelación anticipada de las pólizas de seguros financiadas y como consecuencia exigir a “EL CLIENTE” el pago total del crédito con todos sus accesorios, sin necesidad de declaración judicial previa, en caso de que acontezca cualquiera de las  siguientes causas:\n"
			+ "  i.	Si “EL CLIENTE” no paga puntual e íntegramente alguna amortización de capital vencida, o los intereses devengados, o comisiones que se causen en virtud del presente instrumento y en relación con “EL CREDITO” (cada uno de dichos eventos  constituirá una “Causa de  Vencimiento Anticipado”).\n "
			+ "  ii.	Si “EL CLIENTE” faltare al cumplimiento de cualquiera de sus obligaciones bajo el presente instrumento, incluyendo sin limitar las obligaciones de hacer y de no hacer estipuladas en el presente instrumento, si incumple otros contratos u obligaciones que tenga contraídas o que contraiga en lo futuro con “FINANMADRID”.\n "
			+ "  iii.	Si “EL CLIENTE” vende o constituye algún gravamen sobre el (los) bien (es) que garantiza(n) el cumplimiento  de  este contrato.\n "
			+ "  iv.	Si resulta ser falsa cualquier información o dato proporcionado por “EL CLIENTE” en “LA SOLICITUD”, “LA CARATULA” O “ANEXO 1” de “EL CREDITO” o en cualquier información que deba proporcionar a “FINANMADRID”.\n "
			+ "  v.	    Si “EL CLIENTE” no asegura o mantiene asegurados los bienes objeto de la garantía, en los términos establecidos en este instrumento.\n "
			+ "  vi.	Si los bienes objeto de la garantía fueren embargados, robados o sustraídos de cualquier manera, o si se destruyeren y no se diere aviso a “FINANMADRID”, en un plazo máximo de 3 (tres) días hábiles.\n "
			+
	
			"  Independientemente de lo anterior, “EL CREDITO” se extinguirá en los casos previstos por el Articulo 301 (que menciona las causas de extinción) de la Ley General de Títulos y Operaciones de Crédito. Así mismo y conforme a lo establecido en el artículo 294 (menciona que cualquiera de las partes puede dar por concluido el contrato mediante aviso dado a la otra parte de acuerdo al contrato) de la Ley General de Títulos y Operaciones de Crédito, “FINANMADRID“ se reserva el derecho de denunciar o restringir el plazo del presente contrato mediante simple aviso por escrito dirigido a “EL  CLIENTE”."
			+ "  En caso de ocurrir alguna de las causas de vencimiento anticipado antes previstas, “FINANMADRID” podrá declarar por vencido anticipadamente el plazo estipulado para el pago de “EL CREDITO” y demás accesorios estipulados en el presente instrumento y “EL CLIENTE” deberá pagar a “FINANMADRID” de manera inmediata el importe total del saldo insoluto de dicho “CREDITO” y todas las demás sumas que se adeuden bajo el presente contrato, caso en el cuál el o los pagarés que haya suscrito “EL CLIENTE” en esta fecha " +
					"" +
			
			"", a11));
			ct.add(pr);
			
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);

		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato8_22(Document document,
			PdfWriter writer, Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(
				10,
				""+
				"vencerán y serán pagados de inmediato; en caso contrario “EL CLIENTE” se obliga a pagar intereses moratorios conforme a lo pactado en el presente instrumento, tomando como base la última tasa ordinaria aplicable al  presente “CREDITO”.\n"

						+ ""
						+ "Así mismo “EL CLIENTE” contará con un período   de gracia de 10 (diez) días hábiles posteriores a la firma del presente contrato para cancelarlo, en cuyo caso “FINANMADRID” no podrá cobrar Comisión alguna, regresando las cosas al estado en el que se encontraban antes de su firma, sin responsabilidad alguna para ”EL CLIENTE”. Lo anterior, siempre y cuando “EL CLIENTE” no haya utilizado u operado los productos o servicios  "
						+ "financieros contratados.\n",

				a11);
		ct.add(new Phrase("", a11));

		try {
			ct.add(pr);

			pr = new Phrase(10, "VIGESIMA TERCERA.- Compensación", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ " En el supuesto de que en cualquier fecha en que “EL CLIENTE” deba pagar a “FINANMADRID” cualquier cantidad conforme a este instrumento “EL CLIENTE” incumpliere con esa obligación de pago, en la medida permitida por la Ley, autorizan y facultan irrevocablemente a “FINANMADRID” para que cargue contra la cuenta que “EL CLIENTE” haya autorizado para domiciliar el pago de las amortizaciones de “EL CREDITO” hasta por la cantidad igual al monto no pagado a “FINANMADRID”, sin necesidad de requerimiento, aviso o demanda alguna"
									+ " \n“FINANMADRID” notificará a “EL CLIENTE” en el estado de cuenta, de cualquier cargo o compensación que haya efectuado conforme a lo permitido en ésta cláusula, en el entendido de que a falta de dicha notificación no afectará en forma alguna la validez del mencionado cargo o compensación."
									+ " \n" +

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "VIGESIMA CUARTA.- Cesión del Crédito", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Este contrato surtirá sus efectos una vez que haya sido suscrito por “EL CLIENTE” y “FINANMADRID” y posteriormente "
									+ "obligará y beneficiará a “EL CLIENTE” y a “FINANMADRID” y a sus respectivos sucesores y cesionarios según sea el "
									+ "caso, “EL CLIENTE” no podrá ceder sus derechos u obligaciones conforme a este contrato, ni interés en "
									+ ""
									+ ""
									+ ""
									+ ""
									+ "el mismo sin el consentimiento previo y por escrito de “FINANMADRID”. “FINANMADRID” por su parte, podrá transmitir, "
									+ "ceder a negociar este “CREDITO” en la medida de dicha cesión, al cesionario le corresponderá en contra de “EL CLIENTE” "
									+ "los mismos derechos y beneficios que tendría si fuera “FINANMADRID” en   este contrato."
									+

									"", a11));

			pr.add(new Phrase(10, "\n" +

			"", a11));
			ct.add(pr);

			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			// document.add(ct);

			pr = new Phrase(10, "VIGESIMA QUINTA.- Restricción y Denuncia.",
					a11n);

			pr
					.add(new Phrase(
							10,
							""
									+ " En términos del Artículo 294 de la Ley General de Títulos y Operaciones de Crédito (menciona que cualquiera de las partes puede dar por concluido el contrato mediante aviso dado a la otra parte de acuerdo al contrato), expresamente se conviene que “FINANMADRID” se reserva el derecho de denunciar o restringir el presente "
									+ ""
									+ ""
									+ "contrato, en cualquier momento y mediante aviso por escrito que entregue a “EL CLENTE”. "
									+ " En caso de denuncia de este contrato, "
									+ " " + "" +
									// "	 pactado y “EL CLIENTE” deberá pagar a"
									// +
									// " “FINANMADRID” de inmediato el importe de "
									// +
									// "las sumas de que haya dispuesto más las que le adeude por cualquier otro concepto.\n"+
									//		
									"" + "" +

									"", a11));
			ct.add(pr);

			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);

		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato9_1(Document document,
			PdfWriter writer, Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase(
				""
						+ ""
						+ "“EL CREDITO” se extinguirá en la parte en que “EL CLIENTE” no hubiere dispuesto, se dará por vencido anticipadamente el plazo pactado y “EL CLIENTE” deberá pagar a"
						+ " “FINANMADRID” de inmediato el importe de "
						+ "las sumas de que haya dispuesto más las que le adeude por cualquier otro concepto.\n"
						+ "" + "");
		ct.add(new Phrase("", a11));
		ct.add(pr);

		try {

			pr = new Phrase(10, "VIGESIMA SEXTA.- Domicilios.", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Para todos los efectos del presente contrato “LAS PARTES” señalan como sus domicilios los proporcionados en los respectivos apartados, del presente instrumento, de “LA SOLICITUD” y del “ANEXO 1”.  Mientras “EL  CLIENTE” no notifique a “FINANMADRID” por escrito el cambio  de domicilio, los emplazamientos, notificaciones y demás diligencias judiciales o extrajudiciales se practicarán en el domicilio antes señalado. “EL CLIENTE” deberá informar a “FINANMADRID” del cambio de su domicilio, con cuando menos 10 (diez) días hábiles de anticipación.\n"
									+

									"", a11));

			ct.add(pr);

			pr = new Phrase(10, "VIGESIMA SEPTIMA.- Aclaraciones.", a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" En caso de que “EL CLIENTE” tenga alguna aclaración o queja respecto los movimientos de su estado de cuenta, podrá presentar su aclaración o queja por escrito a través de cualquier oficina de “FINANMADRID” o a través de la Unidad Especializada de Atención a Usuarios.\n"
									+

									"" + "" +

									"", a11));
			ct.add(pr);
			pr = new Phrase(10, "" + "", a11n);

			pr.add(new Phrase(10, "" +

			"", a11));
			ct.add(pr);

			pr = new Phrase(
					10,
					""
							+ ""
							+ ""
							+ " Cuando “EL CLIENTE” no esté de acuerdo con alguno de los movimientos que aparezcan en el estado de cuenta respectivo o en los medios electrónicos, ópticos o de cualquier otra tecnología que se hubieren pactado, podrá presentar una solicitud de aclaración dentro del plazo de 90 (noventa) días naturales contados a partir de la fecha de corte o,  en su caso, de la realización de la operación o del servicio.\n"
							+

							" La solicitud respectiva podrá presentarse ante cualquier oficina de “FINANMADRID” o bien, en la Unidad Especializada de Atención a Usuarios de “FINANMADRID”, mediante escrito o correo electrónico para lo cual “FINANMADRID” acusará recibo de dicha solicitud y proporcionará el número de  expediente.\n"
							+

							" Tratándose de cantidades a cargo de “EL CLIENTE”, éste tendrá el derecho de no realizar el pago cuya aclaración solicita, así como el de cualquier otra cantidad relacionada con dicho pago, hasta en tanto se resuelva la aclaración conforme al presente procedimiento.\n"
							+

							
							" Una vez recibida la solicitud de aclaración, “FINANMADRID” tendrá  un plazo máximo de 45 (cuarenta y cinco) días para entregar  a “EL CLIENTE” el dictamen correspondiente, anexando copia simple del documento o evidencia considerada para la emisión de dicho dictamen, así como un informe detallado en el que se respondan todos los hechos contenidos en la solicitud presentada por “EL CLIENTE”.\n "
							+

							" El dictamen e informe se formularán por escrito y será suscrito por funcionario facultado. En el evento de que, conforme al dictamen que emita “FINANMADRID”, resulte procedente el cobro del monto respectivo, “EL CLIENTE” deberá hacer el pago de la cantidad a su cargo, incluyendo los intereses ordinarios conforme a lo pactado, sin que proceda el cobro de intereses moratorios y otros accesorios generados   por la suspensión del pago.\n "
							
							
									+"" +
									"" +
									"" +
									"" +
									"" +
									"" +
									"" +
									"" +
									"" +
							
							"" + "", a11);
			pr.add(new Phrase(10, "" + "" + "" + "", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato9_11(Document document,
			PdfWriter writer, Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase("");
		ct.add(new Phrase("", a11));

		try {
			pr = new Phrase(10, "", a11n);
			pr
					.add(new Phrase(
							10,
							""
									+ ""
									+ ""
									

									
									+ " Dentro del plazo de 45 (cuarenta y cinco) días naturales contado a partir de la entrega de dicho dictamen, “FINANMADRID” se obliga a poner a disposición de “EL CLIENTE” en la oficina donde presentó la reclamación, el expediente generado con motivo de "

									
									
									+""+"la solicitud, así como a integrar en este, bajo su más estricta responsabilidad, toda la documentación e información que, deba obrar en su poder y que se relacione directamente con la solicitud de aclaración que corresponda y sin incluir datos correspondientes a operaciones relacionadas con terceras  personas.\n"
									+ " Hasta en tanto la solicitud de aclaración de que se trate no quede resuelta de conformidad con el procedimiento señalado en esta cláusula, “FINANMADRID” no podrá reportar como vencidas las cantidades sujetas a dicha aclaración a las Sociedades de  Información Crediticia. \n"
									+ " El procedimiento antes descrito es sin perjuicio del derecho de “EL CLIENTE” de acudir ante la Comisión Nacional para la Protección y Defensa de los Usuarios de Servicios Financieros o ante la autoridad jurisdiccional correspondiente. Sin embargo, el "
									+

									""
									+ "procedimiento previsto en este artículo quedará sin efectos a partir de que “EL CLIENTE” presente su demanda ante autoridad jurisdiccional o conduzca su reclamación en términos de la Ley de Protección y Defensa al Usuario de Servicios   Financieros.\n"
									+ " En el domicilio señalado por “FINANMADRID”, se encuentra la Unidad Especializada de Atención a Usuarios (UNE) mediante el cual “EL CLIENTE” podrá solicitar aclaraciones, consultas de saldo, movimientos, entre otros. El teléfono y correo electrónico del centro de atención a usuarios es atencionaclientes@finanmadrid.com.mx con domicilio en: Boulevard Manuel Ávila Camacho No.50, Piso 4, Col. Lomas de Chapultepec, Miguel Hidalgo, Ciudad de México, C.P. 11000, teléfono 1100-2400 y del interior al 01-800- 388-80-80 o lo podrá hacer directamente en las sucursales de “FINANMADRID” que presenten dicho servicio a nivel  nacional.\n"
									+

									" Para realizar consultas de saldos, transacciones y movimientos por cualquiera de los medios antes señalados, “EL CLIENTE” deberá contar con su número de contrato.\n "
									+

									" Los datos del centro de atención telefónica de la CONDUSEF, ya que en caso de dudas, quejas o reclamaciones “EL CLIENTE” podrá acudir a la Comisión Nacional para la protección y Defensa de los Usuarios de Servicios Financieros, con domicilio en: Insurgentes Sur 762, Colonia Del Valle, Benito Juárez, Código Postal 03100, México, Ciudad de México, teléfono 01-800-999-8080 y 5340-0999, o consultar la página electrónica en Internet www.condusef.gob.mx , o vía correo electrónico a asesoria@condusef.gob.mx Si durante la vigencia de este contrato surge alguna controversia judicial o extrajudicial de cualquier naturaleza, entre “EL CLIENTE” y el vendedor del bien o la compañía de seguros, el primero será el responsable de su solución, por lo cual releva a “FINANMADRID” de cualquier responsabilidad, sin perjuicio del cumplimiento de las obligaciones contraídas por “EL CLIENTE” en este contrato.\n"
									+

									"", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato9_12(Document document,
			PdfWriter writer, Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase("");
		ct.add(new Phrase("", a11));

		try {

			pr = new Phrase(
					10,
					"VIGESIMA OCTAVA.- Modificaciones, Adiciones o Aclaraciones.",
					a11n);

			pr
					.add(new Phrase(
							10,
							""
									+

									" Conforme a lo establecido en el Capítulo V, artículo 15 de la Disposición Única de la CONDUSEF aplicable a las Entidades Financieras, todos los avisos y las notificaciones que tenga que hacer “FINANMADRID” a “EL CLIENTE” en relación a este contrato y/o respecto a modificaciones en los términos y condiciones o versiones del contrato los hará mediante aviso escrito a través del estado de cuenta, las cuales deberán enviarse a “EL CLIENTE” con por lo menos 30 (treinta) días naturales antes a la  entrada en vigor.\n"
									+

									" En el supuesto de que el “CLIENTE” no esté de acuerdo con las modificaciones al Contrato, podrá solicitar a “FINANMADRID” la terminación del mismo dentro de un plazo de 30 (treinta) días naturales contados a partir de la fecha de entrada en vigor de las modificaciones, sin que por tal motivo exista responsabilidad alguna a cargo de “EL CLIENTE” quien únicamente tendrá la obligación de pagar, en su caso, los adeudos que se hubieren generado en la fecha en que solicite la terminación del   servicio.\n "
									+ " La solicitud de terminación podrá efectuarse a través del Centro de Atención Telefónica, o bien, en cualquier oficina de “FINANMADRID”.\n "
									+ " En todo caso, “FINANMADRID” deberá notificar al “CLIENTE” las modificaciones que se realizarán al presente Contrato.\n"
									+

									"", a11));
			ct.add(pr);

			pr = new Phrase(10, "VIGESIMA NOVENA.- Terminación del Contrato."
					+ "", a11n);
			pr
					.add(new Phrase(
							10,
							""
									+ " Las partes convienen en que cualesquiera  de  ellas podrá solicitar a  la otra la terminación del   presente contrato, siendo suficiente para tales efectos cumplir con lo  siguiente:\n"
									+ " a)	En caso de que “FINANMADRID” quiera rescindir o bien terminar por cualquier causa el presente contrato, únicamente deberá enviar a “EL CLIENTE” la notificación correspondiente con 15 (quince) días de anticipación a la fecha efectiva de terminación.\n"
									+ " b)	Sin perjuicio de la facultad que tiene “EL CLIENTE” de llevar a cabo  pagos anticipados totales o parciales, en caso de que “EL CLIENTE” requiera llevar a cabo la terminación del presente contrato, deberá presentar una solicitud por escrito en cualquier oficina de “FINANMADRID”. En cualquier supuesto, “FINANMADRID” entregará a “EL CLIENTE” una constancia que identifique la solicitud de terminación. \n"
									+ " c)	La terminación solicitada por “EL CLIENTE” surtirá efectos el día hábil siguiente a aquél en que se reciba la solicitud, si no existen adeudos. De lo contrario “FINANMADRID”, a más tardar el día hábil siguiente al de la recepción   de la solicitud, comunicara a “EL CLIENTE” el importe de los adeudos y dentro de los 5 (cinco) días hábiles siguientes a su solicitud pondrá a su disposición dicho dato, en la oficina elegida por “EL CLIENTE” y una vez liquidados los adeudos se dará por terminado el Contrato.\n"
											+"" +
											"" +
											""
									+ "" + "" +

									"" + "" + " " + "", a11));
			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);


			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}

		return ct;

	}

	private Paragraph inicioDatosContrato10(Document document,
			PdfWriter writer, Calendar calendar, OperacionBean oper) {
		Paragraph ct = new Paragraph("", a11);
		Phrase pr = new Phrase("");

		Long tipoPersona = 0L;

		try {
			
			
			ct.add(new Phrase(
					""
					+ " d)	Dentro de los 10 (diez) días hábiles a partir de que se hubiera realizado el pago por parte de “EL CLIENTE” a satisfacción de “FINANMADRID” este último entregará a “EL CLIENTE” una constancia de terminación del contrato, o bien, en el estado de cuenta que dé constancia del fin de la relación contractual, de la cancelación de los derechos y obligaciones y de la inexistencia de " +

							 "adeudos entre las partes, la cual se entregará en la oficina a petición de “EL CLIENTE”.\n"
							+ " e)	En caso de que a la terminación del contrato, por cualquier causa, existiera un saldo a favor de “EL CLIENTE”, “FINANMADRID” se pondrá en contacto con “EL CLIENTE” en los siguientes diez (10) días hábiles a la liquidación del contrato por medio del correo electrónico o el teléfono de contacto proporcionado por “EL CLIENTE” en la solicitud del contrato, para indicarle el monto a devolver por parte de “FINANMADRID” y acordar con “EL CLIENTE” la forma de la devolución del importe a su favor.\n"
							+ ""
							+ ""
							+ " Una vez cumplido el procedimiento señalado en los incisos que anteceden, “FINANMADRID” no podrá efectuar a “EL CLIENTE” requerimiento de pago alguno. Igualmente “FINANMADRID” no podrá reportar como adeudos vencidos a las sociedades de información crediticia, las comisiones pendientes de pago por parte de “EL CLIENTE”, siempre que este último hubiere cubierto a “FINANMADRID” el saldo que ésta le hubiere notificado a la terminación del Contrato.\n "
							+ " Una vez que el Contrato se dé por terminado, “FINANMADRID” reportará a las sociedades de información crediticia que la cuenta está cerrada sin adeudo alguno dentro del plazo que para tales efectos señala la Ley para Regular las Sociedades de Información Crediticia.\n"
							+ "" + "", a11));
			
			ct.add(pr);
			
			pr = new Phrase(
					10,
					"TRIGESIMA.- Terminación del Contrato por conducto de otra Entidad Financiera. "
							+ " ", a11n);
			pr
					.add(new Phrase(
							10,
							""
									+ " “EL CLIENTE” podrá solicitar por escrito la terminación del presente contrato, por conducto de "
									+ "otra Entidad Financiera que se denominará receptora, la cual deberá abrir una cuenta a nombre "
									+ "de “EL CLIENTE” y remitir los documentos originales, en los que conste la manifestación de la voluntad de "
									+ "dar por terminada la relación contractual con “FINANMADRID”.\n"
									+

									" La Entidad Financiera receptora liquidará el adeudo de “EL CLIENTE”, convirtiéndose en acreedora del mismo por el importe "
									+ "correspondiente, y llevará a cabo los trámites respectivos, bajo su responsabilidad y sin cobro de comisión alguna por "
									+ "tales gestiones.\n" +

									"", a11));
			ct.add(pr);

			pr = new Phrase(10,
					"TRIGESIMA PRIMERA.- Jurisdicción y Competencia" + "", a11n);
			ct.add(pr);

			pr = new Phrase(
					10,
					""
							+

							" Para la solución de cualquier controversia o conflicto que surgiere con motivo de la interpretación o cumplimiento del presente Contrato, las partes se someterán a las Leyes y, Jurisdicción y competencia de los tribunales en la Ciudad de México, o los que correspondan al domicilio de “EL CLIENTE”, y/o del “OBLIGADO SOLIDARIO”, en su caso, a elección de la parte actora en el juicio, renunciando al fuero de cualquier otro domicilio que tengan en el presente o que pudieren adquirir en lo futuro.\n"
							+ "" + "" + "", a11);
			ct.add(pr);

			pr = new Phrase(10,
					"TRIGESIMA SEGUNDA.- " + "Redes Sociales", a11n);
			ct.add(pr);

			pr = new Phrase(
					10,
					""
							+

							" “FINANMADRID” no cuenta y no utiliza algún tipo de Redes Sociales.\n"
							+ ""
							+

							" Datos de inscripción en el Registro de Contratos de Adhesión de CONDUSEF "
							+ ""
							+ ""
							+ "El Anexo de Preceptos Legales podrá ser consultado en el Registro de Contratos de Adhesión (RECA)"+activacionRecaManejador.obtenerRECA(oper.getProsOper().getIdProsOper())+""
							+ ", así como en la página: www.finanmadrid.com.mx\n"
							+ "" + "" + "", a11);
			ct.add(pr);

			pr = new Phrase(10, "", a11n);
			pr.add(new Phrase(10, "" + "", a11));
			ct.add(pr);
			pr = new Phrase(10, "" + "", a11n);

			ct.add(pr);
			pr = new Phrase(10, "", a11n);

			pr.add(new Phrase(10, "" +

			"" +

			"", a11));
			ct.add(pr);
			pr = new Phrase(10, "", a11n);

			pr.add(new Phrase(10, "" + "" + "", a11));
			ct.add(pr);
			if (TipoPersona.FISICA.getId().equals(tipoPersona)) {
				pr = new Phrase(10, "", a11n);
			}

			if (TipoPersona.MORAL.getId().equals(tipoPersona)) {
				pr = new Phrase(10, "“EL CLIENTE”.\n", a11n);
			}

			String anio = "";
			String mes = "";
			String dia = "";
			String fechaCompleta = "";
			fechaCompleta = Parser.shDate(oper.getOperDB().getFechaFirma());

			dia = fechaCompleta.substring(0, 2);
			mes = fechaCompleta.substring(3, 5);
			anio = fechaCompleta.substring(6, 10);

			int mesEntero = new Integer(mes);

			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			pr.add(new Phrase(10, "" + "En la Ciudad de México a " + dia
					+ " del mes de " + Parser.strMonth(mesEntero - 1)
					+ " del  año de " + anio + "\n\n\n", a11n));

			String nombreTitular = "";
			nombreTitular = oper.getTitular();
			String nombreFinanMadrid = ""
					+ Mensajes.messages.getMessage("general.razon.social") + "";

			String nombreAval = "";
			if (oper.getSol() != null) {
				if (!oper.getSol().getAvales().isEmpty()) {
					if (oper.getSol().getAvales().get(0) != null) {
						nombreAval = oper.getSol().getAvales().get(0).getName();
					}
				}
			}

			String nombreAval2 = "";
			if (oper.getSol() != null) {
				if (!oper.getSol().getAvales().isEmpty()) {
					if (oper.getSol().getAvales().size() > 1) {
						if (oper.getSol().getAvales().get(1) != null) {
							nombreAval2 = oper.getSol().getAvales().get(1)
									.getName();
						}
					}
				}
			}

			pr
					.add(new Phrase(
							10,
							"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"
									+ nombreFinanMadrid
									+ "\n\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t_________________________________________________\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t'FINANMADRID'\n\n"
									+

									"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"
									+ nombreTitular
									+ "\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t_________________________________________________\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t'EL CLIENTE'\n\n"
									+

									"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"
									+ nombreAval
									+ "\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t_________________________________________________\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t'Obligado Solidario'\n"
									+

									"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"
									+ nombreAval2
									+ "\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t_________________________________________________\n"
									+ "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t'Obligado Solidario'\n"
									+ "", a11));
			ct.add(pr);

			pr = new Phrase(
					10,
					"\n\nUn Obligado Solidario es una persona que junto con “EL CLIENTE”  se compromete a PAGAR este crédito, hasta su liquidación."
							+ "", a11);
			pr.add(new Phrase(10, "", a11));

			ct.add(pr);
			ct.setAlignment(Element.ALIGN_JUSTIFIED);
			document.add(ct);

		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion de HojaFirma PDF" + e.toString());
			falla++;
		}
		return ct;
	}

	protected Table tablaCuentaBacos(OperacionBean bean) {
		try {
			Table tablo = new Table(3);
			int H3widths[] = { 28, 36, 32 };
			tablo.setPadding(2);
			tablo.setSpacing(0);
			tablo.setBorder(1);
			tablo.setWidths(H3widths);
			tablo.setWidth(100);
			tablo
					.addCell(new Cell(
							new Phrase(
									"Plazo del contrato "
											+ bean.getSol().getOperBean()
													.getCot().getPlazo()
											+ " meses pagaderos los días 01 de cada mes, mismos que se "
											+ "encuentran detallados en el anexo “A “ adjunto al presente contrato.",
									a11)));
			double tasa = bean.getSol().getOperBean().getCot().getCot()
					.getCondicionesTarifa().getTasaBase();
			double mora = tasa * 2;

			Double cat = bean.getSol().getOperBean().getCot().getCot().getCat();
			if (cat == null || cat == 0.0) {
				cat = catManejador
						.mkCatOpGenerico(bean.getOperDB().getIdOper());
				cat = FormatNumber.porcentaje(cat, 1);
			}

			tablo
					.addCell(new Cell(
							new Phrase(
									"Tasa de Interés Fijo a razón del: "
											+ tasa
											+ " % anual.\nConforme a la Condición General Quinta Tasa moratoria a razon del "
											+ mora + " % anual.\nCat: " + cat
											+ "% Sin IVA. Dato informativo.",
									a11)));
			Table t1 = new Table(2);
			t1.setPadding(0);
			t1.setSpacing(0);
			t1.setBorderColor(new Color(0xC0, 0xC0, 0xC0));
			t1.setBorder(1);
			int H2widths[] = new int[2];
			H2widths[0] = 50;
			H2widths[1] = 50;
			t1.setWidths(H2widths);
			t1.setWidth(100);
			Cell c1 = new Cell(new Phrase("", a11));
			c1.setColspan(2);
			t1.addCell(c1);
			t1.addCell(new Cell(new Phrase("CUENTA:", a11)));
			t1.addCell(new Cell(new Phrase(bean.getSol().getOperBean().getCot()
					.getNumCuenta(), a11n)));
			t1.addCell(new Cell(new Phrase("BANCO:", a11)));
			t1.addCell(new Cell(new Phrase(bean.getSol().getOperBean().getCot()
					.getBanco(), a11n)));
			t1.addCell(new Cell(new Phrase("TARJETA DE CRÉDITO:", a11)));
			t1.addCell(new Cell(new Phrase("", a11n)));
			tablo.insertTable(t1);

			return tablo;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName()
					+ " Error en la creacion tablaCuentaBacos" + e.toString());
			falla++;
			return null;
		}
	}

	protected Table tablaDevolucion(OperacionBean bean) {
		try {
			Table tabla = new Table(2);
			int H2widths[] = { 50, 50 };
			tabla.setPadding(2);
			tabla.setSpacing(0);
			tabla.setBorder(1);
			tabla.setWidths(H2widths);
			tabla.setWidth(100);
			tabla
					.addCell(new Phrase(
							10,
							"Comisión que deberá pagar el Acreditado al Acreditante por concepto de cheque devuelto o rechazado por el BANCO: $ 920.00",
							t6));
			tabla.addCell(new Cell());
			return tabla;
		} catch (Exception e) {
			Logger
					.log(Logger.ERROR, getClass().getName()
							+ " Error en la creacion de tablaDevolucion"
							+ e.toString());
			falla++;
			return null;
		}
	}

	private Paragraph headerLogo() {

		Paragraph para = new Paragraph();
		para.add("");
		try {
			para.setAlignment(Element.ALIGN_CENTER);
			Image jpg;
			Chunk ch;
			jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
			jpg.scalePercent(40);
			ch = new Chunk(jpg, 0, -5);
			para.add(ch);
		} catch (Exception e) {
			Logger.log(Logger.ERROR,
					"Excepcion que esta ocurriendo por la imagen ()");
		}
		return para;
	}

	private Paragraph headerLogoCaratula() {

		Paragraph para = new Paragraph();
		para.add("");
		try {
			para.setAlignment(Element.ALIGN_LEFT);
			Image jpg;
			Chunk ch;
			jpg = Image.getInstance(DataHard.ADDSERV + "logo20181001.gif");
			jpg.scalePercent(50);
			ch = new Chunk(jpg, 0, -5);
			para.add(ch);

		} catch (Exception e) {
			Logger.log(Logger.ERROR,
					"Excepcion que esta ocurriendo por la imagen ()");
		}
		return para;
	}

	@SuppressWarnings("unchecked")
	private Table tablaCatTasaMonto(OperacionBean oper,
			String porcentajeApertura) {
		try {
			Table table = new Table(4);
			int H2widths[] = { 25, 25, 25, 25 };
			table.setPadding(4);
			table.setSpacing(0);
			table.setBorder(10);
			table.setWidths(H2widths);
			table.setWidth(100);
			table.setAlignment(Element.ALIGN_LEFT);
			Cell cell;
			Phrase p = null;
			double totalMensualidades = 0.0;

			p = new Phrase(10, "\n");
			p
					.add(new Phrase(
							6,
							"Nombre comercial del Producto: CREDITO AUTOMOTRIZ PERSONA "
									+ "MORAL"
									+ " \n\nTipo de Crédito: CRÉDITO AUTOMOTRIZ PERSONA "
									+ "MORAL" + " ", a11n));
			cell = new Cell();
			cell.setColspan(4);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "CAT (Costo Anual Total)", a11n));
			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6,
					"TASA DE INTERES\n ANUAL ORDINARIA Y\n MORATORIA", a11n));
			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "MONTO O LINEA DE CRÉDITO", a11n));
			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "MONTO TOTAL A PAGAR", a11n));
			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			Double cat = oper.getSol().getOperBean().getCot().getCot().getCat();

			if (cat == null || cat == 0.0) {
				cat = catManejador
						.mkCatOpGenerico(oper.getOperDB().getIdOper());
				cat = FormatNumber.porcentaje(cat, 1);
			}

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							""
									+ cat
									+ "%\n\n Sin  IVA  para  fines  informativos y  de  comparación.",
							a11n));
			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "\n");
			p = new Phrase(6, "Tasa Ordinaria\n\n "
					+ oper.getSol().getOperBean().getCot().getCot()
							.getCondicionesTarifa().getTasaBase()
					+ "% \n\n Tasa Moratoria\n\n60%\n\n\n\nFija ", a11);
			cell = new Cell();
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			
			
			
		    Double sumaCapital = 0.0;
		    Double sumaMensualidad = 0.0;
		    
	        Double mensualidadVida = 0.0;
	        Double mensualidadAuto = 0.0;
	        
			List<Amortizaciones> recibosListVidaDoceMeses = new ArrayList<Amortizaciones>();
			List<Amortizaciones> recibosListAutoDoceMeses = new ArrayList<Amortizaciones>();
			
			Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
		    
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",oper.getProsOper().getIdProsOper());

			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			
				
						FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",oper.getProsOper().getIdProsOper());
						
						SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(oper.getProsOper().getIdProsOper());
						
						List<FmatFtBitMensualidadNivelada> obtenerMensualidadesList = (List<FmatFtBitMensualidadNivelada>) siafaManejador.findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",oper.getProsOper().getIdProsOper());
						if(!obtenerMensualidadesList.isEmpty()) {
							for (FmatFtBitMensualidadNivelada element : obtenerMensualidadesList) {
								mensualidadVida = element.getMensualidadVidaActual();
								mensualidadAuto = element.getMensualidadAutoActual();
								break;
							}
						}
				        
						if(mensualidadVida > 0.0) {
							recibosListVidaDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(oper.getOperDB().getIdOper(), SiafaConstantes.UNO_LONG, oper.getOperDB().getFechaFirma(), mensualidadVida, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida()), extraordinariosDoceMesesVacio);
						}
		
						if(mensualidadAuto > 0.0) {
							recibosListAutoDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(oper.getOperDB().getIdOper(), SiafaConstantes.UNO_LONG, oper.getOperDB().getFechaFirma(), mensualidadAuto, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes()), extraordinariosDoceMesesVacio);
						}
						
						long   totalTablasParaConstruir = oper.getAmor().getAmortiza().size()-12;
						totalTablasParaConstruir = totalTablasParaConstruir / 12L;
		
						List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
						List<Amortizaciones> tablaIntermediaVidaDoce = new ArrayList<Amortizaciones>();
						tablaIntermediaVidaDoce.addAll(recibosListVidaDoceMeses);
						
						int controlRecibosVida = 12;
						int controlRecibosVidaMemoria = 0;
		
						if(!tablaIntermediaVidaDoce.isEmpty()) {
						
							for (int i = 0; i < totalTablasParaConstruir; i++) {
								for (Amortizaciones element : tablaIntermediaVidaDoce) {
									
									Amortizaciones pagoBean = new Amortizaciones();
									controlRecibosVida++;
									
									pagoBean.setId(new AmortizacionesId());
									pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
									pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
									pagoBean.getId().setIdOPer(element.getIdOper());
									pagoBean.setInsoluto(element.getInsoluto());
									pagoBean.setAmortizacion(element.getAmortizacion());
									pagoBean.setInteres(element.getInteres());
									pagoBean.setIva(element.getIva());
									pagoBean.setExtra(element.getExtra());
									pagoBean.setFechaFin(null);
									pagoBean.setFechaInicio(null);
									pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
									pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
									pagoBean.setProvision(element.getProvision());
									pagoBean.setComisionApertura(element.getComisionApertura());
									pagoBean.setComisionCedida(element.getComisionCedida());
									tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
									controlRecibosVidaMemoria++;
								}
								
							}	
						}
						
						List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
						List<Amortizaciones> tablaIntermediaAutoDoce = new ArrayList<Amortizaciones>();
						tablaIntermediaAutoDoce.addAll(recibosListAutoDoceMeses);
						
						int controlRecibosAuto = 12;
						int controlRecibosAutoMemoria = 0;
						
						if(!tablaIntermediaAutoDoce.isEmpty()) {
							
							for (int i = 0; i < totalTablasParaConstruir; i++) {
								for (Amortizaciones element : tablaIntermediaAutoDoce) {
									
									Amortizaciones pagoBean = new Amortizaciones();
									controlRecibosAuto++;
									
									pagoBean.setId(new AmortizacionesId());
									pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
									pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
									pagoBean.getId().setIdOPer(element.getIdOper());
									pagoBean.setInsoluto(element.getInsoluto());
									pagoBean.setAmortizacion(element.getAmortizacion());
									pagoBean.setInteres(element.getInteres());
									pagoBean.setIva(element.getIva());
									pagoBean.setExtra(element.getExtra());
									pagoBean.setFechaFin(null);
									pagoBean.setFechaInicio(null);
									pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
									pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
									pagoBean.setProvision(element.getProvision());
									pagoBean.setComisionApertura(element.getComisionApertura());
									pagoBean.setComisionCedida(element.getComisionCedida());
									tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
									controlRecibosAutoMemoria++;
								}
							}	
						}
						
						System.out.println("principal......................................");
						
						Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", prospectoOperaciones.getIdProsOper());
						
						List<Amortizaciones> amortizacionesLista = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
						
						for (Amortizaciones element : amortizacionesLista) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
						}
						
						System.out.println("vida......................................");
						
						for (Amortizaciones element : tablaFinalVida) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
						}
						
						System.out.println("auto......................................");
						
						for (Amortizaciones element : tablaFinalAuto) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
						}
						
						VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ",oper.getProsOper().getIdProsOper());
						if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
							
						    //suma por recibo de tabla base contra tabla de vida
							for (Amortizaciones element : amortizacionesLista) {
								for (Amortizaciones elementVida : tablaFinalVida) {
									if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
										
										element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
										element.setExtra((element.getExtra()+elementVida.getExtra()));
										element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
										element.setInteres((element.getInteres()+elementVida.getInteres()));
										element.setIva((element.getIva()+elementVida.getIva()));
									}
								}
							}
							
						}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())) {
							System.out.println("no se suma lista de vida xq es moral...");
						}
						
						System.out.println("final a......................................");
						
						for (Amortizaciones element : amortizacionesLista) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
						}
						
						//suma por recibo de tabla base contra tabla de auto
						for (Amortizaciones element : amortizacionesLista) {
							for (Amortizaciones elementAuto : tablaFinalAuto) {
								if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
									
									element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
									element.setExtra((element.getExtra()+elementAuto.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
									element.setInteres((element.getInteres()+elementAuto.getInteres()));
									element.setIva((element.getIva()+elementAuto.getIva()));
								}
							}
						}
						
						System.out.println("final b......................................");
						
						for (Amortizaciones element : amortizacionesLista) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							sumaCapital = sumaCapital + element.getAmortizacion();
						    sumaMensualidad = sumaMensualidad + (element.getAmortizacion()+element.getInteres()+element.getIva());
						}
						amortizacionesLista = null;
			
			}
			
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				p = new Phrase(10, "\n");
				p = new Phrase(6, " " + Str.toMoneda(sumaCapital)
						+ "\n\n\nMoneda Nacional", a11);
				cell = new Cell();
				cell.add(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell);
			}else {
				p = new Phrase(10, "\n");
				p = new Phrase(6, " " + oper.getSol().getOperBean().getToFinan()
						+ "\n\n\nMoneda Nacional", a11);
				cell = new Cell();
				cell.add(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell);
			}



			List<Amortizaciones> amortizacionL = (List<Amortizaciones>) siafaManejador
					.findByProperties(Amortizaciones.class,
							" id.operaciones.idOper = ? ", oper.getOperDB()
									.getIdOper());
			for (Amortizaciones elemento : amortizacionL) {
				totalMensualidades += (elemento.getAmortizacion()
						+ elemento.getInteres() + elemento.getIva() + ((elemento
						.getExtra() == null) ? 0.0 : elemento.getExtra()));
			}

			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", oper.getOperDB().getIdOper());
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				p = new Phrase(10, "\n");
				p = new Phrase(6, "" + Str.toMoneda(sumaMensualidad) + "\n\n\n",
						a11);
				cell = new Cell();
				cell.add(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell);
				
			}else {
				p = new Phrase(10, "\n");
				p = new Phrase(6, "" + Str.toMoneda(totalMensualidades+(cotizaciones.getOriginalComisionInteres()==null?0.0:cotizaciones.getOriginalComisionInteres())+(cotizaciones.getOriginalComisionIva()==null?0.0:cotizaciones.getOriginalComisionIva())) + "\n\n\n",
						a11);
				cell = new Cell();
				cell.add(p);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell);
			}
						

			p = new Phrase(10, "");
			p.add(new Phrase(6, "Plazo del Crédito: "
					+ oper.getSol().getOperBean().getCot().getPlazo()
					+ " meses", a11));
			cell = new Cell();
			cell.add(p);
			cell.setColspan(2);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							"Fecha Límite de Pago: Dia estipulado en la Tabla de Pagos del presente contrato. \nFecha de Corte: día 1 de cada mes calendario",
							a11));
			cell = new Cell();
			cell.add(p);
			cell.setColspan(2);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "COMISIONES RELEVANTES", a11n));
			cell = new Cell();
			cell.add(p);
			cell.setColspan(4);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "" + "Apertura: " + porcentajeApertura
					+ " del monto a financiar del vehículo más IVA \n" + ""
					+ " ", a11));
			cell = new Cell();
			cell.add(p);
			cell.setColspan(2);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "" + " \n\n" + "" + "" + " ", a11n));
			cell = new Cell();
			cell.add(p);
			cell.setColspan(2);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							"ADVERTENCIAS:\n 'Incumplir tus obligaciones te puede generar comisiones e intereses moratorios'\n 'Contratar créditos que excedan tu capacidad de pago puede afectar tu historial crediticio'\n 'El avalista, obligado solidario o coacreditado responderá como obligado principal por el total del pago frente a la Institución Financiera'",
							a11));
			cell = new Cell();
			cell.setColspan(4);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "SEGUROS", a11n));
			cell = new Cell();
			cell.setColspan(4);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							"Seguro de Daños: obligatorio\n\n\n\nEl riesgo de no Contratar un seguro se traduce en una pérdida en el patrimonio del Acreditado al reparar el daño o pérdida causados al presentarse un siniestro",
							a11));
			cell = new Cell();
			cell.setColspan(2);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			String seguroAuto = "";
			String seguroAutoOperaciones = "";
			for (ResidenciaMovtosCotizacionExt element : oper.getSol().getOperBean().getAccs()) {
				if(new Long(3).equals(element.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())){
					if (oper.getProsOper().getNombreAseguradora() != null) {
						seguroAuto = oper.getProsOper().getNombreAseguradora();
					}					
				}else if(new Long(8).equals(element.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())){
					
					
					if(oper.getOperDB()!=null){
						if(oper.getOperDB().getFmatfTCatAseguradoras() != null){
							seguroAutoOperaciones = oper.getOperDB().getFmatfTCatAseguradoras().getDescripcion();
						}
					}		
					
					if(operaciones != null){
						if(operaciones.getProspectoOperaciones() != null){
							if(operaciones.getProspectoOperaciones().getIdProsOper() != null){
								FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno) siafaManejador.findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
								seguroAuto = (fmatfTSeguroExterno.getFmatfTCatAseguradoras()==null?seguroAutoOperaciones:fmatfTSeguroExterno.getFmatfTCatAseguradoras().getDescripcion());	
							}
						}
					}
					
				}
			}
			

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							"Aseguradora:\n"
									+ "Daños: "+("".equals(seguroAuto)?"Seguro Gratis":seguroAuto)
									+ "\n\nLa aseguradora se acordará entre Finanmadrid y el cliente. Consulta la cláusula de Seguros por Daños",
							a11));
			cell = new Cell();
			cell.setColspan(1);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "");
			p.add(new Phrase(6, "Cláusula:\n\nDécima Novena del contrato ",
					a11));
			cell = new Cell();
			cell.setColspan(1);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							""
									+ "ESTADO DE CUENTA\n\t\t\t\tEnviar a: domicilio __X___\t\t\t\tConsulta: vía internet _____\t\t\t\tEnvío por correo electrónico ______  ",
							a11));
			cell = new Cell();
			cell.setColspan(4);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							"Aclaraciones y reclamaciones:\n"
									+ "Unidad Especializada de Atención a Usuarios:\n"
									+ "Domicilio : Boulevard Manuel Ávila Camacho No. 50 Piso 4 Col. Lomas de Chapultepec, Miguel Hidalgo México, Ciudad de México "
									+ "C.P. 11000\n"
									+ "Teléfono: 1100-24-00 en el área metropolitana de la Ciudad de México, 01-800-388-8080 desde cualquier Estado de la República.\n"
									+ "Correo electrónico: atencionaclientes@finanmadrid.com.mx\n"
									+ "Página de Internet: www.finanmadrid.com.mx",
							a11));
			cell = new Cell();
			cell.setColspan(4);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			p = new Phrase(10, "");
			p
					.add(new Phrase(
							6,
							"Registro de Contratos de Adhesión Núm:"
									+ activacionRecaManejador.obtenerRECA(oper
											.getProsOper().getIdProsOper())
									+ "\nComisión Nacional para la Protección y Defensa de los Usuarios de Servicios Financieros (CONDUSEF)"
									+ "\nTeléfono: 01 800 999 8080 y 53400999. Página de internet: www.condusef.gob.mx",
							a11));
			cell = new Cell();
			cell.setColspan(4);
			cell.setColspan(4);
			cell.add(p);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
//			Logger.log(Logger.ERROR, ContratoPDF.class.getName()
//					+ " Error:tablaCatTasaMonto " + e.toString());
			return null;

		}
	}

	public Paragraph tablaNumeracionHojasCaratula(String numero)
			throws FinanMadridException {
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("", pagina));
			Paragraph pp = new Paragraph(new Phrase("Pag " + numero + "-16 ",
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

	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}
	
	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}
	
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

}