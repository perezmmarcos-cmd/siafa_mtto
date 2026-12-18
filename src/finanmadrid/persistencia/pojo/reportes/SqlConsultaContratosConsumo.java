package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlConsultaContratosConsumo implements Serializable {

	private static final long serialVersionUID = 8590858215218766531L;
	
	private Long identificadorBanco;
	private String contrato;
	
	public SqlConsultaContratosConsumo() {
		super();
	}

	public SqlConsultaContratosConsumo(Long identificadorBanco, String contrato) {
		super();
		this.identificadorBanco = identificadorBanco;
		this.contrato = contrato;
	}

	public Long getIdentificadorBanco() {
		return identificadorBanco;
	}

	public void setIdentificadorBanco(Long identificadorBanco) {
		this.identificadorBanco = identificadorBanco;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

}
