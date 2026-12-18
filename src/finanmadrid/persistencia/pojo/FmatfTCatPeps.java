package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatPeps implements Serializable{
		private Long   idPeps;
		private String descripcionPeps;
		
		public FmatfTCatPeps() {
		}

		public FmatfTCatPeps(Long idPeps) {
			this.idPeps = idPeps;
		}
		
		public FmatfTCatPeps(Long idPeps, String descripcionPeps) {
			super();
			this.idPeps = idPeps;
			this.descripcionPeps = descripcionPeps;
		}

		public Long getIdPeps() {
			return idPeps;
		}

		public void setIdPeps(Long idPeps) {
			this.idPeps = idPeps;
		}

		public String getDescripcionPeps() {
			return descripcionPeps;
		}

		public void setDescripcionPeps(String descripcionPeps) {
			this.descripcionPeps = descripcionPeps;
		}
		
		
}
