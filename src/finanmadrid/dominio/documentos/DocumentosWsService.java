package finanmadrid.dominio.documentos;

import org.apache.struts.upload.FormFile;
import org.fmm.sc.ServerClientException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.documentos.cibanco.DocumentoAltaCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.DocumentoAltaCIBResp;
import finanmadrid.persistencia.pojo.documentos.cibanco.ListaDocumentosCIBResp;
import finanmadrid.persistencia.pojo.documentos.cibanco.ParametrosListaDocsCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.ParametrosRecuperaDocCIBReq;
import finanmadrid.persistencia.pojo.documentos.cibanco.RecuperaDocCIBResp;


public interface DocumentosWsService {
	
	
	
	
	
	public DocumentoAltaCIBResp subirDocumento(DocumentoAltaCIBReq datosAlta) throws FinanMadridException, ServerClientException;
	public ListaDocumentosCIBResp consultarDocumentos(ParametrosListaDocsCIBReq parametros) throws FinanMadridException, ServerClientException ;
	public RecuperaDocCIBResp recuperarDocumento(ParametrosRecuperaDocCIBReq parametros) throws FinanMadridException, ServerClientException;
		
		
	
	
}
