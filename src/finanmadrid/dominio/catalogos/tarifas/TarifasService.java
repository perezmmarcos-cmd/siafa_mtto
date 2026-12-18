/**
 * 
 */
package finanmadrid.dominio.catalogos.tarifas;

import java.util.Date;

import finanmadrid.constantes.AperturaConstantes.EstatusTarifa;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

/**
 * @author AMARROQUIN
 *
 */
public interface TarifasService {
	
	/**
	 * 
	 * @param cveTarifa
	 * @param fechaVigencia
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarVigencia(Long cveTarifa, Date fechaVigencia) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void ejecutarProcesoTarifasVencidas() throws FinanMadridException;
	
	/**
	 * 
	 * @param cveTarifa
	 * @param cveCanales
	 * @throws FinanMadridException
	 */
	public void guardarCanales(final Long cveTarifa, final Long... cveCanales) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param cveTarifa
	 * @param idVariante
	 * @param antiguedad
	 * @param idTipoAutoTarifa
	 * @param idTipoPersonaTarifa
	 * @param fechaInicioVigencia
	 * @param fechaFinVigencia
	 * @param idClienteEmpleado
	 * @param nombre
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public CatTarifas guardarTarifa(final Long cveTarifa, final Long idVariante, final Long antiguedad, final Long idTipoAutoTarifa, 
			final Long idTipoPersonaTarifa, final Date fechaInicioVigencia, final Date fechaFinVigencia, final Long idClienteEmpleado, 
			final String nombre, final Long cveRamo, final Long cveUsoVehiculo, final Long comboPlazoCarencia, final Long[] tipoPoliza) throws FinanMadridException, ValidationException;

	public void guardarPlazoCarencia(final Long cveTarifa, final Long idVariante, final Long comboPlazoCarencia) throws FinanMadridException, ValidationException;

	
	/**
	 * 
	 * @param cveTarifa
	 * @param plazoInicial
	 * @param plazoFinal
	 * @param cveTasa
	 * @param comisionApertura
	 * @param comisionPrescriptor
	 * @param comisionUDI
	 * @param enganche
	 * @param sobreTasa
	 * @param tasaBase
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public CondicionesTarifa guardarCondicion(final Long idCondicion, final Long cveTarifa, final Long plazoInicial, final Long plazoFinal, final Long cveTasa, final Double comisionApertura, final Double comisionPrescriptor, final Double comisionUDI, final Double enganche, final Double sobreTasa, final Double tasaBase) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param cveTarifa
	 * @param modelo
	 * @param max
	 * @param plazoMaximo
	 * @param plazoMinimo
	 * @throws FinanMadridException
	 */
	public void guardarPlazosMaxMin(final Long cveTarifa, final Long modelo, final Long plazoMaximo, final Long plazoMinimo) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param cveTarifa
	 * @param estatusTarifa
	 * @param nombreUsuario
	 * @param contrasenia
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarEstatus(final Long cveTarifa, final EstatusTarifa estatusTarifa, final String nombreUsuario, final String contrasenia) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param cveTarifa
	 * @param tipoPoliza
	 * @throws FinanMadridException
	 */
	public void guardarNiveladaEnTarifas(final Long cveTarifa, final Long[] tipoPoliza) throws FinanMadridException;
}
