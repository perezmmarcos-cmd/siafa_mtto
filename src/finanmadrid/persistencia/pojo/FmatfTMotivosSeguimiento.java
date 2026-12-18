package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTMotivosSeguimiento implements Serializable{
		
		private FmatfTMotivosSeguimientoId id;
		private String descripcion;
		
		public FmatfTMotivosSeguimientoId getId() {
			return id;
		}
		public void setId(FmatfTMotivosSeguimientoId id) {
			this.id = id;
		}
		public String getDescripcion() {
			return descripcion;
		}
		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}
		
		
		}
