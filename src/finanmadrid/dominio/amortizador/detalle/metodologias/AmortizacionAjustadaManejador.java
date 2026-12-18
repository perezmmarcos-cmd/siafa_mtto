package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleManejador;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class AmortizacionAjustadaManejador extends AmortizacionDetalleManejador implements AmortizacionAjustadaService {
	private static Log log = LogFactory.getLog(AmortizacionAjustadaManejador.class);
	
	private AccesoriosFinanService accesoriosFinanManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionAjustadaService#generarDetalleTablaAmortizacion(java.lang.Long, java.util.List)
	 */
	@Override
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(Long idOper, List<Amortizaciones> recibosList) throws FinanMadridException {
		log.debug("Generando detalle de tabla de amortizacion...");
		try {
			
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper);
			Double pendiente = datosOperacion.getComisionApertura();
//			Double pendienteIva = datosOperacion.getIvaComisionApertura();
			return generarDetalleTablaAmortizacion(datosOperacion, pendiente, recibosList);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle de tabla de amortización.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionAjustadaService#generarDetalleTablaAmortizacion(finanmadrid.persistencia.pojo.SqlDatosOperacion, java.util.List)
	 */
	@Override
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion, List<Amortizaciones> recibosList) throws FinanMadridException {
		log.debug("Generando detalle de tabla de amortizacion...");
		try {
			Double pendiente = datosOperacion.getComisionApertura();
//			Double pendienteIva = datosOperacion.getIvaComisionApertura();
			return generarDetalleTablaAmortizacion(datosOperacion, pendiente, recibosList);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle de tabla de amortización.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionAjustadaService#generarDetalleTablaAmortizacion(java.lang.Long, java.lang.Double, java.lang.Double, java.util.List)
	 */
	@Override
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(Long idOper, Double pendiente, Double pendienteIva, List<Amortizaciones> recibosList) throws FinanMadridException {
		log.debug("Generando detalle de tabla de amortizacion...");
		try {
			
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper);			
			return generarDetalleTablaAmortizacion(datosOperacion, pendiente, recibosList);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle de tabla de amortización.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionAjustadaService#generarDetalleTablaAmortizacion(finanmadrid.persistencia.pojo.SqlDatosOperacion, java.lang.Double, java.lang.Double, java.util.List)
	 */
	@Override
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion, Double pendiente, List<Amortizaciones> recibosList) throws FinanMadridException {
		log.debug("Generando detalle de tabla de amortizacion...");
		try {
 
//			List<SqlRecibo> noExigiblesList = (List<SqlRecibo>) filterService.findBySqlFilter(new RecibosNoExigiblesSqlFilter(datosOperacion.getIdOper(), new Date()));

			Integer plazoRemanente = recibosList.size();
			Double provision = pendiente/plazoRemanente;
			
			List<FmatfTAmortizacionesDetalle> reciboDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
			for (Amortizaciones recibo : recibosList) {
				
				reciboDetalleList.addAll(this.generarDetalleReciboNoExigible(datosOperacion, recibo, pendiente, plazoRemanente));
				pendiente -= provision;
				plazoRemanente -= 1;
			}
			
			return reciboDetalleList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle de tabla de amortización.");
		}
	}

	/**
	 * 
	 * @param datosOperacion
	 * @param recibo
	 * @param pendiente
	 * @param pendienteIva
	 * @param plazoRemanente
	 * @return
	 * @throws FinanMadridException
	 */
	private List<FmatfTAmortizacionesDetalle> generarDetalleReciboNoExigible(SqlDatosOperacion datosOperacion, Amortizaciones recibo, Double pendiente, Integer plazoRemanente) throws FinanMadridException {
		log.debug("Generando detalle de recibo devengado...");
		try {
			List<FmatfTAmortizacionesDetalle> recibosDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();									
				
			Double proporcion = AccesoriosUtil.obtenerProporcion(AccesoriosAmortizacion.SEGURO_AUTO, datosOperacion.getPrincipal(), datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura());
			FmatfTAmortizacionesDetalle rdSeguroAuto = AccesoriosUtil.construirAccesorioPorProporcion(AccesoriosAmortizacion.SEGURO_AUTO, recibo, proporcion);
			recibosDetalleList.add(rdSeguroAuto);
			
			proporcion = AccesoriosUtil.obtenerProporcion(AccesoriosAmortizacion.SEGURO_VIDA, datosOperacion.getPrincipal(), datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura());
			FmatfTAmortizacionesDetalle rdSeguroVida = AccesoriosUtil.construirAccesorioPorProporcion(AccesoriosAmortizacion.SEGURO_VIDA, recibo, proporcion);
			recibosDetalleList.add(rdSeguroVida);
													
			FmatfTAmortizacionesDetalle rdComApertura = this.construirAccesorioNoExigible(AccesoriosAmortizacion.COMISION_APERTURA, recibo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), pendiente, plazoRemanente);										
			recibosDetalleList.add(rdComApertura);
			
			FmatfTAmortizacionesDetalle rdIVAComApertura = this.construirAccesorioNoExigible(AccesoriosAmortizacion.IVA_COMISION_APERTURA, recibo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), pendiente * datosOperacion.getTasaIva(), plazoRemanente);
			recibosDetalleList.add(rdIVAComApertura);
			
			FmatfTAmortizacionesDetalle rdAuto = AccesoriosUtil.construirAccesorioPrincipal(recibo, rdSeguroAuto,rdSeguroVida,rdComApertura,rdIVAComApertura);
			recibosDetalleList.add(rdAuto);
				
			return recibosDetalleList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle de recibo devengado.");
		}
	}
	
	
	/**
	 * 
	 * @param tipoAccesorio
	 * @param recibo
	 * @param tasaInteresAnual
	 * @param tasaIva
	 * @param pendiente
	 * @param plazoRemanente
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTAmortizacionesDetalle construirAccesorioNoExigible(AccesoriosAmortizacion tipoAccesorio, Amortizaciones recibo, Double tasaInteresAnual, Double tasaIva, Double pendiente, Integer plazoRemanente) throws FinanMadridException {
		log.debug("Generando concepto de amortizacion...");
		try {
			Double tasaInteresMensual = tasaInteresAnual/12;
			
			FmatfTAmortizacionesDetalle reciboDetalle = new FmatfTAmortizacionesDetalle(recibo.getIdOper(), recibo.getNumeroRecibo(), tipoAccesorio.getId(),recibo.getFechaInicio(),recibo.getFechaFin());
			Double provision = pendiente / plazoRemanente;
			reciboDetalle.setInsoluto(pendiente);
			reciboDetalle.setCapital(provision);
			reciboDetalle.setInteres(reciboDetalle.getInsoluto() * tasaInteresMensual);
			reciboDetalle.setIva(reciboDetalle.getInteres() * tasaIva);
			reciboDetalle.setExtraordinario(0.0);
			
			return  reciboDetalle;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
		}
	}
	
	
	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}
}
