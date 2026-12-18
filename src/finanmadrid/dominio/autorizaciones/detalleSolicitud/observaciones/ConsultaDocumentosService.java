package finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatDocumentos;

/**
 * 
 * @author flagunas
 * 
 */
public interface ConsultaDocumentosService {

	/**
	 * Regresa lalista de documentos de la solicitud
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param idRol
	 * @return List<CatDocumentos>
	 * @throws FinanMadridException
	 */
	public List<CatDocumentos> consultaDocumentos(final Long idProsOper, final Long idPersona, final Long idRol) throws FinanMadridException;
}
