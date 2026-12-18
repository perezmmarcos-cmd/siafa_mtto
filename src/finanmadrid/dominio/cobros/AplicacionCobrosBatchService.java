package finanmadrid.dominio.cobros;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface AplicacionCobrosBatchService {

	/**
	 * Busca y aplica los cobros en lote
	 * 
	 * @param usr
	 * @throws FinanMadridException
	 */
	public void aplicarCobrosEnLote(CatUsuarios usr, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException;
	
	
}
