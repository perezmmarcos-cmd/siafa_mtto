package finanmadrid.dominio.solicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.solicitud.documentos.ConsultaDocumentosSqlFilter;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * 
 * @author flagunas
 *
 */
public class ConsultaDocumentosManejador extends SiafaManejador implements ConsultaDocumentosService {

	private FilterService filterService;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<CatDocumentos> consultaDocumentos(Long idProsOper, Long idPersona, Long idRol) throws FinanMadridException {
			List<CatDocumentos> documentosList = new ArrayList<CatDocumentos>();
		try {
			ConsultaDocumentosSqlFilter sqlFilter = new ConsultaDocumentosSqlFilter(idProsOper, idPersona, idRol);
			documentosList = (List<CatDocumentos>) filterService.findBySqlFilter(sqlFilter);	
		} catch (Exception e) {
			throw new FinanMadridException("error.general","Error al consultar documentos.");
		}
		
		return documentosList;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
