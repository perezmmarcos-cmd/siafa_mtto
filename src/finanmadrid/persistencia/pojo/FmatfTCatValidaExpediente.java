package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatValidaExpediente implements Serializable{
		private Long   idValidaExpediente;
		private String descripcion;
		
		public FmatfTCatValidaExpediente() {
			
		}

		public FmatfTCatValidaExpediente(Long idValidaExpediente) {
			super();
			this.idValidaExpediente = idValidaExpediente;
		}
		
		
		public FmatfTCatValidaExpediente(Long idValidaExpediente,
				String descripcion) {
			super();
			this.idValidaExpediente = idValidaExpediente;
			this.descripcion = descripcion;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}

		public Long getIdValidaExpediente() {
			return idValidaExpediente;
		}

		public void setIdValidaExpediente(Long idValidaExpediente) {
			this.idValidaExpediente = idValidaExpediente;
		}
		
		
}
