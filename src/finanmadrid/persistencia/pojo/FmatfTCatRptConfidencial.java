package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatRptConfidencial  implements Serializable{
	private Long   idRptConfidencial;
	private String descripcion;  
	private String tipoConducta;

	public FmatfTCatRptConfidencial() {
	}
	
	public FmatfTCatRptConfidencial(Long idRptConfidencial) {
		super();
		this.idRptConfidencial = idRptConfidencial;
	}
	
	public FmatfTCatRptConfidencial(Long idRptConfidencial, String descripcion,
			String tipoConducta) {
		super();
		this.idRptConfidencial = idRptConfidencial;
		this.descripcion = descripcion;
		this.tipoConducta = tipoConducta;
	}
	
	public Long getIdRptConfidencial() {
		return idRptConfidencial;
	}
	public void setIdRptConfidencial(Long idRptConfidencial) {
		this.idRptConfidencial = idRptConfidencial;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getTipoConducta() {
		return tipoConducta;
	}
	public void setTipoConducta(String tipoConducta) {
		this.tipoConducta = tipoConducta;
	}
}
