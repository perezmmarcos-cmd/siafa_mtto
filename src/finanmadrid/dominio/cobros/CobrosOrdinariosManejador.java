package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.util.CatalogosUtil;

/**
 * Objeto para la aplicacion de cobros ordinarios (vencidos y adelantados) 
 * 
 * @author amarroquin
 * 
 * 
 */
public class CobrosOrdinariosManejador extends CobrosManejador implements CobrosOrdinariosService {
	private static Log log = LogFactory.getLog(CobrosOrdinariosManejador.class);

	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.CobrosOrdinariosService#aplicarCobrosDeImpagadosYMoratorios(finanmadrid.persistencia.pojo.Operaciones, finanmadrid.persistencia.pojo.DetCobros, java.math.BigDecimal, finanmadrid.persistencia.pojo.Contabilidad)
	 */
	@Override
	public BigDecimal guardarCobrosDeImpagadosYMoratorios(Long idOper,Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobros, BigDecimal importePago, Contabilidad contabilidad) throws FinanMadridException, ValidationException {
		log.debug("Generando cobro para recibos impagados y moratorios...");
		try {

			if (importePago.setScale(PRESICION_MONEDA, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) > 0) {

				List<SqlReciboDetalle> recibosDetalleList = consultasAmortizacionesManejador.consultarImpagadosDetalle(idOper, detCobros.getCobros().getFechaCobro());
				Map<SqlRecibo, List<SqlReciboDetalle>> recibosMap = this.consolidarDetalleImpagados(recibosDetalleList);

				List<SqlRecibo> recibosImpagadosList = CatalogosUtil.asSortedList(recibosMap.keySet());
				for (SqlRecibo reciboImpagado : recibosImpagadosList) {

					List<SqlReciboDetalle> detalleList = recibosMap.get(reciboImpagado);
					
					importePago = super.aplicarCobroOrdinario(cveEstatusOperativo, idEstatusCartera, detCobros, importePago, reciboImpagado, detalleList, contabilidad);
					if (importePago.setScale(PRESICION_MONEDA, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) <= 0) {
						break;
					}
				}
			}
			return importePago;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "al generar cobro para recibos impagados y moratorios.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.CobrosOrdinariosService#aplicarCobrosAdelantados(finanmadrid.persistencia.pojo.Operaciones, finanmadrid.persistencia.pojo.DetCobros, java.math.BigDecimal, java.lang.Integer, finanmadrid.persistencia.pojo.Contabilidad)
	 */
	@Override	
	public BigDecimal guardarCobrosAdelantados(Long idOper,Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobros, BigDecimal importePago, Integer numAdelantos, Contabilidad contabilidad) throws FinanMadridException {
		log.debug("Aplicando cobro adelantado...");
		try {

			if (importePago.setScale(PRESICION_MONEDA, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) > 0) {

				List<SqlReciboDetalle> recibosPendientesList = consultasAmortizacionesManejador.consultarNoExigiblesDetalle(idOper, detCobros.getCobros().getFechaCobro(), numAdelantos);
				Map<SqlRecibo, List<SqlReciboDetalle>> recibosMap = consolidarDetalleImpagados(recibosPendientesList);
				List<SqlRecibo> recibosImpagadosList = CatalogosUtil.asSortedList(recibosMap.keySet());
				for (SqlRecibo reciboImpagado : recibosImpagadosList) {

					List<SqlReciboDetalle> detalleList = recibosMap.get(reciboImpagado);															
					importePago = super.aplicarCobroOrdinario(
							cveEstatusOperativo, idEstatusCartera, detCobros, importePago, reciboImpagado, detalleList, contabilidad);
				}
			}
			return importePago;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al obtener cobro adelantado");
		}

	}
	

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setPenalizacionesManejador(Penalizaciones2Service penalizacionesManejador) {
		this.penalizacionesManejador = penalizacionesManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setPrelacionCobrosSingleton(PrelacionCobrosService prelacionCobrosSingleton) {
		this.prelacionCobrosSingleton = prelacionCobrosSingleton;
	}
	
}