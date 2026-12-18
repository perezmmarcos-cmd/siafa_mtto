package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatTipoContactoId implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private FmatfTCatContactado fmatfTCatContactado;
	private Long   idTipoContacto;
	
		public FmatfTCatContactado getFmatfTCatContactado() {
			return fmatfTCatContactado;
		}
		public void setFmatfTCatContactado(FmatfTCatContactado fmatfTCatContactado) {
			this.fmatfTCatContactado = fmatfTCatContactado;
		}
		public Long getIdTipoContacto() {
			return idTipoContacto;
		}
		public void setIdTipoContacto(Long idTipoContacto) {
			this.idTipoContacto = idTipoContacto;
		}
			
		
		
}
