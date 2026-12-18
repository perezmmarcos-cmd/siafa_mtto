package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaConteoTabla implements Serializable {

	private Long   idOper;
	private Long   conteo;
	
	public SqlConsultaConteoTabla() {
		super();
	}

	public SqlConsultaConteoTabla(Long idOper, Long conteo) {
		super();
		this.idOper = idOper;
		this.conteo = conteo;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getConteo() {
		return conteo;
	}

	public void setConteo(Long conteo) {
		this.conteo = conteo;
	}
	
}