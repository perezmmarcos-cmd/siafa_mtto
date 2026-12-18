package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTMotivosSeguimientoId implements Serializable{
	private static final long serialVersionUID = 1L;
	
		private FmatfTEstatusPolizaSeguro fmatfTEstatusPolizaSeguro;
		private Long idMotivo;
		
		public FmatfTEstatusPolizaSeguro getFmatfTEstatusPolizaSeguro() {
			return fmatfTEstatusPolizaSeguro;
		}
		public void setFmatfTEstatusPolizaSeguro(
				FmatfTEstatusPolizaSeguro fmatfTEstatusPolizaSeguro) {
			this.fmatfTEstatusPolizaSeguro = fmatfTEstatusPolizaSeguro;
		}
		public Long getIdMotivo() {
			return idMotivo;
		}
		public void setIdMotivo(Long idMotivo) {
			this.idMotivo = idMotivo;
		}
		
		
}
