package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatInusualidadPrinci implements Serializable{
		private Long   idInusualidadPrinci;
		private String descripcion;
		private String ordenamiento;
		
		public FmatfTCatInusualidadPrinci() {

		}
		
		public FmatfTCatInusualidadPrinci(Long idInusualidadPrinci) {
			this.idInusualidadPrinci = idInusualidadPrinci;
		}
		
		public FmatfTCatInusualidadPrinci(Long idInusualidadPrinci,
				String descripcion, String ordenamiento) {
			super();
			this.idInusualidadPrinci = idInusualidadPrinci;
			this.descripcion = descripcion;
			this.ordenamiento = ordenamiento;
		}

		public Long getIdInusualidadPrinci() {
			return idInusualidadPrinci;
		}

		public void setIdInusualidadPrinci(Long idInusualidadPrinci) {
			this.idInusualidadPrinci = idInusualidadPrinci;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}

		public String getOrdenamiento() {
			return ordenamiento;
		}

		public void setOrdenamiento(String ordenamiento) {
			this.ordenamiento = ordenamiento;
		}
		
}
