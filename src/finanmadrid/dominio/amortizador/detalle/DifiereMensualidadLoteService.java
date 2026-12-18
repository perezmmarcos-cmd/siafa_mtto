package finanmadrid.dominio.amortizador.detalle;

import java.io.InputStream;
import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface DifiereMensualidadLoteService  {
	
	/**
	 * 
	 * @param fecha
	 * @param idPropietarioArray
	 * @param idEstatusArray
	 * @throws FinanMadridException
	 */
//	public void generarDetalleHistorico(Long[] idPropietarioArray, Long[] idEstatusArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreArchivo TODO
	 * @param contenido TODO
	 * @param idUsuario TODO
	 * @param fecha
	 * @param fechaInicio
	 * @param fechaFin
	 * @throws FinanMadridException
	 */
//	public void generarDetalleHistoricoLiquidados(final Date fechaInicio, final Date fechaFin) throws FinanMadridException;

//	public void guardarDetalleTablaAmortizacion(SqlDatosOperacion operacion);

//	public void procesarContratos(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException;

	void procesarContratos(String nombreArchivo, InputStream contenido,
			Long idUsuario) throws FinanMadridException;

//	public void procesarObjecto() throws FinanMadridException;
}
