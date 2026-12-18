package finanmadrid.dominio.cobranza;

import finanmadrid.dominio.serverClients.ws.schema.sixbell.RegistraAccionCobranza;
import finanmadrid.dominio.serverClients.ws.schema.sixbell.RegistraAccionCobranzaRespuesta;
import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoRequest;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLlamadasSix;
import finanmadrid.persistencia.pojo.FmatfTCatRespuestaASix;

/**
 * 
 * @author mperez
 *
 */
public interface LlamadasSixbellService {

	
	public int validaSesionUsuario(String usuario);
	public String  validaContrato(String contrato);
	/**
	 * 
	 * @param idOper
	 * @param incremento
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean guardarLlamadaSixPre(LlamadaInfoRequest datos);
	public FmatfTCatRespuestaASix buscaRespuesta(Long respuesta);
	public FmatfTBitacoraLlamadasSix  buscaLlamadaBitacora(CatUsuarios usuario);
	public FmatfTBitacoraLlamadasSix  actualizaLlamadaBitacora(Long idLlamada,Integer idActividadCobranza ,Integer errorSixBell, String DescripcionError );
	public RegistraAccionCobranzaRespuesta registraAccionSixBellWS(RegistraAccionCobranza registra);
	public FmatfTBitacoraLlamadasSix  buscaLlamadaBitacora(Long idLlamada);
}

