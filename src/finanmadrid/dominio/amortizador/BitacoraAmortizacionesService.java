package finanmadrid.dominio.amortizador;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BitacoraAmortizacionesService {

	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param plazoAnterior
	 * @param mensualidadAnterior
	 * @param plazo
	 * @param mensualidad
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarBitacora(final Long idOper, final Long numeroRecibo, final Long plazoAnterior, final Double mensualidadAnterior, final Long plazo, final Double mensualidad, final Long idUsuario,final Double comision, final Double comisionAnterior) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fecha
	 * @param numeroRecibo
	 * @param plazoAnterior
	 * @param mensualidadAnterior
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarBitacora(Long idOper, Date fecha, Long numeroRecibo, Long plazoAnterior, Double mensualidadAnterior, Long idUsuario, Double comision,  Double comisionAnterior, Long tipoSeguro) throws FinanMadridException;

	/**
	 * 
	 * @param idOper
	 * @param fecha
	 * @param numeroRecibo
	 * @param plazoAnterior
	 * @param mensualidadAnterior
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarBitacoraRetro(Long idOper, Date fecha, Long numeroRecibo, Long plazoAnterior, Double mensualidadAnterior, Long idUsuario, Double comision, Double comisionAnterior) throws FinanMadridException;

	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param plazoAnterior
	 * @param mensualidadAnterior
	 * @param plazo
	 * @param mensualidad
	 * @param idUsuario
	 * @param fechaRetro
	 * @throws FinanMadridException
	 */
	public void guardarBitacoraRetro(final Long idOper, final Long numeroRecibo, final Long plazoAnterior, final Double mensualidadAnterior, final Long plazo, final Double mensualidad, final Long idUsuario, final Date fechaRetro, final Double comision, final Double comisionAnterior) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @throws FinanMadridException
	 */
	public FmatfTBitAmortizaModifica consutarBitacora(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public FmatfTBitAmortizaModifica validarBitacora(Long idOper, Long numeroRecibo) throws ValidationException, FinanMadridException;
	
}
