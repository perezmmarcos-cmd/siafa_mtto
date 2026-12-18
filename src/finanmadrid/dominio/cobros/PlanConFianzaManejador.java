package finanmadrid.dominio.cobros;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;

import finanmadrid.beans.procesos.conta.CobroBean;
import finanmadrid.beans.procesos.pagos.ConfiaPayBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.VwSaldosContablesDAO;
import finanmadrid.persistencia.ext.dao.VariantesConfianzaExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VariantesConfianza;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwSaldosContables;

/**
 * Objeto para la aplicacion de cobros recibidos
 * 
 * @author jbaldera
 * @version 1 - Desarrollo de reglas de negocio
 * 
 * @version 20141022 - Se separa funcionalidad plan confianza de aplicacion de cobros
 * @author AMARROQUIN 
 * 
 */
public class PlanConFianzaManejador extends SiafaManejador implements PlanConFianzaService {
	private static Log log = LogFactory.getLog(PlanConFianzaManejador.class);
	
	
	private transient final VariantesConfianzaExtDAO confiaDAO = new VariantesConfianzaExtDAO();
	private transient final VwProsVehiculoCotizacionExtDAO vwProsVehDAO = new VwProsVehiculoCotizacionExtDAO();
	private transient final VwSaldosContablesDAO scontaDAO = new VwSaldosContablesDAO();
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.PlanConfianzaService#generaPagoPlanConfianza(finanmadrid.persistencia.pojo.DetCobros, finanmadrid.beans.procesos.pagos.PagosBean)
	 */
	@Override
	public void generaPagoPlanConfianza(DetCobros detCobros, Long idOper, Long cveEstatus, Double impPago) throws FinanMadridException {
		try {
			if (CobrosUtil.operaForPay(cveEstatus, IndiceParametros.ST_PAY_CONFIA)) {
				
				
				
				Long idProsOper = (Long) findUniqueByProperty(UniqueOperation.max("prospectoOperciones.idProsOper"), "idOper", idOper, Operaciones.class);
				VwProsVehiculoCotizacion pvc = vwProsVehDAO.findByPOper(idProsOper);
				List<VariantesConfianza> confias = confiaDAO.findByCot(pvc.getCotizaciones());
				
				if (confias != null && confias.size() > 0 && pvc.getCotizaciones() != null) {
					ConfiaPayBean saldo = saldoConfia(OperacionesManejador.getIva(null, null, pvc.getCotizaciones().getIdCotizacion(), detCobros.getCobros().getFechaCobro()), idOper);
					CobroBean cobro = new CobroBean();
					ConfiaPayBean confiaPayBean = new ConfiaPayBean();
					
					Double pagoImporte = CobrosUtil.calcularImporteAPagar(saldo.getImporte(), impPago);
					confiaPayBean.setImporte(pagoImporte);
					impPago = Parser.round(impPago - pagoImporte);
					
					Double pagoIva = CobrosUtil.calcularImporteAPagar(saldo.getIva(), impPago);
					confiaPayBean.setIva(pagoIva);
					impPago = Parser.round(impPago - pagoIva);
					
					cobro.setTransaccion(Transaccion.COBRO_PLAN_CONFIANZA);
					cobro.setGuiableOperacion(confiaPayBean);
//					bean.getCobros().add(cobro);
					
					CobroBean excede = new CobroBean();
					excede.setMonto(impPago);
					cobro.setTransaccion(Transaccion.COBRO_EXCEDENTE_PLAN_CONFIANZA);
//					bean.getCobros().add(excede);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar pago plan confianza");
		}

	}

	private ConfiaPayBean saldoConfia(Double iva, Long idOper) {
		// 24030806 iva //51200000 importe
		VwSaldosContables sconta = scontaDAO.findById(idOper);
		if (sconta == null) {
			sconta = new VwSaldosContables();
		}
		if (sconta.getC51200000() == null) {
			sconta.setC51200000(0D);
		}
		if (sconta.getC24030806() == null) {
			sconta.setC24030806(0D);
		}
		double inves = Parser.mkDouble(Parametros.INVESTIGACION);
		ConfiaPayBean confia = new ConfiaPayBean();
		confia.setImporte((inves / (1 + iva)) - sconta.getC51200000());
		confia.setIva((confia.getImporte() * iva) - sconta.getC24030806());
		return confia;
	}
	

}