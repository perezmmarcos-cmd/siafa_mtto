package finanmadrid.dominio.autorizaciones.passwordBuro;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;

public interface PasswordBuroService {

	/**
	 * Guarda o actualiza el password de buro de crédito 
	 * 
	 * @param password
	 * @throws FinanMadridException
	 */
	public void guardarPasswordBuro(final CatParametros passwordParam, final String nuevaContrasenia) throws FinanMadridException;
}
