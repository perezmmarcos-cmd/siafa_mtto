package finanmadrid.dominio.calidad;


import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;

public interface CalidadDatosService extends SiafaService{
	
	/**
	 * 
	 * @param idProsOper
	 * @param idEstatusCalidad
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarEstatusCalidad(Long idProsOper, Long idEstatusCalidad, Long idUsuario) throws FinanMadridException;
			
}