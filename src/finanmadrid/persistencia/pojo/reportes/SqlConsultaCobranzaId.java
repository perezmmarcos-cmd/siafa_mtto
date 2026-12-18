package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;



/**
 * 
 * @author AMARROQUIN
 *
 */
@Embeddable
public class SqlConsultaCobranzaId implements Serializable {

	private static final long serialVersionUID = -3847942212670543910L;
	
	private String periodo;
	private String propietario;
	private String tipoCartera;
	
	public SqlConsultaCobranzaId() {
		super();
	}

	public SqlConsultaCobranzaId(String periodo, String propietario, String tipoCartera) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.tipoCartera = tipoCartera;
	}

	
	@Column(name="periodo")
	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	
	@Column(name="propietario")
	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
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
		if (!(other instanceof SqlConsultaCobranzaId))
			return false;
		SqlConsultaCobranzaId castOther = (SqlConsultaCobranzaId) other;

		return ((this.getPeriodo() == castOther.getPeriodo()) || (this
				.getPeriodo() != null
				&& castOther.getPeriodo() != null && this.getPeriodo()
				.equals(castOther.getPeriodo())))
				&& ((this.getPropietario() == castOther.getPropietario()) || (this
						.getPropietario() != null
						&& castOther.getPropietario() != null && this
						.getPropietario().equals(castOther.getPropietario())))
				&& ((this.getTipoCartera() == castOther
						.getTipoCartera()) || (this
						.getTipoCartera() != null
						&& castOther.getTipoCartera() != null && this
						.getTipoCartera().equals(
								castOther.getTipoCartera())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getPeriodo() == null ? 0 : this.getPeriodo()
						.hashCode());
		result = 37
				* result
				+ (getPropietario() == null ? 0 : this.getPropietario()
						.hashCode());
		result = 37
				* result
				+ (getTipoCartera() == null ? 0 : this
						.getTipoCartera().hashCode());
		return result;
	}
	
}
