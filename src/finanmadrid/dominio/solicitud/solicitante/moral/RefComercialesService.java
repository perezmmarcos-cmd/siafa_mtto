package finanmadrid.dominio.solicitud.solicitante.moral;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlRefComerciales;

public interface RefComercialesService extends SiafaService{
	
		public List<SqlRefComerciales> consultaRefComerciales(final Long idProsOper) throws FinanMadridException;
		
}
