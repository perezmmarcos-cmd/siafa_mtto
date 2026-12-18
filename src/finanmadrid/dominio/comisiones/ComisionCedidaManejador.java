package finanmadrid.dominio.comisiones;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.comisionistas.ComisionistasService;
import finanmadrid.dominio.contabilidad.ContabilidadLoteService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionCedidaCuentasContablesSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionCedidaNoPagadosSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionCedidaProvisionSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionCedidaReporteSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionistasCriteriaFilter;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlComisionCedidaCuentasContables;
import finanmadrid.persistencia.pojo.SqlComisionCedidaReporte;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * 
 * 
 * @author cchora
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ComisionCedidaManejador extends SiafaManejador implements ComisionCedidaService {
	private static Log log = LogFactory.getLog(ComisionCedidaManejador.class);
	
	private FilterService filterService;
	private ContabilidadLoteService contabilidadLoteManejador;
	private ContabilidadService contabilidadManejador;
	private ComisionistasService comisionistasManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#consultarProvisionComisionCedida(long)
	 */
	@Override
	public List<SqlComisionCedidaReporte> consultarProvisionComisionCedida(final long periodo, final Long[] idPropietario, final Long[] carterasCIBanco) throws FinanMadridException {
		try {
			ComisionCedidaReporteSqlFilter comisionCedidaSqlFilter = new ComisionCedidaReporteSqlFilter(periodo,idPropietario,carterasCIBanco);
			comisionCedidaSqlFilter.setSort("fecha_activacion", SortDirection.ASCENDENTE);
			List<SqlComisionCedidaReporte> comisiones = (List<SqlComisionCedidaReporte>) filterService.findBySqlFilter(comisionCedidaSqlFilter);		
			return comisiones;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al consultar la provision de la comision cedida.");
		}
	}
	
	/*
	 * 
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#ejecutarContabilizarProvision()
	 */
	@Override
	public void ejecutarProcesoProvision() throws FinanMadridException {
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			
			List<GuiableOperacion> noPagadasList = consultarOperacionesNoPagadas();
			contabilidadLoteManejador.generarContabilidad(contabilidad, noPagadasList, DireccionContable.REVERSO, Transaccion.PROV_COM_CEDIDA.getId());
						
			Long[] idOperArray = new Long[noPagadasList.size()];
			int cont = 0;
			for (GuiableOperacion guiableOperacion : noPagadasList) {
				ComisionistasCriteriaFilter comisionistasFilter = new ComisionistasCriteriaFilter(guiableOperacion.getIdOper(), SiafaConstantes.ACTIVO);
				List<RelComisionistaOperaciones> comisionistasList =  (List<RelComisionistaOperaciones>) filterService.findByCriteriaFilter(comisionistasFilter);
				if (!comisionistasList.isEmpty()) {
					for (RelComisionistaOperaciones relComisionistaOperaciones : comisionistasList) {
						comisionistasManejador.eliminarRelacionComisionistaOperacion(relComisionistaOperaciones);	
					}
				} else {
					ComisionCedidaCuentasContablesSqlFilter comisionCedidaSqlFilter = new ComisionCedidaCuentasContablesSqlFilter(guiableOperacion.getIdOper());
					comisionCedidaSqlFilter.setUniqueOperation(UniqueOperation.single());
					SqlComisionCedidaCuentasContables comisionCedidaReporte = (SqlComisionCedidaCuentasContables) filterService.getUniqueResultBySqlFilter(comisionCedidaSqlFilter);
					Operaciones guiable = new Operaciones(guiableOperacion.getIdOper());
					guiable.setComisionCedida(comisionCedidaReporte.getComisionCedida());
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)guiable,DireccionContable.REVERSO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());
				}
				idOperArray[cont] = guiableOperacion.getIdOper();
				cont++;
			}
			
			List<GuiableOperacion> universoProvision = (List<GuiableOperacion>) filterService.findBySqlFilter(new ComisionCedidaProvisionSqlFilter(idOperArray));
			contabilidadLoteManejador.generarContabilidad(contabilidad, universoProvision, DireccionContable.ORDINARIO, Transaccion.PROV_COM_CEDIDA.getId());
			
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al ejecutar el provisionamiento de las comisiones cedidas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#consultarOperacionesNoPagadas()
	 */
	@Override
	public List<GuiableOperacion> consultarOperacionesNoPagadas() throws FinanMadridException {
		log.debug("Consultando operaciones no pagadas...");
		try {
			ComisionCedidaNoPagadosSqlFilter comisionCedidaSqlFilter = new ComisionCedidaNoPagadosSqlFilter();			
			List<GuiableOperacion> comisiones = (List<GuiableOperacion>) filterService.findBySqlFilter(comisionCedidaSqlFilter);
			return comisiones;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al consultar operaciones no pagadas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#guardarComisionInicial(long, double)
	 */
	@Override
	public void guardarComisionInicial(final long  idOper, final double comisionInicial) throws FinanMadridException {
		try {
			Operaciones operacion = (Operaciones) findById(idOper,Operaciones.class);
			double diferencia = comisionInicial - operacion.getComisionCedida();
			if (diferencia != 0){
				operacion.setComisionCedida(comisionInicial);
				guardar(operacion);	
				
				Operaciones guiable = new Operaciones(idOper); 
				guiable.setComisionCedida(diferencia);
				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(),Transaccion.FIXTRANS_COMISIONES.getId());	
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar la comisión inicial");
		}
	}

	
	
	@Override
	public Double calcularComision(Cotizaciones cotizacion) throws FinanMadridException {
		log.debug("Calculando comision por cedida...");
		try {
			Double comision = 0.0;
			if (cotizacion != null && cotizacion.getIdCotizacion() != null && cotizacion.getCondicionesTarifa().getComisionPrescriptor() != null) {
				comision = cotizacion.getCondicionesTarifa().getComisionPrescriptor();
				ResidenciaMovtosCotizacion montoFinanciadoAuto =  (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? and catFormaLiquidacion.idFormaLiquidacion = ? ",  cotizacion.getIdCotizacion(), AccesoriosFinanciados.AUTO.getIdAcc(), 1l);
				comision = Parser.round(montoFinanciadoAuto.getMonto() * comision / 100);
			}
			return comision;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular comision cedida");
		}
	}
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setContabilidadLoteManejador(ContabilidadLoteService contabilidadLoteManejador) {
		this.contabilidadLoteManejador = contabilidadLoteManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setComisionistasManejador(ComisionistasService comisionistasManejador) {
		this.comisionistasManejador = comisionistasManejador;
	}

}
