package finanmadrid.dominio.procesos.liquidados;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.SQLProximasLiquidaciones;
import finanmadrid.persistencia.pojo.reportes.RptLiquidadosMes;

public interface ReporteLiquidadosService extends SiafaService {

	/**
	 * 
	 * @param periodo - periodo contable
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptLiquidadosMes> ejecutarLiquidados(Long[] idPropietariosArray, Long[] carterasCIBanco, String periodo) throws FinanMadridException;

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SQLProximasLiquidaciones> proximosALiquidar(Long[] idPropietariosArray, Long[] carterasCIBanco) throws FinanMadridException;
}
