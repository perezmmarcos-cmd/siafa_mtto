package finanmadrid.dominio.solicitud;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatDocumentos;

/**
 * 
 * @author flagunas
 * 
 */
public interface ConsultaDocumentosService extends SiafaService{

	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param idRol
	 * @return List<CatDocumentos>
	 * @throws FinanMadridException
	 */
	public List<CatDocumentos> consultaDocumentos(final Long idProsOper, final Long idPersona, final Long idRol) throws FinanMadridException;
}
