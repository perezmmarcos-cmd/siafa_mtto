/**
 * 
 */
package finanmadrid.dominio.cobros.historico;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.utilerias.Reflex;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.cobros.CobrosUtil;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.cobros.CobrosAplicadosHqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalleId;
import finanmadrid.persistencia.pojo.cobros.SqlCobros;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class CobrosDetalleManejador extends SiafaManejador implements CobrosDetalleService {
	
	private static Log log = LogFactory.getLog(CobrosDetalleManejador.class);
	private static final Integer PRESICION = 6;

	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private FilterService filterService;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.CobrosDetalleHistoricoService#guardarDetalleHistoricoDeCobro(java.lang.Long)
	 */
	@Override
	public void guardarDetalleHistoricoDeCobro(final Long idOper) throws FinanMadridException {
		log.debug("Guardando detalle de cobro...");
		try {
//			eliminar(FmatfTCobroAmortizaDetalle.class, "id.idOper = ? and id.numeroRecibo >= ?", idOper, 1L);
			
//			List<CobrosAmortizacion> cobrosList = (List<CobrosAmortizacion>) findByProperty("id.amortizaciones.id.operaciones.idOper", idOper, CobrosAmortizacion.class, Order.asc("id"));
			HqlFilter filter = new CobrosAplicadosHqlFilter(idOper);
			List<SqlCobros> cobrosList = (List<SqlCobros>) filterService.findByHqlFilter(filter);
			
			
			if (!cobrosList.isEmpty()) {
			
				Iterator<SqlCobros> cobrosItera = cobrosList.iterator();
				while(cobrosItera.hasNext()) {
					
					SqlCobros cobrosAmortizacion = cobrosItera.next();
					BigDecimal cobroCapital = new BigDecimal(cobrosAmortizacion.getAmortizacion());
					BigDecimal cobroInteres = new BigDecimal(cobrosAmortizacion.getInteres());
					BigDecimal cobroIva = new BigDecimal(cobrosAmortizacion.getIva());
					
					dispersarCobro("iva", cobroIva, idOper, cobrosAmortizacion.getNumeroRecibo() , cobrosAmortizacion.getIdDetCobro());
					dispersarCobro("interes", cobroInteres, idOper, cobrosAmortizacion.getNumeroRecibo(), cobrosAmortizacion.getIdDetCobro());
					dispersarCobro("capital", cobroCapital, idOper, cobrosAmortizacion.getNumeroRecibo(), cobrosAmortizacion.getIdDetCobro());

				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar detalle de cobro");
		}
	}
	
	
	private void dispersarCobro(String atributo, BigDecimal cobro, Long idOper, Long numeroRecibo, Long idDetCobro) throws FinanMadridException {
		try {
			
			List<SqlReciboDetalle> recibosDetalleList = consultasAmortizacionesManejador.consultarImpagadosDetalle(idOper, numeroRecibo);
			
			for (SqlReciboDetalle recibo : recibosDetalleList) {
				
				if (cobro.compareTo(BigDecimal.ZERO) <= 0) {
					break;
				}								
				
				FmatfTCobroAmortizaDetalle cobroDetalle = (FmatfTCobroAmortizaDetalle) findById(new FmatfTCobroAmortizaDetalleId(idOper, numeroRecibo, recibo.getIdAccesorio(), idDetCobro), FmatfTCobroAmortizaDetalle.class);
				if (cobroDetalle == null) {
					cobroDetalle = new FmatfTCobroAmortizaDetalle(idOper, numeroRecibo, recibo.getIdAccesorio(), idDetCobro);
				}
				
				cobro = aplicarCobro(atributo, recibo, cobro, cobroDetalle);
				guardar(cobroDetalle);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al dispesar detalle de cobro");
		}
	}
	
	private BigDecimal aplicarCobro(String atributo, SqlReciboDetalle recibo, BigDecimal cobro,FmatfTCobroAmortizaDetalle cobroDetalle) throws FinanMadridException {
		try {
			Double importeAplicado = 0.0;					
			Double importeAPagar = (Double) Reflex.getRMth(recibo, atributo);
			
			importeAplicado = CobrosUtil.calcularImporteAPagar(importeAPagar, cobro.doubleValue());
//			importeAplicado = CobrosUtil.ajustarUnCentavo(importeAplicado.doubleValue(), importeAPagar);	
			Reflex.setRMth(cobroDetalle, atributo, importeAplicado);
			Double valorAtributo = (Double) Reflex.getRMth(recibo, atributo);
			Reflex.setRMth(recibo, atributo, new BigDecimal(valorAtributo - importeAplicado).setScale(PRESICION, RoundingMode.HALF_UP).doubleValue());
//			importeAplicado = CobrosUtil.ajustarUnCentavo(importeAplicado.doubleValue(), cobro.doubleValue());
			
			return cobro = new BigDecimal(cobro.doubleValue() - importeAplicado).setScale(PRESICION, RoundingMode.HALF_UP);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al aplicar detalle de cobro");
		}
	}


	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
