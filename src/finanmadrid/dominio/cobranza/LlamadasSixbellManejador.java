package finanmadrid.dominio.cobranza;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ws.WebServiceSClient;
import org.hibernate.criterion.Order;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.sixbell.RegistraAccionCobranza;
import finanmadrid.dominio.serverClients.ws.schema.sixbell.RegistraAccionCobranzaResponse;
import finanmadrid.dominio.serverClients.ws.schema.sixbell.RegistraAccionCobranzaRespuesta;
import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoRequest;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLlamadasSix;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatRespuestaASix;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author mperez
 * 
 */
public class LlamadasSixbellManejador extends SiafaManejador implements
		LlamadasSixbellService {
	private static Log log = LogFactory.getLog(LlamadasSixbellManejador.class);
	private ServerClientLocator 	serverClientLocator;
	
	@SuppressWarnings({ "unchecked", "finally" })
	@Override
	public int validaSesionUsuario(String usuario) {
		int respuesta = -1;

		log.debug("entro a manejador");
		List<FmatfTBitacoraLogeo> bitacoraLogueo = new ArrayList<FmatfTBitacoraLogeo>();

		List<CatUsuarios> usuarioObj = new ArrayList<CatUsuarios>();
		try {
			usuarioObj = (List<CatUsuarios>) this.findByWhere("usuario = '" + usuario.toUpperCase() + "'", CatUsuarios.class);
			bitacoraLogueo = new ArrayList<FmatfTBitacoraLogeo>();
			
			if (usuarioObj.size() > 0) {
				respuesta = 5;
//				bitacoraLogueo = (List<FmatfTBitacoraLogeo>) this
//						.findByWhere("idBitacoraLogeo is not null and "
//										+ "fmatfTCatTipoSesion.idTipoSesion > 1 and catUsuarios.idUsuario = "
//										+ usuarioObj.get(0).getIdUsuario(), FmatfTBitacoraLogeo.class);
//				if (bitacoraLogueo.size() > 0) {
//					System.out.println("esta logueado ");
//					respuesta = 0;// esta logueado
//				} else 
//					respuesta = 3;// no esta logueado				
			} else 
				respuesta = 1;// no se encontro el usuario
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("error:" + e.getMessage());
			respuesta = -1;
		}finally{
			return respuesta;			
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public String validaContrato(String contrato) {
		String numeroContrato =null;
		System.out.println("entro a manejador");
		List<Operaciones> operaciones = new ArrayList<Operaciones>();

		try {
			operaciones  = (List<Operaciones>) this.findByWhere("numeroContrato like '%" + contrato + "%'", Operaciones.class);
			
			if (operaciones.size() > 0) {
				numeroContrato = operaciones.get(0).getNumeroContrato();
			} 
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("error:" + e.getMessage());
		}

		// TODO Auto-generated method stub
		return numeroContrato;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public boolean guardarLlamadaSixPre(LlamadaInfoRequest datos){
		
		FmatfTBitacoraLlamadasSix llamada = new FmatfTBitacoraLlamadasSix();
		
		llamada.setDescripcionErrorSixbell(null);
		llamada.setErrorSixbell(null);
		llamada.setFechaEnvioSixbell(null);
		llamada.setFechaRegistro(new Date());

		llamada.setCampania(datos.getCampania());
		llamada.setNumeroContrato(datos.getContrato());
		
		llamada.setIdEstatusSeguimiento(0);//0 -Registro en SIAFA llamada iniciada por SIXBELL
		llamada.setIdActividadCobranza( 0);//0 - no hay registro de actividad
		
		try {
			llamada.setIdLlamada(datos.getIdllamada());
			
			List<CatUsuarios> usuariosLis = (List<CatUsuarios>) this.findByWhere("usuario = '" + datos.getUsuarioSiafa().toUpperCase() + "'", CatUsuarios.class);
			llamada.setIdUsuario(usuariosLis.get(0).getIdUsuario());
			
			this.guardar(llamada);
			log.debug("guarda llamada inicial:" + llamada.toString());
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
		return true;
		
		// TODO Auto-generated method stub
		
	}
	
	public FmatfTCatRespuestaASix  buscaRespuesta(Long respuesta){
		FmatfTCatRespuestaASix codigosRespuesta = new FmatfTCatRespuestaASix();
		codigosRespuesta = (FmatfTCatRespuestaASix)this.findById(respuesta, FmatfTCatRespuestaASix.class);
		return codigosRespuesta;
	}
	
	@SuppressWarnings("unchecked")
	public FmatfTBitacoraLlamadasSix  buscaLlamadaBitacora(CatUsuarios usuario){
		
		FmatfTBitacoraLlamadasSix llamada = new FmatfTBitacoraLlamadasSix();
		List<FmatfTBitacoraLlamadasSix>  listaLlamada = new ArrayList<FmatfTBitacoraLlamadasSix>(); 
		if(usuario.getIdUsuario()!=null){
			listaLlamada  = (List<FmatfTBitacoraLlamadasSix>) this.findByProperty("idUsuario", usuario.getIdUsuario(), FmatfTBitacoraLlamadasSix.class, Order.asc("fechaRegistro"));
			if(listaLlamada.size()!=0)
				for (FmatfTBitacoraLlamadasSix llamadaDet: listaLlamada ){
					if(llamadaDet.getIdEstatusSeguimiento().equals(new Integer(0))){
						llamada = llamadaDet;
						break;
					}
							
				}
				 
		}else{
			//no hay registros de este usuario en la bitacora 
		}
		
		return llamada;
	}
	public FmatfTBitacoraLlamadasSix  buscaLlamadaBitacora(Long idLlamada){
		
		FmatfTBitacoraLlamadasSix llamada = new FmatfTBitacoraLlamadasSix();
		llamada = (FmatfTBitacoraLlamadasSix)this.findById(idLlamada, FmatfTBitacoraLlamadasSix.class);
		
		return llamada;
	}
	public FmatfTBitacoraLlamadasSix  actualizaLlamadaBitacora(Long idLlamada,Integer idActividadCobranza ,Integer errorSixBell, String DescripcionError ){
		FmatfTBitacoraLlamadasSix   detalleLlamada=null;
		
		detalleLlamada = (FmatfTBitacoraLlamadasSix) this.findById(idLlamada, FmatfTBitacoraLlamadasSix.class);
		//Toma datos de llamada y actualiza en base al llamado del WS.
		detalleLlamada.setFechaEnvioSixbell(new Date());
		if(errorSixBell.intValue()==0){//ok
			detalleLlamada.setIdEstatusSeguimiento(1);//registro exitoso en SixBell	
		}else{
			detalleLlamada.setIdEstatusSeguimiento(2);//Error reportado desde SixBell	
		}
		
		detalleLlamada.setIdActividadCobranza(idActividadCobranza);
		detalleLlamada.setErrorSixbell(errorSixBell);
		detalleLlamada.setDescripcionErrorSixbell(DescripcionError);

		this.guardar(detalleLlamada);
		log.debug("guarda al calificar la llamada: " + detalleLlamada.toString());
		return detalleLlamada;
	}
	public RegistraAccionCobranzaRespuesta registraAccionSixBellWS(RegistraAccionCobranza registra){
		RegistraAccionCobranzaRespuesta respuestaWS = new RegistraAccionCobranzaRespuesta();
		RegistraAccionCobranzaResponse registraResponse = new RegistraAccionCobranzaResponse();
		
		WebServiceSClient webServiceClient;
		try {
			webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.LLAMADAS, TipoServicio.WEB_SERVICE, ProveedorServicio.SIXBELL);
			System.out.println("Datos enviados a sixbell: " + registra.toString());
			registraResponse = (RegistraAccionCobranzaResponse) webServiceClient.invocarServicio(WSActions.SIXBELL_REGISTRA_ACCION.getSoapAction(), registra, RegistraAccionCobranzaResponse .class);
			
			if(registraResponse.getRegistraAccionCobranzaResult()!=null)
			System.out.println( "Respuesta sixbell: " +
					registraResponse.getRegistraAccionCobranzaResult().getDescripcionRespuesta() + ":"+
					registraResponse.getRegistraAccionCobranzaResult().getRespuestaSixbell()
					);
			respuestaWS.setDescripcion_respuesta(registraResponse.getRegistraAccionCobranzaResult().getDescripcionRespuesta());
			respuestaWS.setRespuesta( new Integer(registraResponse.getRegistraAccionCobranzaResult().getRespuestaSixbell()));
			return respuestaWS; 
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
//		} catch (ServerClientException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
		} catch (Exception  e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return respuestaWS;
	}
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}
	/**
	   * getCharacterDataFromElement
	   * @param e
	   * @return
	   */
	  public static String getCharacterDataFromElement(Element e) {
		    Node child = e.getFirstChild();
		    if (child instanceof CharacterData) {
		      CharacterData cd = (CharacterData) child;
		      return cd.getData();
		    }
		    return "";
	  }	
}
