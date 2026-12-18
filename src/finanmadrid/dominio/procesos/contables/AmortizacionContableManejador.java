 package finanmadrid.dominio.procesos.contables;

import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.persistencia.filters.contabilidad.AmortizacionContableFilter;
import finanmadrid.persistencia.pojo.SqlAmortizacionContable;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author jvega
 */

@SuppressWarnings("unchecked")
public class AmortizacionContableManejador extends SiafaManejador implements AmortizacionContableService {
	//private static Log log = LogFactory.getLog(AmortizacionContableManejador.class);
	
	private FilterService filterManejador;

	public List<SqlAmortizacionContable> getAmortizacionContable(Long idOper){
		//Long id_oper = null;
		AmortizacionContableFilter amf = new AmortizacionContableFilter(idOper);
		List<SqlAmortizacionContable> list = null;
		try{
			if(idOper != null && idOper > 0){
				list =  (List<SqlAmortizacionContable>) getFilterManejador().findBySqlFilter(amf);
			}
			
			//getFilterManejador().findBySqlFilter();
		}catch(Exception e){
			e.printStackTrace();		
		}
		return list;
	}
	
	public FilterService getFilterManejador() {
		return filterManejador;
	}

	public void setFilterManejador(FilterService filterManejador) {
		this.filterManejador = filterManejador;
	}
}
