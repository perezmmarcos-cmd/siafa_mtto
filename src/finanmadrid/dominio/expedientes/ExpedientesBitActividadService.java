package finanmadrid.dominio.expedientes;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ExpedientesBitActividadService {

	/**
	 * Registra el proceso en ejecución
	 * 
	 * @param contrato
	 * @param rfc
	 * @param nombreExpediente
	 * @param tamanioExpediente
	 * @param idDoc
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public Long guardarInicioRegistro(Long contrato, Long idCatExpediente, String nombreExpediente, Integer tamanioExpediente, Long idUsuario) throws FinanMadridException;
	
	/**
	 * Actualiza fecha y hora en que concluyó el proceso 
	 * 
	 * @param idBitacora
	 * @throws FinanMadridException
	 */
	public void guardarFinalRegistro(final Long idBitacora) throws FinanMadridException;
	
	/**
	 * Elimina todos los registros anteriorr a la fecha de regsitro indicada 
	 * 
	 * @param fechaRegistro
	 * @throws FinanMadridException
	 */
	public void ejecutarEliminacionMasiva(final Date fechaRegistro) throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void consultarProcesosActivos() throws FinanMadridException;
	
	
}
