package finanmadrid.dominio.servicios.ws.SixBell;

import finanmadrid.dominio.cobranza.LlamadasSixbellService;
import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoRequest;
import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoResponse;
import finanmadrid.dominio.servicios.ws.schema.RespuestaLlamada;
import finanmadrid.persistencia.pojo.FmatfTCatRespuestaASix;
/**
 * Implementación de IRequestProcesor
 * @author 
 */
public class RequestProcessorLlamada implements IRequestProcessorLlamadas {
	private LlamadasSixbellService llamadaSixbellManejador;
	public void setLlamadaSixbellManejador(
			LlamadasSixbellService llamadaSixbellManejador) {
		this.llamadaSixbellManejador = llamadaSixbellManejador;
	}

	public LlamadaInfoResponse process(LlamadaInfoRequest request) {
		LlamadaInfoResponse 	response = new LlamadaInfoResponse();
		RespuestaLlamada		respuestaLlamada    = new RespuestaLlamada();
		FmatfTCatRespuestaASix 	codigosRespuesta 	= new FmatfTCatRespuestaASix();
		int respuesta= 7;
		
		try {
			respuestaLlamada.setRespuesta( respuesta);	
//			FmatfTBitacoraLlamadasSix llamadaOriginal = llamadaSixbellManejador.buscaLlamadaBitacora(request.getIdllamada());
			
//			if(llamadaOriginal !=null){//verifica que no este registrada la misma llamada
//				respuestaLlamada.setRespuesta(6);//Idllamada ya fue registrada anteriormente
//			}else			//valida si el usuario existe
			

				respuesta= llamadaSixbellManejador.validaSesionUsuario( request.getUsuarioSiafa());
				respuestaLlamada.setRespuesta( respuesta);
			//si devuelve cero esta logueado

			if(respuesta==5){
				//usuario existe
				String  contrato = llamadaSixbellManejador.validaContrato(request.getContrato());
				if(contrato!=null){//continua con el registro de la llamada
					request.setContrato(contrato);
					//guarda con datos iniciales en la bitacora
					if(llamadaSixbellManejador.guardarLlamadaSixPre(request))
						respuestaLlamada.setRespuesta(5);	//Registro de llamada inicial exitoso
					else
						respuestaLlamada.setRespuesta(4);//Error al registrar llamada
				}else
					respuestaLlamada.setRespuesta(2);//Contrato no se encontro						
			}

			codigosRespuesta = llamadaSixbellManejador.buscaRespuesta(respuestaLlamada.getRespuesta());
			respuestaLlamada.setDescripcion(codigosRespuesta.getDescripcion());
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			respuestaLlamada.setDescripcion("Error al registrar llamada");
			respuestaLlamada.setRespuesta(4);
		}	
		
		response.addRespuesta(respuestaLlamada);
		return response;
	}
}