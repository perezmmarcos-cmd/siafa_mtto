package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatStatusFormatopago implements Serializable{
		private Long   idStatusFormatopago;
		private String descripcion;
		
		public FmatfTCatStatusFormatopago() {
		}
		
		public FmatfTCatStatusFormatopago(Long idStatusFormatopago) {
			super();
			this.idStatusFormatopago = idStatusFormatopago;
		}

		public FmatfTCatStatusFormatopago(Long idStatusFormatopago, String descripcion) {
			super();
			this.idStatusFormatopago = idStatusFormatopago;
			this.descripcion = descripcion;
		}

		public Long getIdStatusFormatopago() {
			return idStatusFormatopago;
		}

		public void setIdStatusFormatopago(Long idStatusFormatopago) {
			this.idStatusFormatopago = idStatusFormatopago;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}

}
