package finanmadrid.dominio.procesos.cierre;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.ConsultaDeudaComisionInteresSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.ContabilidadXperiodoYtransaccionSqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.ProvisionInteresesSqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.ProvisionVencidosCuentasOrdenSqlFilter;
import finanmadrid.persistencia.filters.reportes.contabilidad.ReporteProvisionInteresFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatStatusRecibo;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;
import finanmadrid.persistencia.pojo.SqlProvisionVencidosCuentasOrden;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.RptProvisionIntereses;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author jbaldera
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ProvisionInteresesManejador extends SiafaManejador implements ProvisionInteresesService {
	private static Log log = LogFactory.getLog(ProvisionInteresesManejador.class);

	private ContabilidadService contabilidadManejador;
	private FilterService filterManejador;
	@Override
	public void ejecutarProvisionIntereses() throws ValidationException, FinanMadridException {
		log.debug("Ejecutando el proceso provisión de intereses...");
		
		try {
			
			List<SqlProvisionIntereses> sqlProvisionesList = (List<SqlProvisionIntereses>) filterManejador.findBySqlFilter(new ProvisionInteresesSqlFilter());

			if (sqlProvisionesList.isEmpty()) {
				
				throw new ValidationException("procesoCierre.vln.provIntereses", false);
			}

			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			List<CatGuias> guiasList = contabilidadManejador.getGuia(Transaccion.PROV_INT, new SqlProvisionIntereses());

			for (SqlProvisionIntereses provision : sqlProvisionesList) {
				Amortizaciones amortizacion = (Amortizaciones) findById(provision.getId(), Amortizaciones.class);
				if (amortizacion != null) {
					amortizacion.setProvision(SiafaConstantes.ACTIVO);
					amortizacion.setCatStatusRecibo(new CatStatusRecibo(1L));
					guardar(amortizacion);
				}
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion) provision, DireccionContable.ORDINARIO, guiasList);
				
			}

		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al ejecutar Provisión de Intereses.");
		}
	}

	@Override
	public List<RptProvisionIntereses> reporteProvisionInteres(String periodo,Long[] idPropietariosArray,Long[] carterasCIBanco) throws FinanMadridException {
		log.debug("Generando reporte provisión de intereses...");
		try {
			
			ReporteProvisionInteresFilter reporteProvisionInteresFilter = new ReporteProvisionInteresFilter(periodo, idPropietariosArray, carterasCIBanco);
			return (List<RptProvisionIntereses>) filterManejador.findBySqlFilter(reporteProvisionInteresFilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar el reporte Provisión de Intereses.");
		}
	}
	
	@Override
	public void ejecutarProvisionVencidosCuentasOrden() throws ValidationException, FinanMadridException {
		log.debug("Ejecutando el proceso provisión de vencidos a Cuentas de Orden...");
		try {
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			Long periodoAnteriorAreversar = vwFechaPeriodoConta.getIdPeriodo()-1;
			
			ContabilidadXperiodoYtransaccionSqlFilter filter = new ContabilidadXperiodoYtransaccionSqlFilter(periodoAnteriorAreversar, Transaccion.PROV_INT_VENCIDO_CUENTAS_ORDEN.getId());
			filter.setUniqueOperation(UniqueOperation.single());
			BigDecimal idContabilidad = (BigDecimal) filterManejador.getUniqueResultBySqlFilter(filter);
			if(idContabilidad==null) {
				idContabilidad = new BigDecimal("0");
			}
			
			Contabilidad conta = contabilidadManejador.guardarContabilidad();
			List<AsientosContables> consultalist = (List<AsientosContables>) findByProperties(AsientosContables.class, "catTransacciones.idTransaccion = ? and contabilidad.idContabilidad = ? ",108L,idContabilidad.longValue());
			//contabilidadManejador.ejecutarReverso(conta, consultalist);
			if(!consultalist.isEmpty()){
				for (AsientosContables element : consultalist) {
					
					AsientosContables asientosContables = new AsientosContables();
					asientosContables.setCatCuentasContables(new CatCuentasContables());
					asientosContables.getCatCuentasContables().setIdCuenta(element.getCatCuentasContables().getIdCuenta());
					//asientosContables.setCatTiposReferencia(new CatTiposReferencia());
					asientosContables.setContabilidad(conta);
					asientosContables.setImporte(element.getImporte());

					if("C".equals(element.getNaturaleza())){
						asientosContables.setNaturaleza("D");
					}else if("D".equals(element.getNaturaleza())){
						asientosContables.setNaturaleza("C");
					}
					
					asientosContables.setCatTransacciones(new CatTransacciones(108L));
					asientosContables.setNumeroRecibo(null);
					asientosContables.setOperaciones(new Operaciones());
					asientosContables.getOperaciones().setIdOper(element.getOperaciones().getIdOper());
					asientosContables.setReferencia(null);
					asientosContables.setReverso(2L);
					asientosContables.setFmatfTCatSubidentificador(element.getFmatfTCatSubidentificador());
					insertar(asientosContables);
				}
			}
			
			List<SqlProvisionVencidosCuentasOrden> sqlProvVencidosCuentaList = (List<SqlProvisionVencidosCuentasOrden>) filterManejador.findBySqlFilter(new ProvisionVencidosCuentasOrdenSqlFilter());

			if (sqlProvVencidosCuentaList.isEmpty()) {
				throw new ValidationException("procesoCierre.vln.provIntereses", false);
			}

			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			List<CatGuias> guiasList = contabilidadManejador.getGuia(Transaccion.PROV_INT_VENCIDO_CUENTAS_ORDEN, new SqlProvisionVencidosCuentasOrden());

			for (SqlProvisionVencidosCuentasOrden provision : sqlProvVencidosCuentaList) {
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion) provision, DireccionContable.ORDINARIO, guiasList);
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al ejecutar Provisión de Vencidos Cuentas de Orden.");
		}
	}
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setFilterManejador(FilterService filterManejador) {
		this.filterManejador = filterManejador;
	}


	
}
