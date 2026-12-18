package finanmadrid.forms.autorizaciones.detalleSolicitud;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;

/**
 * 
 * @author amarroqu
 * @author cchora
 */
public class ReporteBuroDeCreditoForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 5067377135799593474L;

	private RespuestaReporteVO respuesta;
	private Long idSolicitud;
	private String hiddenHtml;
	
	
	public RespuestaReporteVO getRespuesta() {
		if (respuesta == null){
			respuesta = new RespuestaReporteVO();
		}
		return respuesta;
	}
	public void setRespuesta(RespuestaReporteVO respuesta) {
		this.respuesta = respuesta;
	}
	
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public String getHiddenHtml() {
		return hiddenHtml;
	}
	public void setHiddenHtml(String hiddenHtml) {
		this.hiddenHtml = hiddenHtml;
	}
	
}
