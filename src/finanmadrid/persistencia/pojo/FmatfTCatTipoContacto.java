package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatTipoContacto implements Serializable{
		private FmatfTCatTipoContactoId id;
		private String descripcion;
		
		public FmatfTCatTipoContactoId getId() {
			return id;
		}
		public void setId(FmatfTCatTipoContactoId id) {
			this.id = id;
		}
		public String getDescripcion() {
			return descripcion;
		}
		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}
}
