package finanmadrid.dominio.procesos.liquidados;

import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.SQLProximasLiquidaciones;
import finanmadrid.persistencia.filters.proceso.liquidados.ReporteContratosLiquidadosFilter;
import finanmadrid.persistencia.filters.proceso.liquidados.SQLProximaLiquidacionFilter;
import finanmadrid.persistencia.pojo.reportes.RptLiquidadosMes;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReporteLiquidadosManejador extends SiafaManejador implements ReporteLiquidadosService {
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * 
	 * @seefinanmadrid.dominio.procesos.liquidados.ReporteLiquidadosService#
	 * ejecutarLiquidados(java.lang.String)
	 */
	@Override
	public List<RptLiquidadosMes> ejecutarLiquidados(Long[] idPropietariosArray, Long[] carterasCIBanco, String periodo) throws FinanMadridException {
		try {
			ReporteContratosLiquidadosFilter reporteContratosLiquidadosFilter = new ReporteContratosLiquidadosFilter(idPropietariosArray, carterasCIBanco, periodo);
			return (List<RptLiquidadosMes>) filterService.findBySqlFilter(reporteContratosLiquidadosFilter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar liquidados ");
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @seefinanmadrid.dominio.procesos.liquidados.ReporteLiquidadosService#
	 * proximosALiquidar()
	 */
	@Override
	public List<SQLProximasLiquidaciones> proximosALiquidar(Long[] idPropietariosArray, Long[] carterasCIBanco) throws FinanMadridException {
		try {
			SQLProximaLiquidacionFilter sqlproximaLiquidacionFilter = new SQLProximaLiquidacionFilter(idPropietariosArray,carterasCIBanco);
			return (List<SQLProximasLiquidaciones>) filterService.findBySqlFilter(sqlproximaLiquidacionFilter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar proximos liquidados ");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
