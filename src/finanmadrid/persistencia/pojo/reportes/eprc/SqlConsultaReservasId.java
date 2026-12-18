package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;



/**
 * 
 * @author AMARROQUIN
 *
 */
@Embeddable
public class SqlConsultaReservasId implements Serializable {

	private static final long serialVersionUID = -8030161536280327672L;
	
	private String idPeriodo;
	private String tipoCartera;
	
	
	public SqlConsultaReservasId() {
		super();
	}

	public SqlConsultaReservasId(String idPeriodo, String tipoCartera) {
		super();
		this.idPeriodo = idPeriodo;
		this.tipoCartera = tipoCartera;
	}

	@Column(name="id_periodo")
	public String getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(String idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	@Column(name="tipo_cartera")
	public String getTipoCartera() {
		return tipoCartera;
	}

	

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof SqlConsultaReservasId))
			return false;
		SqlConsultaReservasId castOther = (SqlConsultaReservasId) other;

		return ((this.getIdPeriodo() == castOther.getIdPeriodo()) || (this
				.getIdPeriodo() != null
				&& castOther.getIdPeriodo() != null && this.getIdPeriodo()
				.equals(castOther.getIdPeriodo())))
				&& ((this.getTipoCartera() == castOther.getTipoCartera()) || (this
						.getTipoCartera() != null
						&& castOther.getTipoCartera() != null && this
						.getTipoCartera().equals(castOther.getTipoCartera())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode());
		result = 37 * result
				+ (getTipoCartera() == null ? 0 : this.getTipoCartera().hashCode());
		return result;
	}
	
	
}
