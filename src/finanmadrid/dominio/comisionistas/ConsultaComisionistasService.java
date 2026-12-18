package finanmadrid.dominio.comisionistas;

import java.util.List;

import finanmadrid.beans.comision.ConsultaComisionistasBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlConsultaComisionistas;

public interface ConsultaComisionistasService {

	/**
	 * obtiene la informacion correspondiente para el resumen de las comisiones asignadas y/o pagadas a los comisionistas,
	 * bajo los parametrso establecidos por la consulta
	 * 
	 * @param ConsultaComisionistasBean
	 * @param index
	 * @param numPag
	 * @return SqlReportePagoComisionistas
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaComisionistas> consultarComisionistas(ConsultaComisionistasBean consultaComisionistasBean, Long index, boolean numPag) throws FinanMadridException;

	/**
	 * obtiene el numero de registros que se refieren a las comisiones asignadas y/o pagadas a los comisionistas,
	 * bajo los parametrso establecidos por la consulta
	 * 
	 * @param ConsultaComisionistasBean
	 * @return Integer
	 * @throws FinanMadridException
	 */
	public Integer contarComisionistas(ConsultaComisionistasBean consultaComisionistasBean) throws FinanMadridException;

}
