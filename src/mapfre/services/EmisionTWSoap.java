
package mapfre.services;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

import org.tempuri.wsemisiontw.emisiontw.WSTWACotiza;
import org.tempuri.wsemisiontw.emisiontw.WSTWACotizaResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWADatDiv;
import org.tempuri.wsemisiontw.emisiontw.WSTWADatDivResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWAEmite;
import org.tempuri.wsemisiontw.emisiontw.WSTWAEmiteResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWALDatosVariables;
import org.tempuri.wsemisiontw.emisiontw.WSTWALDatosVariablesResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWAListaValores;
import org.tempuri.wsemisiontw.emisiontw.WSTWAListaValoresResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValidacionCob;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValidacionCobResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValidacionDinamica;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValidacionDinamicaResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValorActual;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValorActualResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValorComercial;
import org.tempuri.wsemisiontw.emisiontw.WSTWAValorComercialResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWFecha;
import org.tempuri.wsemisiontw.emisiontw.WSTWFechaResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWGCotiza;
import org.tempuri.wsemisiontw.emisiontw.WSTWGCotizaResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWGEmite;
import org.tempuri.wsemisiontw.emisiontw.WSTWGEmiteResponse;
import org.tempuri.wsemisiontw.emisiontw.WSTWGZonaAgente;
import org.tempuri.wsemisiontw.emisiontw.WSTWGZonaAgenteResponse;

@WebService(name = "EmisionTWSoap", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL, parameterStyle = SOAPBinding.ParameterStyle.BARE)
public interface EmisionTWSoap {

	@WebMethod(operationName = "WS_TW_AListaValores", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_AListaValores")
	@WebResult(name = "WS_TW_AListaValoresResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWAListaValoresResponse wS_TW_AListaValores(
			@WebParam(name = "WS_TW_AListaValores", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWAListaValores WS_TW_AListaValores);

	@WebMethod(operationName = "WS_TW_Fecha", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_Fecha")
	@WebResult(name = "WS_TW_FechaResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWFechaResponse wS_TW_Fecha(
			@WebParam(name = "WS_TW_Fecha", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWFecha WS_TW_Fecha);

	@WebMethod(operationName = "WS_TW_AEmite", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_AEmite")
	@WebResult(name = "WS_TW_AEmiteResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWAEmiteResponse wS_TW_AEmite(
			@WebParam(name = "WS_TW_AEmite", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWAEmite WS_TW_AEmite);

	@WebMethod(operationName = "WS_TW_AValidacionDinamica", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_AValidacionDinamica")
	@WebResult(name = "WS_TW_AValidacionDinamicaResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWAValidacionDinamicaResponse wS_TW_AValidacionDinamica(
			@WebParam(name = "WS_TW_AValidacionDinamica", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWAValidacionDinamica WS_TW_AValidacionDinamica);

	@WebMethod(operationName = "WS_TW_AValorComercial", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_AValorComercial")
	@WebResult(name = "WS_TW_AValorComercialResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWAValorComercialResponse wS_TW_AValorComercial(
			@WebParam(name = "WS_TW_AValorComercial", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWAValorComercial WS_TW_AValorComercial);

	@WebMethod(operationName = "WS_TW_GEmite", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_GEmite")
	@WebResult(name = "WS_TW_GEmiteResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWGEmiteResponse wS_TW_GEmite(
			@WebParam(name = "WS_TW_GEmite", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWGEmite WS_TW_GEmite);

	@WebMethod(operationName = "WS_TW_ALDatosVariables", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_ALDatosVariables")
	@WebResult(name = "WS_TW_ALDatosVariablesResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWALDatosVariablesResponse wS_TW_ALDatosVariables(
			@WebParam(name = "WS_TW_ALDatosVariables", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWALDatosVariables WS_TW_ALDatosVariables);

	@WebMethod(operationName = "WS_TW_ADatDiv", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_ADatDiv")
	@WebResult(name = "WS_TW_ADatDivResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWADatDivResponse wS_TW_ADatDiv(
			@WebParam(name = "WS_TW_ADatDiv", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWADatDiv WS_TW_ADatDiv);

	@WebMethod(operationName = "WS_TW_GZonaAgente", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_GZonaAgente")
	@WebResult(name = "WS_TW_GZonaAgenteResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWGZonaAgenteResponse wS_TW_GZonaAgente(
			@WebParam(name = "WS_TW_GZonaAgente", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWGZonaAgente WS_TW_GZonaAgente);

	@WebMethod(operationName = "WS_TW_GCotiza", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_GCotiza")
	@WebResult(name = "WS_TW_GCotizaResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWGCotizaResponse wS_TW_GCotiza(
			@WebParam(name = "WS_TW_GCotiza", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWGCotiza WS_TW_GCotiza);

	@WebMethod(operationName = "WS_TW_ACotiza", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_ACotiza")
	@WebResult(name = "WS_TW_ACotizaResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWACotizaResponse wS_TW_ACotiza(
			@WebParam(name = "WS_TW_ACotiza", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWACotiza WS_TW_ACotiza);

	@WebMethod(operationName = "WS_TW_AValorActual", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_AValorActual")
	@WebResult(name = "WS_TW_AValorActualResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWAValorActualResponse wS_TW_AValorActual(
			@WebParam(name = "WS_TW_AValorActual", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWAValorActual WS_TW_AValorActual);

	@WebMethod(operationName = "WS_TW_AValidacionCob", action = "http://tempuri.org/WsEmisionTW/EmisionTW/WS_TW_AValidacionCob")
	@WebResult(name = "WS_TW_AValidacionCobResponse", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
	public WSTWAValidacionCobResponse wS_TW_AValidacionCob(
			@WebParam(name = "WS_TW_AValidacionCob", targetNamespace = "http://tempuri.org/WsEmisionTW/EmisionTW")
			WSTWAValidacionCob WS_TW_AValidacionCob);

}
