package finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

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
@SuppressWarnings("unchecked")
public class ConsultaDocumentosManejador extends SiafaManejador implements ConsultaDocumentosService {
	private static final Log log = LogFactory.getLog(ConsultaDocumentosManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ConsultaDocumentosService#consultaDocumentos(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<CatDocumentos> consultaDocumentos(Long idProsOper, Long idPersona, Long idRol) throws FinanMadridException {
		log.debug("Consultando documentacion de la solicitud "+idProsOper);
		try {
			List<CatDocumentos> documentosList = new ArrayList<CatDocumentos>();
			ConsultaDocumentosSqlFilter sqlFilter = new ConsultaDocumentosSqlFilter(idProsOper, idPersona, idRol);
			documentosList = (List<CatDocumentos>) filterService.findBySqlFilter(sqlFilter);
			return documentosList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar documentos.");
		}
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
