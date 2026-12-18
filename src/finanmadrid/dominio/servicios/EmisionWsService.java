package finanmadrid.dominio.servicios;

import finanmadrid.beans.activacion.EmisionDatosBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;


public interface EmisionWsService {
	/**
	 * consumir emision
	 * @param idProsOper
	 * @param fechaFirma
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public EmisionDatosBean consumirEmision(Long idProsOper, String fechaFirma)throws FinanMadridException, ValidationException;
	/**
	 * consumir cancelacion
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarCancelacion(Long idProsOper)throws FinanMadridException, ValidationException;
	/**
	 * obtener datos de emision debido a intermitencia en RED
	 * @param idProsOper
	 * @param serie
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public EmisionDatosBean consultarReImpresion(Long idProsOper, String serie)throws FinanMadridException, ValidationException;
	
}
