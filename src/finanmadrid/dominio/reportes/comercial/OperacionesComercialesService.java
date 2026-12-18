package finanmadrid.dominio.reportes.comercial;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.OperacionesComerciales;

public interface OperacionesComercialesService {

	public List<OperacionesComerciales> consultarOperacionComercialXasesor(String fechaInicio, String fechaFinal)throws FinanMadridException;

	
}

