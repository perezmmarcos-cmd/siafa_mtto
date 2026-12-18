package finanmadrid.forms.consulta;

import java.util.List;

import finanmadrid.beans.consulta.PucBucDocumentoFormateadoBean;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class ConsultaExpedientePucBucForm extends BaseForm {
		private Long    idProsOper;
		private String  numeroContrato;
		private String rfcCliente;
		private String nombreCliente;
		private String mensajeExitoProceso;
		private String txtRespuesta;
		private List<PucBucDocumentoFormateadoBean> listaFormateadaPucBuc;
		
		private String idPucParametro;
		private String idDocParametro;
		private String idUsuarioParametro;
		private String nombredocumentoParametro;
		
		public String getNombredocumentoParametro() {
			return nombredocumentoParametro;
		}
		public void setNombredocumentoParametro(String nombredocumentoParametro) {
			this.nombredocumentoParametro = nombredocumentoParametro;
		}
		public String getIdPucParametro() {
			return idPucParametro;
		}
		public void setIdPucParametro(String idPucParametro) {
			this.idPucParametro = idPucParametro;
		}
		public String getIdDocParametro() {
			return idDocParametro;
		}
		public void setIdDocParametro(String idDocParametro) {
			this.idDocParametro = idDocParametro;
		}
		public String getIdUsuarioParametro() {
			return idUsuarioParametro;
		}
		public void setIdUsuarioParametro(String idUsuarioParametro) {
			this.idUsuarioParametro = idUsuarioParametro;
		}
		public List<PucBucDocumentoFormateadoBean> getListaFormateadaPucBuc() {
			return listaFormateadaPucBuc;
		}
		public void setListaFormateadaPucBuc(
				List<PucBucDocumentoFormateadoBean> listaFormateadaPucBuc) {
			this.listaFormateadaPucBuc = listaFormateadaPucBuc;
		}
		public String getMensajeExitoProceso() {
			return mensajeExitoProceso;
		}
		public void setMensajeExitoProceso(String mensajeExitoProceso) {
			this.mensajeExitoProceso = mensajeExitoProceso;
		}
		public String getTxtRespuesta() {
			return txtRespuesta;
		}
		public void setTxtRespuesta(String txtRespuesta) {
			this.txtRespuesta = txtRespuesta;
		}
		public Long getIdProsOper() {
			return idProsOper;
		}
		public void setIdProsOper(Long idProsOper) {
			this.idProsOper = idProsOper;
		}
		public String getRfcCliente() {
			return rfcCliente;
		}
		public void setRfcCliente(String rfcCliente) {
			this.rfcCliente = rfcCliente;
		}
		public String getNombreCliente() {
			return nombreCliente;
		}
		public void setNombreCliente(String nombreCliente) {
			this.nombreCliente = nombreCliente;
		}
		public String getNumeroContrato() {
			return numeroContrato;
		}
		public void setNumeroContrato(String numeroContrato) {
			this.numeroContrato = numeroContrato;
		}
		
		
	
	
}
