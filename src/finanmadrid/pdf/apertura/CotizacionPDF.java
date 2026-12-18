package finanmadrid.pdf.apertura;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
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
import com.lowagie.text.ListItem;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.ZapfDingbatsList;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.beans.apertura.cotizador.SqlAccesorioFinanciadoGenerico;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.SimulaDecora;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.cotizador.CotizadorManejador;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosManejador;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatSeguroVidaPlazo;
import finanmadrid.persistencia.pojo.FmatfTRelCostosAccesorios;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatSegVidaEdad;
import hildebrando.framework.logging.Logger;

public class CotizacionPDF extends SiafaAction {
	private static final long serialVersionUID = 1L;
	private Font T7ns, T7n, t5n, titulo, t2, resul, pagoEimporte, pagoEimporteCantidad;
	private int falla;
	private Color fondoAmor;
	private SimulaDecora deco;
	private CotizadorManejador handler = new CotizadorManejador();
	private VehiculosManejador vehiculosManejador;
	private SegurosService segurosManejador;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	/**
	 * Descripción: Método que inicializa las fuentes necesarias para imprimer
	 * el anexo
	 * 
	 * @param pID
	 *            int es el id_Oper de la tabla Operacion
	 * @return
	 */

	private void creaFuentes() {
		try {
			pagoEimporteCantidad = FontFactory.getFont("Tahoma", 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			pagoEimporte = FontFactory.getFont("Tahoma", 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			resul = FontFactory.getFont("Tahoma", 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			T7ns = FontFactory.getFont("Tahoma", 10, Font.BOLD, new Color(0x00, 0x00, 0x00));
			titulo = FontFactory.getFont("Tahoma", 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			T7n = FontFactory.getFont("Tahoma", 6);
			t5n = FontFactory.getFont("Tahoma", 5, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			t2 = FontFactory.getFont("Tahoma", 10, Font.BOLD, new Color(0x00, 0x00, 0x00));
			fondoAmor = new Color(0xAA, 0xAA, 0xAA);
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "error al inicializar fuentes" + e.toString());
			falla++;
		}
	}

	private void tableEncabezado(PdfWriter writer) {
		try {
			PdfContentByte cb = writer.getDirectContent();

			ColumnText ct = new ColumnText(cb);
			ct.setSimpleColumn(40, -400, 500, 780, 5, Element.ALIGN_JUSTIFIED);
			Phrase p = new Phrase(1, "");

			try {
				Image jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
				jpg.scalePercent(50);
				Chunk ch = new Chunk(jpg, -5, 15);
				p.add(ch);
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen");
			}
			ct.addText(p);
			ct.go();
			cb.stroke();

			ct.setSimpleColumn(40, -400, 500, 805, 5, Element.ALIGN_LEFT);
			ct.addText(new Phrase(6, ""+"Calzada Mariano Escobedo N° 595, Col Polanco V Sección,\n Miguel Hidalgo, Ciudad de Mexico, código postal 11560 Tel. 1100-24-00 R.F.C. FME050125MSO Correo: contacto@finanmadrid.com.mx Web: www.finanmadrid.com.mx telefono 55 1100 2400 ó al teléfono sin costo 800 388 8080", t5n));
			ct.go();
			ct.setSimpleColumn(400, -400, 600, 820, 5, Element.ALIGN_LEFT);
			ct.addText(new Phrase("COTIZACIÓN\t\tFecha " + Parser.shDate()+"", T7ns));
			ct.go();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName() + " Error:tableEncabezado " + e.toString());
		}
	}

	private CotizadorBean mkBean(HttpServletRequest req) throws FinanMadridException {
		try {
			//CotizadorBean bean = handler.mkBeanPdf(req.getParameter("dcar"), req.getParameter("tar"), req.getParameter("vcar"), req.getParameter("eng"), req.getParameter("paysTp"), req.getParameter("access0"), req.getParameter("access1"), req.getParameter("iva"));			
			

			
			Double importeSeguroVida = 0.0;
			Double importeSeguroAuto = 0.0;
			String tipoPoliza = "";
			String importeSeguroExterno = "";
			//Boolean seguroGratis = null;
			//Boolean seguroContado =null;
			Double montoSubsecuentes = 0.0;
			Long  idProsOper;
			
			
			CotizadorBean bean = new CotizadorBean();
			bean.setAmortiza(new AmortizadorBean());
			
			//AmortizadorBean bean = new AmortizadorBean();
			
			String use_ = req.getParameter("radUsado");
			use_ =  ("N".equals(use_)?"NO":"SI" );
			String comisionInteresIva = (req.getParameter("comisioInterIva")!=null?req.getParameter("comisioInterIva"):"");
			
			
			importeSeguroVida = (req.getParameter("importeSeguroVida")!=null?Double.valueOf(req.getParameter("importeSeguroVida")):0.0);
			importeSeguroAuto = (req.getParameter("importeSeguroAuto")!=null?Double.valueOf(req.getParameter("importeSeguroAuto")):0.0);
			tipoPoliza = (req.getParameter("isTipoSeguroParametro")!=null?req.getParameter("isTipoSeguroParametro"):"");
			importeSeguroExterno = (req.getParameter("importeSeguroExterno")!=null?req.getParameter("importeSeguroExterno"):"");
			//seguroGratis = (req.getParameter("seguroGratis")!=null?Boolean.valueOf(req.getParameter("seguroGratis")):false);
			//seguroContado = (req.getParameter("seguroContado")!=null?Boolean.valueOf(req.getParameter("seguroContado")):true);
			montoSubsecuentes = (req.getParameter("montoSubsecuentes")!=null?Double.valueOf(req.getParameter("montoSubsecuentes")):0.0);
			
			idProsOper = (req.getParameter("idProsOper")!=null?Long.valueOf(req.getParameter("idProsOper")):0L);
			
			String param = req.getParameter("comboRenovacionAnticipada");
			Long comboRenovacionAnticipada =   (param != null && !param.trim().isEmpty())   ? Long.valueOf(param)   : 0L;

			
			Double  montoSeguroExternoBaseDatos = 0.0;
			Boolean seguroContadoActivoBaseDatos = false;
			Boolean seguroGratisActivoBaseDatos = false;
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(tipoPoliza)){
				
				FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class
						, "prospectoOperaciones.idProsOper = ? ",idProsOper);
				if(fmatftMensualidadNivelada != null) {
					
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
							(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
					
					ResidenciaMovtosCotizacion residenciaMovtosCotizacionExernoNoFinanciado = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = "+AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc()+"  and catFormaLiquidacion.idFormaLiquidacion = 2  and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					ResidenciaMovtosCotizacion residenciaMovtosCotizacionExernoSiFinanciado = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = "+AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc()+"  and catFormaLiquidacion.idFormaLiquidacion = 1  and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					if(residenciaMovtosCotizacionExernoNoFinanciado != null) {
						if(residenciaMovtosCotizacionExernoNoFinanciado.getMonto() != null) {
							montoSeguroExternoBaseDatos = residenciaMovtosCotizacionExernoNoFinanciado.getMonto();
						}
					}else if(residenciaMovtosCotizacionExernoSiFinanciado != null) {
						if(residenciaMovtosCotizacionExernoSiFinanciado.getMonto() != null) {
							montoSeguroExternoBaseDatos = residenciaMovtosCotizacionExernoSiFinanciado.getMonto();
						}
					}
					
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);
					
					if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())) {
						seguroGratisActivoBaseDatos = true;
					}
					
					ResidenciaMovtosCotizacion residenciaMovtosCotizacionInterno = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = "+AccesoriosFinanciados.SEGURO_AUTO.getIdAcc()+"  and catFormaLiquidacion.idFormaLiquidacion = 2  and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					
					if(residenciaMovtosCotizacionInterno != null) {
						seguroContadoActivoBaseDatos = true;
					}
					
					importeSeguroVida = (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida());
					importeSeguroAuto = (fmatftMensualidadNivelada.getMontoUnitarioAuto()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioAuto());
					montoSubsecuentes = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
				}
			}
			
			
			if(montoSeguroExternoBaseDatos != null){
//				String importeSeguroExternoCadena = "";
//				importeSeguroExternoCadena =  importeSeguroExterno;
//				importeSeguroExternoCadena =  importeSeguroExternoCadena.replace("$", "");
//				importeSeguroExternoCadena =  importeSeguroExternoCadena.replace(",", "");
				
				Double importeSeguroExternoDouble = montoSeguroExternoBaseDatos;
	
				bean.getAmortiza().setSeguroExternoActivo(false);
				if(importeSeguroExternoDouble > 0.0 /* && seguroExternoContado == true*/){
					bean.getAmortiza().setImporteSeguroExternoDoceMeses((importeSeguroExternoDouble==null?0.0:importeSeguroExternoDouble));
				}
			}
			
			if(seguroGratisActivoBaseDatos != null){
				if(seguroGratisActivoBaseDatos.equals(true)){
					bean.getAmortiza().setSeguroGratisActivo(true);
				}else if(seguroGratisActivoBaseDatos.equals(false)){
					bean.getAmortiza().setSeguroGratisActivo(false);
				}
			}
			
			if(seguroContadoActivoBaseDatos != null){
				if(seguroContadoActivoBaseDatos.equals(true)){
					bean.getAmortiza().setSeguroContadoActivo(false);
				}else if(seguroContadoActivoBaseDatos.equals(false)){
					bean.getAmortiza().setSeguroContadoActivo(true);
				}
			}
			
			bean.getAmortiza().setImporteSeguroVidaDoceMeses(importeSeguroVida);
			bean.getAmortiza().setImporteSeguroAutoDoceMeses(importeSeguroAuto);
			bean.getAmortiza().setTipoPoliza(tipoPoliza);
			bean.getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente(0.0);
			//if("ACTIVO".equals(segurosManejador.consultarApagarAnualNivelado())) {
				bean.getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente((montoSubsecuentes==null?0.0:montoSubsecuentes));
			//}

			

			
			
			if(SiafaConstantes.CERO_LONG.equals(idProsOper)) {
				if(importeSeguroExterno != null){
					String importeSeguroExternoCadena = "";
					importeSeguroExternoCadena =  importeSeguroExterno;
					importeSeguroExternoCadena =  importeSeguroExternoCadena.replace("$", "");
					importeSeguroExternoCadena =  importeSeguroExternoCadena.replace(",", "");
					
					Double importeSeguroExternoDouble = Parser.mkDouble(importeSeguroExternoCadena);
		
					bean.getAmortiza().setSeguroExternoActivo(false);
					bean.getAmortiza().setImporteSeguroExternoDoceMeses(0.0);
					if(importeSeguroExternoDouble > 0.0 /* && seguroExternoContado == true*/){
						bean.getAmortiza().setSeguroExternoActivo(false);
						bean.getAmortiza().setImporteSeguroExternoDoceMeses((importeSeguroExternoDouble==null?0.0:importeSeguroExternoDouble));
					}
					else{
						bean.getAmortiza().setSeguroExternoActivo(true);
					}
				}

				Boolean seguroContado =null;
				seguroContado = (req.getParameter("seguroContado")!=null?Boolean.valueOf(req.getParameter("seguroContado")):true);
				
				if(seguroContado != null){
					if(seguroContado.equals(true)){
						bean.getAmortiza().setSeguroContadoActivo(true);
					}else if(seguroContado.equals(false)){
						bean.getAmortiza().setSeguroContadoActivo(false);
					}
				}
				bean.getAmortiza().setImporteSeguroVidaDoceMeses(importeSeguroVida);
				bean.getAmortiza().setImporteSeguroAutoDoceMeses(importeSeguroAuto);
				bean.getAmortiza().setTipoPoliza(tipoPoliza);
				bean.getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente(0.0);
				if("ACTIVO".equals(segurosManejador.consultarApagarAnualNivelado())) {
					bean.getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente((montoSubsecuentes==null?0.0:montoSubsecuentes));
				}
//				bean.getAmortiza().setImporteSeguroAutoResiduoMesesSubsecuente(0.0);//en generacion de tabla no existe residuo

				bean.getAmortiza().setMensualidadSeguroVidaDoceMeses(0.0);
				bean.getAmortiza().setMensualidadSeguroAutoDoceMeses(0.0);

				bean = vehiculosManejador.mkBeanPdfCE(
						req.getParameter("dcar"), 
						req.getParameter("tar"), 
						req.getParameter("vcar"), 
						req.getParameter("eng"), 
						req.getParameter("paysTp"), 
						req.getParameter("access0"), 
						req.getParameter("access1"), 
						req.getParameter("iva"),
						req.getParameter("use"),
						req.getParameter("leyendaBroker"), bean,comboRenovacionAnticipada);
				
			}else {
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
				Vehiculos vehiculos =(Vehiculos)getSiafaManejador().findUniqueByProperties(Vehiculos.class, "idVehiculo = ?", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
				 List<SqlAccesorioFinanciadoGenerico> accesoriosFinanciados= (List<SqlAccesorioFinanciadoGenerico>) consultaDetalleOperacionManejador.obtenerDatosAccesoriosFinan(idProsOper);

				
				if(vwProsVehiculoCotizacion.getCotizaciones() != null) {
				
					Cotizaciones cotizaciones =(Cotizaciones)getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					@SuppressWarnings("unchecked")
					List<VariantesExtra> variantesExtraList = (List<VariantesExtra>) getSiafaManejador().findByProperties(VariantesExtra.class, "id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					@SuppressWarnings("unchecked")
					List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) getSiafaManejador().findByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and catFormaLiquidacion.idFormaLiquidacion = 2 ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					
					String paysTp =  cotizaciones.getPlazo().toString();
					String access1 = "";
					
					if(!variantesExtraList.isEmpty()) {
						for (VariantesExtra element : variantesExtraList) {
							paysTp += "|"+element.getId().getNumeroPago()+"-"+element.getImportePago()+"";
							
						}
					}
					
					String access0= "";
					for(SqlAccesorioFinanciadoGenerico element: accesoriosFinanciados) {
						if(element.getMonto()!=null &&element.getMonto()!=0.0) {
							 access0 = access0 + element.getId().getIdOpcionAccesorio().toString()+"-"+
											element.getMonto().toString() + "|";
							;
						}
					}
					
					access0 =  access0.substring(0, access0.length()-1);

					if(!residenciaMovtosCotizacionList.isEmpty()) {
						for (ResidenciaMovtosCotizacion element : residenciaMovtosCotizacionList) {
							access1 += ""+element.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio()+"-"+element.getMonto()+"";
						}
					}
					
					String dcar = ""+vehiculos.getCatModelos().getId().getAnio()+","+
					vehiculos.getCatModelos().getId().getCatMarcas().getCveMarca()+","+
					vehiculos.getCatModelos().getId().getCveModelo()+","+
					vehiculos.getCatModelos().getId().getCatTiposRamo().getCveRamo()+"";
					
					String uso = ("N".equals(vehiculos.getUsado())?"NO":"SI" );
					
					
					String iva = cotizaciones.getCatIva().getCveIva().toString();
					
					String vCar = cotizaciones.getValorVehiculo().toString();
					
					Double eng = cotizaciones.getEnganche()/cotizaciones.getValorVehiculo();
					eng = (eng * 100);
					
					bean = vehiculosManejador.mkBeanPdf(uso, dcar, cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa().toString(), vCar, 
							eng.toString(), paysTp, access0, access1, iva,comisionInteresIva, bean);
					//Se actualiza con el cat de la cotizacion, el cat de esta desacualizado
//					System.out.println("Se actualiza con el cat de la cotizacion, el cat de esta actualizado:"+ cotizaciones.getCat() );
					bean.setCat( cotizaciones.getCat());
				}
				
			
			
			}
			
			
			deco = new SimulaDecora();
			deco.setAccs(bean.getListAccFinan());
			return bean;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
		
	}

	private Table tableData(CotizadorBean bean, boolean BanderaFusion, Double importeFusionado, Long comboRenovacionAnticipada, String txtFechaNacimiento) {
		try {
			Table table = new Table(1);
			int H6widths[] = { 50 };
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);
			table.insertTable(tableVehicle(bean,  BanderaFusion,  importeFusionado,comboRenovacionAnticipada,txtFechaNacimiento));
			table.insertTable(TableEspacio());

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}

	}

