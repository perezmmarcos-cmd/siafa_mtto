package finanmadrid.dominio.comisiones;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.impuestos.IvaManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.NaturalezaContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadLoteService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.contabilidad.ContabilidadSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.apertura.ComisionAperturaAjusteTxtSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.apertura.ComisionAperturaProvisionadoSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.apertura.ComisionAperturaReporteSqlFilter;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlComisionAperturaAjusteTxt;
import finanmadrid.persistencia.pojo.SqlComisionAperturaReporte;
import finanmadrid.persistencia.servicios.FilterService;


/**
 * 
 * 
 * @author cchora
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ComisionAperturaManejador extends SiafaManejador implements ComisionAperturaService {
	private static Log log = LogFactory.getLog(ComisionAperturaManejador.class);
	
	private FilterService filterService;
	private ContabilidadLoteService contabilidadLoteManejador;
	private ContabilidadService contabilidadManejador;
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionAperturaService#consultarProvisionComisionApertura(long, java.lang.Long)
	 */
	@Override
	public List<SqlComisionAperturaReporte> consultarProvisionComisionApertura(final long periodo, final Long[] idPropietario, final Long[] carterasCIBanco, Long idOper) throws FinanMadridException {
		log.debug("Consultando universo de contabilización de provisiones en comisión de apertura");
		try {
			SqlFilter comisionAperturaSqlFilter = new ComisionAperturaReporteSqlFilter(periodo,idPropietario,carterasCIBanco,idOper);
			comisionAperturaSqlFilter.setSort("fecha_activacion", SortDirection.ASCENDENTE);
			List<SqlComisionAperturaReporte> comisiones = (List<SqlComisionAperturaReporte>) filterService.findBySqlFilter(comisionAperturaSqlFilter);
			return comisiones;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al consultar universo de contabilización de provisiones en comisión de apertura");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionAperturaService#ejecutarContabilizarProvision()
	 */
	@Override
	public void ejecutarContabilizarProvision() throws FinanMadridException {
		log.debug("Ejecutando contabilización de provisiones en comisión de apertura");
		try {
			
			SqlFilter comisionAperturaSqlFilter = new ComisionAperturaProvisionadoSqlFilter();
			List<GuiableOperacion> universoProvision = (List<GuiableOperacion>) filterService.findBySqlFilter(comisionAperturaSqlFilter);
			contabilidadLoteManejador.generarContabilidad(universoProvision, DireccionContable.ORDINARIO, Transaccion.PROV_COM_APER.getId());						
			
		} catch (FinanMadridException fme) {
			fme.printStackTrace();
			throw fme;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Error al ejecutar contabilización de provisiones en comisión de apertura");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionAperturaService#consultarOperacionesAProvisionar()
	 */
//	@Override
//	public List<GuiableOperacion> consultarOperacionesAProvisionar() throws FinanMadridException {
//		log.debug("Consultando universo de contabilización de provisiones en comisión de apertura");
//		try {
//			ComisionAperturaProvisionSqlFilter comisionAperturaSqlFilter = new ComisionAperturaProvisionSqlFilter();
//			List<GuiableOperacion> comisiones = (List<GuiableOperacion>) filterService.findBySqlFilter(comisionAperturaSqlFilter);
//			return comisiones;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "Error al consultar universo de contabilización de provisiones en comisión de apertura");
//		}
//	}
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
//	private List<GuiableOperacion> consultarOperacionesAProvisionar2() throws FinanMadridException {
//		log.debug("Consultando universo de contabilización de provisiones en comisión de apertura");
//		try {
//			
//			return comisiones;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "Error al consultar universo de contabilización de provisiones en comisión de apertura");
//		}
//	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionAperturaService#ejecutarContabilizacionAjusteTxt(java.lang.Long, java.lang.Long[])
	 */
	@Override
	@Deprecated
	public void ejecutarContabilizacionAjusteTxt(final Long contrato,  final Long[] txtArray) throws FinanMadridException {
		log.debug("Ejecutando contabilización de ajuste txt asientos contables en comisión de apertura");
		try {
			List<SqlComisionAperturaAjusteTxt> asienttosTxtList = (List<SqlComisionAperturaAjusteTxt>) filterService.findBySqlFilter(new ComisionAperturaAjusteTxtSqlFilter(contrato,txtArray));			
			ajustarTxtEnAsientosContables(asienttosTxtList);
		} catch(Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Error al ejecutar contabilización de ajuste txt asientos contables en comisión de apertura");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionAperturaService#ejecutarContabilizacionAjusteTxt(java.lang.Long[], java.lang.Long)
	 */
	@Override
	@Deprecated
	public void ejecutarContabilizacionAjusteTxt(final Long[] contratosArray, final Long idPeriodo) throws FinanMadridException {
		log.debug("Ejecutando contabilización de ajuste txt asientos contables en comisión de apertura");
		try {
			
			List<SqlComisionAperturaAjusteTxt> asienttosTxtList = (List<SqlComisionAperturaAjusteTxt>) filterService.findBySqlFilter(new ComisionAperturaAjusteTxtSqlFilter(contratosArray,idPeriodo));				
			ajustarTxtEnAsientosContables(asienttosTxtList);			
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Error al ejecutar contabilización de ajuste txt asientos contables en comisión de apertura");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionAperturaService#ejecutarContabilizacionAjusteTxt(java.lang.Long[])
	 */
	@Override
	@Deprecated
	public void ejecutarContabilizacionAjusteTxt(final Long... contratosArray) throws FinanMadridException {
		log.debug("Ejecutando contabilización de ajuste txt asientos contables en comisión de apertura");
		try {
			List<SqlComisionAperturaAjusteTxt> asienttosTxtList = (List<SqlComisionAperturaAjusteTxt>) filterService.findBySqlFilter(new ComisionAperturaAjusteTxtSqlFilter(contratosArray));				
			ajustarTxtEnAsientosContables(asienttosTxtList);
		}catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Error al ejecutar contabilización de ajuste txt asientos contables en comisión de apertura");
		}
	}
	
	/**
	 * 
	 * @param asienttosTxtList
	 * @throws FinanMadridException
	 */
	@Deprecated
	private void ajustarTxtEnAsientosContables(final List<SqlComisionAperturaAjusteTxt> asienttosTxtList) throws FinanMadridException {  
		
		for (SqlComisionAperturaAjusteTxt sqlComisionAperturaAjusteTxt : asienttosTxtList) {
			ContabilidadSqlFilter filter = new ContabilidadSqlFilter(sqlComisionAperturaAjusteTxt.getIdPeriodo(), Transaccion.PROV_COM_APER.getId());
			filter.setUniqueOperation(UniqueOperation.single());
			BigDecimal idContabilidad = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter);
			Contabilidad contabilidad = (Contabilidad) findById(idContabilidad.longValue(), Contabilidad.class);
			DireccionContable direccionContable = DireccionContable.ORDINARIO;
			Transaccion transaccion = Transaccion.PROV_COM_APER;			
			if (NaturalezaContable.CREDITO.getAbv().equals(sqlComisionAperturaAjusteTxt.getNaturaleza())){
				direccionContable = DireccionContable.REVERSO;
				transaccion = Transaccion.PROV_COM_APER_REV;
			}
			contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, sqlComisionAperturaAjusteTxt, direccionContable, transaccion.getId());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionAperturaService#calcularComision(finanmadrid.persistencia.pojo.Cotizaciones)
	 */
	@Override
	public Double calcularComision(Cotizaciones cotizacion) throws FinanMadridException {
		log.debug("Calculando comision por Originacion...");
		try {
			Double comision = 0.0;
			if (cotizacion != null && cotizacion.getIdCotizacion() != null && cotizacion.getCondicionesTarifa().getComisionApertura() != null) {

				comision = (1 + IvaManejador.getIva(cotizacion.getCatIva().getValor(),new Date())) * cotizacion.getCondicionesTarifa().getComisionApertura();
			
				ResidenciaMovtosCotizacion montoFinanciadoAuto =  (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? and catFormaLiquidacion.idFormaLiquidacion = ? ", AccesoriosFinanciados.AUTO.getIdAcc(), cotizacion.getIdCotizacion(), 1l);
				comision = Parser.round(montoFinanciadoAuto.getMonto() * comision / 100);
			}
			return comision;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular comision por Originacion");
		}
	}
	
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadLoteManejador(ContabilidadLoteService contabilidadLoteManejador) {
		this.contabilidadLoteManejador = contabilidadLoteManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	
}
