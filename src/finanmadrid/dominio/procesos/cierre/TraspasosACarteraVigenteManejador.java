/**
 * 
 */
package finanmadrid.dominio.procesos.cierre;

import hildebrando.framework.util.FechaUtil;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.contabilidad.SaldoReciboSqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.TraspasoACarteraVigenteSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlTraspasoACarteraVigente;

/**
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class TraspasosACarteraVigenteManejador extends TraspasosACarteraManejador implements TraspasosACarteraVigenteService {
	
	private static Log log = LogFactory.getLog(TraspasosACarteraVigenteManejador.class);
	private static Double VOLUNTAD_PAGO_REQUERIDA = 1.0;
	
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.TraspasoACarteraVigenteService#ejecutarTraspaso()
	 */
	@Override
	public void ejecutarTraspaso() throws ValidationException, FinanMadridException {
		log.debug("Ejecutando traspaso a cartera vigente...");
		try {
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) findUniqueByProperty("abierto", SiafaConstantes.ACTIVO , CatPeriodosContables.class);
			SqlFilter filter = new TraspasoACarteraVigenteSqlFilter(FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo()));			
			List<SqlTraspasoACarteraVigente> contratosList = (List<SqlTraspasoACarteraVigente>) filterService.findBySqlFilter(filter);
			
			if (!contratosList.isEmpty()) {
				Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
				for (SqlTraspasoACarteraVigente contrato : contratosList) {
					try {
						validacionesCNBV(contrato);
						
						ejecutarCambioEstatus(contrato.getIdOper());
						
						SaldoReciboSqlFilter Sqlfilter = new SaldoReciboSqlFilter(contrato.getIdOper());
						List<GuiableOperacion> recibosxVencer = (List<GuiableOperacion>) filterService.findBySqlFilter(Sqlfilter);
						contabilidadLoteManejador.generarContabilidad(contabilidad, recibosxVencer, DireccionContable.ORDINARIO, Transaccion.TRAS_VENN_VIGN.getId());
						
						Sqlfilter = new SaldoReciboSqlFilter(contrato.getIdOper(),1);
						recibosxVencer = (List<GuiableOperacion>) filterService.findBySqlFilter(Sqlfilter);
						contabilidadLoteManejador.generarContabilidad(contabilidad, recibosxVencer, DireccionContable.ORDINARIO, Transaccion.TRAS_VENNOEX_VIGNOEX.getId());
						
					} catch (ValidationException e) {
						log.info(contrato.getIdOper()+": "+ e.getMessage());
					}
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al ejecutar traspaso a cartera vigente.");
		}
	}
	
	/**
	 * Criterios de la CNBV
	 * 
	 * @param contrato
	 * 
	 */
	private void validacionesCNBV(final SqlTraspasoACarteraVigente contrato) throws ValidationException {
		if (contrato.getCatTiposReneg() == null) {
			//Contratos Normales
			if (!VOLUNTAD_PAGO_REQUERIDA.equals(contrato.getT0VolPago())){
				throw new ValidationException("No cumple con el total de exigible cubierto");
			}
		} else {
			//Contratos Renegociados
			if (!VOLUNTAD_PAGO_REQUERIDA.equals(contrato.getT0VolPago()) || !VOLUNTAD_PAGO_REQUERIDA.equals(contrato.getT1VolPago()) || !VOLUNTAD_PAGO_REQUERIDA.equals(contrato.getT2VolPago())){
				throw new ValidationException("No cumple con pago sostenido");
			}
		}
	}
	
	
	/**
	 * Hace cambio de estatus de vigente a vencido de la operacion
	 * 
	 * @param solicitud
	 * @return
	 * @throws FinanMadridException
	 */
	private void ejecutarCambioEstatus(Long idOper) throws FinanMadridException {
		log.debug(idOper+": Cambiando estatus...");			
		try {
			Operaciones operacion = (Operaciones) findById(idOper, Operaciones.class);
			operacion.setFmatfTCatEstatusCartera(new FmatfTCatEstatusCartera(EstatusCartera.VIGENTE.getId()));
			guardar(operacion);
			log.info(idOper+": estatus cartera vigente.");
							
			if (EstatusOperacion.VENCIDO.getClave().equals(operacion.getProspectoOperaciones().getCatStatusOperacion().getCveStatus())){
				operacion.getProspectoOperaciones().setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.VIGENTE.getClave()));
				log.info(idOper+": estatus operacion vigente.");
				guardar(operacion.getProspectoOperaciones());
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al ejecutar cambio estatus - "+idOper);
		}
	}

	
}