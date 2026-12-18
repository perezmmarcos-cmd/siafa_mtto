package finanmadrid.dominio.reportes.credito;
/**
 * @author jeanvega
 */
import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTRptCobranza;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranzaSem;
import finanmadrid.persistencia.pojo.reportes.SqlRptDispersionCobranza;

public interface ReporteCobranzaService {

	/**
	 * obtiene la informacion correspondiente para el reporte de cobranza.
	 * 
	 * @author jeanvega
	 * @param propietario
	 * @param periodo
	 * @param tipoCartera
	 * @return ReporteCobranza
	 * @throws FinanMadridException
	 */
	public List<FmatfTRptCobranza> generaReporte(Long propietario, Long periodo, Integer tipoCartera) throws FinanMadridException;

	/**
	 * 
	 * @param fechaInicio
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ReporteCobranzaSem> cobranzaSemanal(String fechaInicio, String fechaFin) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idPeriodo
	 * @param fechaInicio
	 * @param fechaFin
	 * @param idPropietarios
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRptDispersionCobranza> dispercionCobranza(Long idPeriodo, Date fechaInicio, Date fechaFin, Long[] idPropietarios, Long[] carterasCIBanco, Long tipoCartera, Long estatusCartera) throws FinanMadridException;
}
