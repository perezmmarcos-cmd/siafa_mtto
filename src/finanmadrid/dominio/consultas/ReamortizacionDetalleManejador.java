package finanmadrid.dominio.consultas;

import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.BitacoraAmortizacionesService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionProporcionesService;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.servicios.FilterService;

public class ReamortizacionDetalleManejador extends SiafaManejador implements ReamortizacionDetalleService{
	
	private FilterService filterService;
	private BitacoraAmortizacionesService bitacoraAmortizacionesManejador;
	private AccesoriosFinanService accesoriosFinanManejador; 
	private ImpuestosService impuestosManejador;
	private CotizacionesService cotizacionesManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private AmortizacionService amortizacionManejador;
    private AmortizacionDetalleService amortizacionDetalleManejador;
	private AmortizacionProporcionesService amortizacionProporcionesManejador;
	private ContabilidadService contabilidadManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#consultarSimuladorReversoIncrementos(java.lang.Long, java.lang.Long)
	 */
	public List<Amortizaciones> consultarSimuladorReversoIncrementos(Long idOper, Long recibo, Long idPolizaSeguros)throws FinanMadridException{
		try {
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, recibo);
			
			FmatfTPolizaSeguros seguro = (FmatfTPolizaSeguros) findById(idPolizaSeguros, FmatfTPolizaSeguros.class);
			
			Double incremento = seguro.getFmatfTCotizacionSeguro().getPrimaTotal();
			if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
				datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto() - incremento);	
			} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro()))  {
				datosOperacion.setSeguroVida(datosOperacion.getSeguroVida() - incremento);
			}
			
			
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, new Date());
			Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
			datosOperacion.setTasaInteres(tasaInteres);
			datosOperacion.setTasaIva(tasaIva);

			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?", idOper);
			Date fechaInicio = consultasAmortizacionesManejador.obtenerSiguienteFechaInicio(operaciones, recibo);

			FmatfTBitAmortizaModifica amortMod = bitacoraAmortizacionesManejador.validarBitacora(idOper, recibo);

			
			Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);						
			List<Amortizaciones> recibosList = amortizacionManejador.generarTablaAmortizacion(
					datosOperacion.getIdOper()
					, recibo
					, fechaInicio
					, amortMod.getMensualidadAnt().doubleValue()
					, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), datosOperacion.getPrincipal()+datosOperacion.getSeguroAuto()+datosOperacion.getSeguroVida()+
					  datosOperacion.getComisionApertura()+datosOperacion.getIvaComisionApertura()
					, extraordinarios);
			return recibosList;

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarSimuladorReversoIncrementos.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#guardarEliminacionReverso(java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public void guardarEliminacionReverso(Long idOper, Long recibo, Long idPolizaSeguros, Long idUser)throws FinanMadridException{
		try {
			
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, recibo);
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, new Date());
			Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
			datosOperacion.setTasaInteres(tasaInteres);
			datosOperacion.setTasaIva(tasaIva);		
			
			FmatfTPolizaSeguros seguro = (FmatfTPolizaSeguros) findById(idPolizaSeguros, FmatfTPolizaSeguros.class);
			
			Double incremento = seguro.getFmatfTCotizacionSeguro().getPrimaTotal();
			if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
				datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto() - incremento);	
			} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro()))  {
				datosOperacion.setSeguroVida(datosOperacion.getSeguroVida() - incremento);
			}
			
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?", idOper);
			Date fechaInicio = consultasAmortizacionesManejador.obtenerSiguienteFechaInicio(operaciones, recibo);

			FmatfTBitAmortizaModifica amortMod = bitacoraAmortizacionesManejador.validarBitacora(idOper, recibo);

			
			eliminar(new FmatfTRelAmortizaSeguro(idOper, recibo, idPolizaSeguros));
			amortizacionDetalleManejador.eliminarBitacora(idOper, recibo);
			amortizacionDetalleManejador.eliminarTablaDesde(idOper, recibo);						
			
			
			
			amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, recibo, fechaInicio, amortMod.getPlazo(), amortMod.getMensualidadAnt().doubleValue());
			
//			Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);						
//			List<Amortizaciones> recibosList = amortizacionManejador.generarTablaAmortizacion(
//					datosOperacion.getIdOper()
//					, recibo
//					, fechaInicio
//					, amortMod.getMensualidadAnt().doubleValue()
//					, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), datosOperacion.getPrincipal()+datosOperacion.getSeguroAuto()+datosOperacion.getSeguroVida()+
//					  datosOperacion.getComisionApertura()+datosOperacion.getIvaComisionApertura()
//					, extraordinarios);
//			
//			List<FmatfTAmortizacionesDetalle> detalleList = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, recibosList);
//
//			for (Amortizaciones amortizaciones : recibosList) {	
//				insertar(amortizaciones);
//			}
//			
//			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
//				insertar(fmatfTAmortizacionesDetalle);
//			}
//			
			
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad(idUser);
			List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ",idPolizaSeguros, recibo, idOper);
			contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarEliminacionReverso.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#consultarRecibosPagados(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public boolean consultarRecibosPagados(Long idOper, Long numRecibo)throws FinanMadridException{
		try {
			FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ?", idOper,numRecibo);
			if(fmatfTRelAmortizaSeguro!=null){
				List<CobrosAmortizacion> consultalist = (List<CobrosAmortizacion>) findByProperties(CobrosAmortizacion.class, "id.amortizaciones.id.operaciones.idOper like ? and id.amortizaciones.id.numeroRecibo >= ? ",idOper,fmatfTRelAmortizaSeguro.getId().getNumeroRecibo());
				if(!consultalist.isEmpty()){
					return true;
				}
			}
			return false;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRenovacionesSeguros.");

		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setBitacoraAmortizacionesManejador(
			BitacoraAmortizacionesService bitacoraAmortizacionesManejador) {
		this.bitacoraAmortizacionesManejador = bitacoraAmortizacionesManejador;
	}

	public void setAccesoriosFinanManejador(
			AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setConsultasAmortizacionesManejador(
			ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

	public void setAmortizacionDetalleManejador(
			AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setAmortizacionProporcionesManejador(
			AmortizacionProporcionesService amortizacionProporcionesManejador) {
		this.amortizacionProporcionesManejador = amortizacionProporcionesManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}


	
}
