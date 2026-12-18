package finanmadrid.dominio.comisionistas;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.comision.ConsultaComisionistasBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.procesos.comisiones.ConsultaComisionistasSqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaComisionistas;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ConsultaComisionistasManejador extends SiafaManejador implements ConsultaComisionistasService  {
	private static Log log = LogFactory.getLog(ConsultaComisionistasManejador.class);
	private FilterService filterService;


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ConsultaComisionistasService#consultarComisionistas(finanmadrid.beans.comision.ConsultaComisionistasBean, java.lang.Long, boolean)
	 */
	@Override
	public List<SqlConsultaComisionistas> consultarComisionistas(ConsultaComisionistasBean consultaComisionistasBean, Long index, boolean numPag) throws FinanMadridException {
		try {
			int pagina = 0;
			if (numPag) {
				pagina = 20;
			}
			List<SqlConsultaComisionistas> list = (List<SqlConsultaComisionistas>) filterService.findBySqlFilter(new ConsultaComisionistasSqlFilter(consultaComisionistasBean), index.intValue(), pagina);
			return list;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ConsultaComisionistasService#contarComisionistas(finanmadrid.beans.comision.ConsultaComisionistasBean)
	 */
	@Override
	public Integer contarComisionistas(ConsultaComisionistasBean consultaComisionistasBean) throws FinanMadridException {
		
		try {
			ConsultaComisionistasSqlFilter consultaComisionistasSqlFilter = new ConsultaComisionistasSqlFilter(consultaComisionistasBean);
			consultaComisionistasSqlFilter.setUniqueOperation(UniqueOperation.count());			
			return ((BigDecimal)filterService.getUniqueResultBySqlFilter(consultaComisionistasSqlFilter)).intValue();
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
		
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}



}
