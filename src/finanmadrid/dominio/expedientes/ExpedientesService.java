package finanmadrid.dominio.expedientes;

import java.io.InputStream;
import java.util.List;

import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.beans.consulta.DocumentumFormateadoBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ExpedientesService {

	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void guardarExpediente(final String contrato, final String rfc, String nombreExpediente, final InputStream isArchivo, final Long idCatExpedientes, final CatUsuarios usuario, final int tamanioArchivo) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void eliminarExpediente(final String idDoc, final String nombredocumento, final String categoria, final Long idProsOper, final CatUsuarios usuario) throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public Expediente descargarExpediente(final String idDoc, final CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public List<DocumentumBean> consultarExpedientes(final String contrato, final String rfc, final CatUsuarios usuario) throws FinanMadridException;		

	/**
	 * 
	 * @param lista
	 * @return
	 * @throws FinanMadridException
	 */
	public List<DocumentumFormateadoBean> obtenerListaFormateadaDocumentos(List<DocumentumBean> lista, Long perfilUsuario) throws FinanMadridException;
	
	/**
	 *	Valida si se ha persistido un documento con la categoria dada
	 * 
	 * @param idProsOper
	 * @param rfc
	 * @param categoria
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean existeCategoria(final Long idProsOper, final String rfc, final String categoria) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idDoc
	 * @param nombredocumento
	 * @param categoria
	 * @param idProsOper
	 * @param usuario
	 * @throws FinanMadridException
	 */
	public void eliminarExpedienteCiBanco(final String idDoc, final String nombredocumento, final String categoria, final Long idProsOper, final CatUsuarios usuario) throws FinanMadridException;

	/**
	 * 
	 * @param contrato
	 * @param rfc
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<DocumentumBean> consultarExpedientesCiBanco(final String contrato, final String rfc, final CatUsuarios usuario) throws FinanMadridException;

	/**
	 * 
	 * @param idDoc
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public Expediente descargarExpedienteCiBanco(final String idDoc, final CatUsuarios usuario, String nombreArchivo) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param contrato
	 * @param rfc
	 * @param nombreExpediente
	 * @param isArchivo
	 * @param idCatExpedientes
	 * @param usuario
	 * @param tamanioArchivo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarExpedienteCibanco(final String contrato, final String rfc, final String nombreExpediente, final InputStream isArchivo, final Long idCatExpedientes, final CatUsuarios usuario, final int tamanioArchivo) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param idDoc
	 * @param nombredocumento
	 * @param categoria
	 * @param idProsOper
	 * @param usuario
	 * @throws FinanMadridException
	 */
	public void guardarRevisarDocumento(final String idDoc, final String nombredocumento, final String categoria, final Long idProsOper, final CatUsuarios usuario) throws FinanMadridException;

	/**
	 * 
	 * @param contrato
	 * @param rfc
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Expediente> descargarMultiplesArchivos(final String contrato, final String rfc, final CatUsuarios usuario) throws FinanMadridException;
}
