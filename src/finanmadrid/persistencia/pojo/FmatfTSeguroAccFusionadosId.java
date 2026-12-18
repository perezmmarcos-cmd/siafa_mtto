package finanmadrid.persistencia.pojo;

import java.util.Objects;

/**
 * FmatfTRefPolizasId entity. @author MyEclipse Persistence Tools
 */
public class FmatfTSeguroAccFusionadosId implements java.io.Serializable {

	// Fields

	private static final long serialVersionUID = 7676774199645092231L;
	private Long idProsOper;
	private Long idAccesorioFinanciado;
	
	public FmatfTSeguroAccFusionadosId() {

	}
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	public Long getIdAccesorioFinanciado() {
		return idAccesorioFinanciado;
	}
	public void setIdAccesorioFinanciado(Long idAccesorioFinanciado) {
		this.idAccesorioFinanciado = idAccesorioFinanciado;
	}
	public FmatfTSeguroAccFusionadosId(Long idProsOper, Long idAccesorioFinanciado) {
		super();
		this.idProsOper = idProsOper;
		this.idAccesorioFinanciado = idAccesorioFinanciado;
	}
	@Override
	public int hashCode() {
		return Objects.hash(idAccesorioFinanciado, idProsOper);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FmatfTSeguroAccFusionadosId other = (FmatfTSeguroAccFusionadosId) obj;
		return Objects.equals(idAccesorioFinanciado, other.idAccesorioFinanciado) && Objects.equals(idProsOper, other.idProsOper);
	}

	
	
}