	private Table TableEspacio() {
		try {
			Table table = new Table(3);
			int H6widths[] = { 50, 2, 40 };
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);

			Cell cell = new Cell(new Phrase(10, "\n"));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(3);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Table tableCotiza(CotizadorBean bean, boolean BanderaFusion, Double importeFusionado, Long comboRenovacionAnticipada, String txtFechaNacimiento) {
		try {
			Table table = new Table(3);
			int H6widths[] = { 50, 2, 40 };
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);

			Cell cell = new Cell(new Phrase(10, "\n\n\n"));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(3);
			table.addCell(cell);

			table.insertTable(tableData(bean,  BanderaFusion,  importeFusionado, comboRenovacionAnticipada,txtFechaNacimiento));
			table.insertTable(new Table(1));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.insertTable(tablePay(bean));
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}

	}

	private Table tablePay(CotizadorBean bean) {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);

			table.insertTable(tableMontoCash(bean));
			table.setAlignment(Element.ALIGN_LEFT);
			//table.insertTable(new Table(1));
			table.insertTable(tableCond__(bean));
			table.setAlignment(Element.ALIGN_RIGHT);
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}

	}

	private Table tableAmortiza(CotizadorBean bean) {
		try {
			Table table = new Table(3);
			int H6widths[] = { 40, 2, 40 };
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);

			Cell cell = new Cell(new Phrase("CUADRO DE AMORTIZACIÓN", t2));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(3);
			table.addCell(cell);

			table.insertTable(tableAmortizaLeft(bean));
			table.insertTable(new Table(1));
			table.insertTable(tableAmortizaRight(bean));

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}

	}

	private Table tableLine() {
		try {
			Table table = new Table(1);
			int H6widths[] = { 25 };
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);
			Cell cell = new Cell("");
			cell.setBorder(0);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}

	}

	private Table tableVehicle(CotizadorBean bean, boolean BanderaFusion, Double importeFusionado, Long comboRenovacionAnticipada, String txtFechaNacimiento) {
		try {
			Table table = new Table(5);
			int H6widths[] = { 5, 5, 5, 5, 5 };
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(70);
			table.setAlignment(Element.ALIGN_RIGHT);
			
			cell = new Cell(new Phrase("MARCA", pagoEimporte));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);
			cell = new Cell(new Phrase("MODELO", pagoEimporte));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(2);
			table.addCell(cell);
			cell = new Cell(new Phrase("AÑO", pagoEimporte));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);
			cell = new Cell(new Phrase("PRECIO", pagoEimporte));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);

			
			cell = new Cell(new Phrase(bean.getVehi().getVehi().getCatModelos().getId().getCatMarcas().getDescripcion(), T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			cell = new Cell(new Phrase(bean.getVehi().getVehi().getCatModelos().getDescripcion(), T7n));
			cell.setColspan(2);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			cell = new Cell(new Phrase(bean.getVehi().getVehi().getCatModelos().getId().getAnio().toString(), T7n));
			cell.setColspan(1);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			cell = new Cell(new Phrase(Str.toMoneda(bean.getVehValor()), T7n));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			cell.setBorderColor(Color.BLACK);
			table.addCell(cell);
						

			// /////////////
			cell = new Cell(new Phrase("", pagoEimporte));
			cell.setBackgroundColor(Color.WHITE);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(5);
			// cell.setBorderColor(Color.WHITE);
			cell.setBorderColorLeft(Color.WHITE);
			cell.setBorderColorRight(Color.WHITE);
			table.addCell(cell);
			// /////////////
			
			
			if(SiafaConstantes.CERO_LONG.equals(comboRenovacionAnticipada)) {
				cell = new Cell(new Phrase("SEGUROS", pagoEimporte));
			}else {
				cell = new Cell(new Phrase("SEGUROS PRIMA ANUAL", pagoEimporte));
			}
			
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(5);
			table.addCell(cell);

			cell = new Cell(new Phrase("Auto", titulo));
			cell.setBackgroundColor(Color.WHITE);// LIGHT_GRAY
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);
			
			if(SiafaConstantes.CERO_LONG.equals(comboRenovacionAnticipada)) {
				cell = new Cell(new Phrase(Str.toMoneda(deco.getAccFinan(3).getMonto()), T7n));

			}else {
				Double montoAuto = Parser.mkDouble(deco.getAccFinan(3).getMonto()) /(comboRenovacionAnticipada+1);
				cell = new Cell(new Phrase(Str.toMoneda(montoAuto), T7n));

			}
			
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(2);
			table.addCell(cell);
			

			cell = new Cell(new Phrase("Vida", titulo));
			cell.setBackgroundColor(Color.WHITE);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setColspan(1);
			table.addCell(cell);
			if(BanderaFusion) {
				
				Long edadMeses;
				
				if(SiafaConstantes.CERO_LONG.equals(comboRenovacionAnticipada)) {
					
					cell = new Cell(new Phrase(Str.toMoneda(importeFusionado), T7n));
					
				}else {
					
					Double montoVida = 0.0;
					FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazo = (FmatfTCatSeguroVidaPlazo) siafaManejador.findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, "idPlazo = ?", (12L));
					FmatfTRelCostosAccesorios fmatfTRelCostosAccesorios = (FmatfTRelCostosAccesorios) siafaManejador.findUniqueByProperties(FmatfTRelCostosAccesorios.class, "plazo = 12 and catOpcionesAccesorios.idOpcionAccesorio = ? ", 14L);
					FmatFtCatSegVidaEdad fmatFtCatSegVidaEdad12 = (FmatFtCatSegVidaEdad) siafaManejador.findUniqueByProperties(FmatFtCatSegVidaEdad.class, "plazoMax = ? ", 12L);
					Long limiteInferiorMeses = fmatFtCatSegVidaEdad12.getEdadMin()*12L; //840L meses;
					Long limiteSuperiorMeses = ((fmatFtCatSegVidaEdad12.getEdadMaxCot()*12L)); //960L meses;

					
					if(SiafaConstantes.CERO_LONG.equals(bean.getAmortiza().getIdProsOper())) {
						
						Date fechaNacimiento = null;
						fechaNacimiento = Parser.mkDate(txtFechaNacimiento);

						
//						if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {

							edadMeses = Parser.getMeses(fechaNacimiento);
							
							if(edadMeses < limiteInferiorMeses) {
								montoVida = (fmatfTCatSeguroVidaPlazo.getPrimaTotal()==null?0.0:fmatfTCatSeguroVidaPlazo.getPrimaTotal())+(fmatfTRelCostosAccesorios.getCostoTotal()==null?0.0:fmatfTRelCostosAccesorios.getCostoTotal());
							}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
								montoVida = (fmatfTCatSeguroVidaPlazo.getPrimaTotal70mas()==null?0.0:fmatfTCatSeguroVidaPlazo.getPrimaTotal70mas())+(fmatfTRelCostosAccesorios.getCostoTotal()==null?0.0:fmatfTRelCostosAccesorios.getCostoTotal());
							}else if(edadMeses >= limiteSuperiorMeses) {
								montoVida = 0.0;
							}
//						}else {
//							montoVida = 0.0;
//						}
						
					}else {
						
						VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", bean.getAmortiza().getIdProsOper());
						if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
							Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
							edadMeses = Parser.getMeses(fisicas.getFechaNacimiento());
							
							if(edadMeses < limiteInferiorMeses) {
								montoVida = (fmatfTCatSeguroVidaPlazo.getPrimaTotal()==null?0.0:fmatfTCatSeguroVidaPlazo.getPrimaTotal())+(fmatfTRelCostosAccesorios.getCostoTotal()==null?0.0:fmatfTRelCostosAccesorios.getCostoTotal());
							}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
								montoVida = (fmatfTCatSeguroVidaPlazo.getPrimaTotal70mas()==null?0.0:fmatfTCatSeguroVidaPlazo.getPrimaTotal70mas())+(fmatfTRelCostosAccesorios.getCostoTotal()==null?0.0:fmatfTRelCostosAccesorios.getCostoTotal());
							}else if(edadMeses >= limiteSuperiorMeses) {
								montoVida = 0.0;
							}
						}else {
							montoVida = 0.0;
						}
					}

						
					cell = new Cell(new Phrase(Str.toMoneda(montoVida), T7n));
						
				}
				
			}else {
				cell = new Cell(new Phrase(Str.toMoneda(deco.getAccFinan(2).getMonto()), T7n));	
			}
			
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);
			//table.setSpacing(5);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Table tableMontoCash(CotizadorBean bean) {
		try {
			Table table = new Table(2);
			int H6widths[] = { 5, 5 };
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(100);
			table.setAlignment(Element.ALIGN_RIGHT);

			cell = new Cell(new Phrase("PAGO INICIAL", pagoEimporte));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);
			
			cell = new Cell(new Phrase(Str.toMoneda(bean.getPagoInicio()), pagoEimporteCantidad));
			cell.setBackgroundColor(Color.WHITE);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			
			
			double amortiza = 0;
			double interes = 0;
			double iva = 0;
			double extra = 0;
			double mensual = 0;
			// int i=0;

			for (int x = 0; x < bean.getPagos().size(); x++) {
				amortiza += bean.getPagos().get(x).getAmor() + bean.getPagos().get(x).getExtra();
				interes += bean.getPagos().get(x).getInter();
				iva += bean.getPagos().get(x).getIva();
				extra += bean.getPagos().get(x).getExtra();
				mensual += bean.getPagos().get(x).getMensual();
				// i++;
			}
			
			cell = new Cell(new Phrase("MENSUALIDAD", pagoEimporte));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase(Str.toMoneda(bean.getMensualidad()), pagoEimporteCantidad));
			cell.setBackgroundColor(Color.WHITE);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);
			
			
			
