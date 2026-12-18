
package mapfre.services;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

import org.tempuri.wslistasvalortw.wsvidafm.WMCotizacionVidaTW;
import org.tempuri.wslistasvalortw.wsvidafm.WMCotizacionVidaTWResponse;
import org.tempuri.wslistasvalortw.wsvidafm.WMEmisionVidaTW;
import org.tempuri.wslistasvalortw.wsvidafm.WMEmisionVidaTWResponse;

@WebService(name = "WSVidaFMSoap", targetNamespace = "http://tempuri.org/WsListasValorTW/WSVidaFM")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL, parameterStyle = SOAPBinding.ParameterStyle.BARE)
public interface WSVidaFMSoap {


    @WebMethod(operationName = "WM_CotizacionVidaTW", action = "http://tempuri.org/WsListasValorTW/WSVidaFM/WM_CotizacionVidaTW")
    @WebResult(name = "WM_CotizacionVidaTWResponse", targetNamespace = "http://tempuri.org/WsListasValorTW/WSVidaFM")
    public WMCotizacionVidaTWResponse wM_CotizacionVidaTW(
        @WebParam(name = "WM_CotizacionVidaTW", targetNamespace = "http://tempuri.org/WsListasValorTW/WSVidaFM")
        WMCotizacionVidaTW WM_CotizacionVidaTW);

    @WebMethod(operationName = "WM_EmisionVidaTW", action = "http://tempuri.org/WsListasValorTW/WSVidaFM/WM_EmisionVidaTW")
    @WebResult(name = "WM_EmisionVidaTWResponse", targetNamespace = "http://tempuri.org/WsListasValorTW/WSVidaFM")
    public WMEmisionVidaTWResponse wM_EmisionVidaTW(
        @WebParam(name = "WM_EmisionVidaTW", targetNamespace = "http://tempuri.org/WsListasValorTW/WSVidaFM")
        WMEmisionVidaTW WM_EmisionVidaTW);

}
