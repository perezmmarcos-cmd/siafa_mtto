package finanmadrid.persistencia.pojo.pucBuc.creditos;


public class Identificacion implements java.io.Serializable {

	private static final long serialVersionUID = -4284800284465172111L;
	
	
	Integer TipoDocumento;
	String numIdenttipoificacion;
	String fechVigencia;
	
	public Integer getTipoDocumento() {
		return TipoDocumento;
	}
	public void setTipoDocumento(Integer tipoDocumento) {
		TipoDocumento = tipoDocumento;
	}
	public String getNumIdenttipoificacion() {
		return numIdenttipoificacion;
	}
	public void setNumIdenttipoificacion(String numIdenttipoificacion) {
		this.numIdenttipoificacion = numIdenttipoificacion;
	}
	public String getFechVigencia() {
		return fechVigencia;
	}
	public void setFechVigencia(String fechVigencia) {
		this.fechVigencia = fechVigencia;
	}

}