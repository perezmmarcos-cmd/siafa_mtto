package finanmadrid.dominio.regulatorios.eprc.consumo;

import hildebrando.framework.util.FechaUtil;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.regulatorios.eprc.consumo.m2017.CalculoEPRCConsumo;
import finanmadrid.dominio.regulatorios.eprc.consumo.m2017.CalculoEPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class EPRCConsumoManejador extends SiafaManejador implements EPRCConsumoService  {
	private static Log log = LogFactory.getLog(EPRCConsumoManejador.class);
	
	private CalculoEPRCConsumoService calculoEPRCConsumoManejador;
	private finanmadrid.dominio.regulatorios.eprc.consumo.m2012.CalculoEPRCConsumoService calculoEPRCm2012ConsumoManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService#eliminarEPRCm2012(java.lang.Long)
	 */
	@Override
	public void eliminarEPRCm2012(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando registro EPRC Consumo periodo "+idPeriodo+"...");
		try {
			
			eliminar(FmatfTEstReservPrev.class, "idPropietario = ? and idTipoCartera = ? and idPeriodo = ?",Propietario.FINANMADRID.getId(), TipoCartera.CONSUMO.getId(), idPeriodo);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService#eliminarEPRCm2017(java.lang.Long)
	 */
	@Override
	public void eliminarEPRCm2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando registro EPRC Consumo periodo "+idPeriodo+"...");
		try {
			
			eliminar(FmatfTEprcConsumo.class, "idPropietario = ? and idTipoCartera = ? and idPeriodo = ?",41L, TipoCartera.CONSUMO.getId(), idPeriodo);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService#eliminarEPRCm2017(java.lang.Long)
	 */
	@Override
	public void eliminarEPRCmCi2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando registro EPRC Consumo CIBCO periodo "+idPeriodo+"...");
		try {
			
			eliminar(FmatfTEprcCibcoConsumo.class, "idPropietario = ?  and idTipoCartera = ? and idPeriodo = ?", 42L, TipoCartera.CONSUMO.getId(), idPeriodo);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al eliminar en EPRC Consumo CIBCO");
		}
	}	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService#eliminarEPRCm2017(java.lang.Long)
	 */
	@Override
	public void eliminarEPRCmBc2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando registro EPRC Consumo BANCOPPEL periodo "+idPeriodo+"...");
		try {
			
			eliminar(FmatfTEprcIpanFnConsumo.class, "idPropietario in (43) and idTipoCartera = ? and idPeriodo = ?", TipoCartera.CONSUMO.getId(), idPeriodo);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al eliminar en EPRC Consumo BANCOPPEL");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService#eliminarEPRCm2017(java.lang.Long)
	 */
	@Override
	public void eliminarEPRCmBcci2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando registro EPRC Consumo BANCOPPEL-CIBOC periodo "+idPeriodo+"...");
		try {
			
			eliminar(FmatfTEprcIpanCiConsumo.class, "idPropietario in (44) and idTipoCartera = ? and idPeriodo = ?", TipoCartera.CONSUMO.getId(), idPeriodo);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al eliminar en EPRC Consumo BANCOPPEL");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService#eliminarEPRCm2017(java.lang.Long)
	 */
	@Override
	public void eliminarEPRCmPp2017(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando registro EPRC Consumo Prestamos Personal periodo "+idPeriodo+"...");
		try {
			
			eliminar(FmatfTEprcBancoppelConsumo.class, "idPropietario in (45) and idTipoCartera = ? and idPeriodo = ?", TipoCartera.CONSUMO.getId(), idPeriodo);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al eliminar en EPRC Consumo BANCOPPEL");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#guardarEPRCConsumo(finanmadrid.persistencia.pojo.VwFechaPeriodoConta, java.lang.Long, finanmadrid.persistencia.pojo.reportes.SqlReporteEPRCBase)
	 */
	@Override
	public FmatfTEstReservPrev guardarEPRCm2012(VwFechaPeriodoConta periodo, Long consecutivo, finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo infoBaseEprc) throws FinanMadridException {
		log.debug("Guardando registro EPRC Consumo...");
		try {
			Date fechaPago = periodo.getFechaInicio();
			Integer diasAtraso = 0;
			if (infoBaseEprc.getT0VolPago() < 1) {
				fechaPago = periodo.getFechaFin();
				diasAtraso = FechaUtil.diferenciaDias2(fechaPago, infoBaseEprc.getVtoPeriodoActual());
			}
			
			Double veces = infoBaseEprc.getPpa() / infoBaseEprc.getVbf();
			Double volPago = (infoBaseEprc.getT0VolPago() + infoBaseEprc.getT1VolPago() + infoBaseEprc.getT2VolPago() + infoBaseEprc.getT3VolPago()) / 4;
			finanmadrid.dominio.regulatorios.eprc.consumo.m2012.CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCm2012ConsumoManejador.calcularReserva(infoBaseEprc.getSaldoCapital(), infoBaseEprc.getInteresDevengado(), infoBaseEprc.getVbf(), infoBaseEprc.getMesesAtrasoRIA(), veces, volPago);
			
			FmatfTEstReservPrev reserva = new FmatfTEstReservPrev();
			reserva.setIdPeriodo(periodo.getIdPeriodo());
			reserva.setConsecutivo(consecutivo);

			reserva.setIdPropietario(infoBaseEprc.getIdPropietario());
			reserva.setAtr(infoBaseEprc.getMesesAtrasoRIA().intValue());
			reserva.setNumContrato(infoBaseEprc.getNumeroContrato());
			reserva.setVigencia(infoBaseEprc.getVigencia().longValue());			
			reserva.setFechaEntrega(infoBaseEprc.getFechaActivacion());			
			reserva.setFechaReg(infoBaseEprc.getFechaRegistro());
			reserva.setEstatus(null);
			
			reserva.setNombreCte(infoBaseEprc.getNombreCliente());
			reserva.setNumCte(infoBaseEprc.getNumeroCliente());
			
			reserva.setSaldoCapital(Parser.redondear(infoBaseEprc.getSaldoCapital(),6));
			reserva.setInteresesDev(Parser.redondear(infoBaseEprc.getInteresDevengado(),6));
			reserva.setCarteraTotal(Parser.redondear(infoBaseEprc.getSaldoCapital() + infoBaseEprc.getInteresDevengado(),6));
			
			reserva.setPagoT0(Parser.redondear(infoBaseEprc.getT0Pago(), 6));
			reserva.setPagoT1(Parser.redondear(infoBaseEprc.getT1Pago(), 6));
			reserva.setPagoT2(Parser.redondear(infoBaseEprc.getT2Pago(), 6));
			reserva.setPagoT3(Parser.redondear(infoBaseEprc.getT3Pago(), 6));
			reserva.setPagoT4(Parser.redondear(infoBaseEprc.getT4Pago(), 6));
			reserva.setExigibleSpT0(Parser.redondear(infoBaseEprc.getT0ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT1(Parser.redondear(infoBaseEprc.getT1ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT2(Parser.redondear(infoBaseEprc.getT2ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT3(Parser.redondear(infoBaseEprc.getT3ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT4(Parser.redondear(infoBaseEprc.getT4ExigibleMasPendiente(), 6));
			reserva.setExigibleT0(Parser.redondear(infoBaseEprc.getT0Exigible(), 6));
			reserva.setExigibleT1(Parser.redondear(infoBaseEprc.getT1Exigible(), 6));
			reserva.setExigibleT2(Parser.redondear(infoBaseEprc.getT2Exigible(), 6));
			reserva.setExigibleT3(Parser.redondear(infoBaseEprc.getT3Exigible(), 6));
			reserva.setExigibleT4(Parser.redondear(infoBaseEprc.getT4Exigible(), 6));
			
			reserva.setPorcPago(Parser.redondear(volPago,6));
			reserva.setPpa(Parser.redondear(infoBaseEprc.getPpa(),6));			
			reserva.setVbf(Parser.redondear(infoBaseEprc.getVbf(),6));
			
			reserva.setFechaVto(infoBaseEprc.getVtoContrato());
			reserva.setFechaVtoPago(infoBaseEprc.getVtoPeriodoActual());
			reserva.setFechaPago(fechaPago);
			
			reserva.setIdTipoCartera(infoBaseEprc.getTipoPersona());
			reserva.setImporteFinanciado(Parser.redondear(infoBaseEprc.getImporteFinanciado(),6));
			
			reserva.setDiasAtraso(diasAtraso.longValue());
			
			reserva.setTipoCredito("A");
			
			reserva.setPi(Parser.redondear(calculoEPRCConsumo.getPi()*100,6));
			reserva.setSp(Parser.redondear(calculoEPRCConsumo.getSp()*100,6));
			reserva.setPorcentajeCubierto(null);
			reserva.setPorcentajeExpuesto(null);
			reserva.setEiCubierto(Parser.redondear(calculoEPRCConsumo.getEiCubierto(),6));
			reserva.setEiExpuesto(Parser.redondear(calculoEPRCConsumo.getEiExpuesto(),6));
			
			reserva.setReservaCubierta(Parser.redondear(calculoEPRCConsumo.getReservaCubierta(),6));
			reserva.setReservaExpuesta(Parser.redondear(calculoEPRCConsumo.getReservaExpuesta(),6));
			
			reserva.setMontoReserva(Parser.redondear(calculoEPRCConsumo.getReservaTotal(),6));
			reserva.setReserva(Parser.redondear(calculoEPRCConsumo.getPorcReserva()*100,4));
			
			guardar(reserva);
			return reserva;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
		
	}
	
	@Override
	public FmatfTEprcConsumo guardarEPRCm2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException {
		log.debug("Guardando registro EPRC Consumo...");
		try {
			
			Double volPago = calcularVolPago(infoBaseEprc);
 			//CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReserva(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getRecibosImpagados(), volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() );
 			CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReserva(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getDiasAtraso()/30, volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() ); 			
			
			FmatfTEprcConsumo reserva = new FmatfTEprcConsumo();
			
			reserva.setFechaCreacion(infoBaseEprc.getFechaCreacion());
			reserva.setInformacionSic(infoBaseEprc.getInformacionSic());
			reserva.setIdPeriodo(periodo.getIdPeriodo());
			reserva.setFechaCalculo(new Date());
			reserva.setIdUsuario(idUsuario);
			
			reserva.setIdOper(infoBaseEprc.getIdOper());
			reserva.setIdTipoCartera(infoBaseEprc.getIdTipoCartera());
			reserva.setIdPropietario(infoBaseEprc.getIdPropietario());
			reserva.setIdEstatusCartera(infoBaseEprc.getIdEstatusCartera());
			reserva.setFolioRug(infoBaseEprc.getFolioRug());
			
			reserva.setFacturacionesAtrasadas(infoBaseEprc.getRecibosImpagados());
			reserva.setIngresos(infoBaseEprc.getIngresos());
			
			reserva.setSaldoCapital(Parser.redondear(infoBaseEprc.getSaldoCapital(),6));
			reserva.setInteresesDev(Parser.redondear(infoBaseEprc.getSaldoInteres(),6));
			reserva.setCarteraTotal(Parser.redondear(infoBaseEprc.getSaldoCapital() + infoBaseEprc.getSaldoInteres(),6));
			
			reserva.setMesesSics(infoBaseEprc.getMesesSICS());
			reserva.setMontoPagarSics(infoBaseEprc.getMontoPagarSICS());
			reserva.setAntiguedadSics(infoBaseEprc.getAntiguedadSICS());
			
			reserva.setPagoT0(Parser.redondear(infoBaseEprc.getT0Pago(), 6));
			reserva.setPagoT1(Parser.redondear(infoBaseEprc.getT1Pago(), 6));
			reserva.setPagoT2(Parser.redondear(infoBaseEprc.getT2Pago(), 6));
			reserva.setPagoT3(Parser.redondear(infoBaseEprc.getT3Pago(), 6));

			reserva.setExigibleSpT0(Parser.redondear(infoBaseEprc.getT0ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT1(Parser.redondear(infoBaseEprc.getT1ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT2(Parser.redondear(infoBaseEprc.getT2ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT3(Parser.redondear(infoBaseEprc.getT3ExigibleMasPendiente(), 6));
			
			reserva.setExigibleT0(Parser.redondear(infoBaseEprc.getT0Exigible(), 6));
			reserva.setExigibleT1(Parser.redondear(infoBaseEprc.getT1Exigible(), 6));
			reserva.setExigibleT2(Parser.redondear(infoBaseEprc.getT2Exigible(), 6));
			reserva.setExigibleT3(Parser.redondear(infoBaseEprc.getT3Exigible(), 6));
			
			reserva.setPendienteT0(Parser.redondear(infoBaseEprc.getT0Pendiente(), 6));
			reserva.setPendienteT1(Parser.redondear(infoBaseEprc.getT1Pendiente(), 6));
			reserva.setPendienteT2(Parser.redondear(infoBaseEprc.getT2Pendiente(), 6));
			reserva.setPendienteT3(Parser.redondear(infoBaseEprc.getT3Pendiente(), 6));
			
			reserva.setVolPagoT0(Parser.redondear(infoBaseEprc.getT0VolPago(), 6));
			reserva.setVolPagoT1(Parser.redondear(infoBaseEprc.getT1VolPago(), 6));
			reserva.setVolPagoT2(Parser.redondear(infoBaseEprc.getT2VolPago(), 6));
			reserva.setVolPagoT3(Parser.redondear(infoBaseEprc.getT3VolPago(), 6));
			
			reserva.setPorcPago(Parser.redondear(volPago,6));

			//reserva.setAtr(infoBaseEprc.getRecibosImpagados());
			reserva.setAtr(infoBaseEprc.getDiasAtraso() / 30);
			
			reserva.setAlto(calculoEPRCConsumo.getAlto());
			reserva.setMedio(calculoEPRCConsumo.getMedio());
			reserva.setBajo(calculoEPRCConsumo.getBajo());
			if (calculoEPRCConsumo.getMeses() != null) {
				reserva.setMeses(calculoEPRCConsumo.getMeses());	
			}
			reserva.setZ(calculoEPRCConsumo.getZ());
			reserva.setPiCalculada(Parser.redondear(calculoEPRCConsumo.getPiCalculada()*100,6));
			reserva.setPi(Parser.redondear(calculoEPRCConsumo.getPi()*100,6));

			reserva.setCoberturaGarantia(Parser.redondear(calculoEPRCConsumo.getCoberturaGarantia()*100,6));
			
			reserva.setSp(Parser.redondear(calculoEPRCConsumo.getSp()*100,6));
			reserva.setSpCubierto(Parser.redondear(calculoEPRCConsumo.getSpCubierto()*100,6));
			reserva.setSpExpuesto(Parser.redondear(calculoEPRCConsumo.getSpExpuesto()*100,6));
			
			reserva.setEi(Parser.redondear(calculoEPRCConsumo.getEi(),6));
			reserva.setEiCubierto(Parser.redondear(calculoEPRCConsumo.getEiCubierto(),6));
			reserva.setEiExpuesto(Parser.redondear(calculoEPRCConsumo.getEiExpuesto(),6));
			
			reserva.setMontoReservaCubierta(Parser.redondear(calculoEPRCConsumo.getReservaCubierta(),6));
			reserva.setMontoReservaExpuesta(Parser.redondear(calculoEPRCConsumo.getReservaExpuesta(),6));
			
			reserva.setMontoReserva(Parser.redondear(calculoEPRCConsumo.getReservaTotal(),6));
			reserva.setReserva(Parser.redondear(calculoEPRCConsumo.getPorcReserva()*100,4));
			
			reserva.setEtapaActual(calculoEPRCConsumo.getEtapaActual());
			reserva.setEtapaAnterior(calculoEPRCConsumo.getEtapaAnterior());
			
			reserva.setDiasAtraso(infoBaseEprc.getDiasAtraso());
			
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(infoBaseEprc.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(infoBaseEprc.getFechaVtoPago().substring(0, 10));
			reserva.setFechaVtoActual(fechaVtoActual);
			reserva.setFechaVtoPago(fechaVtoPago);
			
			guardar(reserva);
			return reserva;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
		
	}
	
	@Override
	public FmatfTEprcCibcoConsumo guardarEPRCmCi2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException {
		log.debug("Guardando registro EPRC CIBANCO Consumo...");
		try {
			
			Double volPago = calcularVolPago(infoBaseEprc);
			CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReservaCi (infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getRecibosImpagados(), volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo);
			
			FmatfTEprcCibcoConsumo reserva = new FmatfTEprcCibcoConsumo();
			reserva.setIdPeriodo(periodo.getIdPeriodo());
			reserva.setFechaCalculo(new Date());
			reserva.setIdUsuario(idUsuario);
			
			reserva.setIdOper(infoBaseEprc.getIdOper());
			reserva.setIdTipoCartera(infoBaseEprc.getIdTipoCartera());
			reserva.setIdPropietario(infoBaseEprc.getIdPropietario());
			reserva.setIdEstatusCartera(infoBaseEprc.getIdEstatusCartera());
			reserva.setFolioRug(infoBaseEprc.getFolioRug());
			
			reserva.setFacturacionesAtrasadas(infoBaseEprc.getRecibosImpagados());
			reserva.setIngresos(infoBaseEprc.getIngresos());
			
			reserva.setSaldoCapital(Parser.redondear(infoBaseEprc.getSaldoCapital(),6));
			reserva.setInteresesDev(Parser.redondear(infoBaseEprc.getSaldoInteres(),6));
			reserva.setCarteraTotal(Parser.redondear(infoBaseEprc.getSaldoCapital() + infoBaseEprc.getSaldoInteres(),6));
			
			reserva.setMesesSics(infoBaseEprc.getMesesSICS());
			reserva.setMontoPagarSics(infoBaseEprc.getMontoPagarSICS());
			reserva.setAntiguedadSics(infoBaseEprc.getAntiguedadSICS());
			
			reserva.setPagoT0(Parser.redondear(infoBaseEprc.getT0Pago(), 6));
			reserva.setPagoT1(Parser.redondear(infoBaseEprc.getT1Pago(), 6));
			reserva.setPagoT2(Parser.redondear(infoBaseEprc.getT2Pago(), 6));
			reserva.setPagoT3(Parser.redondear(infoBaseEprc.getT3Pago(), 6));

			reserva.setExigibleSpT0(Parser.redondear(infoBaseEprc.getT0ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT1(Parser.redondear(infoBaseEprc.getT1ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT2(Parser.redondear(infoBaseEprc.getT2ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT3(Parser.redondear(infoBaseEprc.getT3ExigibleMasPendiente(), 6));
			
			reserva.setExigibleT0(Parser.redondear(infoBaseEprc.getT0Exigible(), 6));
			reserva.setExigibleT1(Parser.redondear(infoBaseEprc.getT1Exigible(), 6));
			reserva.setExigibleT2(Parser.redondear(infoBaseEprc.getT2Exigible(), 6));
			reserva.setExigibleT3(Parser.redondear(infoBaseEprc.getT3Exigible(), 6));
			
			reserva.setPendienteT0(Parser.redondear(infoBaseEprc.getT0Pendiente(), 6));
			reserva.setPendienteT1(Parser.redondear(infoBaseEprc.getT1Pendiente(), 6));
			reserva.setPendienteT2(Parser.redondear(infoBaseEprc.getT2Pendiente(), 6));
			reserva.setPendienteT3(Parser.redondear(infoBaseEprc.getT3Pendiente(), 6));
			
			reserva.setVolPagoT0(Parser.redondear(infoBaseEprc.getT0VolPago(), 6));
			reserva.setVolPagoT1(Parser.redondear(infoBaseEprc.getT1VolPago(), 6));
			reserva.setVolPagoT2(Parser.redondear(infoBaseEprc.getT2VolPago(), 6));
			reserva.setVolPagoT3(Parser.redondear(infoBaseEprc.getT3VolPago(), 6));
			
			reserva.setPorcPago(Parser.redondear(volPago,6));

			reserva.setAtr(infoBaseEprc.getRecibosImpagados());
			
			reserva.setAlto(calculoEPRCConsumo.getAlto());
			reserva.setMedio(calculoEPRCConsumo.getMedio());
			reserva.setBajo(calculoEPRCConsumo.getBajo());
			if (calculoEPRCConsumo.getMeses() != null) {
				reserva.setMeses(calculoEPRCConsumo.getMeses());	
			}
			reserva.setZ(calculoEPRCConsumo.getZ());
			reserva.setPiCalculada(Parser.redondear(calculoEPRCConsumo.getPiCalculada()*100,6));
			reserva.setPi(Parser.redondear(calculoEPRCConsumo.getPi()*100,6));

			reserva.setCoberturaGarantia(Parser.redondear(calculoEPRCConsumo.getCoberturaGarantia()*100,6));
			
			reserva.setSp(Parser.redondear(calculoEPRCConsumo.getSp()*100,6));
			reserva.setSpCubierto(Parser.redondear(calculoEPRCConsumo.getSpCubierto()*100,6));
			reserva.setSpExpuesto(Parser.redondear(calculoEPRCConsumo.getSpExpuesto()*100,6));
			
			reserva.setEi(Parser.redondear(calculoEPRCConsumo.getEi(),6));
			reserva.setEiCubierto(Parser.redondear(calculoEPRCConsumo.getEiCubierto(),6));
			reserva.setEiExpuesto(Parser.redondear(calculoEPRCConsumo.getEiExpuesto(),6));
			
			reserva.setMontoReservaCubierta(Parser.redondear(calculoEPRCConsumo.getReservaCubierta(),6));
			reserva.setMontoReservaExpuesta(Parser.redondear(calculoEPRCConsumo.getReservaExpuesta(),6));
			
			reserva.setMontoReserva(Parser.redondear(calculoEPRCConsumo.getReservaTotal(),6));
			reserva.setReserva(Parser.redondear(calculoEPRCConsumo.getPorcReserva()*100,4));
			
			reserva.setEtapaActual(calculoEPRCConsumo.getEtapaActual());
			reserva.setEtapaAnterior(calculoEPRCConsumo.getEtapaAnterior());
			
			guardar(reserva);
			return reserva;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
		
	}
	
	@Override
	public FmatfTEprcIpanCiConsumo guardarEPRCmBc2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException {
		log.debug("Guardando registro EPRC Consumo...");
		try {
			
			Double volPago = calcularVolPago(infoBaseEprc);
 			//CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReserva(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getRecibosImpagados(), volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() );
 			CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReservaBc(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getDiasAtraso()/30, volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() ); 			
			
 			FmatfTEprcIpanCiConsumo reserva = new FmatfTEprcIpanCiConsumo();
			
			reserva.setFechaCreacion(infoBaseEprc.getFechaCreacion());
			reserva.setInformacionSic(infoBaseEprc.getInformacionSic());
			reserva.setIdPeriodo(periodo.getIdPeriodo());
			reserva.setFechaCalculo(new Date());
			reserva.setIdUsuario(idUsuario);
			
			reserva.setIdOper(infoBaseEprc.getIdOper());
			reserva.setIdTipoCartera(infoBaseEprc.getIdTipoCartera());
			reserva.setIdPropietario(infoBaseEprc.getIdPropietario());
			reserva.setIdEstatusCartera(infoBaseEprc.getIdEstatusCartera());
			reserva.setFolioRug(infoBaseEprc.getFolioRug());
			
			reserva.setFacturacionesAtrasadas(infoBaseEprc.getRecibosImpagados());
			reserva.setIngresos(infoBaseEprc.getIngresos());
			
			reserva.setSaldoCapital(Parser.redondear(infoBaseEprc.getSaldoCapital(),6));
			reserva.setInteresesDev(Parser.redondear(infoBaseEprc.getSaldoInteres(),6));
			reserva.setCarteraTotal(Parser.redondear(infoBaseEprc.getSaldoCapital() + infoBaseEprc.getSaldoInteres(),6));
			
			reserva.setMesesSics(infoBaseEprc.getMesesSICS());
			reserva.setMontoPagarSics(infoBaseEprc.getMontoPagarSICS());
			reserva.setAntiguedadSics(infoBaseEprc.getAntiguedadSICS());
			
			reserva.setPagoT0(Parser.redondear(infoBaseEprc.getT0Pago(), 6));
			reserva.setPagoT1(Parser.redondear(infoBaseEprc.getT1Pago(), 6));
			reserva.setPagoT2(Parser.redondear(infoBaseEprc.getT2Pago(), 6));
			reserva.setPagoT3(Parser.redondear(infoBaseEprc.getT3Pago(), 6));

			reserva.setExigibleSpT0(Parser.redondear(infoBaseEprc.getT0ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT1(Parser.redondear(infoBaseEprc.getT1ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT2(Parser.redondear(infoBaseEprc.getT2ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT3(Parser.redondear(infoBaseEprc.getT3ExigibleMasPendiente(), 6));
			
			reserva.setExigibleT0(Parser.redondear(infoBaseEprc.getT0Exigible(), 6));
			reserva.setExigibleT1(Parser.redondear(infoBaseEprc.getT1Exigible(), 6));
			reserva.setExigibleT2(Parser.redondear(infoBaseEprc.getT2Exigible(), 6));
			reserva.setExigibleT3(Parser.redondear(infoBaseEprc.getT3Exigible(), 6));
			
			reserva.setPendienteT0(Parser.redondear(infoBaseEprc.getT0Pendiente(), 6));
			reserva.setPendienteT1(Parser.redondear(infoBaseEprc.getT1Pendiente(), 6));
			reserva.setPendienteT2(Parser.redondear(infoBaseEprc.getT2Pendiente(), 6));
			reserva.setPendienteT3(Parser.redondear(infoBaseEprc.getT3Pendiente(), 6));
			
			reserva.setVolPagoT0(Parser.redondear(infoBaseEprc.getT0VolPago(), 6));
			reserva.setVolPagoT1(Parser.redondear(infoBaseEprc.getT1VolPago(), 6));
			reserva.setVolPagoT2(Parser.redondear(infoBaseEprc.getT2VolPago(), 6));
			reserva.setVolPagoT3(Parser.redondear(infoBaseEprc.getT3VolPago(), 6));
			
			reserva.setPorcPago(Parser.redondear(volPago,6));

			//reserva.setAtr(infoBaseEprc.getRecibosImpagados());
			reserva.setAtr(infoBaseEprc.getDiasAtraso() / 30);
			
			reserva.setAlto(calculoEPRCConsumo.getAlto());
			reserva.setMedio(calculoEPRCConsumo.getMedio());
			reserva.setBajo(calculoEPRCConsumo.getBajo());
			if (calculoEPRCConsumo.getMeses() != null) {
				reserva.setMeses(calculoEPRCConsumo.getMeses());	
			}
			reserva.setZ(calculoEPRCConsumo.getZ());
			reserva.setPiCalculada(Parser.redondear(calculoEPRCConsumo.getPiCalculada()*100,6));
			reserva.setPi(Parser.redondear(calculoEPRCConsumo.getPi()*100,6));

			reserva.setCoberturaGarantia(Parser.redondear(calculoEPRCConsumo.getCoberturaGarantia()*100,6));
			
			reserva.setSp(Parser.redondear(calculoEPRCConsumo.getSp()*100,6));
			reserva.setSpCubierto(Parser.redondear(calculoEPRCConsumo.getSpCubierto()*100,6));
			reserva.setSpExpuesto(Parser.redondear(calculoEPRCConsumo.getSpExpuesto()*100,6));
			
			reserva.setEi(Parser.redondear(calculoEPRCConsumo.getEi(),6));
			reserva.setEiCubierto(Parser.redondear(calculoEPRCConsumo.getEiCubierto(),6));
			reserva.setEiExpuesto(Parser.redondear(calculoEPRCConsumo.getEiExpuesto(),6));
			
			reserva.setMontoReservaCubierta(Parser.redondear(calculoEPRCConsumo.getReservaCubierta(),6));
			reserva.setMontoReservaExpuesta(Parser.redondear(calculoEPRCConsumo.getReservaExpuesta(),6));
			
			reserva.setMontoReserva(Parser.redondear(calculoEPRCConsumo.getReservaTotal(),6));
			reserva.setReserva(Parser.redondear(calculoEPRCConsumo.getPorcReserva()*100,4));
			
			reserva.setEtapaActual(calculoEPRCConsumo.getEtapaActual());
			reserva.setEtapaAnterior(calculoEPRCConsumo.getEtapaAnterior());
			
			reserva.setDiasAtraso(infoBaseEprc.getDiasAtraso());
			
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(infoBaseEprc.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(infoBaseEprc.getFechaVtoPago().substring(0, 10));
			reserva.setFechaVtoActual(fechaVtoActual);
			reserva.setFechaVtoPago(fechaVtoPago);
			
			guardar(reserva);
			return reserva;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
		
	}
	
	@Override
	public FmatfTEprcIpanFnConsumo guardarEPRCmBcci2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException {
		log.debug("Guardando registro EPRC Consumo...");
		try {
			
			Double volPago = calcularVolPago(infoBaseEprc);
 			//CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReserva(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getRecibosImpagados(), volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() );
 			CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReservaBcci(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getDiasAtraso()/30, volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() ); 			
			
 			FmatfTEprcIpanFnConsumo reserva = new FmatfTEprcIpanFnConsumo();
			
			reserva.setFechaCreacion(infoBaseEprc.getFechaCreacion());
			reserva.setInformacionSic(infoBaseEprc.getInformacionSic());
			reserva.setIdPeriodo(periodo.getIdPeriodo());
			reserva.setFechaCalculo(new Date());
			reserva.setIdUsuario(idUsuario);
			
			reserva.setIdOper(infoBaseEprc.getIdOper());
			reserva.setIdTipoCartera(infoBaseEprc.getIdTipoCartera());
			reserva.setIdPropietario(infoBaseEprc.getIdPropietario());
			reserva.setIdEstatusCartera(infoBaseEprc.getIdEstatusCartera());
			reserva.setFolioRug(infoBaseEprc.getFolioRug());
			
			reserva.setFacturacionesAtrasadas(infoBaseEprc.getRecibosImpagados());
			reserva.setIngresos(infoBaseEprc.getIngresos());
			
			reserva.setSaldoCapital(Parser.redondear(infoBaseEprc.getSaldoCapital(),6));
			reserva.setInteresesDev(Parser.redondear(infoBaseEprc.getSaldoInteres(),6));
			reserva.setCarteraTotal(Parser.redondear(infoBaseEprc.getSaldoCapital() + infoBaseEprc.getSaldoInteres(),6));
			
			reserva.setMesesSics(infoBaseEprc.getMesesSICS());
			reserva.setMontoPagarSics(infoBaseEprc.getMontoPagarSICS());
			reserva.setAntiguedadSics(infoBaseEprc.getAntiguedadSICS());
			
			reserva.setPagoT0(Parser.redondear(infoBaseEprc.getT0Pago(), 6));
			reserva.setPagoT1(Parser.redondear(infoBaseEprc.getT1Pago(), 6));
			reserva.setPagoT2(Parser.redondear(infoBaseEprc.getT2Pago(), 6));
			reserva.setPagoT3(Parser.redondear(infoBaseEprc.getT3Pago(), 6));

			reserva.setExigibleSpT0(Parser.redondear(infoBaseEprc.getT0ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT1(Parser.redondear(infoBaseEprc.getT1ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT2(Parser.redondear(infoBaseEprc.getT2ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT3(Parser.redondear(infoBaseEprc.getT3ExigibleMasPendiente(), 6));
			
			reserva.setExigibleT0(Parser.redondear(infoBaseEprc.getT0Exigible(), 6));
			reserva.setExigibleT1(Parser.redondear(infoBaseEprc.getT1Exigible(), 6));
			reserva.setExigibleT2(Parser.redondear(infoBaseEprc.getT2Exigible(), 6));
			reserva.setExigibleT3(Parser.redondear(infoBaseEprc.getT3Exigible(), 6));
			
			reserva.setPendienteT0(Parser.redondear(infoBaseEprc.getT0Pendiente(), 6));
			reserva.setPendienteT1(Parser.redondear(infoBaseEprc.getT1Pendiente(), 6));
			reserva.setPendienteT2(Parser.redondear(infoBaseEprc.getT2Pendiente(), 6));
			reserva.setPendienteT3(Parser.redondear(infoBaseEprc.getT3Pendiente(), 6));
			
			reserva.setVolPagoT0(Parser.redondear(infoBaseEprc.getT0VolPago(), 6));
			reserva.setVolPagoT1(Parser.redondear(infoBaseEprc.getT1VolPago(), 6));
			reserva.setVolPagoT2(Parser.redondear(infoBaseEprc.getT2VolPago(), 6));
			reserva.setVolPagoT3(Parser.redondear(infoBaseEprc.getT3VolPago(), 6));
			
			reserva.setPorcPago(Parser.redondear(volPago,6));

			//reserva.setAtr(infoBaseEprc.getRecibosImpagados());
			reserva.setAtr(infoBaseEprc.getDiasAtraso() / 30);
			
			reserva.setAlto(calculoEPRCConsumo.getAlto());
			reserva.setMedio(calculoEPRCConsumo.getMedio());
			reserva.setBajo(calculoEPRCConsumo.getBajo());
			if (calculoEPRCConsumo.getMeses() != null) {
				reserva.setMeses(calculoEPRCConsumo.getMeses());	
			}
			reserva.setZ(calculoEPRCConsumo.getZ());
			reserva.setPiCalculada(Parser.redondear(calculoEPRCConsumo.getPiCalculada()*100,6));
			reserva.setPi(Parser.redondear(calculoEPRCConsumo.getPi()*100,6));

			reserva.setCoberturaGarantia(Parser.redondear(calculoEPRCConsumo.getCoberturaGarantia()*100,6));
			
			reserva.setSp(Parser.redondear(calculoEPRCConsumo.getSp()*100,6));
			reserva.setSpCubierto(Parser.redondear(calculoEPRCConsumo.getSpCubierto()*100,6));
			reserva.setSpExpuesto(Parser.redondear(calculoEPRCConsumo.getSpExpuesto()*100,6));
			
			reserva.setEi(Parser.redondear(calculoEPRCConsumo.getEi(),6));
			reserva.setEiCubierto(Parser.redondear(calculoEPRCConsumo.getEiCubierto(),6));
			reserva.setEiExpuesto(Parser.redondear(calculoEPRCConsumo.getEiExpuesto(),6));
			
			reserva.setMontoReservaCubierta(Parser.redondear(calculoEPRCConsumo.getReservaCubierta(),6));
			reserva.setMontoReservaExpuesta(Parser.redondear(calculoEPRCConsumo.getReservaExpuesta(),6));
			
			reserva.setMontoReserva(Parser.redondear(calculoEPRCConsumo.getReservaTotal(),6));
			reserva.setReserva(Parser.redondear(calculoEPRCConsumo.getPorcReserva()*100,4));
			
			reserva.setEtapaActual(calculoEPRCConsumo.getEtapaActual());
			reserva.setEtapaAnterior(calculoEPRCConsumo.getEtapaAnterior());
			
			reserva.setDiasAtraso(infoBaseEprc.getDiasAtraso());
			
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(infoBaseEprc.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(infoBaseEprc.getFechaVtoPago().substring(0, 10));
			reserva.setFechaVtoActual(fechaVtoActual);
			reserva.setFechaVtoPago(fechaVtoPago);
			
			guardar(reserva);
			return reserva;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
		
	}	
	
	@Override
	public FmatfTEprcBancoppelConsumo guardarEPRCmPp2017(VwFechaPeriodoConta periodo, SqlEPRCm2017BaseConsumo infoBaseEprc, Long idUsuario) throws FinanMadridException {
		log.debug("Guardando registro EPRC Consumo...");
		try {
			
			Double volPago = calcularVolPago(infoBaseEprc);
 			//CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReserva(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getRecibosImpagados(), volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() );
 			CalculoEPRCConsumo calculoEPRCConsumo = calculoEPRCConsumoManejador.calcularReservaPp(infoBaseEprc.getSaldoCredito(), infoBaseEprc.getIdTipoCartera(), infoBaseEprc.getIdEstatusCartera(), infoBaseEprc.getDiasAtraso()/30, volPago, infoBaseEprc.getIngresos(), infoBaseEprc.getMontoPagarSICS(), infoBaseEprc.getMesesSICS(), infoBaseEprc.getAntiguedadSICS(), infoBaseEprc.getConsultaSICS(), infoBaseEprc.getVbf(), infoBaseEprc.getFolioRug(), infoBaseEprc.getIdOper(), infoBaseEprc.getEtapa(), infoBaseEprc.getTasaInteres(), infoBaseEprc.getFechaVencimiento(), periodo, infoBaseEprc.getDiasAtraso(), infoBaseEprc.getInformacionSic() ); 			
			
 			FmatfTEprcBancoppelConsumo reserva = new FmatfTEprcBancoppelConsumo();
			
			reserva.setFechaCreacion(infoBaseEprc.getFechaCreacion());
			reserva.setInformacionSic(infoBaseEprc.getInformacionSic());
			reserva.setIdPeriodo(periodo.getIdPeriodo());
			reserva.setFechaCalculo(new Date());
			reserva.setIdUsuario(idUsuario);
			
			reserva.setIdOper(infoBaseEprc.getIdOper());
			reserva.setIdTipoCartera(infoBaseEprc.getIdTipoCartera());
			reserva.setIdPropietario(infoBaseEprc.getIdPropietario());
			reserva.setIdEstatusCartera(infoBaseEprc.getIdEstatusCartera());
			reserva.setFolioRug(infoBaseEprc.getFolioRug());
			
			reserva.setFacturacionesAtrasadas(infoBaseEprc.getRecibosImpagados());
			reserva.setIngresos(infoBaseEprc.getIngresos());
			
			reserva.setSaldoCapital(Parser.redondear(infoBaseEprc.getSaldoCapital(),6));
			reserva.setInteresesDev(Parser.redondear(infoBaseEprc.getSaldoInteres(),6));
			reserva.setCarteraTotal(Parser.redondear(infoBaseEprc.getSaldoCapital() + infoBaseEprc.getSaldoInteres(),6));
			
			reserva.setMesesSics(infoBaseEprc.getMesesSICS());
			reserva.setMontoPagarSics(infoBaseEprc.getMontoPagarSICS());
			reserva.setAntiguedadSics(infoBaseEprc.getAntiguedadSICS());
			
			reserva.setPagoT0(Parser.redondear(infoBaseEprc.getT0Pago(), 6));
			reserva.setPagoT1(Parser.redondear(infoBaseEprc.getT1Pago(), 6));
			reserva.setPagoT2(Parser.redondear(infoBaseEprc.getT2Pago(), 6));
			reserva.setPagoT3(Parser.redondear(infoBaseEprc.getT3Pago(), 6));

			reserva.setExigibleSpT0(Parser.redondear(infoBaseEprc.getT0ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT1(Parser.redondear(infoBaseEprc.getT1ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT2(Parser.redondear(infoBaseEprc.getT2ExigibleMasPendiente(), 6));
			reserva.setExigibleSpT3(Parser.redondear(infoBaseEprc.getT3ExigibleMasPendiente(), 6));
			
			reserva.setExigibleT0(Parser.redondear(infoBaseEprc.getT0Exigible(), 6));
			reserva.setExigibleT1(Parser.redondear(infoBaseEprc.getT1Exigible(), 6));
			reserva.setExigibleT2(Parser.redondear(infoBaseEprc.getT2Exigible(), 6));
			reserva.setExigibleT3(Parser.redondear(infoBaseEprc.getT3Exigible(), 6));
			
			reserva.setPendienteT0(Parser.redondear(infoBaseEprc.getT0Pendiente(), 6));
			reserva.setPendienteT1(Parser.redondear(infoBaseEprc.getT1Pendiente(), 6));
			reserva.setPendienteT2(Parser.redondear(infoBaseEprc.getT2Pendiente(), 6));
			reserva.setPendienteT3(Parser.redondear(infoBaseEprc.getT3Pendiente(), 6));
			
			reserva.setVolPagoT0(Parser.redondear(infoBaseEprc.getT0VolPago(), 6));
			reserva.setVolPagoT1(Parser.redondear(infoBaseEprc.getT1VolPago(), 6));
			reserva.setVolPagoT2(Parser.redondear(infoBaseEprc.getT2VolPago(), 6));
			reserva.setVolPagoT3(Parser.redondear(infoBaseEprc.getT3VolPago(), 6));
			
			reserva.setPorcPago(Parser.redondear(volPago,6));

			//reserva.setAtr(infoBaseEprc.getRecibosImpagados());
			reserva.setAtr(infoBaseEprc.getDiasAtraso() / 30);
			
			reserva.setAlto(calculoEPRCConsumo.getAlto());
			reserva.setMedio(calculoEPRCConsumo.getMedio());
			reserva.setBajo(calculoEPRCConsumo.getBajo());
			if (calculoEPRCConsumo.getMeses() != null) {
				reserva.setMeses(calculoEPRCConsumo.getMeses());	
			}
			reserva.setZ(calculoEPRCConsumo.getZ());
			reserva.setPiCalculada(Parser.redondear(calculoEPRCConsumo.getPiCalculada()*100,6));
			reserva.setPi(Parser.redondear(calculoEPRCConsumo.getPi()*100,6));

			reserva.setCoberturaGarantia(Parser.redondear(calculoEPRCConsumo.getCoberturaGarantia()*100,6));
			
			reserva.setSp(Parser.redondear(calculoEPRCConsumo.getSp()*100,6));
			reserva.setSpCubierto(Parser.redondear(calculoEPRCConsumo.getSpCubierto()*100,6));
			reserva.setSpExpuesto(Parser.redondear(calculoEPRCConsumo.getSpExpuesto()*100,6));
			
			reserva.setEi(Parser.redondear(calculoEPRCConsumo.getEi(),6));
			reserva.setEiCubierto(Parser.redondear(calculoEPRCConsumo.getEiCubierto(),6));
			reserva.setEiExpuesto(Parser.redondear(calculoEPRCConsumo.getEiExpuesto(),6));
			
			reserva.setMontoReservaCubierta(Parser.redondear(calculoEPRCConsumo.getReservaCubierta(),6));
			reserva.setMontoReservaExpuesta(Parser.redondear(calculoEPRCConsumo.getReservaExpuesta(),6));
			
			reserva.setMontoReserva(Parser.redondear(calculoEPRCConsumo.getReservaTotal(),6));
			reserva.setReserva(Parser.redondear(calculoEPRCConsumo.getPorcReserva()*100,4));
			
			reserva.setEtapaActual(calculoEPRCConsumo.getEtapaActual());
			reserva.setEtapaAnterior(calculoEPRCConsumo.getEtapaAnterior());
			
			reserva.setDiasAtraso(infoBaseEprc.getDiasAtraso());
			
			SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"); 
			Date fechaVtoActual = formato.parse(infoBaseEprc.getFechaVtoActual().substring(0, 10));
			Date fechaVtoPago = formato.parse(infoBaseEprc.getFechaVtoPago().substring(0, 10));
			reserva.setFechaVtoActual(fechaVtoActual);
			reserva.setFechaVtoPago(fechaVtoPago);
			
			guardar(reserva);
			return reserva;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
		
	}		
	
	private Double calcularVolPago(SqlEPRCm2017BaseConsumo infoBaseEprc) throws FinanMadridException {
		try {
			
			Double vol = 1.0;
			Double volAcum = 0.0;
			Double count = 0.0;
			
			if (infoBaseEprc.getT3ExigibleMasPendiente() > 0) {
				volAcum += infoBaseEprc.getT3VolPago();
				count += 1;
			}
			if (infoBaseEprc.getT2ExigibleMasPendiente() > 0) {
				volAcum += infoBaseEprc.getT2VolPago();
				count += 1;
			}
			if (infoBaseEprc.getT1ExigibleMasPendiente() > 0) {
				volAcum += infoBaseEprc.getT1VolPago();
				count += 1;
			}
			if (infoBaseEprc.getT0ExigibleMasPendiente() > 0) {
				volAcum += infoBaseEprc.getT0VolPago();
				count += 1;
			}
			
			if (count > 0) {
				vol = volAcum / count;
			}
			
			
			return vol;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC consumo");
		}
	}
	
	public void setCalculoEPRCConsumoManejador(CalculoEPRCConsumoService calculoEPRCConsumoManejador) {
		this.calculoEPRCConsumoManejador = calculoEPRCConsumoManejador;
	}


	
}
