/**
 * 
 */
package finanmadrid.dominio.originacion;

import java.io.InputStream;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlFormatoPago;

/**
 * Interface para la gestion de pago de operaciones
 * 
 * @author AMARROQUIN
 * @since 20190325
 *
 */
public interface PagoOperacionesService {
	
	/**
	 * Regresa objeto con datos de la operación pendiente de pago
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlFormatoPago consultaOperacionPendiente(final Long idOper) throws FinanMadridException;

	/**
	 * Consulta de operaciones etiquetadas para pago
	 * 
	 * @param contrato
	 * @param cliente
	 * @param oficina
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPago> consultaOperacionesPendientes(final String contrato, final String cliente, final Long oficina) throws FinanMadridException;
	
	/**
	 * 
	 * @param contrato
	 * @param cliente
	 * @param oficina
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlFormatoPago> consultaOperacionesPagadas(final String contrato, final String cliente, final Long oficina) throws FinanMadridException;
	
	
	/**
	 * Metodo que regresa la operación a la instancia anterior, principalmente cuando se detecta alguna irregularidad en la operación. 
	 * 
	 * 
	 * @param idProsOper numero de solicitud
	 * @param comentarios describe las razones por las cuales de regresa la operacion
	 * @throws FinanMadridException
	 */
	public void ejecutarRegresoOperacion(final Long idProsOper, final Long idRechazo, final String comentarios) throws FinanMadridException;
	
	/**
	 * Construye layou de pago Bancomer.
	 * 
	 * @param idProsOper arreglo de solicitudes
	 * @throws FinanMadridException
	 */
	public void generarLayoutPagoBancomer(Long... idProsOper) throws FinanMadridException;
	
	/**
	 * Construye layou de pago Interbancario.
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void generarLayoutPagoInterbancario(Long... idProsOper) throws FinanMadridException;
	
	
	/**
	 * Guarda en sistema comprobante de pago y modifica el estatus de la operaciones a pagada.
	 * 
	 * @param idProsOper numero de solicitud
	 * @param nombreArchivo nombre de archivo comprobante de pago
	 * @param file contenido del archivo comprobante de pago
	 * @throws FinanMadridException
	 */
	public void guardarPago(Long idOper, String nombreArchivo, InputStream inputStream, final int tamanioArchivo, final CatUsuarios usuario) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param ruta
	 * @throws FinanMadridException
	 */
	public void guardarPago(String directorio, String nombreArchivo, final CatUsuarios usuario) throws FinanMadridException, ValidationException;

	void generarLayoutPagoCibInterbancario(Long... idProsOper) throws FinanMadridException;
}
