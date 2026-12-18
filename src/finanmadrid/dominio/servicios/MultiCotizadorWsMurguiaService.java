package finanmadrid.dominio.servicios;

import java.util.List;

import finanmadrid.beans.activacion.EmisionDatosBean;
import finanmadrid.beans.solicitud.MultiCotizacionMurguiaBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Prospecto;

public interface MultiCotizadorWsMurguiaService {

	/**
	 * 
	 * @param idProsOper
	 * @param fechaFirma
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public EmisionDatosBean consumirEmision(Long idProsOper, String fechaFirma)throws FinanMadridException, ValidationException;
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
	public List<MultiCotizacionMurguiaBean> guardarMultiCotizacionMurguia(Long idProsOper, Integer plazo, Double valorVehiculo, String ivaCotiza, 
			 String tipoSeguro,Long aniosRenovacionAnticipada)throws FinanMadridException, ValidationException;
	/**
	 * 
	 * @param idProsOper
	 * @param serie
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public EmisionDatosBean consultarReImpresionMurguia(Long idProsOper, String serie)throws FinanMadridException, ValidationException;
	
	public Prospecto buscaProspectoMoral(Long idProsOper) throws FinanMadridException;
	public List<MultiCotizacionMurguiaBean> consultarCotizacionMurguiaExterno(
			Integer plazo, Double valorVehiculo,String ivaCotiza,
			Long idTipoUnidad, Long idUso,Long modelo,String idDescripcion,
			Long cveEstado,  String codPost,  String isTipoSeguro,
			String usado, Long tpPerson, Long cveMarca,
			Long lCveRamo,Long aniosRenovacionAnticipada)throws FinanMadridException, ValidationException;	
}
