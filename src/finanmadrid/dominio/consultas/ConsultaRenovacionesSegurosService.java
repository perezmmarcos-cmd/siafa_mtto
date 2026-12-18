package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlConsultaRenovaciones;

public interface ConsultaRenovacionesSegurosService {

	public List<SqlConsultaRenovaciones> consultarRenovacionesSeguros()throws FinanMadridException;
	
	public List<SqlConsultaRenovaciones> consultarRenovacionesSeguros(String Archivo)throws FinanMadridException;
	
}
