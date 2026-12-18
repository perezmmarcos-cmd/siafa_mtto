package finanmadrid.dominio.servicios;

import java.util.List;

import finanmadrid.beans.solicitud.MultiCotizacionBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

public interface MultiCotizadorWsService {

	/**
	 * 
	 * @param idProsOper
	 * @param plazo
	 * @param valorVehiculo
	 * @param iva
	 * @param saldoInsoluto
	 * @return
	 * @throws FinanMadridException
	 */
	public List<MultiCotizacionBean> consultarMultiCotizacion(Long idProsOper, Integer plazo, Double valorVehiculo, 
			String iva, Double saldoInsoluto, String tipoSeguro)
			throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param plazo
	 * @param valorVehiculo
	 * @param ivaCotiza
	 * @param saldoInsoluto
	 * @param idTipoUnidad
	 * @param idUso
	 * @param modelo
	 * @param idDescripcion
	 * @param cveEstado
	 * @return
	 * @throws FinanMadridException
	 */
	public List<MultiCotizacionBean>  consultarMultiCotizacionExt(Integer plazo, Double valorVehiculo, 
			String ivaCotiza, Double saldoInsoluto,Long idTipoUnidad, 
			Long idUso,Long modelo,String idDescripcion,Long cveEstado,String codPost, String isTipoSeguro, String nuevoSeminuevo, Long tpPerson)
			throws FinanMadridException, ValidationException;

	
	/**
	 * 
	 * @param idProsOper
	 * @param plazo
	 * @param valorVehiculo
	 * @param ivaCotiza
	 * @param saldoInsoluto
	 * @param tipoSeguro
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	//public List<MultiCotizacionBean> obtenerCotizacion(Long idProsOper, Integer plazo, Double valorVehiculo, String ivaCotiza, Double saldoInsoluto, String tipoSeguro)throws FinanMadridException, ValidationException;
}
