package finanmadrid.dominio.comisionistas;

import java.util.List;
import java.util.Map;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReportePagoComisionistas;

public interface ReportePagoComisionistasService {
	
	/**
	 * obtiene informacion correspondiente de los pagos que se le han otorgado a los comisionistas, bajo los parametros establecidos
	 * por la consulta
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param index
	 * @param numPag
	 * @return SqlReportePagoComisionistas
	 * @throws FinanMadridException
	 */
	public List<SqlReportePagoComisionistas> consultarPagoComisionistas(String fechaInicial, String fechaFinal, String nombre, String paterno, String materno, String rfc) throws FinanMadridException;
	
	/**
	 * 
	 * obtiene el numero de registros que se refieren a los comisionistas que han recibido cuando menos un pago, bajo los parametros
	 * establecidos por la consulta
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @return Integer
	 * @throws FinanMadridException
	 */
	public Integer contarPagoComisionistas(String fechaInicial, String fechaFinal, String nombre, String paterno, String materno, String rfc) throws FinanMadridException;
	
	/**
	 * 
	 * @param FechaInicio
	 * @param CboHoraIni
	 * @param CboMinIni
	 * @param FechaFin
	 * @param HoraFin
	 * @param MinFin
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<String,List<?>> consultarReportesPagoComisionistas(
			String FechaInicio,
			String CboHoraIni,
			String CboMinIni,
			String FechaFin,
			String HoraFin,
			String MinFin
	) throws FinanMadridException;

}
