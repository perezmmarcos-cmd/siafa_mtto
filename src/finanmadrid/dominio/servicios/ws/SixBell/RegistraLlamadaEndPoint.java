package finanmadrid.dominio.servicios.ws.SixBell;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.ws.server.endpoint.AbstractDomPayloadEndpoint;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoRequest;
import finanmadrid.dominio.servicios.ws.schema.LlamadaInfoResponse;
import finanmadrid.dominio.servicios.ws.schema.RespuestaLlamada;

/**
 * EndPoint del WS, recibe las peticiones de consulta
 * 
 * @author
 */
public class RegistraLlamadaEndPoint extends AbstractDomPayloadEndpoint {
	private Log logger = LogFactory.getLog(RegistraLlamadaEndPoint.class);

	private IRequestProcessorLlamadas procesor;

	/**
	 * Será inyectado por Spring
	 */
	public void setProcesor(IRequestProcessorLlamadas procesor) {
		this.procesor = procesor;

	}

	/*
	 * @see org.springframework.ws.server.endpoint.AbstractDomPayloadEndpoint#
	 * invokeInternal(org.w3c.dom.Element, org.w3c.dom.Document)
	 */
	protected Element invokeInternal(Element domRequest, Document document)
			throws Exception {
		

		LlamadaInfoRequest request = this.xmlToInfoRequestLlam(domRequest);
		
		if (logger.isDebugEnabled()) {
			logger.debug("\n\nPetición de consulta de respuesta");
			logger.debug("Datos de entrada: " + request.toString() );
		}
		
		if (logger.isDebugEnabled()) {
			logger.debug("Procesa peticion");
		}
		LlamadaInfoResponse response = procesor.process(request);

		if (logger.isDebugEnabled()) {
			int numrespuesta = 0;
			if (response.getrespuesta() != null) {
				numrespuesta = response.getrespuesta().size();
			}
			logger.debug("RESPUESTA: Número de respuesta: " + numrespuesta);
		}

		Element domResponse = this.responseToXml(response, document);

		return domResponse;
	}

	/**
	 * @param request
	 *            Elemento XML <BooksInfoRequest ...>
	 * @return Genera una instancia de BooksInfoRequest a partir de un elemento
	 *         xml
	 */
	private LlamadaInfoRequest xmlToInfoRequestLlam(Element request) {
		if (logger.isDebugEnabled()) {
			logger.debug("Recupera parametros de entrada");
		}
		String idLlamada;
		String campania;
		String usuarioSiafa;
		String contrato;
		LlamadaInfoRequest llamadaInfoRequest = new LlamadaInfoRequest();
		try {
			idLlamada = request.getElementsByTagName("idllamada").item(0)
								.getFirstChild().getNodeValue();
			campania = request.getElementsByTagName("campania").item(0)
								.getFirstChild().getNodeValue();
			usuarioSiafa = request.getElementsByTagName("usuarioSiafa").item(0)
								.getFirstChild().getNodeValue();
			contrato = request.getElementsByTagName("contrato").item(0)
								.getFirstChild().getNodeValue();

			llamadaInfoRequest.setIdllamada(new Long(idLlamada));
			llamadaInfoRequest.setCampania(campania);
			llamadaInfoRequest.setUsuarioSiafa(usuarioSiafa);
			llamadaInfoRequest.setContrato(contrato);

		} catch (DOMException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return llamadaInfoRequest;
	}

	/**
	 * @param request
	 *            Elemento XML < ...>
	 * @return Genera una instancia de BooksInfoRequest a partir de un elemento
	 *         xml
	 */
	private Element responseToXml(LlamadaInfoResponse response,
			Document document) {
		Element root = document.createElementNS(
								"http://www.finanmadrid.com.mx/spring/ws/schemas",
								"LlamadaInfoResponse");
		List<RespuestaLlamada> respuesta = response.getrespuesta();

		if (respuesta != null) {
			Iterator<finanmadrid.dominio.servicios.ws.schema.RespuestaLlamada> iterespuesta = null;
			RespuestaLlamada detRespuesta = null;
			Element domdetRespuesta = null;

			iterespuesta = respuesta.iterator();
			while (iterespuesta.hasNext()) {
				detRespuesta = iterespuesta.next();
				domdetRespuesta = this.bookToXml(document, detRespuesta);
				root.appendChild(domdetRespuesta);
				break;
			}
		}
		// root.setTextContent("jdjdjdj");
		//System.out.println("datos:" + root.getTextContent());
		return root;
	}

	/**
	 * 
	 * @param document
	 *            Document para construir el DOM
	 * @param detRespuesta
	 *            Objeto a convertir a XML
	 * @return Devuelve el objeto detRespuesta en XML.
	 */
	private Element bookToXml(Document document, RespuestaLlamada detRespuesta) {
		Element domdetRespuesta = document.createElement("respuesta");

		this.addHijo(document, domdetRespuesta, "descripcion",
						detRespuesta.getDescripcion());
		this.addHijo(document, domdetRespuesta, "codRespuesta",
						String.valueOf(detRespuesta.getRespuesta()));

		return domdetRespuesta;
	}

	/**
	 * Añade una nueva propiedad <tag>valor</tag> al elemento <padre>.
	 * 
	 * @param document
	 *            Para crear elementos
	 * @param padre
	 *            La nueva propiedad será agregada a este elemento
	 * @param tag
	 *            Nombre de la propiedad
	 * @param valor
	 *            Valor de la propiedad
	 */
	private void addHijo(Document document, Element padre, String tag,
			String valor) {
		Element domNombre = document.createElement(tag);
		Text domValor = document.createTextNode(valor);

		domNombre.appendChild(domValor);
		padre.appendChild(domNombre);
	}
}