//			for (AccesorioFinanciableBean acc : handler.mkLstAccTp(deco.getAccs(), 1)) {
//				cell = new Cell(new Phrase(acc.getDescAcc(), titulo));
//				cell.setBackgroundColor(Color.LIGHT_GRAY);
//				table.addCell(cell);
//				
//				cell = new Cell(new Phrase(Str.toMoneda(acc.getMonto()), T7n));
//				cell.setBackgroundColor(Color.WHITE);
//				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
//				table.addCell(cell);
//			}
			/*
			 * cell=new Cell(new Phrase("Seguro Vida", titulo));
			 * cell.setBackgroundColor(Color.LIGHT_GRAY); table.addCell(cell);
			 * cell=new Cell(new Phrase(deco.getAccFP(deco.getAccFinan(2), 2),
			 * T7n)); cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			 * table.addCell(cell);
			 */
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error:452 al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Table tableMontoFinan(CotizadorBean bean) {
		try {
			Table table = new Table(2);
			int H6widths[] = { 5, 5 };
			Cell cell;
			table.setPadding(1);
			table.setBorder(0);
			table.setSpacing(0);
			table.setBorderWidth(0);
			table.setWidths(H6widths);
			table.setWidth(100);

			cell = new Cell(new Phrase("IMPORTE A FINANCIAR", pagoEimporte));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
			cell = new Cell(new Phrase(Str.toMoneda(bean.getMontoFinanciado()), pagoEimporteCantidad));
			cell.setBackgroundColor(Color.LIGHT_GRAY);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);
			for (AccesorioFinanciableBean acc : handler.mkLstAccTp(deco.getAccs(), 0)) {
				cell = new Cell(new Phrase(acc.getDescAcc(), titulo));
				cell.setBackgroundColor(Color.WHITE);
				table.addCell(cell);
				cell = new Cell(new Phrase(Str.toMoneda(acc.getMonto()), T7n));
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);
			}
			/*
			 * cell=new Cell(new Phrase("Auto", titulo));
			 * cell.setBackgroundColor(Color.LIGHT_GRAY); table.addCell(cell);
			 * cell=new Cell(new Phrase(deco.getAccFP(deco.getAccFinan(1), 1),
			 * T7n)); cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			 * table.addCell(cell);
			 * 
			 * cell=new Cell(new Phrase("Seguro Auto", titulo));
			 * cell.setBackgroundColor(Color.LIGHT_GRAY); table.addCell(cell);
			 * cell=new Cell(new Phrase(deco.getAccFP(deco.getAccFinan(3), 1),
			 * T7n)); cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			 * table.addCell(cell);
			 * 
			 * cell=new Cell(new Phrase("Seguro Vida", titulo));
			 * cell.setBackgroundColor(Color.LIGHT_GRAY); table.addCell(cell);
			 * cell=new Cell(new Phrase(deco.getAccFP(deco.getAccFinan(2), 1),
			 * T7n)); cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			 * table.addCell(cell);
			 * 
			 * cell=new Cell(new Phrase("Comision Apertura", titulo));
			 * cell.setBackgroundColor(Color.LIGHT_GRAY); table.addCell(cell);
			 * cell=new Cell(new Phrase(deco.getAccFP(deco.getAccFinan(4), 1),
			 * T7n)); cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			 * table.addCell(cell);
			 * 
			 * cell=new Cell(new Phrase("Otros", titulo));
			 * cell.setBackgroundColor(Color.LIGHT_GRAY); table.addCell(cell);
			 * cell=new Cell(new Phrase(deco.getAccFP(deco.getAccFinan(5), 1),
			 * T7n)); cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			 * table.addCell(cell);
			 */
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Table tableTotal(CotizadorBean bean) {
		try {
			Table table = new Table(5);
			int H6widths[] = { 10, 10, 10, 10, 10 };
			Cell cell;
			table.setPadding(1);
			table.setBorder(0);
			table.setSpacing(0);
			table.setBorderWidth(0);
			table.setWidths(H6widths);
			table.setWidth(100);

			double amortiza = 0;
			double interes = 0;
			double iva = 0;
			double extra = 0;
			double mensual = 0;
			// int i=0;

			for (int x = 0; x < bean.getPagos().size(); x++) {
				amortiza += bean.getPagos().get(x).getAmor() + bean.getPagos().get(x).getExtra();
				interes += bean.getPagos().get(x).getInter();
				iva += bean.getPagos().get(x).getIva();
				extra += bean.getPagos().get(x).getExtra();
				mensual += bean.getPagos().get(x).getMensual();
				// i++;
			}

			cell = new Cell(new Phrase("", T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Amortización", T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Interés", T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("IVA", T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Mensualidad", T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Totales: ", T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorderWidthTop(0.3f);
			table.addCell(cell);

			cell = new Cell(new Phrase(Str.toMoneda(amortiza), T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorderWidthTop(0.3f);
			table.addCell(cell);

			cell = new Cell(new Phrase(Str.toMoneda(interes), T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorderWidthTop(0.3f);
			table.addCell(cell);

			cell = new Cell(new Phrase(Str.toMoneda(iva), T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorderWidthTop(0.3f);
			table.addCell(cell);

			cell = new Cell(new Phrase(Str.toMoneda(mensual), T7n));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorderWidthTop(0.3f);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Table tableCond__(CotizadorBean bean) {
		try {
			Table table = new Table(3);
			int H6widths[] = { 7, 5, 10 };
			Cell cell;
			table.setPadding(1);
			table.setBorder(0);
			table.setSpacing(0);
			table.setBorderWidth(0);
			table.setWidths(H6widths);
			table.setWidth(100);
			// table.setAlignment(Element.ALIGN_MIDDLE);

			cell = new Cell(new Phrase("Plazo", titulo));
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase(bean.getAmortiza().getPlazo() + "", resul)); // T7n
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell();
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase("Tasa", titulo));
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase((Parser.round(bean.getAmortiza().getTasa() * 100)) + " %", resul));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell();
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase("CAT", titulo));
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase(bean.getCat() + " % ", resul));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setBorder(0);
			table.addCell(cell);

			cell = new Cell(new Phrase("Sin IVA (Dato informativo)", t5n));
			cell.setBorder(0);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private void titleAmortiza(Table table) {
		Cell cell;
		try {
			cell = new Cell(new Phrase("No.", titulo));
			cell.setBackgroundColor(fondoAmor);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);

			cell = new Cell(new Phrase("Saldo Insoluto", titulo));
			cell.setBackgroundColor(fondoAmor);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Amortización", titulo));
			cell.setBackgroundColor(fondoAmor);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Interés", titulo));
			cell.setBackgroundColor(fondoAmor);
			cell.setBorder(0);
			cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("IVA", titulo));
			cell.setBackgroundColor(fondoAmor);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);

			cell = new Cell(new Phrase("Mensualidad", titulo));
			cell.setBackgroundColor(fondoAmor);
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			table.addCell(cell);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private Table tableAmortizaLeft(CotizadorBean bean) {
		try {
			Table table = new Table(6);
			int H6widths[] = { 3, 12, 12, 12, 12, 12 };
			Cell cell;
			// table.setPadding(1.5f);
			table.setBorder(0);
			table.setSpacing(0);
			table.setBorderWidth(0);
			table.setWidths(H6widths);
			table.setWidth(100);
			// table.setAlignment(Table.ALIGN_MIDDLE);

			titleAmortiza(table);

			// List<PagoBean> pagos = bean.getBean().getPagos();
			int i = 0;
			for (int x = 0; x < bean.getPagos().size() && x < 30; x++) {
				cell = new Cell(new Phrase(x + 1 + "", T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getInsol()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getAmor() + bean.getPagos().get(x).getExtra()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getInter()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getIva()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getMensual()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);
				i++;
			}
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Table tableAmortizaRight(CotizadorBean bean) {
		try {
			Table table = new Table(6);
			int H6widths[] = { 3, 12, 12, 12, 12, 12 };
			Cell cell;
			table.setPadding(1.5f);
			table.setBorder(0);
			table.setSpacing(0);
			table.setBorderWidth(0);
			table.setWidths(H6widths);
			table.setWidth(100);

			titleAmortiza(table);

			int i = 0;

			for (int x = 30; x < bean.getPagos().size(); x++) {
				cell = new Cell(new Phrase(x + 1 + "", T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getInsol()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getAmor() + bean.getPagos().get(x).getExtra()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getInter()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getIva()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				cell = new Cell(new Phrase(Str.toMoneda(bean.getPagos().get(x).getMensual()), T7n));
				if (i % 2 != 0)
					cell.setBackgroundColor(Color.lightGray);
				cell.setBorder(0);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				table.addCell(cell);

				i++;
			}

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Paragraph tableCond() {
		try {
			Paragraph p = new Paragraph("Las mensualidades incluyen interés, IVA, seguro de daños con cobertura amplia y seguro de vida " + "por el saldo insoluto del crédito.", T7n);
			ZapfDingbatsList items = new ZapfDingbatsList(42, 15);
			items.add(new ListItem("La información obtenida es únicamente para efectos ilustrativos, por lo que no implica ninguna " + "asumción de obligación ni compromiso por parte de Finanmadrid", T7n));
			items.add(new ListItem("Sujeto a aprobación de crédito.", T7n));
			p.add(items);
			return p;

		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	/*
	 * private void marketColumn(Document document, PdfWriter writer) { try {
	 * PdfContentByte cb = writer.getDirectContent();
	 * 
	 * ColumnText ct = new ColumnText(cb); ct.setSimpleColumn(paraMAdvance(),
	 * 60, 600, 300, 600 + 28 * 15, 50, Element.ALIGN_CENTER); ct.go();
	 * cb.rectangle(103, 295, 52, 8 + 28 * 15); cb.stroke();
	 * ct.setSimpleColumn(reqDoc(), 105, 600, 350, 600 + 28 * 15, 50,
	 * Element.ALIGN_RIGHT); /* ct.go(); ct.setSimpleColumn(names, 160, 300,
	 * 500, 300 + 28 * 15, 15, Element.ALIGN_LEFT); ct.go();
	 * 
	 * } catch(DocumentException de) { System.err.println(de.getMessage()); } }
	 */

	private Paragraph paraMAdvance() {
		try {
			Paragraph p = new Paragraph("VENTAJAS COMERCIALES", T7n);
			ZapfDingbatsList items = new ZapfDingbatsList(40, 10);
			items.add(new ListItem("\n\t * Posibilidad de financiar accesorios", T7n));
			items.add(new ListItem("\n\t * No hay penalización por pagos anticipados", T7n));
			items.add(new ListItem("\n\t * Tasa de interés fija.", T7n));
			items.add(new ListItem("\n\t * Pagos domiciliados", T7n));
			p.add(items);
			return p;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	private Paragraph reqDoc() {
		try {
			Paragraph p = new Paragraph("Documentación requerida**:", T7n);
			ZapfDingbatsList items = new ZapfDingbatsList(35, 15);
			items.add(new ListItem("\n\t * Solicitud firmada", T7n));
			items.add(new ListItem("\n\t * Identificación oficial (copia)", T7n));
			items.add(new ListItem("\n\t * Comprobante de domicilio (copia)", T7n));
			items.add(new ListItem("\n\t * Comprobantes de ingresos (copia)", T7n));
			items.add(new ListItem("\n\t * Finanmadrid se reserva el derecho de solicitar información adicional **", T7n));
			p.add(items);
			return p;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}


	
	private Paragraph reqAccesorios(CotizadorBean bean, boolean banderaFusion, Double importeFusionado) {

		try {
			Paragraph p = new Paragraph("**Importe a Financiar:"+""+Str.toMoneda(bean.getMontoFinanciado()), T7n);
			ZapfDingbatsList items = new ZapfDingbatsList(35, 15);

			for (AccesorioFinanciableBean acc : handler.mkLstAccTp(deco.getAccs(), 0)) {
				if(banderaFusion) {
					if(acc.getCatAccesoriosFinanciados().getFusionado()==null) {
						if(AperturaConstantes.AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().intValue() ==acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue())
						{//pinta el monto fusionado
							items.add(new ListItem("\n\t * "+acc.getDescAcc()+" "+Str.toMoneda(importeFusionado)+"", T7n));
						}else {//se pinta como antes
							items.add(new ListItem("\n\t * "+acc.getDescAcc()+" "+Str.toMoneda(acc.getMonto())+"", T7n));
						}
					}
				}else {//se pinta como antes
					items.add(new ListItem("\n\t * "+acc.getDescAcc()+" "+Str.toMoneda(acc.getMonto())+"", T7n));
				}
			}
			
			p.add(items);
			return p;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
		
		
		
		
	}

	private Table tableMarket(CotizadorBean bean, boolean banderaFusion, Double importeFusionado) {
		try {
			Table table = new Table(3);
			int H6widths[] = { 35, 40, 20 };
			Cell cell;
			table.setPadding(2);
			table.setBorder(0);
			table.setSpacing(0);
			table.setBorderWidth(0);
			table.setWidths(H6widths);
			table.setWidth(100);

			cell = new Cell(paraMAdvance());
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			cell = new Cell(reqDoc());
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);
			
			cell = new Cell(reqAccesorios(bean, banderaFusion,importeFusionado));
			cell.setBorder(0);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear la tabla de Amortizacion PDF " + e.toString());
			falla++;
			return null;
		}
	}

	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

		try {
			CotizadorBean bean = mkBean(request);
			
			Boolean banderaFusionSVidaFunera =("true".equals(request.getParameter("banderaFusionSVidaFunera"))?true:false);
			Double montoIntegrado = (request.getParameter("montoIntegrado")!=null?Double.valueOf(request.getParameter("montoIntegrado")):0.0);
			Long idProsOper = (request.getParameter("idProsOper")!=null?Long.valueOf(request.getParameter("idProsOper")):0);
			String param = request.getParameter("comboRenovacionAnticipada");
			Long comboRenovacionAnticipada =   (param != null && !param.trim().isEmpty())   ? Long.valueOf(param)   : 0L;
			
			String txtFechaNacimiento = (request.getParameter("txtFechaNacimiento") != null? request.getParameter("txtFechaNacimiento") : "");
			
			
			if(bean != null) {
				if(bean.getAmortiza() != null) {
					if(bean.getAmortiza().getIdProsOper() ==null) {
						bean.getAmortiza().setIdProsOper(idProsOper);			
					}
				}
			}
			
			
			creaFuentes();
			/*
			 * Map params = new HashMap(); params.put("SUBREPORT_DIR",
			 * "C:/devel/test/ireport/");
			 * res.getOutputStream().write(JasperRunManager
			 * .runReportToPdf((JasperReport) JRLoader.loadObject( new
			 * java.io.File(
			 * "C:\\devel\\test\\ireport\\CotizacionJasper.jasper")), params,
			 * new JRBeanCollectionDataSource(bean.getBean().getPagos())));
			 */
			falla = 0;
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
			document.newPage();
			tableEncabezado(writer);
			document.add(tableCotiza(bean,banderaFusionSVidaFunera.booleanValue(), montoIntegrado,comboRenovacionAnticipada,txtFechaNacimiento));
			document.add(tableAmortiza(bean)); // llena la tabla de amortizacion
			document.add(tableTotal(bean));
			document.add(tableCond());
			document.add(tableMarket(bean, banderaFusionSVidaFunera.booleanValue(), montoIntegrado));
			document.add(tableLine());

			if (document != null)
				document.close();
			if (falla == 0) {
				response.setContentType("application/pdf");
				response.setContentLength(baos.size());
				ServletOutputStream out = response.getOutputStream();
				baos.writeTo(out);
				out.flush();
			} else {
				return mapping.findForward("PRNTERROR");
			}
			return mapping.findForward(null);
		} catch (Exception e) {
			e.printStackTrace();
			return mapping.findForward("PRNTERROR");
		}
	}
	
	

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setVehiculosManejador(VehiculosManejador vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}
	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}
}
