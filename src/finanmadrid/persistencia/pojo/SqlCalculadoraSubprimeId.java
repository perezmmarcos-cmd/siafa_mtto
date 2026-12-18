package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCalculadoraSubprimeId implements Serializable {
	private static final long serialVersionUID = -774010135095945958L;
	
	private Long   identificador;
	private Long   idProsOper;
	private Long   idCredito;
	
	public SqlCalculadoraSubprimeId() {
		super();
	}
	
	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdCredito() {
		return idCredito;
	}

	public void setIdCredito(Long idCredito) {
		this.idCredito = idCredito;
	}
	
}
