package finanmadrid.forms.autorizaciones.detalleSolicitud;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;

public class EstudioCreditoForm extends ScoringForm {
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private RespuestaReporteVO respuesta;
	
	public RespuestaReporteVO getRespuesta() {
		if (respuesta == null){
			respuesta = new RespuestaReporteVO();
		}
		return respuesta;
	}
	public void setRespuesta(RespuestaReporteVO respuesta) {
		this.respuesta = respuesta;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
}
