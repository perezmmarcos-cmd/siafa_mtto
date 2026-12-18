package finanmadrid.dominio.amortizador;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface IncrementosService {

	/**
	 * 
	 * @param idOper
	 * @param idTipoSeguro
	 * @param incremento
	 * @param usuario
	 * @param idNiveladaRangos
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlRecibo guardarIncremento(Long idOper, Long idTipoSeguro,Long primerReciboApagar, Double incremento, CatUsuarios usuario, Long idNiveladaRangos) throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * @param idOper
	 * @param incremento
	 * @param fechaAplicacion
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlRecibo guardarIncrementoRetroactivo(Long idOper, Long idTipoSeguro, Double incremento, Date fechaAplicacion, CatUsuarios usuario, Long idNiveladaRangos) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param reciboPivote
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarIncrementoPosterior(Long idOper, Long reciboPivote) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaHoy
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlRecibo consultarReciboIncremento(Long idOper , Date fechaHoy) throws FinanMadridException;
}
