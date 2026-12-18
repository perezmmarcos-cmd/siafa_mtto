package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatTipoPago implements Serializable{
		private Long   idTipoPago;
		private String descripcion;
		
		public FmatfTCatTipoPago() {
		}
		
		public FmatfTCatTipoPago(Long idTipoPago) {
			super();
			this.idTipoPago = idTipoPago;
		}

		public FmatfTCatTipoPago(Long idTipoPago, String descripcion) {
			super();
			this.idTipoPago = idTipoPago;
			this.descripcion = descripcion;
		}

		public Long getIdTipoPago() {
			return idTipoPago;
		}

		public void setIdTipoPago(Long idTipoPago) {
			this.idTipoPago = idTipoPago;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}

}
