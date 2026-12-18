package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.EstadoRecibo;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.MensualidadService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleManejador;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalleId;
import finanmadrid.persistencia.pojo.FmatfTCatEstadoRecibo;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class AmortizacionIndividualManejador extends AmortizacionDetalleManejador  {
	private static Log log = LogFactory.getLog(AmortizacionIndividualManejador.class);
	
	private AccesoriosFinanService accesoriosFinanManejador;
	private MensualidadService mensualidadManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;


	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double tasaAnual, Double tasaIva, Long plazo) throws FinanMadridException {
		log.debug("Generando tabla de amortización...");
		try {
			
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper);
			
			List<FmatfTAmortizacionesDetalle> recibosDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();

			for (AccesoriosAmortizacion accesorioAmortiza : AccesoriosAmortizacion.values()) {
				
				Double proporcion = obtenerProporcion(accesorioAmortiza, datosOperacion.getPrincipal() , datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura());				
				
				Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, fechaInicio, proporcion);
				
				Double insoluto = obtenerMontoProporcional(accesorioAmortiza, datosOperacion, 0.0, 0.0);
				
				Double varianza = 0.0;
				Operaciones operaciones = (Operaciones) findUniqueByProperties (Operaciones.class, "idOper = ? ",idOper);
				FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) findUniqueByProperties
				(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				if(fmatFtRelReestructurados!=null){ 
					varianza = mensualidadManejador.calcularVarianzaReestructura(fechaInicio, plazo, tasaAnual, tasaIva, extraordinarios );
				}else{ 
					varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, tasaAnual, tasaIva, extraordinarios );
				} 

				
				Double mensualidad = mensualidadManejador.calcularMensualidad2(insoluto, plazo, tasaAnual, tasaIva, varianza);
				
				List<Amortizaciones> recibosList = super.generarTablaAmortizacion(idOper, numeroRecibo, fechaInicio, mensualidad, tasaAnual, tasaIva, insoluto, extraordinarios);
				
				for (Amortizaciones recibo : recibosList) {
					FmatfTAmortizacionesDetalle detalle = construirAccesorioDeRecibo(idOper, recibo.getNumeroRecibo(), accesorioAmortiza, 1.0, recibo);
					recibosDetalleList.add(detalle);
				}
				
			}
			
			return recibosDetalleList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar tabla de amortización.");
		}
	}
	
	private FmatfTAmortizacionesDetalle construirAccesorioDeRecibo(Long idOper, Long numeroRecibo, AccesoriosAmortizacion concepto, Double prop, Amortizaciones recibo) throws FinanMadridException {
		log.debug("Generando concepto de amortizacion...");
		try {
			FmatfTAmortizacionesDetalle reciboDetalle = (FmatfTAmortizacionesDetalle) findById(new FmatfTAmortizacionesDetalleId(idOper, numeroRecibo, concepto.getId()), FmatfTAmortizacionesDetalle.class);
			
			if (reciboDetalle == null) {
				reciboDetalle = new FmatfTAmortizacionesDetalle(idOper, numeroRecibo, concepto.getId());
			}
			
			reciboDetalle.setFechaInicio(recibo.getFechaInicio());
			reciboDetalle.setFechaFin(recibo.getFechaFin());				
			reciboDetalle.setInsoluto(recibo.getInsoluto() * prop);
			reciboDetalle.setCapital(recibo.getAmortizacion() * prop);
			reciboDetalle.setInteres(recibo.getInteres() * prop);
			reciboDetalle.setIva(recibo.getIva() * prop);
			reciboDetalle.setExtraordinario(recibo.getExtra() * prop);
			reciboDetalle.setFmatfTCatEstadoRecibo(new FmatfTCatEstadoRecibo(EstadoRecibo.PENDIENTE.getId()));
			
			return  reciboDetalle;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
		}
	}

	/**
	 * 
	 * @param concepto
	 * @param principal
	 * @param seguroAuto
	 * @param seguroVida
	 * @param comisionApertura
	 * @param ivacomisionApertura
	 * @return
	 * @throws FinanMadridException
	 */
	private Double obtenerProporcion(AccesoriosAmortizacion concepto, Double principal, Double seguroAuto, Double seguroVida, Double comisionApertura, Double ivacomisionApertura) throws FinanMadridException {
		log.debug("Obteniendo proporcion correspondiente al accesorio financiado...");
		try {
			
			Double importeFinanciado = principal + seguroAuto + seguroVida + comisionApertura + ivacomisionApertura;

			Double proporcion = 0.0;
			if(importeFinanciado > 0) {
				switch (concepto) {
				case COMISION_APERTURA:
					proporcion = comisionApertura/importeFinanciado;
					break;
				case IVA_COMISION_APERTURA:
					proporcion = ivacomisionApertura/importeFinanciado;
					break;
				case PRINCIPAL:
					proporcion = principal/importeFinanciado;
					break;
				case SEGURO_AUTO:
					proporcion = seguroAuto/importeFinanciado;
					break;
				case SEGURO_VIDA:
					proporcion = seguroVida/importeFinanciado;
					break;
				}
			}
			return proporcion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar detalle de amortizacion");
		}
	}
	
	/**
	 * 
	 * @param concepto
	 * @param accesorios
	 * @param monto
	 * @param proporcion
	 * @return
	 * @throws FinanMadridException
	 */
	private Double obtenerMontoProporcional(AccesoriosAmortizacion concepto, SqlDatosOperacion accesorios, Double monto, Double proporcion) throws FinanMadridException {
		try {
			
			Double montoProporcional = null;
			switch (concepto) {
			case COMISION_APERTURA:
				montoProporcional = accesorios.getComisionApertura();
				break;
			case IVA_COMISION_APERTURA:
				montoProporcional = accesorios.getIvaComisionApertura();
				break;				
			case PRINCIPAL:
				montoProporcional = accesorios.getPrincipal();
				break;
			case SEGURO_AUTO:
				montoProporcional = accesorios.getSeguroAuto();
				break;
			case SEGURO_VIDA:
				montoProporcional = accesorios.getSeguroVida();
				break;
			default:
				montoProporcional = null;
				break;
			}
			
			if (montoProporcional != null){
				montoProporcional -= (monto * proporcion);
			} else {
				montoProporcional = 0.0;
			}
			
			return montoProporcional;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar detalle de amortizacion");
		}
	}


	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}
}
