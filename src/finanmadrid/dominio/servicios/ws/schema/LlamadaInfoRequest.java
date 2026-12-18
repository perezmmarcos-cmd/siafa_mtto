package finanmadrid.dominio.servicios.ws.schema;

/**
 * Representación de una petición.
 * @author 
 */
public class LlamadaInfoRequest {
	private long idllamada;
	private String campania;
	private String contrato;
	private String usuarioSiafa;
	
	public long getIdllamada() {
		return idllamada;
	}
	public void setIdllamada(long idllamada) {
		this.idllamada = idllamada;
	}
	public String getCampania() {
		return campania;
	}
	public void setCampania(String campania) {
		this.campania = campania;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getUsuarioSiafa() {
		return usuarioSiafa;
	}
	public void setUsuarioSiafa(String usuarioSiafa) {
		this.usuarioSiafa = usuarioSiafa;
	}
	@Override
	public String toString() {
		return "LlamadaInfoRequest [idllamada=" + idllamada + ", campania="
				+ campania + ", contrato=" + contrato + ", usuarioSiafa="
				+ usuarioSiafa + "]";
	}
	
}